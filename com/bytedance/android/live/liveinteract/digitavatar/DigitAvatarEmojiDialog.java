package com.bytedance.android.live.liveinteract.digitavatar;

import X.C0AOC;
import X.C0C02;
import X.C1254790ieI;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C271250AdM;
import X.C289910BHu;
import X.C309430Bxq;
import X.C310650Bzo;
import X.C310670Bzq;
import X.C311320C2d;
import X.C945080aal;
import X.InterfaceC1616790s4A;
import X.InterfaceC2168008Up;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS94S0100000_6;
import Y.ASListenerS2S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.LinkCommonBottomDialog;
import com.bytedance.android.live.liveinteract.digitavatar.DigitAvatarEmojiDialog;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomEmojiListResponse;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomDummyEmoji;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.RtlViewPagerShower;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.pager.GridPagerSnapHelper;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS34S0100100_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class DigitAvatarEmojiDialog extends LinkCommonBottomDialog implements InterfaceC2168008Up {
    public static final C310670Bzq Companion = new Object() { // from class: X.0Bzq
    };
    public static long sendEmojiLastTime;
    public final CompositeDisposable compositeDisposable;
    public int currentPosition;
    public final DataCenter dataCenter;
    public C0C02 emojiListAdapter;
    public final int emojiPageColumn;
    public final int emojiPageRow;
    public final int pageItemCount;
    public int pageNum;
    public final String requestPage;
    public String sendEmojiLimitDesc;
    public long sendEmojiLimitTime;
    public int totalPages;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d396a;
    }

    @Override // X.InterfaceC2168008Up
    public void onEmojiShow(TalkRoomBaseDynamicEmoji emoji) {
        Intrinsics.checkNotNullParameter(emoji, "emoji");
    }

    public final String getRequestPage() {
        return this.requestPage;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.compositeDisposable.clear();
    }

    private final void attachSnapHelper() {
        GridPagerSnapHelper gridPagerSnapHelper = new GridPagerSnapHelper() { // from class: X.0C04
            @Override // com.bytedance.android.livesdk.widget.pager.GridPagerSnapHelper, com.bytedance.android.livesdk.widget.pager.SnapHelper
            public final View findSnapView(RecyclerView.LayoutManager layoutManager) {
                int position;
                View viewFindSnapView = super.findSnapView(layoutManager);
                if (viewFindSnapView == null) {
                    return null;
                }
                DigitAvatarEmojiDialog digitAvatarEmojiDialog = this.LJIIIIZZ;
                if (layoutManager != null) {
                    position = layoutManager.getPosition(viewFindSnapView);
                } else {
                    position = 0;
                }
                digitAvatarEmojiDialog.currentPosition = position;
                DigitAvatarEmojiDialog digitAvatarEmojiDialog2 = this.LJIIIIZZ;
                digitAvatarEmojiDialog2.updatePage(digitAvatarEmojiDialog2.currentPosition);
                return viewFindSnapView;
            }

            @Override // com.bytedance.android.livesdk.widget.pager.GridPagerSnapHelper, com.bytedance.android.livesdk.widget.pager.SnapHelper
            public final int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i, int i2) {
                this.LJIIIIZZ.currentPosition = super.findTargetSnapPosition(layoutManager, i, i2);
                DigitAvatarEmojiDialog digitAvatarEmojiDialog = this.LJIIIIZZ;
                digitAvatarEmojiDialog.updatePage(digitAvatarEmojiDialog.currentPosition);
                return this.LJIIIIZZ.currentPosition;
            }
        };
        gridPagerSnapHelper.setRow(this.emojiPageRow);
        gridPagerSnapHelper.setColumn(this.emojiPageColumn);
        gridPagerSnapHelper.attachToRecyclerView((RecyclerView) findViewById(R.id.z06));
        ((RecyclerView) findViewById(R.id.z06)).addOnScrollListener(new ASListenerS2S0100000_6(this, 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<ITalkRoomDynamicEmojiFlex> getLocalDynamicEmojiList() {
        String str = (String) new PluginProperty("digit_avatar_emoji_list", "").LIZ();
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        return ((ITalkRoomEmojiListResponse) GsonProtectorUtils.fromJson(GsonHelper.get(), str, ITalkRoomEmojiListResponse.class)).getEmojiList();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.LinkCommonBottomDialog, com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, X.C06QI
    public void show() {
        INVOKESPECIAL_com_bytedance_android_live_liveinteract_digitavatar_DigitAvatarEmojiDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        TalkRoomLogUtils.LJIIJ(this.requestPage, DataCenterMiddlewareExKt.isMiddlewareAnchor(this.dataCenter, false), true);
    }

    private final void fetchAvatarEmojiList() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Observable talkRoomEmojiList$default = LinkApi.CC.getTalkRoomEmojiList$default((LinkApi) LiveClient.get().getService(LinkApi.class), DataCenterMiddlewareExKt.middlewareRoom(this.dataCenter).getRoomId(), C309430Bxq.LJ(), 1, 2, null, 16, null);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.compositeDisposable.add(talkRoomEmojiList$default.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS34S0100100_5(jCurrentTimeMillis, this, 24), 45), new AConsumerS94S0100000_6((Function1) new ALambdaS34S0100100_5(jCurrentTimeMillis, this, 25), 45)));
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_digitavatar_DigitAvatarEmojiDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(LinkCommonBottomDialog linkCommonBottomDialog) {
        super.show();
        DialogLancet.injectIfEnable(linkCommonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_digitavatar_DigitAvatarEmojiDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(LinkCommonBottomDialog linkCommonBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_live_liveinteract_digitavatar_DigitAvatarEmojiDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(linkCommonBottomDialog);
        C1254790ieI.LIZ(linkCommonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_digitavatar_DigitAvatarEmojiDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(LinkCommonBottomDialog linkCommonBottomDialog) {
        Intrinsics.checkNotNull(linkCommonBottomDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(linkCommonBottomDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(linkCommonBottomDialog);
        }
        INVOKESPECIAL_com_bytedance_android_live_liveinteract_digitavatar_DigitAvatarEmojiDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(linkCommonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_digitavatar_DigitAvatarEmojiDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(LinkCommonBottomDialog linkCommonBottomDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_live_liveinteract_digitavatar_DigitAvatarEmojiDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(linkCommonBottomDialog);
        } else {
            ModalEventMonitor.record(3, linkCommonBottomDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_live_liveinteract_digitavatar_DigitAvatarEmojiDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(linkCommonBottomDialog);
        }
    }

    private final void updateLocalCache(ITalkRoomEmojiListResponse iTalkRoomEmojiListResponse) {
        C289910BHu.LJ(new PluginProperty("digit_avatar_emoji_list", ""), GsonProtectorUtils.toJson(GsonHelper.get(), iTalkRoomEmojiListResponse));
    }

    public final void updatePage(int i) {
        int i2 = i / this.pageItemCount;
        if (i2 >= 0 && i2 < this.totalPages) {
            this.pageNum = i2;
            ((RtlViewPagerShower) findViewById(R.id.szm)).LIZIZ(this.pageNum);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_digitavatar_DigitAvatarEmojiDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(LinkCommonBottomDialog linkCommonBottomDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_live_liveinteract_digitavatar_DigitAvatarEmojiDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(linkCommonBottomDialog);
        if (linkCommonBottomDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((linkCommonBottomDialog instanceof BottomSheetDialog) || (linkCommonBottomDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (linkCommonBottomDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(linkCommonBottomDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(linkCommonBottomDialog);
    }

    private final void showEmptyListTips(boolean z) {
        if (z) {
            findViewById(R.id.hoh).setVisibility(0);
            findViewById(R.id.z06).setVisibility(4);
            findViewById(R.id.szm).setVisibility(8);
        } else {
            findViewById(R.id.hoh).setVisibility(8);
            findViewById(R.id.z06).setVisibility(0);
        }
    }

    public final void onGetInteractEmojiListFailed(Throwable th) {
        UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.oyn));
        List<ITalkRoomDynamicEmojiFlex> localDynamicEmojiList = getLocalDynamicEmojiList();
        if (localDynamicEmojiList != null) {
            updateEmojiData(localDynamicEmojiList);
        }
        C0C02 c0c02 = this.emojiListAdapter;
        if (c0c02 != null && c0c02.getItemCount() == 0) {
            showEmptyListTips(true);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_digitavatar_DigitAvatarEmojiDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(LinkCommonBottomDialog linkCommonBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_live_liveinteract_digitavatar_DigitAvatarEmojiDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(linkCommonBottomDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((linkCommonBottomDialog instanceof Dialog) && linkCommonBottomDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(linkCommonBottomDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (linkCommonBottomDialog instanceof Dialog) && linkCommonBottomDialog != null) {
                c2252541CzJ.LJIIIIZZ(linkCommonBottomDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (linkCommonBottomDialog instanceof Dialog) && linkCommonBottomDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(linkCommonBottomDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (linkCommonBottomDialog instanceof Dialog) && linkCommonBottomDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(linkCommonBottomDialog));
        }
    }

    public final void onGetInteractEmojiListSuccess(ITalkRoomEmojiListResponse iTalkRoomEmojiListResponse) {
        UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.oyn));
        List<ITalkRoomDynamicEmojiFlex> emojiList = iTalkRoomEmojiListResponse.getEmojiList();
        if (emojiList != null && !emojiList.isEmpty()) {
            showEmptyListTips(false);
            updateEmojiData(emojiList);
            updateLocalCache(iTalkRoomEmojiListResponse);
        } else {
            showEmptyListTips(true);
        }
        long sendLimitTime = 1000;
        if (iTalkRoomEmojiListResponse.getSendLimitTime() > 1000) {
            sendLimitTime = iTalkRoomEmojiListResponse.getSendLimitTime();
        }
        this.sendEmojiLimitTime = sendLimitTime;
        String sendLimitDesc = iTalkRoomEmojiListResponse.getSendLimitDesc();
        if (sendLimitDesc != null && sendLimitDesc.length() != 0) {
            this.sendEmojiLimitDesc = iTalkRoomEmojiListResponse.getSendLimitDesc();
        }
    }

    private final void updateEmojiData(List<? extends ITalkRoomDynamicEmojiFlex> emojiList) {
        int i;
        int i2;
        int i3;
        C0C02 c0c02 = this.emojiListAdapter;
        int i4 = 0;
        if (c0c02 != null) {
            Intrinsics.checkNotNullParameter(emojiList, "emojiList");
            List listLIZ = KotlinTypeUtilsKt.LIZ(emojiList);
            if (Lists.isEmpty(listLIZ)) {
                i3 = 0;
            } else {
                int size = listLIZ.size() / c0c02.e;
                if (listLIZ.size() % c0c02.e > 0) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                i3 = size + i2;
            }
            int i5 = i3 * c0c02.e;
            ArrayList arrayList = new ArrayList(i5);
            for (int i6 = 0; i6 < i5; i6++) {
                arrayList.add(new TalkRoomDummyEmoji());
            }
            int i7 = 0;
            for (Object obj : listLIZ) {
                int i8 = i7 + 1;
                int i9 = c0c02.a;
                int i10 = c0c02.b;
                int i11 = c0c02.e;
                int i12 = i7 / i11;
                int i13 = i7 % i11;
                int i14 = i13 / i10;
                int i15 = (i9 * (i13 - (i10 * i14))) + i14 + (i12 * i11);
                if (i15 < i5) {
                    arrayList.set(i15, obj);
                }
                i7 = i8;
            }
            DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new C271250AdM(KotlinTypeUtilsKt.LIZ(CollectionsKt___CollectionsKt.toList(emojiList)), arrayList));
            Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
            c0c02.g = arrayList;
            diffResultCalculateDiff.dispatchUpdatesTo(c0c02);
        }
        int size2 = emojiList.size() / this.pageItemCount;
        if (emojiList.size() % this.pageItemCount > 0) {
            i = 1;
        } else {
            i = 0;
        }
        this.totalPages = size2 + i;
        ((RtlViewPagerShower) findViewById(R.id.szm)).LIZ(this.totalPages, this.pageNum);
        View viewFindViewById = findViewById(R.id.szm);
        if (this.totalPages == 1) {
            i4 = 4;
        }
        viewFindViewById.setVisibility(i4);
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.oyn));
        C0C02 c0c02 = new C0C02(this.emojiPageRow, this.emojiPageColumn, DataCenterMiddlewareExKt.isMiddlewareAnchor(this.dataCenter, false), this.requestPage);
        this.emojiListAdapter = c0c02;
        c0c02.f = this;
        ((RecyclerView) findViewById(R.id.z06)).setLayoutManager(new SSGridLayoutManager(getContext(), this.emojiPageRow, 0));
        ((RecyclerView) findViewById(R.id.z06)).setAdapter(this.emojiListAdapter);
        ((RecyclerView) findViewById(R.id.z06)).setHasFixedSize(true);
        ((RecyclerView) findViewById(R.id.z06)).setItemViewCacheSize(this.pageItemCount * 2);
        findViewById(R.id.z06).getLayoutParams().height = this.emojiPageRow * C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b42);
        attachSnapHelper();
        ((RtlViewPagerShower) findViewById(R.id.szm)).setMargin(C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070cc4));
        RtlViewPagerShower rtlViewPagerShower = (RtlViewPagerShower) findViewById(R.id.szm);
        Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0866fc);
        Drawable drawableLJIIJJI2 = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0866fd);
        rtlViewPagerShower.c = drawableLJIIJJI;
        rtlViewPagerShower.d = drawableLJIIJJI2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.vko), new ACListenerS43S0100000_6(this, 108));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.y5_), new ACListenerS43S0100000_6(this, 109));
        fetchAvatarEmojiList();
    }

    @Override // X.InterfaceC2168008Up
    public void onEmojiClick(TalkRoomBaseDynamicEmoji emoji) {
        String str;
        InterfaceC1616790s4A<ITalkRoomDynamicEmojiFlex> interfaceC1616790s4AFl1;
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        TalkRoomLogUtils.LJIIIIZZ(emoji, this.requestPage, C309430Bxq.LJJI(), true);
        C0AOC emojiPermission = emoji.getEmojiPermission();
        String str2 = null;
        if (emojiPermission != null) {
            str = emojiPermission.schemaJumpUrl;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class);
            Context context = getContext();
            C0AOC emojiPermission2 = emoji.getEmojiPermission();
            if (emojiPermission2 != null) {
                str2 = emojiPermission2.schemaJumpUrl;
            }
            iBaseLiveActionHandler.handle(context, str2);
            dismiss();
            return;
        }
        C0AOC emojiPermission3 = emoji.getEmojiPermission();
        if (emojiPermission3 != null && emojiPermission3.hasPermission && System.currentTimeMillis() - sendEmojiLastTime < this.sendEmojiLimitTime) {
            ToastUtil.centerToast(this.sendEmojiLimitDesc);
            return;
        }
        sendEmojiLastTime = System.currentTimeMillis();
        C311320C2d.q.getClass();
        C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
        if (c311320C2dLIZ != null && (interfaceC1616790s4AFl1 = c311320C2dLIZ.fl1()) != null) {
            interfaceC1616790s4AFl1.LIZ(emoji);
        }
        TalkRoomLogUtils.LJIIJJI(DataCenterMiddlewareExKt.isMiddlewareAnchor(this.dataCenter, false), this.requestPage, C309430Bxq.LJ(), emoji, null, null);
        dismiss();
    }

    @JvmStatic
    public static final DigitAvatarEmojiDialog show(Context context, DataCenter dataCenter, String requestPage) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        DigitAvatarEmojiDialog digitAvatarEmojiDialog = new DigitAvatarEmojiDialog(context, dataCenter, requestPage);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(digitAvatarEmojiDialog);
        return digitAvatarEmojiDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DigitAvatarEmojiDialog(Context context, DataCenter dataCenter, String requestPage) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        this.dataCenter = dataCenter;
        this.requestPage = requestPage;
        this.sendEmojiLimitTime = 1000L;
        this.sendEmojiLimitDesc = C1621630sBy.LJJIII(R.string.__res_0x7f11b0ac);
        this.emojiPageColumn = 4;
        this.emojiPageRow = 2;
        this.pageItemCount = 8;
        this.compositeDisposable = new CompositeDisposable();
    }
}
