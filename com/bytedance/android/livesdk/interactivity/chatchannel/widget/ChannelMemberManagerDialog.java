package com.bytedance.android.livesdk.interactivity.chatchannel.widget;

import X.AbstractC1578660r4f;
import X.C04YG;
import X.C05F3;
import X.C0XF0;
import X.C1254790ieI;
import X.C1353305Bg;
import X.C1438100nPx;
import X.C1575390qzO;
import X.C1578490r4O;
import X.C1578730r4m;
import X.C1579010r5E;
import X.C1580140r73;
import X.C1580910r8I;
import X.C1580920r8J;
import X.C1586100rGf;
import X.C1586190rGo;
import X.C1586220rGr;
import X.C1586230rGs;
import X.C1586320rH1;
import X.C1586330rH2;
import X.C1586420rHB;
import X.C1621630sBy;
import X.C1799406uT;
import X.C1865307Ce;
import X.C1955507eY;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C636650OrM;
import X.C782900Ugf;
import X.C782910Ugg;
import X.C849740XEz;
import X.InterfaceC1438110nPy;
import X.InterfaceC1578860r4z;
import X.InterfaceC1579000r5D;
import X.InterfaceC1579180r5V;
import X.InterfaceC1579360r5n;
import X.InterfaceC1580710r7y;
import X.InterfaceC1580870r8E;
import X.InterfaceC1586250rGu;
import X.InterfaceC1586400rH9;
import X.InterfaceC1597470rZ0;
import X.InterfaceC1702406ep;
import Y.AConsumerS119S0100000_32;
import android.app.Dialog;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.fifa.core.IChannelLinkService;
import com.bytedance.android.live.liveinteract.plantform.model.ChannelLinkUser;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.room.api.IReportService;
import com.bytedance.android.live.room.api.userinfo.event.ReportConstant$BusinessSource;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.chatroom.ui.LoadMoreLayout;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.config.LIVE_CHANNEL_AUDIO_DOWNGRADE_SWITCH;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.ContainerType;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageChangeSource;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageType;
import com.bytedance.android.livesdk.interactivity.chatchannel.model.ChannelLinkUserInfo;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChannelMemberManagerDialog;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelMemberSettingDialog;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelOwnerSettingDialog;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.adapter.viewbinder.ChannelMemberListItemViewBinder;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.adapter.viewbinder.ChannelMemberTitleViewBinder;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ICleanScreenManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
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
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS100S0110000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS58S0100100_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes27.dex */
public final class ChannelMemberManagerDialog extends CommonStandardBottomDialog {
    public final String DIALOG_TAG;
    public final int LIMIT;
    public C849740XEz adapter;
    public final InterfaceC1578860r4z channelListener;
    public List<ChannelLinkUserInfo> channelMemberTempList;
    public final InterfaceC1579180r5V chatChannel;
    public final InterfaceC1579000r5D chatChannelManager;
    public final CompositeDisposable compositeDisposable;
    public View currentFootView;
    public final DataCenter dataCenter;
    public List<Object> dataList;
    public boolean hasMore;
    public boolean linkMicSwitch;
    public IChannelLinkService linkService;
    public CompositeDisposable linkServiceCompositeDisposable;
    public Disposable linkServiceDisposable;
    public List<ChannelLinkUserInfo> linkUserTempList;
    public List<ChannelLinkUserInfo> linkWaitingUserTempList;
    public final C1586100rGf listItemOnClickListener;
    public CompositeDisposable memberListCompositeDisposable;
    public final String noticeSchema;
    public C1438100nPx othersMorePopup;
    public final long roomId;
    public C1438100nPx selfMorePopup;
    public final C1579010r5E settingOnClickListener;
    public Set<String> userIdSet;
    public int userListOffset;

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d411d;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public boolean shouldDisableSlide() {
        return true;
    }

    public final void unBindLinkService() {
        this.linkService = null;
        this.linkServiceCompositeDisposable.clear();
    }

    private final void initChannelMemberUserData() {
        updateListDataWithDiff(this.linkUserTempList, this.linkWaitingUserTempList, new ArrayList());
        loadMore(true);
    }

    private final void initPanelStyle() {
        int i = C1353305Bg.LIZ;
        C1353305Bg.LIZ(getWindow(), findViewById(R.id.container), C04YG.LIZLLL(RoomContext.R9, null, 0L, 3));
    }

    public final void closeOthersMoreDialog() {
        C1438100nPx c1438100nPx;
        C1438100nPx c1438100nPx2 = this.othersMorePopup;
        if (c1438100nPx2 != null && c1438100nPx2.LJII() && (c1438100nPx = this.othersMorePopup) != null) {
            c1438100nPx.LIZLLL();
        }
    }

    public final void closeSelfMoreDialog() {
        C1438100nPx c1438100nPx;
        C1438100nPx c1438100nPx2 = this.selfMorePopup;
        if (c1438100nPx2 != null && c1438100nPx2.LJII() && (c1438100nPx = this.selfMorePopup) != null) {
            c1438100nPx.LIZLLL();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initLinkMicSwitchListener() {
        updateLinkMicSwitch(((Boolean) this.chatChannel.LIZJ().c).booleanValue());
        this.compositeDisposable.add(RxUtilKt.LJ(this.chatChannel.LIZJ()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 606), 288)));
    }

