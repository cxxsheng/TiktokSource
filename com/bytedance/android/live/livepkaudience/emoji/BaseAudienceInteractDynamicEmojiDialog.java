package com.bytedance.android.live.livepkaudience.emoji;

import X.C05F2;
import X.C05F4;
import X.C0A2M;
import X.C0AZ9;
import X.C0C0I;
import X.C0C7H;
import X.C0CB7;
import X.C0CNF;
import X.C0CNL;
import X.C0COM;
import X.C1254790ieI;
import X.C12M5;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2359291HGy;
import X.C267220ASn;
import X.C274780Aj3;
import X.C289910BHu;
import X.C297250BeC;
import X.C945080aal;
import X.InterfaceC1698806eF;
import X.InterfaceC2168008Up;
import X.InterfaceC316800CNf;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS94S0100000_6;
import Y.ASListenerS2S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomDynamicEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomEmojiListResponse;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomEmojiPermission;
import com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter;
import com.bytedance.android.live.livepkaudience.emoji.BaseAudienceInteractDynamicEmojiDialog;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdk.chatroom.ui.RtlViewPagerShower;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.android.livesdk.config.OtherwiseKt;
import com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage;
import com.bytedance.android.livesdk.message.model.LinkMicDynamicEmojiMessage;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdk.widget.pager.GridPagerSnapHelper;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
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
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS132S1100000_6;
import kotlin.jvm.internal.ALambdaS23S0200100_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public abstract class BaseAudienceInteractDynamicEmojiDialog extends LinkCommonBottomDialog implements C0CNL, InterfaceC2168008Up, InterfaceC316800CNf {
    public static final C0COM Companion = new Object() { // from class: X.0COM
    };
    public static long sendEmojiLastTime;
    public final int DYNAMIC_EMOJI_PAGE_COLUMN;
    public final int DYNAMIC_EMOJI_PAGE_ROW;
    public int currentVideoMode;
    public final DataCenter dataCenter;
    public final CompositeDisposable disposables;
    public C0C0I mAdapter;
    public int mCurPosition;
    public boolean mIsAnchor;
    public boolean mIsSilenced;
    public final InterfaceC1698806eF<Integer> mLinkStateObserver;
    public int mPageColumnCount;
    public int mPageItemCount;
    public int mPageNum;
    public int mPageRowCount;
    public C0CNF mPresenter;
    public LiveDialog mProgressDialog;
    public long mRoomId;
    public int mTotalPages;
    public LinkPkUserInfoCenter mUserInfoCenter;
    public C05F2 panelItemAdapter;
    public List<C05F4> panelItems;
    public String requestPage;
    public Room room;
    public String sendEmojiLimitDesc;
    public long sendEmojiLimitTime;
    public final boolean showEmoji;
    public final boolean showExtraButton;
    public C05F4 silenceItem;

    public abstract void addExtraOperationItems();

    public abstract void addSilenceItem();

    public abstract boolean canSilence();

    @Override // X.InterfaceC316800CNf
    public void changeController() {
    }

    @Override // X.InterfaceC316800CNf
    public void follow() {
    }

    public int getEmojiCategory() {
        return 1;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d39fe;
    }

    public abstract void initPresenter();

    public abstract void realDisconnect();

    @Override // X.InterfaceC316800CNf
    public void showBeautyDialog() {
    }

    @Override // X.InterfaceC316800CNf
    public void showProfile() {
    }

    @Override // X.InterfaceC316800CNf
    public void switchCamera(boolean z, boolean z2) {
    }

    @Override // X.InterfaceC316800CNf
    public void switchShowMode(int i, boolean z) {
    }

    @Override // X.InterfaceC316800CNf
    public void unFollow() {
    }

    @Override // X.InterfaceC316800CNf
    public void dismissDialog() {
        dismiss();
    }

    public final int getCurrentVideoMode() {
        return this.currentVideoMode;
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final boolean getMIsAnchor() {
        return this.mIsAnchor;
    }

    public final boolean getMIsSilenced() {
        return this.mIsSilenced;
    }

    public final long getMRoomId() {
        return this.mRoomId;
    }

    public final C05F2 getPanelItemAdapter() {
        return this.panelItemAdapter;
    }

    public final List<C05F4> getPanelItems() {
        return this.panelItems;
    }

    public final String getRequestPage() {
        return this.requestPage;
    }

    public final Room getRoom() {
        return this.room;
    }

    public final boolean getShowEmoji() {
        return this.showEmoji;
    }

    public final boolean getShowExtraButton() {
        return this.showExtraButton;
    }

    public final C05F4 getSilenceItem() {
        return this.silenceItem;
    }

    @Override // X.InterfaceC316800CNf
    public void disconnect() {
        dismiss();
        realDisconnect();
    }

    private final void initExtraOperationButton() {
        prepareDisconnectText();
        addSilenceItem();
        addExtraOperationItems();
        initHorizontalList();
    }

    public final C0C0I getMAdapter() {
        C0C0I c0c0i = this.mAdapter;
        if (c0c0i != null) {
            return c0c0i;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        return null;
    }

    public final C0CNF getMPresenter() {
        C0CNF c0cnf = this.mPresenter;
        if (c0cnf != null) {
            return c0cnf;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
        return null;
    }

    public final void hideProgressDialog() {
        LiveDialog liveDialog = this.mProgressDialog;
        if (liveDialog != null && liveDialog.isShowing()) {
            liveDialog.dismiss();
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        getMPresenter().detachView();
        C0C7H.LJIIJ().LJIIIZ(this.mLinkStateObserver);
        this.disposables.clear();
        ALogger.w("ttlive_link", "self panel dismissed");
        super.dismiss();
    }

    public void prepareDisconnectText() {
        int i;
        if (this.mIsAnchor) {
            i = 8;
        } else {
            i = 0;
        }
        setDisconnectVisible(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._15p_res_0x7f0ab6bc), new ACListenerS40S0100000_2(this, 440));
    }

    private final void attachSnapHelper() {
        GridPagerSnapHelper gridPagerSnapHelper = new GridPagerSnapHelper() { // from class: X.0CNZ
            @Override // com.bytedance.android.livesdk.widget.pager.GridPagerSnapHelper, com.bytedance.android.livesdk.widget.pager.SnapHelper
            public final View findSnapView(RecyclerView.LayoutManager layoutManager) {
                int position;
                View viewFindSnapView = super.findSnapView(layoutManager);
                if (viewFindSnapView == null) {
                    return null;
                }
                BaseAudienceInteractDynamicEmojiDialog baseAudienceInteractDynamicEmojiDialog = this.LJIIIIZZ;
                if (layoutManager != null) {
                    position = layoutManager.getPosition(viewFindSnapView);
                } else {
                    position = 0;
                }
                baseAudienceInteractDynamicEmojiDialog.mCurPosition = position;
                BaseAudienceInteractDynamicEmojiDialog baseAudienceInteractDynamicEmojiDialog2 = this.LJIIIIZZ;
                baseAudienceInteractDynamicEmojiDialog2.updatePage(baseAudienceInteractDynamicEmojiDialog2.mCurPosition);
                return viewFindSnapView;
            }

            @Override // com.bytedance.android.livesdk.widget.pager.GridPagerSnapHelper, com.bytedance.android.livesdk.widget.pager.SnapHelper
            public final int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i, int i2) {
                this.LJIIIIZZ.mCurPosition = super.findTargetSnapPosition(layoutManager, i, i2);
                BaseAudienceInteractDynamicEmojiDialog baseAudienceInteractDynamicEmojiDialog = this.LJIIIIZZ;
                baseAudienceInteractDynamicEmojiDialog.updatePage(baseAudienceInteractDynamicEmojiDialog.mCurPosition);
                return this.LJIIIIZZ.mCurPosition;
            }
        };
        gridPagerSnapHelper.setRow(this.mPageRowCount);
        gridPagerSnapHelper.setColumn(this.mPageColumnCount);
        gridPagerSnapHelper.attachToRecyclerView((RecyclerView) findViewById(R.id.z06));
        ((RecyclerView) findViewById(R.id.z06)).addOnScrollListener(new ASListenerS2S0100000_6(this, 13));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<TalkRoomDynamicEmoji> getLocalDynamicEmojiList() {
        String str = (String) new PluginProperty("dynamic_emoji_list", "").LIZ();
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        return ((TalkRoomEmojiListResponse) GsonProtectorUtils.fromJson(GsonHelper.get(), str, TalkRoomEmojiListResponse.class)).emojiList;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getVideoMode() {
        /*
            r3 = this;
            X.0CNG r0 = X.C0CNT.LJJJJLL
            r0.getClass()
            X.0CNT r2 = X.C0CNG.LIZ()
            r1 = 1
            if (r2 == 0) goto L24
            X.0CNk r0 = X.C0COH.s2
            r0.getClass()
            X.0CMp r0 = X.C316850CNk.LIZ()
            if (r0 == 0) goto L22
            java.lang.String r0 = r0.c
        L19:
            boolean r0 = r2.LIZLLL(r0)
            if (r0 != r1) goto L24
        L1f:
            r3.currentVideoMode = r1
            return r1
        L22:
            r0 = 0
            goto L19
        L24:
            r1 = 2
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.livepkaudience.emoji.BaseAudienceInteractDynamicEmojiDialog.getVideoMode():int");
    }

    public final void initHorizontalList() {
        this.panelItemAdapter = new C05F2(this.panelItems);
        int i = 0;
        ((RecyclerView) findViewById(R.id.z04)).setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        ((RecyclerView) findViewById(R.id.z04)).setAdapter(this.panelItemAdapter);
        ((RecyclerView) findViewById(R.id.z04)).setHasFixedSize(true);
        View viewFindViewById = findViewById(R.id.z04);
        if (this.panelItems.size() <= 0) {
            i = 8;
        }
        viewFindViewById.setVisibility(i);
        findViewById(R.id.keg).setVisibility(findViewById(R.id.z04).getVisibility());
    }

    @Override // com.bytedance.android.live.livepkaudience.emoji.LinkCommonBottomDialog, com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, X.C06QI
    public void show() {
        INVOKESPECIAL_com_bytedance_android_live_livepkaudience_emoji_BaseAudienceInteractDynamicEmojiDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        String requestPage = this.requestPage;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("user_type", "guest");
        linkedHashMap.put("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        linkedHashMap.put("request_page", requestPage);
        linkedHashMap.put("interact_type", "self");
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        C297250BeC.LJIIJJI(currentScene, linkedHashMap);
        C297250BeC.LJIIIZ(Integer.valueOf(currentScene), linkedHashMap);
        C297250BeC.LJIILJJIL(linkedHashMap);
        C297250BeC.LJIILIIL(Integer.valueOf(currentScene), linkedHashMap);
        C2359291HGy.LIZLLL().sendLog("livesdk_chat_emoji_panel_show", linkedHashMap, C274780Aj3.class, Room.class);
        C0C7H.LJIIJ().LJI(this.mLinkStateObserver);
    }

    @Override // X.InterfaceC316800CNf
    public void unSilence() {
        C297250BeC.LJI(this.requestPage, C267220ASn.LJ());
        showProgressDialog(R.string.__res_0x7f11a421);
        C0CNF mPresenter = getMPresenter();
        long j = this.mRoomId;
        String toUserId = C267220ASn.LJ();
        mPresenter.getClass();
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        if (!mPresenter.d) {
            mPresenter.d = true;
            mPresenter.g.add(((LinkApi) LiveClient.get().getService(LinkApi.class)).unSilence(j, toUserId, toUserId).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS132S1100000_6(mPresenter, toUserId, 9), 234), new AConsumerS94S0100000_6((Function1) new ALambdaS132S1100000_6(mPresenter, toUserId, 10), 234)));
        }
    }

    private final void initView() {
        if (this.showEmoji) {
            ((DouyinLoadingLayout) findViewById(R.id.oyn)).setVisibility(0);
            findViewById(R.id.z06).setVisibility(0);
            findViewById(R.id.szm).setVisibility(0);
        } else {
            ((DouyinLoadingLayout) findViewById(R.id.oyn)).setVisibility(8);
            findViewById(R.id.z06).setVisibility(8);
            findViewById(R.id.szm).setVisibility(8);
        }
        setMAdapter(new C0C0I(this.DYNAMIC_EMOJI_PAGE_ROW, this.DYNAMIC_EMOJI_PAGE_COLUMN, UIUtils.getScreenWidth(getContext())));
        C0C0I mAdapter = getMAdapter();
        mAdapter.getClass();
        mAdapter.f = this;
        SSGridLayoutManager sSGridLayoutManager = new SSGridLayoutManager(getContext(), this.mPageRowCount, 0);
        ((RecyclerView) findViewById(R.id.z06)).setAdapter(getMAdapter());
        ((RecyclerView) findViewById(R.id.z06)).setLayoutManager(sSGridLayoutManager);
        ((RecyclerView) findViewById(R.id.z06)).setHasFixedSize(true);
        ((RecyclerView) findViewById(R.id.z06)).setItemViewCacheSize(this.mPageItemCount * 2);
        attachSnapHelper();
        ((RtlViewPagerShower) findViewById(R.id.szm)).setMargin(C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070cc4));
        RtlViewPagerShower rtlViewPagerShower = (RtlViewPagerShower) findViewById(R.id.szm);
        Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0866fc);
        Drawable drawableLJIIJJI2 = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0866fd);
        rtlViewPagerShower.c = drawableLJIIJJI;
        rtlViewPagerShower.d = drawableLJIIJJI2;
    }

    @Override // X.InterfaceC316800CNf
    public void silence() {
        Integer numValueOf;
        if (canSilence()) {
            String str = this.requestPage;
            LinkPkUserInfoCenter linkPkUserInfoCenter = this.mUserInfoCenter;
            if (linkPkUserInfoCenter != null) {
                numValueOf = Integer.valueOf(C0AZ9.LIZ(linkPkUserInfoCenter));
            } else {
                numValueOf = null;
            }
            C297250BeC.LJII(numValueOf, str, C267220ASn.LJ());
            showProgressDialog(R.string.__res_0x7f11a41e);
            C0CNF mPresenter = getMPresenter();
            long j = this.mRoomId;
            String toRevUid = C267220ASn.LJ();
            mPresenter.getClass();
            Intrinsics.checkNotNullParameter(toRevUid, "toRevUid");
            String str2 = (String) OtherwiseKt.otherwise(toRevUid, "0");
            if (!mPresenter.c) {
                mPresenter.c = true;
                LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
                str2.toString();
                mPresenter.g.add(linkApi.silence(j, str2, str2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS132S1100000_6(str2, mPresenter, 7), 234), new AConsumerS94S0100000_6((Function1) new ALambdaS132S1100000_6(mPresenter, str2, 8), 234)));
                return;
            }
            return;
        }
        ToastUtil.centerToast(R.string.__res_0x7f11a1be);
    }

    public final void setCurrentVideoMode(int i) {
        this.currentVideoMode = i;
    }

    public final void setMIsAnchor(boolean z) {
        this.mIsAnchor = z;
    }

    public final void setMIsSilenced(boolean z) {
        this.mIsSilenced = z;
    }

    public final void setMRoomId(long j) {
        this.mRoomId = j;
    }

    public final void setPanelItemAdapter(C05F2 c05f2) {
        this.panelItemAdapter = c05f2;
    }

    public final void setRoom(Room room) {
        this.room = room;
    }

    public final void setSilenceItem(C05F4 c05f4) {
        this.silenceItem = c05f4;
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_livepkaudience_emoji_BaseAudienceInteractDynamicEmojiDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(LinkCommonBottomDialog linkCommonBottomDialog) {
        super.show();
        DialogLancet.injectIfEnable(linkCommonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_livepkaudience_emoji_BaseAudienceInteractDynamicEmojiDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(LinkCommonBottomDialog linkCommonBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_live_livepkaudience_emoji_BaseAudienceInteractDynamicEmojiDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(linkCommonBottomDialog);
        C1254790ieI.LIZ(linkCommonBottomDialog);
    }

    public final void setMAdapter(C0C0I c0c0i) {
        Intrinsics.checkNotNullParameter(c0c0i, "<set-?>");
        this.mAdapter = c0c0i;
    }

    public final void setMPresenter(C0CNF c0cnf) {
        Intrinsics.checkNotNullParameter(c0cnf, "<set-?>");
        this.mPresenter = c0cnf;
    }

    public final void setPanelItems(List<C05F4> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.panelItems = list;
    }

    public final void setRequestPage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.requestPage = str;
    }

    @Override // X.C0CNL
    public void onSilenceSuccess(String toUserId) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        hideProgressDialog();
        dismiss();
        this.mIsSilenced = true;
    }

    @Override // X.C0CNL
    public void onUnSilenceSuccess(String toUserId) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        hideProgressDialog();
        dismiss();
        this.mIsSilenced = false;
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_livepkaudience_emoji_BaseAudienceInteractDynamicEmojiDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(LinkCommonBottomDialog linkCommonBottomDialog) {
        Intrinsics.checkNotNull(linkCommonBottomDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(linkCommonBottomDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(linkCommonBottomDialog);
        }
        INVOKESPECIAL_com_bytedance_android_live_livepkaudience_emoji_BaseAudienceInteractDynamicEmojiDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(linkCommonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_livepkaudience_emoji_BaseAudienceInteractDynamicEmojiDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(LinkCommonBottomDialog linkCommonBottomDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_live_livepkaudience_emoji_BaseAudienceInteractDynamicEmojiDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(linkCommonBottomDialog);
        } else {
            ModalEventMonitor.record(3, linkCommonBottomDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_live_livepkaudience_emoji_BaseAudienceInteractDynamicEmojiDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(linkCommonBottomDialog);
        }
    }

    private final boolean tryShowServerToast(Throwable th) {
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            if (!TextUtils.isEmpty(apiServerException.getPrompt())) {
                ToastUtil.centerToast(apiServerException.getPrompt());
                return true;
            }
            return false;
        }
        return false;
    }

    private final void updateLocalCache(TalkRoomEmojiListResponse talkRoomEmojiListResponse) {
        C289910BHu.LJ(new PluginProperty("dynamic_emoji_list", ""), GsonProtectorUtils.toJson(GsonHelper.get(), talkRoomEmojiListResponse));
    }

    @Override // X.InterfaceC2168008Up
    public void onEmojiShow(TalkRoomBaseDynamicEmoji emoji) {
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        TalkRoomDynamicEmoji talkRoomDynamicEmoji = (TalkRoomDynamicEmoji) ModelUtilsKt.LIZ(TalkRoomDynamicEmoji.class, emoji);
        if (talkRoomDynamicEmoji == null) {
            return;
        }
        C297250BeC.LIZJ(talkRoomDynamicEmoji, this.requestPage, this.mIsAnchor, true);
    }

    @Override // X.C0CNL
    public void onSendDynamicEmojiFailure(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (!tryShowServerToast(throwable)) {
            ExceptionUtils.handleException(getContext(), throwable);
            dismiss();
        }
        C0CB7.LJLJI(throwable, false);
    }

    public final void updatePage(int i) {
        int i2 = i / this.mPageItemCount;
        if (i2 >= 0 && i2 < this.mTotalPages) {
            this.mPageNum = i2;
            ((RtlViewPagerShower) findViewById(R.id.szm)).LIZIZ(this.mPageNum);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_livepkaudience_emoji_BaseAudienceInteractDynamicEmojiDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(LinkCommonBottomDialog linkCommonBottomDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_live_livepkaudience_emoji_BaseAudienceInteractDynamicEmojiDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(linkCommonBottomDialog);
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
            findViewById(R.id.z06).setVisibility(8);
            findViewById(R.id.szm).setVisibility(8);
        } else {
            findViewById(R.id.hoh).setVisibility(8);
            findViewById(R.id.z06).setVisibility(0);
        }
    }

    private final void updateEmojiData(List<? extends TalkRoomDynamicEmoji> list) {
        int i;
        getMAdapter().LLLLIL(list);
        int size = list.size() / this.mPageItemCount;
        int i2 = 0;
        if (list.size() % this.mPageItemCount > 0) {
            i = 1;
        } else {
            i = 0;
        }
        this.mTotalPages = size + i;
        ((RtlViewPagerShower) findViewById(R.id.szm)).LIZ(this.mTotalPages, this.mPageNum);
        View viewFindViewById = findViewById(R.id.szm);
        if (this.mTotalPages == 1) {
            i2 = 4;
        }
        viewFindViewById.setVisibility(i2);
    }

    @Override // X.C0CNL
    public void onGetDynamicEmojiListFailure(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        ((DouyinLoadingLayout) findViewById(R.id.oyn)).setVisibility(8);
        List<TalkRoomDynamicEmoji> localDynamicEmojiList = getLocalDynamicEmojiList();
        if (localDynamicEmojiList != null) {
            updateEmojiData(localDynamicEmojiList);
        }
        if (getMAdapter().getItemCount() == 0) {
            showEmptyListTips(true);
        }
        C0CB7.LJIILIIL(throwable, false);
    }

    public final void showProgressDialog(int i) {
        if (this.mProgressDialog == null) {
            LiveDialog.Builder builder = new LiveDialog.Builder(getContext(), 2);
            builder.LJFF(i);
            builder.LIZ.LJIIJ = false;
            this.mProgressDialog = builder.LIZ();
        }
        LiveDialog liveDialog = this.mProgressDialog;
        if (liveDialog != null && !liveDialog.isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveDialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_livepkaudience_emoji_BaseAudienceInteractDynamicEmojiDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(LinkCommonBottomDialog linkCommonBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_live_livepkaudience_emoji_BaseAudienceInteractDynamicEmojiDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(linkCommonBottomDialog);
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

    @Override // X.C0CNL
    public void onGetDynamicEmojiListSuccess(TalkRoomEmojiListResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        ((DouyinLoadingLayout) findViewById(R.id.oyn)).setVisibility(8);
        if (!Lists.isEmpty(response.emojiList)) {
            showEmptyListTips(false);
            List<TalkRoomDynamicEmoji> emojiList = response.emojiList;
            Intrinsics.checkNotNullExpressionValue(emojiList, "emojiList");
            updateEmojiData(emojiList);
            updateLocalCache(response);
        } else {
            showEmptyListTips(true);
        }
        long j = response.sendLimitTime;
        if (j <= 1000) {
            j = 1000;
        }
        this.sendEmojiLimitTime = j;
        String str = response.sendLimitDesc;
        if (str != null) {
            this.sendEmojiLimitDesc = str;
        }
    }

    @Override // X.C0CNL
    public void onSendDynamicEmojiSuccess(C0A2M response) {
        Intrinsics.checkNotNullParameter(response, "response");
        ILinkMicDynamicEmojiMessage iLinkMicDynamicEmojiMessage = response.LIZ;
        Intrinsics.checkNotNull(iLinkMicDynamicEmojiMessage, "null cannot be cast to non-null type com.bytedance.android.livesdk.message.model.LinkMicDynamicEmojiMessage");
        LinkMicDynamicEmojiMessage linkMicDynamicEmojiMessage = (LinkMicDynamicEmojiMessage) iLinkMicDynamicEmojiMessage;
        dismiss();
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        linkMicDynamicEmojiMessage.setCurrUserIsAnchor(this.mIsAnchor);
        if (iMessageManager != null) {
            iMessageManager.insertMessage(linkMicDynamicEmojiMessage);
        }
        boolean z = this.mIsAnchor;
        String str = this.requestPage;
        int iLIZ = C267220ASn.LIZ();
        TalkRoomDynamicEmoji dynamicEmoji = linkMicDynamicEmojiMessage.dynamicEmoji;
        Intrinsics.checkNotNullExpressionValue(dynamicEmoji, "dynamicEmoji");
        C297250BeC.LIZLLL(z, str, iLIZ, dynamicEmoji, null, null);
        C0CB7.LJLJJI(response.LIZ.getMessageId(), linkMicDynamicEmojiMessage.dynamicEmoji);
    }

    public final BaseAudienceInteractDynamicEmojiDialog setDisconnectVisible(int i) {
        FrameLayout.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        if (i == 0) {
            findViewById(R.id._15p_res_0x7f0ab6bc).setVisibility(0);
            ViewGroup.LayoutParams layoutParams3 = findViewById(R.id.title).getLayoutParams();
            if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams3) != null) {
                layoutParams2.gravity = 8388627;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(findViewById(R.id.title), layoutParams2);
            }
        } else {
            findViewById(R.id._15p_res_0x7f0ab6bc).setVisibility(8);
            ViewGroup.LayoutParams layoutParams4 = findViewById(R.id.title).getLayoutParams();
            if ((layoutParams4 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams4) != null) {
                layoutParams.gravity = 17;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(findViewById(R.id.title), layoutParams);
                return this;
            }
        }
        return this;
    }

    @Override // X.InterfaceC2168008Up
    public void onEmojiClick(TalkRoomBaseDynamicEmoji emoji) {
        String str;
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        TalkRoomDynamicEmoji talkRoomDynamicEmoji = (TalkRoomDynamicEmoji) ModelUtilsKt.LIZ(TalkRoomDynamicEmoji.class, emoji);
        if (talkRoomDynamicEmoji == null) {
            return;
        }
        C297250BeC.LIZIZ(talkRoomDynamicEmoji, this.requestPage, this.mIsAnchor, true);
        TalkRoomEmojiPermission talkRoomEmojiPermission = talkRoomDynamicEmoji.emojiPermission;
        String str2 = null;
        if (talkRoomEmojiPermission != null) {
            str = talkRoomEmojiPermission.schemaJumpUrl;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class);
            Context context = getContext();
            TalkRoomEmojiPermission talkRoomEmojiPermission2 = talkRoomDynamicEmoji.emojiPermission;
            if (talkRoomEmojiPermission2 != null) {
                str2 = talkRoomEmojiPermission2.schemaJumpUrl;
            }
            iBaseLiveActionHandler.handle(context, str2);
            dismiss();
            return;
        }
        TalkRoomEmojiPermission talkRoomEmojiPermission3 = talkRoomDynamicEmoji.emojiPermission;
        if (talkRoomEmojiPermission3 != null && talkRoomEmojiPermission3.hasPermission && System.currentTimeMillis() - sendEmojiLastTime < this.sendEmojiLimitTime) {
            ToastUtil.centerToast(this.sendEmojiLimitDesc);
            return;
        }
        C0CNF mPresenter = getMPresenter();
        long j = this.mRoomId;
        mPresenter.getClass();
        if (!mPresenter.e && System.currentTimeMillis() - mPresenter.f >= 1000) {
            mPresenter.e = true;
            mPresenter.f = System.currentTimeMillis();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Observable<C12M5<C0A2M>> observableSendTalkRoomEmoji = ((LinkApi) LiveClient.get().getService(LinkApi.class)).sendTalkRoomEmoji(j, talkRoomDynamicEmoji.getEmojiId());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            mPresenter.g.add(observableSendTalkRoomEmoji.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(mPresenter, talkRoomDynamicEmoji, jCurrentTimeMillis, 33), 234), new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(mPresenter, talkRoomDynamicEmoji, jCurrentTimeMillis, 34), 234)));
        }
        sendEmojiLastTime = System.currentTimeMillis();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x012d  */
    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r15) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.livepkaudience.emoji.BaseAudienceInteractDynamicEmojiDialog.onCreate(android.os.Bundle):void");
    }

    @Override // X.C0CNL
    public void onSilenceFailed(String toUserId, Throwable throwable) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        tryShowServerToast(throwable);
        hideProgressDialog();
        dismiss();
    }

    @Override // X.C0CNL
    public void onUnSilenceFailed(String toUserId, Throwable throwable) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        tryShowServerToast(throwable);
        hideProgressDialog();
        dismiss();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseAudienceInteractDynamicEmojiDialog(Context context, DataCenter dataCenter, boolean z, boolean z2) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.dataCenter = dataCenter;
        this.showExtraButton = z;
        this.showEmoji = z2;
        this.DYNAMIC_EMOJI_PAGE_ROW = 2;
        this.DYNAMIC_EMOJI_PAGE_COLUMN = 6;
        this.sendEmojiLimitTime = 1000L;
        this.sendEmojiLimitDesc = C1621630sBy.LJJIII(R.string.__res_0x7f11b0ac);
        this.currentVideoMode = 2;
        this.requestPage = "";
        this.panelItems = new ArrayList();
        this.disposables = new CompositeDisposable();
        this.mLinkStateObserver = new InterfaceC1698806eF() { // from class: X.0CNO
            @Override // X.InterfaceC1698806eF
            public final void onChanged(Object obj) {
                Integer num = (Integer) obj;
                if ((num == null || num.intValue() != 2) && !C0C7H.LJIIJ().LJIILIIL()) {
                    this.a.dismiss();
                }
            }
        };
    }
}