    private final void registerPadOrientation() {
        RoomContext roomContextLIZLLL;
        if (PadConfigUtils.LIZJ() && (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) != null) {
            RxUtilKt.LIZIZ(roomContextLIZLLL.mm1().onValueChanged().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 608), 288)), this.compositeDisposable);
        }
    }

    private final void tryAutoPositionToChannelPage() {
        InterfaceC1579360r5n interfaceC1579360r5nLJIIIIZZ;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && ChatChannelUtils.LIZ(roomContextLIZLLL) == ContainerType.PublicScreen && ChatChannelUtils.LJIIJJI(roomContextLIZLLL) && (interfaceC1579360r5nLJIIIIZZ = ChatChannelUtils.LJIIIIZZ(roomContextLIZLLL)) != null) {
            interfaceC1579360r5nLJIIIIZZ.DQ(PublicScreenAreaPageType.ChatChannel, this.chatChannel.getChannelId(), PublicScreenAreaPageChangeSource.ManageDialog);
        }
    }

    private final void initEventListener() {
        Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(C1575390qzO.class);
        Intrinsics.checkNotNullExpressionValue(observableLIZIZ, "register(...)");
        RxUtilKt.LIZIZ(RxUtilKt.LJ(observableLIZIZ).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 604), 288)), this.compositeDisposable);
        RxUtilKt.LIZIZ(this.chatChannel.LJIJJLI().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 605), 288)), this.compositeDisposable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void sendDialogShowLog() {
        int size;
        String voiceFriendList;
        BehaviorSubject<List<IChannelLinkService.IOnlineUserLinkerStatus>> behaviorSubjectLJIILJJIL;
        List<IChannelLinkService.IOnlineUserLinkerStatus> value;
        IChannelLinkService iChannelLinkService = this.linkService;
        if (iChannelLinkService != null && (behaviorSubjectLJIILJJIL = iChannelLinkService.LJIILJJIL()) != null && (value = behaviorSubjectLJIILJJIL.getValue()) != null) {
            size = value.size();
            voiceFriendList = getVoiceFriendListStr(value);
        } else {
            size = 0;
            voiceFriendList = "[]";
        }
        long jLongValue = ((Number) this.chatChannel.getMemberCount().c).longValue();
        Intrinsics.checkNotNullParameter(voiceFriendList, "voiceFriendList");
        HashMap map = new HashMap();
        map.put("member_number", String.valueOf(jLongValue));
        map.put("voice_number", String.valueOf(size));
        map.put("friend_list", voiceFriendList);
        C1580910r8I.LIZIZ("livesdk_match_chat_member_panel_show", map);
        C1578730r4m.LJ("member_panel");
    }

    @Override // com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        ICleanScreenManager iCleanScreenManager;
        super.dismiss();
        this.dataCenter.lambda$put$1("data_chat_channel_member_panel_close_event", Boolean.TRUE);
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ(C04YG.LIZLLL(RoomContext.R9, null, this.roomId, 1));
        if (interfaceC1579000r5DLIZIZ != null) {
            interfaceC1579000r5DLIZIZ.Sr0(this.channelListener);
        }
        this.compositeDisposable.clear();
        this.memberListCompositeDisposable.clear();
        this.linkServiceCompositeDisposable.clear();
        Disposable disposable = this.linkServiceDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        this.chatChannelManager.wz0(null, this.DIALOG_TAG);
        closeSelfMoreDialog();
        closeOthersMoreDialog();
        if (C636650OrM.LJIIJ && (iCleanScreenManager = (ICleanScreenManager) ServiceManager.getService(ICleanScreenManager.class)) != null) {
            iCleanScreenManager.exitCleanScreen(3);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, android.app.Dialog
    public void show() {
        ICleanScreenManager iCleanScreenManager;
        if (!this.chatChannel.LJIIZILJ()) {
            ToastUtil.centerToast(this.chatChannel.LJIIJJI().c);
            tryAutoPositionToChannelPage();
            return;
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChannelMemberManagerDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ(C04YG.LIZLLL(RoomContext.R9, null, this.roomId, 1));
        if (interfaceC1579000r5DLIZIZ != null) {
            interfaceC1579000r5DLIZIZ.ic0(this.channelListener);
        }
        if (C636650OrM.LJIIJ && (iCleanScreenManager = (ICleanScreenManager) ServiceManager.getService(ICleanScreenManager.class)) != null) {
            iCleanScreenManager.enterCleanScreen(3);
        }
    }

    private final void initRecyclerView() {
        C849740XEz c849740XEz = new C849740XEz(this.dataList);
        this.adapter = c849740XEz;
        c849740XEz.LLLLJI(C1586190rGo.class, new ChannelMemberTitleViewBinder(this.settingOnClickListener));
        C849740XEz c849740XEz2 = this.adapter;
        if (c849740XEz2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c849740XEz2 = null;
        }
        c849740XEz2.LLLLJI(C1586330rH2.class, new C0XF0<C1586330rH2, C1586230rGs>() { // from class: X.0rGk
            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder holder, C1586330rH2 item) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d25, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0rGs
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                    }
                };
            }
        });
        C849740XEz c849740XEz3 = this.adapter;
        if (c849740XEz3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c849740XEz3 = null;
        }
        c849740XEz3.LLLLJI(C782910Ugg.class, new C0XF0<C782910Ugg, C782900Ugf>() { // from class: X.0Uue
            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C782910Ugg c782910Ugg) {
                C782900Ugf holder = (C782900Ugf) viewHolder;
                C782910Ugg item = c782910Ugg;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                holder.a.setText(item.LIZ);
                LiveAccessibilityHelper.LIZ(holder.a, item.LIZ);
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d27, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C782900Ugf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // X.C0XF0
            public final void LIZJ(Object obj, RecyclerView.ViewHolder viewHolder, List payloads) {
                C782900Ugf holder = (C782900Ugf) viewHolder;
                C782910Ugg item = (C782910Ugg) obj;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(payloads, "payloads");
                if (payloads.size() == 0) {
                    holder.getClass();
                    holder.a.setText(item.LIZ);
                    LiveAccessibilityHelper.LIZ(holder.a, item.LIZ);
                    return;
                }
                Object obj2 = payloads.get(payloads.size() - 1);
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.os.Bundle");
                Iterator<String> it = ((BaseBundle) obj2).keySet().iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next(), "payload_key_sub_title")) {
                        holder.getClass();
                        holder.a.setText(item.LIZ);
                        LiveAccessibilityHelper.LIZ(holder.a, item.LIZ);
                    }
                }
            }
        });
        C849740XEz c849740XEz4 = this.adapter;
        if (c849740XEz4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c849740XEz4 = null;
        }
        c849740XEz4.LLLLJI(ChannelLinkUserInfo.class, new ChannelMemberListItemViewBinder(this.chatChannel, this.listItemOnClickListener));
        C849740XEz c849740XEz5 = this.adapter;
        if (c849740XEz5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c849740XEz5 = null;
        }
        c849740XEz5.LLLLJI(C1586320rH1.class, new C0XF0<C1586320rH1, C1586220rGr>() { // from class: X.0rGj
            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder holder, C1586320rH1 item) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d24, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0rGr
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                    }
                };
            }
        });
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.qpg);
        C849740XEz c849740XEz6 = this.adapter;
        if (c849740XEz6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c849740XEz6 = null;
        }
        recyclerView.setAdapter(c849740XEz6);
        SSLinearLayoutManager sSLinearLayoutManager = new SSLinearLayoutManager(getContext());
        sSLinearLayoutManager.setOrientation(1);
        if (!C1586420rHB.LIZ.getValue().booleanValue()) {
            sSLinearLayoutManager.setItemPrefetchEnabled(false);
        }
        ((RecyclerView) findViewById(R.id.qpg)).setLayoutManager(sSLinearLayoutManager);
        ((RecyclerView) findViewById(R.id.qpg)).setItemAnimator(null);
        ((LoadMoreLayout) findViewById(R.id.pfb)).setLoadMoreCallback(new InterfaceC1597470rZ0() { // from class: X.0rGi
            @Override // X.InterfaceC1597470rZ0
            public final void onLoading() {
                ChannelMemberManagerDialog.loadMore$default(this.LIZ, false, 1, null);
            }

            @Override // X.InterfaceC1597470rZ0
            public final void LIZ() {
                View view = this.LIZ.currentFootView;
                if (view != null) {
                    view.setVisibility(0);
                }
                ((LiveDoubleColorBallAnimationView) this.LIZ.findViewById(R.id.loading_progress)).startAnimate();
            }

            @Override // X.InterfaceC1597470rZ0
            public final void LIZIZ() {
                View view = this.LIZ.currentFootView;
                if (view != null) {
                    view.setVisibility(8);
                }
                ((LiveDoubleColorBallAnimationView) this.LIZ.findViewById(R.id.loading_progress)).stopAnimate();
            }

            @Override // X.InterfaceC1597470rZ0
            public final void LIZJ() {
                ChannelMemberManagerDialog channelMemberManagerDialog = this.LIZ;
                if (!channelMemberManagerDialog.hasMore && channelMemberManagerDialog.findViewById(R.id.r_2).getVisibility() == 0) {
                    View viewFindViewById = this.LIZ.findViewById(R.id.r_2);
                    CharSequence text = ((TextView) this.LIZ.findViewById(R.id.r_2)).getText();
                    Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                    LiveAccessibilityHelper.LJFF(viewFindViewById, text);
                }
            }
        });
        this.currentFootView = findViewById(R.id.mtc);
        ((LoadMoreLayout) findViewById(R.id.pfb)).setFootView(findViewById(R.id.mtc));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleAnnocementSchema() {
        /*
            r11 = this;
            java.lang.String r5 = r11.noticeSchema
            if (r5 != 0) goto L5
            return
        L5:
            X.0r5V r0 = r11.chatChannel
            long r9 = r0.getChannelId()
            android.net.Uri r8 = android.net.Uri.parse(r5)
            android.net.Uri$Builder r7 = r8.buildUpon()
            java.util.Set r1 = r8.getQueryParameterNames()     // Catch: java.lang.Exception -> L52 java.lang.Throwable -> L71
            android.net.Uri$Builder r0 = r8.buildUpon()     // Catch: java.lang.Exception -> L52 java.lang.Throwable -> L71
            android.net.Uri$Builder r6 = r0.clearQuery()     // Catch: java.lang.Exception -> L52 java.lang.Throwable -> L71
            java.util.Iterator r4 = r1.iterator()     // Catch: java.lang.Exception -> L52 java.lang.Throwable -> L71
        L23:
            boolean r0 = r4.hasNext()     // Catch: java.lang.Exception -> L52 java.lang.Throwable -> L71
            if (r0 == 0) goto L76
            java.lang.Object r3 = r4.next()     // Catch: java.lang.Exception -> L52 java.lang.Throwable -> L71
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Exception -> L52 java.lang.Throwable -> L71
            java.lang.String r0 = "url"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)     // Catch: java.lang.Exception -> L52 java.lang.Throwable -> L71
            if (r0 == 0) goto L4d
            java.lang.String r2 = r8.getQueryParameter(r3)     // Catch: java.lang.Exception -> L52 java.lang.Throwable -> L71
            if (r2 == 0) goto L4b
            java.lang.String r1 = "channel_id"
            java.lang.String r0 = java.lang.String.valueOf(r9)     // Catch: java.lang.Exception -> L52 java.lang.Throwable -> L71
            java.lang.String r0 = X.C652102Zo.LIZIZ(r2, r1, r0)     // Catch: java.lang.Exception -> L52 java.lang.Throwable -> L71
        L47:
            r6.appendQueryParameter(r3, r0)     // Catch: java.lang.Exception -> L52 java.lang.Throwable -> L71
            goto L23
        L4b:
            r0 = 0
            goto L47
        L4d:
            java.lang.String r0 = r8.getQueryParameter(r3)     // Catch: java.lang.Exception -> L52 java.lang.Throwable -> L71
            goto L47
        L52:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.int.api.cha71.ut.ChatChannelSchemaUtils"
            java.lang.String r2 = "getAnnocementSchema"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L71
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L71
            java.lang.String r0 = "origin schema is "
            r1.append(r0)     // Catch: java.lang.Throwable -> L71
            r1.append(r5)     // Catch: java.lang.Throwable -> L71
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L71
            com.bytedance.android.live.core.monitor.SafetyGuard.ensureNotReachHere(r4, r0)     // Catch: java.lang.Throwable -> L71
        L71:
            android.net.Uri r0 = r7.build()
            goto L7a
        L76:
            android.net.Uri r0 = r6.build()
        L7a:
            java.lang.String r2 = r0.toString()
            if (r2 == 0) goto L91
            java.lang.Class<com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler> r0 = com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler.class
            com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler r1 = (com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler) r1
            if (r1 == 0) goto L91
            android.content.Context r0 = r11.getContext()
            r1.handle(r0, r2)
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChannelMemberManagerDialog.handleAnnocementSchema():void");
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChannelMemberManagerDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        super.show();
        DialogLancet.injectIfEnable(commonStandardBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChannelMemberManagerDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChannelMemberManagerDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commonStandardBottomDialog);
        C1254790ieI.LIZ(commonStandardBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChannelMemberManagerDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        Intrinsics.checkNotNull(commonStandardBottomDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(commonStandardBottomDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(commonStandardBottomDialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChannelMemberManagerDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(commonStandardBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChannelMemberManagerDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(CommonStandardBottomDialog commonStandardBottomDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChannelMemberManagerDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonStandardBottomDialog);
        } else {
            ModalEventMonitor.record(3, commonStandardBottomDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChannelMemberManagerDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonStandardBottomDialog);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ChannelLinkUserInfo.ChannelUserRole getChannelMemberUserRole(String str) {
        if (Intrinsics.areEqual(str, ((User) this.chatChannel.getOwner().c).getSecUid())) {
            return ChannelLinkUserInfo.ChannelUserRole.Manager;
        }
        return ChannelLinkUserInfo.ChannelUserRole.Guest;
    }

    private final List<ChannelLinkUserInfo> sortLinkUserList(List<ChannelLinkUserInfo> list) {
        final String secUid = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getSecUid();
        return CollectionsKt___CollectionsKt.sortedWith(list, new Comparator<ChannelLinkUserInfo>() { // from class: X.0rGn
            @Override // java.util.Comparator
            public final int compare(ChannelLinkUserInfo channelLinkUserInfo, ChannelLinkUserInfo channelLinkUserInfo2) {
                ChannelLinkUserInfo info1 = channelLinkUserInfo;
                ChannelLinkUserInfo info2 = channelLinkUserInfo2;
                Intrinsics.checkNotNullParameter(info1, "info1");
                Intrinsics.checkNotNullParameter(info2, "info2");
                ChannelLinkUserInfo.ChannelUserRole channelUserRole = info1.LIZIZ.LIZ;
                ChannelLinkUserInfo.ChannelUserRole channelUserRole2 = ChannelLinkUserInfo.ChannelUserRole.Manager;
                if (channelUserRole != channelUserRole2) {
                    if (Intrinsics.areEqual(info1.LIZ.getSecUid(), secUid) && info2.LIZIZ.LIZ != channelUserRole2) {
                        return -1;
                    }
                    return 0;
                }
                return -1;
            }
        });
    }

    public final ChannelLinkUserInfo.ChannelUserRole getUserRole(C1580140r73 userInfo) {
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        if (userInfo.LJ) {
            return ChannelLinkUserInfo.ChannelUserRole.GuestApplicant;
        }
        if (userInfo.LIZIZ) {
            return ChannelLinkUserInfo.ChannelUserRole.Manager;
        }
        return ChannelLinkUserInfo.ChannelUserRole.Guest;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChannelMemberManagerDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChannelMemberManagerDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(commonStandardBottomDialog);
        if (commonStandardBottomDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((commonStandardBottomDialog instanceof BottomSheetDialog) || (commonStandardBottomDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (commonStandardBottomDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(commonStandardBottomDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(commonStandardBottomDialog);
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initPanelStyle();
        initRecyclerView();
        initLinkService(this.chatChannel.getChannelId());
        initLinkMicSwitchListener();
        initChannelMemberUserData();
        initEventListener();
        registerPadOrientation();
        tryAutoPositionToChannelPage();
        sendDialogShowLog();
        this.chatChannelManager.wz0(this, this.DIALOG_TAG);
    }

    public final void updateLinkMicSwitch(boolean z) {
        Integer value;
        LIVE_CHANNEL_AUDIO_DOWNGRADE_SWITCH live_channel_audio_downgrade_switch = LIVE_CHANNEL_AUDIO_DOWNGRADE_SWITCH.INSTANCE;
        Integer value2 = live_channel_audio_downgrade_switch.getValue();
        boolean z2 = false;
        if (((value2 != null && value2.intValue() == 0) || ((value = live_channel_audio_downgrade_switch.getValue()) != null && value.intValue() == 1)) && z) {
            z2 = true;
        }
        this.linkMicSwitch = z2;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChannelMemberManagerDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChannelMemberManagerDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(commonStandardBottomDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((commonStandardBottomDialog instanceof Dialog) && commonStandardBottomDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(commonStandardBottomDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (commonStandardBottomDialog instanceof Dialog) && commonStandardBottomDialog != null) {
                c2252541CzJ.LJIIIIZZ(commonStandardBottomDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (commonStandardBottomDialog instanceof Dialog) && commonStandardBottomDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(commonStandardBottomDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (commonStandardBottomDialog instanceof Dialog) && commonStandardBottomDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(commonStandardBottomDialog));
        }
    }

    private final String getVoiceFriendListStr(List<? extends IChannelLinkService.IOnlineUserLinkerStatus> list) {
        String idString;
        StringBuilder sb = new StringBuilder();
        Iterator<? extends IChannelLinkService.IOnlineUserLinkerStatus> it = list.iterator();
        while (it.hasNext()) {
            IBaseUser user = it.next().LIZIZ().getUser();
            if (user == null || (idString = user.getIdString()) == null) {
                idString = "0";
            }
            sb.append(idString);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (StringsKt__StringsJVMKt.endsWith$default(string, Constants.ACCEPT_TIME_SEPARATOR_SP, false, 2, null)) {
            string = string.substring(0, string.length() - 1);
            Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('[');
        sb2.append(string);
        sb2.append(']');
        return StringBuilderCache.release(sb2);
    }

    private final void initLinkService(long j) {
        InterfaceC1580870r8E value;
        Object objKX0;
        PropertyOwner propertyOwnerXk;
        IChannelLinkService iChannelLinkService;
        InterfaceC1580710r7y interfaceC1580710r7yLIZ;
        InterfaceC1702406ep<InterfaceC1580870r8E> interfaceC1702406epFG;
        Disposable disposableSubscribe = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1580710r7yLIZ = C1578490r4O.LIZ(roomContextLIZLLL)) != null && (interfaceC1702406epFG = interfaceC1580710r7yLIZ.FG()) != null) {
            value = interfaceC1702406epFG.getValue();
            if (value != null) {
                objKX0 = value.KX0(j);
            }
            if ((objKX0 instanceof IChannelLinkService) && (iChannelLinkService = (IChannelLinkService) objKX0) != null) {
                bindLinkService(iChannelLinkService);
            }
            if (value != null && (propertyOwnerXk = value.Xk()) != null) {
                disposableSubscribe = propertyOwnerXk.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS58S0100100_32(j, this, 24), 288));
            }
            this.linkServiceDisposable = disposableSubscribe;
        }
        value = null;
        objKX0 = null;
        if (objKX0 instanceof IChannelLinkService) {
            bindLinkService(iChannelLinkService);
        }
        if (value != null) {
            disposableSubscribe = propertyOwnerXk.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS58S0100100_32(j, this, 24), 288));
        }
        this.linkServiceDisposable = disposableSubscribe;
    }

    private final void loadMore(boolean z) {
        if (!this.hasMore) {
            LoadMoreLayout loadMoreLayout = (LoadMoreLayout) findViewById(R.id.pfb);
            loadMoreLayout.h = false;
            View view = loadMoreLayout.c;
            if (view != null && loadMoreLayout.e) {
                loadMoreLayout.LIZ(0, -view.getMeasuredHeight());
                return;
            }
            return;
        }
        ((LoadMoreLayout) findViewById(R.id.pfb)).setEnableLoadMore(false);
        this.memberListCompositeDisposable.add(this.chatChannelManager.Ef1(this.userListOffset, this.LIMIT, this.chatChannel.getChannelId()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS100S0110000_32(z, this, 7), 288), new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 607), 288)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void reportChannelLinkUser(User user) {
        Room currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
        IReportService iReportService = (IReportService) ServiceManager.LJIIJ(IReportService.class);
        ReportConstant$BusinessSource reportConstant$BusinessSource = ReportConstant$BusinessSource.RoomChannelLinkManagePanel;
        UserProfileEvent userProfileEvent = new UserProfileEvent(user);
        userProfileEvent.mSource = "room_channel_link";
        long channelId = this.chatChannel.getChannelId();
        String idStr = ((User) this.chatChannel.getOwner().c).getIdStr();
        Intrinsics.checkNotNullExpressionValue(idStr, "getIdStr(...)");
        String secUid = ((User) this.chatChannel.getOwner().c).getSecUid();
        Intrinsics.checkNotNullExpressionValue(secUid, "<get-secUid>(...)");
        userProfileEvent.mChannelLinkReportModel = new C1955507eY(channelId, idStr, secUid);
        iReportService.reportWithUserProfileEvent(reportConstant$BusinessSource, user, (IRoom) currentRoom, userProfileEvent);
    }

    public final void bindLinkService(IChannelLinkService iChannelLinkService) {
        this.linkService = iChannelLinkService;
        this.linkServiceCompositeDisposable.clear();
        this.linkServiceCompositeDisposable.add(RxUtilKt.LJ(iChannelLinkService.LJIILJJIL()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 602), 288)));
        List<IChannelLinkService.IOnlineUserLinkerStatus> value = iChannelLinkService.LJIILJJIL().getValue();
        if (value != null) {
            transformChannelLinkUserInfo(value);
        }
        this.linkServiceCompositeDisposable.add(RxUtilKt.LJ(iChannelLinkService.LJJ()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 603), 288)));
    }

    public final void setChannelUsers(List<C1580140r73> list) {
        ArrayList arrayList = new ArrayList();
        for (C1580140r73 c1580140r73 : list) {
            User user = c1580140r73.LIZ;
            if (user != null) {
                arrayList.add(new ChannelLinkUserInfo(user, new C1580920r8J(getUserRole(c1580140r73), this.linkMicSwitch), null));
                String secUid = user.getSecUid();
                if (secUid != null) {
                    this.userIdSet.add(secUid);
                }
            }
        }
        this.userListOffset = this.userIdSet.size();
        updateListDataWithDiff(this.linkUserTempList, this.linkWaitingUserTempList, arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void appendChannelUsers(List<? extends C1580140r73> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.channelMemberTempList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            C1580140r73 c1580140r73 = (C1580140r73) obj;
            User user = c1580140r73.LIZ;
            if (user != null && user.getSecUid() != null && !this.userIdSet.contains(user.getSecUid()) && (((Boolean) this.chatChannel.LIZ().c).booleanValue() || !c1580140r73.LJ)) {
                arrayList2.add(obj);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            C1580140r73 c1580140r732 = (C1580140r73) it.next();
            User user2 = c1580140r732.LIZ;
            if (user2 != null) {
                arrayList.add(new ChannelLinkUserInfo(user2, new C1580920r8J(getUserRole(c1580140r732), this.linkMicSwitch), null));
                Set<String> set = this.userIdSet;
                String secUid = user2.getSecUid();
                Intrinsics.checkNotNullExpressionValue(secUid, "<get-secUid>(...)");
                set.add(secUid);
            }
        }
        this.userListOffset = this.userIdSet.size();
        updateListDataWithDiff(this.linkUserTempList, this.linkWaitingUserTempList, arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void transformChannelLinkUserInfo(List<? extends IChannelLinkService.IOnlineUserLinkerStatus> list) {
        ChannelLinkUserInfo.ChannelUserRole channelUserRole;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (IChannelLinkService.IOnlineUserLinkerStatus iOnlineUserLinkerStatus : list) {
            IBaseUser user = iOnlineUserLinkerStatus.LIZIZ().getUser();
            if (user == null) {
                return;
            }
            if (Intrinsics.areEqual(user.getSecUid(), ((User) this.chatChannel.getOwner().c).getSecUid())) {
                channelUserRole = ChannelLinkUserInfo.ChannelUserRole.Manager;
            } else {
                channelUserRole = ChannelLinkUserInfo.ChannelUserRole.Audience;
            }
            C1580920r8J c1580920r8J = new C1580920r8J(channelUserRole, true);
            ChannelLinkUserInfo.LinkUserInfo linkUserInfo = new ChannelLinkUserInfo.LinkUserInfo(iOnlineUserLinkerStatus.LIZIZ().getRtcUserId(), iOnlineUserLinkerStatus.LIZIZ().getLinkStatus(), iOnlineUserLinkerStatus.LIZIZ().getSilenceStatus(), iOnlineUserLinkerStatus.LIZ());
            Intrinsics.checkNotNull(user, "null cannot be cast to non-null type com.bytedance.android.live.base.model.user.User");
            arrayList.add(new ChannelLinkUserInfo((User) user, c1580920r8J, linkUserInfo));
        }
        updateListDataWithDiff(sortLinkUserList(arrayList), this.linkWaitingUserTempList, this.channelMemberTempList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void transformChannelLinkWaitingUserInfo(List<ChannelLinkUser> list) {
        ChannelLinkUserInfo.ChannelUserRole channelUserRole;
        String secUid;
        if (!((Boolean) this.chatChannel.LIZ().c).booleanValue()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                User user = ((ChannelLinkUser) obj).getUser();
                if (user != null) {
                    secUid = user.getSecUid();
                } else {
                    secUid = null;
                }
                if (Intrinsics.areEqual(secUid, ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getSecUid())) {
                    arrayList.add(obj);
                }
            }
            list = arrayList;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (ChannelLinkUser channelLinkUser : list) {
            User user2 = channelLinkUser.getUser();
            if (user2 == null) {
                return;
            }
            if (channelLinkUser.getApplyType() == 1) {
                channelUserRole = ChannelLinkUserInfo.ChannelUserRole.LinkApplicant;
            } else if (channelLinkUser.getInviteType() == 1) {
                channelUserRole = ChannelLinkUserInfo.ChannelUserRole.LinkInvitee;
            } else {
                return;
            }
            arrayList2.add(new ChannelLinkUserInfo(user2, new C1580920r8J(channelUserRole, true), new ChannelLinkUserInfo.LinkUserInfo(channelLinkUser.getRtcUserId(), channelLinkUser.getLinkStatus(), channelLinkUser.getSilenceStatus(), IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel.SILENT)));
        }
        updateListDataWithDiff(this.linkUserTempList, arrayList2, this.channelMemberTempList);
    }

    private final C1438100nPx addCloseFocus(C1438100nPx c1438100nPx, final View view) {
        final View view2 = new View(view.getContext());
        view2.setFocusable(true);
        view2.setClickable(true);
        LiveAccessibilityHelper.LIZIZ(view2, "关闭", true);
        final HashMap map = new HashMap();
        c1438100nPx.x = new InterfaceC1438110nPy() { // from class: X.0ofA
            @Override // X.InterfaceC1438110nPy
            public final void LIZ(C1438100nPx c1438100nPx2, View view3) {
                ViewGroup viewGroup;
                View rootView = view.getRootView();
                if ((rootView instanceof ViewGroup) && (viewGroup = (ViewGroup) rootView) != null) {
                    Map<View, Integer> map2 = map;
                    View view4 = view2;
                    int childCount = viewGroup.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = viewGroup.getChildAt(i);
                        if (childAt != null) {
                            map2.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                            childAt.setImportantForAccessibility(4);
                        }
                    }
                    viewGroup.addView(view4, new ViewGroup.LayoutParams(-1, -1));
                }
            }
        };
        c1438100nPx.k = new PopupWindow.OnDismissListener() { // from class: X.0546
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                ViewGroup viewGroup;
                Integer num;
                View rootView = view.getRootView();
                if ((rootView instanceof ViewGroup) && (viewGroup = (ViewGroup) rootView) != null) {
                    View view3 = view2;
                    Map<View, Integer> map2 = map;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view3);
                    int childCount = viewGroup.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = viewGroup.getChildAt(i);
                        if (childAt != null && (num = map2.get(childAt)) != null) {
                            childAt.setImportantForAccessibility(num.intValue());
                        }
                    }
                    map2.clear();
                }
            }
        };
        c1438100nPx.f = false;
        return c1438100nPx;
    }

    public final void showSelfMoreDialog(View view, ChannelLinkUserInfo channelLinkUserInfo) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3a98, (ViewGroup) null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.omw), C05F3.LIZ(500L, new ALambdaS916S0100000_32(this, 609)));
        C1438100nPx c1438100nPx = new C1438100nPx(getContext());
        c1438100nPx.d = viewInflate;
        c1438100nPx.e = 0;
        c1438100nPx.j = R.style.__res_0x7f120bb0;
        c1438100nPx.f6901m = 0L;
        c1438100nPx.l = true;
        addCloseFocus(c1438100nPx, view);
        c1438100nPx.LIZ();
        this.selfMorePopup = c1438100nPx;
        c1438100nPx.LJIIIIZZ(view, 4, 1, 0, C1621630sBy.LIZJ(20.0f));
    }

    public final void showOthersMoreDialog(View view, ChannelLinkUserInfo channelLinkUserInfo) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3a97, (ViewGroup) null);
        if (channelLinkUserInfo.LIZIZ.LIZ == ChannelLinkUserInfo.ChannelUserRole.Audience) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nxf);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            UtilityKotlinExtentionsKt.LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nxe);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            UtilityKotlinExtentionsKt.LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nxf), C05F3.LIZ(500L, new ALambdaS505S0200000_32(this, channelLinkUserInfo, 170)));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nxd), C05F3.LIZ(500L, new ALambdaS505S0200000_32(this, channelLinkUserInfo, 172)));
        C1438100nPx c1438100nPx = new C1438100nPx(getContext());
        c1438100nPx.d = viewInflate;
        c1438100nPx.e = 0;
        c1438100nPx.j = R.style.__res_0x7f120bb0;
        c1438100nPx.f6901m = 0L;
        c1438100nPx.l = true;
        addCloseFocus(c1438100nPx, view);
        c1438100nPx.LIZ();
        this.othersMorePopup = c1438100nPx;
        c1438100nPx.LJIIIIZZ(view, 4, 1, 0, C1621630sBy.LIZJ(20.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void updateSingleUserInfo(ChannelLinkUserInfo channelLinkUserInfo, boolean z) {
        C849740XEz c849740XEz;
        Object next;
        String secUid;
        ChannelLinkUserInfo channelLinkUserInfo2;
        ChannelLinkUserInfo channelLinkUserInfo3;
        User user;
        Iterator<T> it = this.dataList.iterator();
        do {
            c849740XEz = null;
            if (it.hasNext()) {
                next = it.next();
                if ((next instanceof ChannelLinkUserInfo) && (channelLinkUserInfo3 = (ChannelLinkUserInfo) next) != null && (user = channelLinkUserInfo3.LIZ) != null) {
                    secUid = user.getSecUid();
                } else {
                    secUid = null;
                }
            } else {
                return;
            }
        } while (!Intrinsics.areEqual(secUid, channelLinkUserInfo.LIZ.getSecUid()));
        if (next != null) {
            int iIndexOf = this.dataList.indexOf(next);
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(this.channelMemberTempList);
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (Intrinsics.areEqual(((ChannelLinkUserInfo) next2).LIZ.getSecUid(), channelLinkUserInfo.LIZ.getSecUid())) {
                        c849740XEz = next2;
                        break;
                    }
                }
                TypeIntrinsics.asMutableCollection(arrayList).remove(c849740XEz);
                updateListDataWithDiff(this.linkUserTempList, this.linkWaitingUserTempList, arrayList);
                return;
            }
            if ((next instanceof ChannelLinkUserInfo) && (channelLinkUserInfo2 = (ChannelLinkUserInfo) next) != null) {
                channelLinkUserInfo2.LIZIZ = new C1580920r8J(ChannelLinkUserInfo.ChannelUserRole.Guest, true);
            }
            C849740XEz c849740XEz2 = this.adapter;
            if (c849740XEz2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                c849740XEz = c849740XEz2;
            }
            c849740XEz.notifyItemChanged(iIndexOf);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void updateListDataWithDiff(List<ChannelLinkUserInfo> list, List<ChannelLinkUserInfo> list2, List<ChannelLinkUserInfo> list3) {
        int size;
        String secUid;
        ChannelLinkUserInfo channelLinkUserInfo;
        User user;
        Object objValueOf;
        String secUid2;
        ChannelLinkUserInfo channelLinkUserInfo2;
        User user2;
        this.linkUserTempList = list;
        this.linkWaitingUserTempList = list2;
        this.channelMemberTempList = list3;
        final ArrayList arrayList = new ArrayList();
        arrayList.add(new C1586190rGo(this.chatChannel.LJIJI(), ((Number) this.chatChannel.getMemberCount().c).longValue(), this.chatChannel.getMaxMemberCount(), (String) this.chatChannel.getChannelName().c, this.chatChannel.LJFF(), ((Boolean) this.chatChannel.LIZ().c).booleanValue()));
        arrayList.add(new Object() { // from class: X.0rH2
        });
        if (((!this.linkUserTempList.isEmpty()) || (!this.linkWaitingUserTempList.isEmpty())) && this.linkMicSwitch) {
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11ae3c);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            arrayList.add(new C782910Ugg(strLJJIII));
            size = arrayList.size();
        } else {
            size = -1;
        }
        if ((!this.linkUserTempList.isEmpty()) && this.linkMicSwitch) {
            arrayList.addAll(this.linkUserTempList);
        }
        C849740XEz c849740XEz = null;
        if ((!this.linkWaitingUserTempList.isEmpty()) && this.linkMicSwitch) {
            List<ChannelLinkUserInfo> list4 = this.linkWaitingUserTempList;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list4) {
                ChannelLinkUserInfo channelLinkUserInfo3 = (ChannelLinkUserInfo) obj;
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if ((next instanceof ChannelLinkUserInfo) && (channelLinkUserInfo2 = (ChannelLinkUserInfo) next) != null && (user2 = channelLinkUserInfo2.LIZ) != null) {
                        secUid2 = user2.getSecUid();
                    } else {
                        secUid2 = null;
                    }
                    if (Intrinsics.areEqual(secUid2, channelLinkUserInfo3.LIZ.getSecUid())) {
                        if (next == null) {
                        }
                    }
                }
                arrayList2.add(obj);
            }
            if (!arrayList2.isEmpty()) {
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    ChannelLinkUserInfo channelLinkUserInfo4 = (ChannelLinkUserInfo) it2.next();
                    if (channelLinkUserInfo4.LIZIZ.LIZ == ChannelLinkUserInfo.ChannelUserRole.Manager && size >= 0) {
                        arrayList.add(size, channelLinkUserInfo4);
                        objValueOf = Unit.INSTANCE;
                    } else {
                        objValueOf = Boolean.valueOf(arrayList.add(channelLinkUserInfo4));
                    }
                    arrayList3.add(objValueOf);
                }
            }
        }
        if (!this.channelMemberTempList.isEmpty()) {
            List<ChannelLinkUserInfo> list5 = this.channelMemberTempList;
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : list5) {
                ChannelLinkUserInfo channelLinkUserInfo5 = (ChannelLinkUserInfo) obj2;
                Iterator it3 = arrayList.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    Object next2 = it3.next();
                    if ((next2 instanceof ChannelLinkUserInfo) && (channelLinkUserInfo = (ChannelLinkUserInfo) next2) != null && (user = channelLinkUserInfo.LIZ) != null) {
                        secUid = user.getSecUid();
                    } else {
                        secUid = null;
                    }
                    if (Intrinsics.areEqual(secUid, channelLinkUserInfo5.LIZ.getSecUid())) {
                        if (next2 == null) {
                        }
                    }
                }
                arrayList4.add(obj2);
            }
            if (!arrayList4.isEmpty()) {
                String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11ae3b);
                Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                arrayList.add(new C782910Ugg(strLJJIII2));
                arrayList.addAll(arrayList4);
            }
        }
        arrayList.add(new Object() { // from class: X.0rH1
        });
        final List list6 = CollectionsKt___CollectionsKt.toList(this.dataList);
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback(list6, arrayList) { // from class: X.0rGh
            public final List<Object> a;
            public final List<Object> b;

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return this.b.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return this.a.size();
            }

            {
                Intrinsics.checkNotNullParameter(list6, "oldDatas");
                Intrinsics.checkNotNullParameter(arrayList, "newDatas");
                this.a = list6;
                this.b = arrayList;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                Object obj3 = this.a.get(i);
                Object obj4 = this.b.get(i2);
                if (!Intrinsics.areEqual(obj3.getClass(), obj4.getClass())) {
                    return false;
                }
                if ((obj3 instanceof ChannelLinkUserInfo) && (obj4 instanceof ChannelLinkUserInfo)) {
                    ChannelLinkUserInfo channelLinkUserInfo6 = (ChannelLinkUserInfo) obj3;
                    ChannelLinkUserInfo channelLinkUserInfo7 = (ChannelLinkUserInfo) obj4;
                    if (!Intrinsics.areEqual(channelLinkUserInfo6.LIZ.getSecUid(), channelLinkUserInfo7.LIZ.getSecUid()) || channelLinkUserInfo6.LIZIZ.LIZ != channelLinkUserInfo7.LIZIZ.LIZ || channelLinkUserInfo6.LIZ.isMysteryMan() != channelLinkUserInfo7.LIZ.isMysteryMan()) {
                        return false;
                    }
                    return true;
                }
                return true;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final Object getChangePayload(int i, int i2) {
                Object obj3 = this.a.get(i);
                Object obj4 = this.b.get(i2);
                if ((obj3 instanceof C1586190rGo) && (obj4 instanceof C1586190rGo)) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("payload_key_channel_title", true);
                    return bundle;
                }
                if ((obj3 instanceof C782910Ugg) && (obj4 instanceof C782910Ugg)) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putBoolean("payload_key_sub_title", true);
                    return bundle2;
                }
                if ((obj3 instanceof ChannelLinkUserInfo) && (obj4 instanceof ChannelLinkUserInfo)) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putBoolean("payload_key_channel_user_item_user_info", true);
                    return bundle3;
                }
                return super.getChangePayload(i, i2);
            }

            /* JADX WARN: Removed duplicated region for block: B:65:0x00db  */
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean areContentsTheSame(int r11, int r12) {
                /*
                    Method dump skipped, instructions count: 239
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1586120rGh.areContentsTheSame(int, int):boolean");
            }
        });
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        this.dataList.clear();
        this.dataList.addAll(arrayList);
        C849740XEz c849740XEz2 = this.adapter;
        if (c849740XEz2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            c849740XEz = c849740XEz2;
        }
        diffResultCalculateDiff.dispatchUpdatesTo(c849740XEz);
    }

    public static /* synthetic */ void loadMore$default(ChannelMemberManagerDialog channelMemberManagerDialog, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        channelMemberManagerDialog.loadMore(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0r5E] */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0rGf] */
    public ChannelMemberManagerDialog(final Context context, DataCenter dataCenter, long j, InterfaceC1579180r5V chatChannel, InterfaceC1579000r5D chatChannelManager) {
        super(context, false);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(chatChannel, "chatChannel");
        Intrinsics.checkNotNullParameter(chatChannelManager, "chatChannelManager");
        this.dataCenter = dataCenter;
        this.roomId = j;
        this.chatChannel = chatChannel;
        this.chatChannelManager = chatChannelManager;
        this.LIMIT = 10;
        this.dataList = new ArrayList();
        this.linkUserTempList = new ArrayList();
        this.linkWaitingUserTempList = new ArrayList();
        this.channelMemberTempList = new ArrayList();
        this.userIdSet = new LinkedHashSet();
        this.memberListCompositeDisposable = new CompositeDisposable();
        this.linkServiceCompositeDisposable = new CompositeDisposable();
        this.compositeDisposable = new CompositeDisposable();
        this.hasMore = true;
        this.DIALOG_TAG = "ChannelMemberManagerDialog";
        this.noticeSchema = C1799406uT.LIZ.getValue().LIZLLL();
        this.channelListener = new AbstractC1578660r4f() { // from class: X.0r4n
            @Override // X.AbstractC1578660r4f
            public final void LIZ(InterfaceC1579180r5V chatChannel2, boolean z) {
                Intrinsics.checkNotNullParameter(chatChannel2, "chatChannel");
            }

            @Override // X.AbstractC1578660r4f
            public final void LIZIZ(long j2) {
                if (this.a.chatChannel.getChannelId() == j2) {
                    this.a.dismiss();
                }
            }
        };
        this.settingOnClickListener = new InterfaceC1586250rGu() { // from class: X.0r5E
            @Override // X.InterfaceC1586250rGu
            public final void LIZ() {
                if (this.LIZ.chatChannel.LJFF()) {
                    this.LIZ.handleAnnocementSchema();
                } else {
                    ToastUtil.centerToast(R.string.__res_0x7f11932c);
                }
            }

            @Override // X.InterfaceC1586250rGu
            public final void LIZIZ() {
                if (this.LIZ.chatChannel.LJIJI()) {
                    this.LIZ.chatChannelManager.getWidgetManager().LIZJ(this.LIZ.chatChannel);
                    C1578730r4m.LIZLLL("member_panel");
                } else {
                    ToastUtil.centerToast(R.string.__res_0x7f119325);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1586250rGu
            public final void LIZJ() {
                if (((Boolean) this.LIZ.chatChannel.LIZ().c).booleanValue()) {
                    Context context2 = context;
                    ChannelMemberManagerDialog channelMemberManagerDialog = this.LIZ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ChatChannelOwnerSettingDialog(context2, channelMemberManagerDialog.roomId, channelMemberManagerDialog.chatChannel));
                    C1578730r4m.LJII("livesdk_match_chat_channel_set_icon_click", null);
                    return;
                }
                Context context3 = context;
                ChannelMemberManagerDialog channelMemberManagerDialog2 = this.LIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ChatChannelMemberSettingDialog(context3, channelMemberManagerDialog2.roomId, channelMemberManagerDialog2.chatChannel));
            }
        };
        this.listItemOnClickListener = new InterfaceC1586400rH9() { // from class: X.0rGf
            @Override // X.InterfaceC1586400rH9
            public final void LIZIZ(ChannelLinkUserInfo channelLinkUser) {
                Intrinsics.checkNotNullParameter(channelLinkUser, "channelLinkUser");
            }

            @Override // X.InterfaceC1586400rH9
            public final void LJFF(ChannelLinkUserInfo channelLinkUser) {
                Intrinsics.checkNotNullParameter(channelLinkUser, "channelLinkUser");
                C1585950rGQ.LJ(channelLinkUser.LIZ);
            }

            @Override // X.InterfaceC1586400rH9
            public final void LIZ(ChannelLinkUserInfo channelLinkUser) {
                Intrinsics.checkNotNullParameter(channelLinkUser, "channelLinkUser");
                IChannelLinkService iChannelLinkService = this.LIZ.linkService;
                if (iChannelLinkService != null) {
                    String idStr = channelLinkUser.LIZ.getIdStr();
                    Intrinsics.checkNotNullExpressionValue(idStr, "getIdStr(...)");
                    String secUid = channelLinkUser.LIZ.getSecUid();
                    Intrinsics.checkNotNullExpressionValue(secUid, "<get-secUid>(...)");
                    iChannelLinkService.LJIL(idStr, secUid);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1586400rH9
            public final void LIZLLL(boolean z) {
                User user = (User) this.LIZ.chatChannel.getOwner().c;
                IChannelLinkService iChannelLinkService = this.LIZ.linkService;
                if (iChannelLinkService != null) {
                    String idString = user.getIdString();
                    Intrinsics.checkNotNullExpressionValue(idString, "<get-idString>(...)");
                    String secUid = user.getSecUid();
                    Intrinsics.checkNotNullExpressionValue(secUid, "<get-secUid>(...)");
                    iChannelLinkService.LJJIFFI(idString, secUid, z);
                }
            }

            @Override // X.InterfaceC1586400rH9
            public final void LJIIIIZZ(ChannelLinkUserInfo channelLinkUser) {
                IChannelLinkService iChannelLinkService;
                Intrinsics.checkNotNullParameter(channelLinkUser, "channelLinkUser");
                if (Intrinsics.areEqual(channelLinkUser.LIZ.getSecUid(), ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getSecUid()) && (iChannelLinkService = this.LIZ.linkService) != null) {
                    iChannelLinkService.LJ();
                }
            }

            @Override // X.InterfaceC1586400rH9
            public final void LIZJ(ChannelLinkUserInfo channelLinkUser) {
                IChannelLinkService iChannelLinkService;
                Intrinsics.checkNotNullParameter(channelLinkUser, "channelLinkUser");
                if (Intrinsics.areEqual(channelLinkUser.LIZ.getSecUid(), ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getSecUid()) && (iChannelLinkService = this.LIZ.linkService) != null) {
                    String idString = channelLinkUser.LIZ.getIdString();
                    Intrinsics.checkNotNullExpressionValue(idString, "<get-idString>(...)");
                    if (!iChannelLinkService.LJIIJJI(idString)) {
                        C1580910r8I.LIZIZ("livesdk_match_chat_member_voice_apply", new HashMap());
                        IChannelLinkService iChannelLinkService2 = this.LIZ.linkService;
                        if (iChannelLinkService2 != null) {
                            iChannelLinkService2.LJIJ();
                        }
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1586400rH9
            public final void LJ(ChannelLinkUserInfo channelLinkUser) {
                IChannelLinkService iChannelLinkService;
                Intrinsics.checkNotNullParameter(channelLinkUser, "channelLinkUser");
                if (((Boolean) this.LIZ.chatChannel.LIZ().c).booleanValue() && (iChannelLinkService = this.LIZ.linkService) != null) {
                    String idString = channelLinkUser.LIZ.getIdString();
                    Intrinsics.checkNotNullExpressionValue(idString, "<get-idString>(...)");
                    if (!iChannelLinkService.LJIIJJI(idString)) {
                        C1580910r8I.LIZIZ("livesdk_match_chat_member_voice_invited", new HashMap());
                        IChannelLinkService iChannelLinkService2 = this.LIZ.linkService;
                        if (iChannelLinkService2 != null) {
                            String idStr = channelLinkUser.LIZ.getIdStr();
                            Intrinsics.checkNotNullExpressionValue(idStr, "getIdStr(...)");
                            String secUid = channelLinkUser.LIZ.getSecUid();
                            Intrinsics.checkNotNullExpressionValue(secUid, "<get-secUid>(...)");
                            iChannelLinkService2.LJIIJ(idStr, secUid);
                        }
                    }
                }
            }

            @Override // X.InterfaceC1586400rH9
            public final void LJI(ChannelLinkUserInfo channelLinkUser, boolean z) {
                Intrinsics.checkNotNullParameter(channelLinkUser, "channelLinkUser");
                IChannelLinkService iChannelLinkService = this.LIZ.linkService;
                if (iChannelLinkService != null) {
                    String idStr = channelLinkUser.LIZ.getIdStr();
                    Intrinsics.checkNotNullExpressionValue(idStr, "getIdStr(...)");
                    String secUid = channelLinkUser.LIZ.getSecUid();
                    Intrinsics.checkNotNullExpressionValue(secUid, "<get-secUid>(...)");
                    iChannelLinkService.LJIIZILJ(idStr, secUid, z);
                }
            }

            @Override // X.InterfaceC1586400rH9
            public final void LJII(ChannelLinkUserInfo targetLinkUser, boolean z) {
                long jLongValue;
                InterfaceC1162704Zy<Long> interfaceC1162704ZyTl1;
                Long value;
                Intrinsics.checkNotNullParameter(targetLinkUser, "targetLinkUser");
                boolean z2 = !z;
                boolean z3 = !z2;
                if (Intrinsics.areEqual(targetLinkUser.LIZ.getSecUid(), ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getSecUid())) {
                    RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                    if (roomContextLIZLLL != null && (interfaceC1162704ZyTl1 = roomContextLIZLLL.tl1()) != null && (value = interfaceC1162704ZyTl1.getValue()) != null) {
                        jLongValue = value.longValue();
                    } else {
                        jLongValue = -1;
                    }
                    C1580910r8I.LIZLLL(jLongValue, "panel", z3, false);
                }
                IChannelLinkService iChannelLinkService = this.LIZ.linkService;
                if (iChannelLinkService != null) {
                    String idString = targetLinkUser.LIZ.getIdString();
                    if (idString == null) {
                        idString = "";
                    }
                    String secUid = targetLinkUser.LIZ.getSecUid();
                    Intrinsics.checkNotNullExpressionValue(secUid, "<get-secUid>(...)");
                    iChannelLinkService.LIZLLL(idString, secUid, z2);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1586400rH9
            public final void LJIIIZ(HSImageView anchorView, ChannelLinkUserInfo data) {
                Intrinsics.checkNotNullParameter(anchorView, "anchorView");
                Intrinsics.checkNotNullParameter(data, "data");
                if (Intrinsics.areEqual(data.LIZ.getSecUid(), ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getSecUid())) {
                    this.LIZ.showSelfMoreDialog(anchorView, data);
                } else {
                    if (!((Boolean) this.LIZ.chatChannel.LIZ().c).booleanValue()) {
                        return;
                    }
                    this.LIZ.showOthersMoreDialog(anchorView, data);
                }
            }
        };
    }
}
