package X;

import O.O;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS67S0100000_30;
import Y.AConsumerS174S0000000_3;
import Y.AConsumerS91S0100000_3;
import Y.AFunctionS230S0000000_3;
import Y.AObjectS183S0200000_3;
import Y.AObjectS296S0100000_3;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.api.follow.FollowUtil;
import com.bytedance.android.live.rowcontract.RowRecyclableWidget;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LiveLoginEvent;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.ui.RoomTimer;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.common.MarqueeTextView;
import com.bytedance.android.livesdk.common.MinMaxWidthLinearLayout;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindowManager;
import com.bytedance.android.livesdk.microom.enhance.MicRoomAnchorFollowEnhance;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06cG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1686506cG extends RowRecyclableWidget implements Observer<KVData>, WeakHandler.IHandler {
    public static final /* synthetic */ int w = 0;
    public InterfaceC1485280oe3 b;
    public Room c;
    public boolean d;
    public String e;
    public View f;
    public View g;
    public View h;
    public View i;
    public View j;
    public View k;
    public ProgressBar l;

    /* renamed from: m, reason: collision with root package name */
    public VHeadView f1207m;
    public TextView n;
    public MarqueeTextView o;
    public FragmentActivity p;
    public WeakHandler q;
    public User s;

    /* renamed from: t, reason: collision with root package name */
    public C1686806cJ f1208t;
    public final CompositeDisposable a = new CompositeDisposable();
    public boolean r = false;
    public final MicRoomAnchorFollowEnhance u = new MicRoomAnchorFollowEnhance();
    public final C067F v = new RoomTimer.Listener() { // from class: X.067F
        @Override // com.bytedance.android.livesdk.chatroom.ui.RoomTimer.Listener
        public final String getTag() {
            return "MicRoomAnchorInfoWidget";
        }

        @Override // com.bytedance.android.livesdk.chatroom.ui.RoomTimer.Listener
        public final boolean onTick(long j, long j2, int i) {
            C04YG c04yg = RoomContext.R9;
            C1686506cG c1686506cG = this.LIZ;
            DataCenter dataCenter = c1686506cG.dataCenter;
            long id = c1686506cG.c.getId();
            c04yg.getClass();
            RoomContext roomContextLIZ = C04YG.LIZ(id, dataCenter);
            MarqueeTextView marqueeTextView = this.LIZ.o;
            if (marqueeTextView != null) {
                long j3 = j * j2;
                if (j3 >= ImSdkSlowDbOpCostLimitSettings.DEFAULT && i == 0) {
                    marqueeTextView.startMarqueeIfNeed(new AObjectS296S0100000_3(roomContextLIZ, 17));
                    return true;
                }
                if (j3 >= 110000 && i == 1) {
                    marqueeTextView.startMarqueeIfNeed(new AObjectS296S0100000_3(roomContextLIZ, 18));
                    return true;
                }
                return false;
            }
            return false;
        }
    };

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3f5c;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    @Override // com.bytedance.android.live.rowcontract.RowRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        LiveFloatWindowManager.get("msg_view");
    }

    public final void Kg() {
        User user = this.s;
        UserProfileEvent userProfileEvent = new UserProfileEvent(user.getIdStr());
        userProfileEvent.mSource = "anchor_profile";
        userProfileEvent.setClickUserPosition("live_open_top_left_anchor");
        userProfileEvent.setReportType("data_card_anchor");
        userProfileEvent.setExtraFollowParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.PROFILE_USER_INFO));
        if (user.getBorder() != null && user.getBorder().LIZIZ() != null) {
            userProfileEvent.wearId = user.getBorder().LIZIZ();
        }
        RxBus.LIZJ().LIZ(userProfileEvent);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        RoomTimer value;
        this.a.clear();
        this.f1208t = null;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        this.r = false;
        WeakHandler weakHandler = this.q;
        if (weakHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(weakHandler, null);
        }
        MarqueeTextView marqueeTextView = this.o;
        if (marqueeTextView != null) {
            marqueeTextView.cancelAnimation();
        }
        RoomContext roomContextXo1 = RoomContext.xo1(this.dataCenter);
        if (roomContextXo1 != null && (value = roomContextXo1.Hm1().getValue()) != null) {
            value.removeListener(this.v);
        }
        try {
            VHeadView vHeadView = this.f1207m;
            if (vHeadView != null) {
                vHeadView.setImageDrawable(null);
                this.f1207m.setBackgroundDrawable(null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.mic1.mic3", "ounl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0303 A[PHI: r3
      0x0303: PHI (r3v3 boolean) = (r3v2 boolean), (r3v4 boolean) binds: [B:58:0x02bf, B:60:0x02d1] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Lg() {
        /*
            Method dump skipped, instructions count: 887
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1686506cG.Lg():void");
    }

    public final void Ig(int i) {
        ViewGroup.LayoutParams layoutParams = this.h.getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            ((LinearLayout.LayoutParams) layoutParams).rightMargin = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.h, layoutParams);
        }
    }

    public final void Jg(C1485210odw c1485210odw) {
        boolean z;
        OfficialChannelInfo officialChannelInfo;
        if (!isViewValid()) {
            return;
        }
        this.s.setFollowStatus(c1485210odw.getFollowStatus());
        DataCenter dataCenter = this.dataCenter;
        boolean z2 = true;
        if (c1485210odw.getFollowStatus() != 0) {
            z = true;
        } else {
            z = false;
        }
        dataCenter.lambda$put$1("data_is_followed", Boolean.valueOf(z));
        if (C1689906co.LIZ().booleanValue()) {
            C1687506cQ c1687506cQLIZ = C1687606cR.LIZ(this.dataCenter);
            if (c1485210odw.getFollowStatus() == 0) {
                z2 = false;
            }
            c1687506cQLIZ.Yk1(z2);
        }
        if (c1485210odw.getFollowStatus() == 0) {
            this.i.setVisibility(0);
            this.k.setVisibility(8);
            return;
        }
        UIUtils.setViewVisibility(this.j, 0);
        this.l.setVisibility(8);
        this.i.setVisibility(8);
        Room room = this.c;
        if (room != null && (officialChannelInfo = room.officialChannelInfo) != null && officialChannelInfo.backupRoomId != room.getId()) {
            this.k.setVisibility(0);
        }
        Ig((int) UIUtils.dip2Px(getContext(), 12.0f));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (isViewValid() && kVData != null && !TextUtils.isEmpty(kVData.getKey())) {
            String key = kVData.getKey();
            key.getClass();
            int i = 0;
            switch (key.hashCode()) {
                case 294674590:
                    if (key.equals("data_keyboard_status_douyin")) {
                        boolean zBooleanValue = ((Boolean) kVData.getData()).booleanValue();
                        ViewGroup viewGroup = this.containerView;
                        if (zBooleanValue) {
                            i = 8;
                        }
                        UIUtils.setViewVisibility(viewGroup, i);
                        notifyWidgetEnableState(!zBooleanValue);
                        break;
                    }
                    break;
                case 506917167:
                    if (key.equals("data_login_event") && ((LiveLoginEvent) kVData.getData()).success) {
                        ((InterfaceC1419010mvA) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().LLILZ(this.s.getIdStr()).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS230S0000000_3(3)).as(autoDispose())).LIZJ(new AConsumerS91S0100000_3(this, 532), new AConsumerS174S0000000_3(24));
                        break;
                    }
                    break;
                case 1060055221:
                    if (key.equals("data_keyboard_status")) {
                        boolean zBooleanValue2 = ((Boolean) kVData.getData()).booleanValue();
                        View view = this.f;
                        if (zBooleanValue2) {
                            i = 8;
                        }
                        view.setVisibility(i);
                        break;
                    }
                    break;
                case 2143307222:
                    if (key.equals("cmd_wanna_follow_anchor") && this.j.getVisibility() == 0) {
                        Lg();
                        break;
                    }
                    break;
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object... objArr) {
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.amf);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.amf);
        if (C1688206cX.LIZ()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.r5w);
            this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                View view = this.h;
                if (view instanceof MinMaxWidthLinearLayout) {
                    ((MinMaxWidthLinearLayout) view).setMinWidth((int) UIUtils.dip2Px(getContext(), 48.0f));
                }
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.name_layout);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
        } else {
            this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.name_layout);
        }
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jcp);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jbj);
        this.l = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jc__res_0x7f0a4052);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ama);
        this.f1207m = (VHeadView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.kjk);
        if (C1688206cX.LIZ()) {
            MarqueeTextView marqueeTextView = (MarqueeTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.r94);
            this.o = marqueeTextView;
            if (marqueeTextView != null) {
                marqueeTextView.setMaxWidth((int) UIUtils.dip2Px(getContext(), 72.0f));
            }
        } else {
            this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.user_name);
            if (UIUtils.getScreenWidth(this.context) < 500) {
                this.n.setMaxWidth(100);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.j, new ACListenerS41S0100000_3(this, 205));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.k, new ACListenerS67S0100000_30(this, 56));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, new ACListenerS41S0100000_3(this, 207));
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [X.06cJ] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object... objArr) {
        Room room;
        OfficialChannelInfo officialChannelInfo;
        User user;
        Room room2 = (Room) this.dataCenter.get("data_room");
        this.c = room2;
        if (room2 == null) {
            return;
        }
        this.s = room2.getOwner();
        if (this.c.hasMicRoomField() && (officialChannelInfo = (room = this.c).officialChannelInfo) != null && officialChannelInfo.backupRoomId == room.getId() && (user = this.c.officialChannelInfo.livingUser) != null) {
            this.s = user;
        }
        DataCenter dataCenter = this.dataCenter;
        dataCenter.observeForever("data_anchor_ticket_count", this);
        dataCenter.observeForever("data_current_room_ticket_count", this);
        dataCenter.observeForever("data_login_event", this);
        dataCenter.observe("data_member_message", this);
        dataCenter.observeForever("data_keyboard_status", this);
        dataCenter.observeForever("data_keyboard_status_douyin", this);
        dataCenter.observe("cmd_dismiss_dialog_end", this);
        dataCenter.observe("data_xt_followed_change", this);
        dataCenter.observe("cmd_wanna_follow_anchor", this);
        this.d = ((Boolean) this.dataCenter.get("data_is_anchor")).booleanValue();
        ((Boolean) this.dataCenter.get("data_is_portrait")).booleanValue();
        this.f1208t = new C1GQ6() { // from class: X.06cJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strC;
                OfficialChannelInfo officialChannelInfo2;
                C1686506cG c1686506cG = this.c;
                c1686506cG.e = (String) c1686506cG.dataCenter.get("log_enter_live_source");
                c1686506cG.b = (InterfaceC1485280oe3) c1686506cG.dataCenter.get("data_user_center");
                c1686506cG.p = (FragmentActivity) c1686506cG.context;
                String string = "";
                if (C1689906co.LIZ().booleanValue()) {
                    MicRoomAnchorFollowEnhance micRoomAnchorFollowEnhance = c1686506cG.u;
                    View view = c1686506cG.contentView;
                    C1687506cQ c1687506cQLIZ = C1687606cR.LIZ(c1686506cG.dataCenter);
                    CompositeDisposable compositeDisposable = c1686506cG.a;
                    Room room3 = c1686506cG.c;
                    micRoomAnchorFollowEnhance.LIZJ(view, c1687506cQLIZ, compositeDisposable, room3.officialChannelExtraInfo, C1688106cW.LIZ(room3, c1686506cG.d), c1686506cG.c, c1686506cG.d);
                    MicRoomAnchorFollowEnhance micRoomAnchorFollowEnhance2 = c1686506cG.u;
                    if (Intrinsics.areEqual(c1686506cG.dataCenter.get("data_from_back_scene", ""), "MicRoomShowList")) {
                        micRoomAnchorFollowEnhance2.LIZLLL();
                    }
                }
                c1686506cG.k.setVisibility(8);
                c1686506cG.i.setVisibility(0);
                c1686506cG.l.setVisibility(8);
                if (!c1686506cG.d) {
                    try {
                        HashMap map = new HashMap();
                        map.put("anchor_id", c1686506cG.c.getOwnerUserIdString());
                        map.put("room_id", c1686506cG.c.getIdStr());
                        map.put("rank_type", new String[]{"money", "fans", "nothing", "room_money"}[3]);
                        ((C1486070ofK) TTLiveSDKContext.getHostService()).LJI().logV3("livesdk_live_room_info", map);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.mic1.mic3", "pre2volo", "java/lang/Exception", ProfileManager.VERSION);
                        Logger.throwException(e);
                    }
                }
                if (c1686506cG.d) {
                    c1686506cG.Ig((int) UIUtils.dip2Px(c1686506cG.getContext(), 6.0f));
                    c1686506cG.i.setVisibility(8);
                    c1686506cG.Ig((int) UIUtils.dip2Px(c1686506cG.getContext(), 12.0f));
                }
                if (!c1686506cG.d) {
                    c1686506cG.a.add(c1686506cG.b.followStateChanged(c1686506cG.s.getIdStr()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3(c1686506cG, 533), new AConsumerS174S0000000_3(25)));
                    c1686506cG.a.add(((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1140104Rg.class).observeOn(AndroidSchedulers.mainThread()).as(c1686506cG.autoDispose())).LIZ(new AConsumerS91S0100000_3(c1686506cG, 534)));
                }
                if (c1686506cG.isViewValid()) {
                    User user2 = c1686506cG.s;
                    if (user2 != null) {
                        if (user2.getAvatarThumb() != null) {
                            string = user2.getAvatarThumb().toString();
                        }
                        strC = O.C("{\"uri\":\"", string, "\",\"anchor_id\":\"", String.valueOf(user2.getIdStr()), "\",\"name\":\"", user2.getNickName(), "\"}");
                    } else {
                        strC = "null";
                    }
                    ALogger.e("updateUserInfo", strC);
                    if (user2 != null) {
                        if (C1689906co.LIZ().booleanValue()) {
                            c1686506cG.u.LJIIJJI = user2;
                        }
                        c1686506cG.f1207m.setVAble(false);
                        LiveImageUtils.LJIJJLI(c1686506cG.f1207m, user2.getAvatarThumb(), R.drawable.__res_0x7f086941);
                        if (C1688206cX.LIZ()) {
                            C04YG c04yg = RoomContext.R9;
                            RoomContext roomContextLIZ = C04YG.LIZ(c1686506cG.c.getId(), c1686506cG.dataCenter);
                            if (roomContextLIZ != null && c1686506cG.o != null) {
                                if (roomContextLIZ.un1().getValue().booleanValue()) {
                                    c1686506cG.o.setTextWithEllipsis(user2.getRemarkNameOrNickname());
                                } else {
                                    c1686506cG.o.setTextWithFading(user2.getRemarkNameOrNickname());
                                }
                                RoomContext roomContextLIZ2 = C04YG.LIZ(c1686506cG.c.getId(), c1686506cG.dataCenter);
                                if (roomContextLIZ2 != null) {
                                    InterfaceC1702406ep<RoomTimer> interfaceC1702406epHm1 = roomContextLIZ2.Hm1();
                                    if (!interfaceC1702406epHm1.hasValue()) {
                                        interfaceC1702406epHm1.LIZLLL(new RoomTimer(111L, 1000L));
                                    }
                                    interfaceC1702406epHm1.LIZ(new AObjectS296S0100000_3(c1686506cG, 16));
                                }
                                c1686506cG.o.setOnClickListener(new AObjectS296S0100000_3(c1686506cG, 13));
                            }
                        } else {
                            c1686506cG.n.setText(user2.getRemarkNameOrNickname());
                        }
                        if (C1781506ra.LIZ.getValue().booleanValue()) {
                            FollowUtil.LIZJ(user2, "MicRoomAnchorInfoWidget", c1686506cG.c, true, new AObjectS183S0200000_3(c1686506cG, user2, 6));
                        } else {
                            if (C1689906co.LIZ().booleanValue()) {
                                C1687606cR.LIZ(c1686506cG.dataCenter).Yk1(user2.isFollowing());
                            }
                            if (user2.isFollowing()) {
                                c1686506cG.i.setVisibility(8);
                                Room room4 = c1686506cG.c;
                                if (room4 != null && (officialChannelInfo2 = room4.officialChannelInfo) != null && officialChannelInfo2.backupRoomId != room4.getId()) {
                                    c1686506cG.k.setVisibility(0);
                                }
                                c1686506cG.Ig((int) UIUtils.dip2Px(c1686506cG.getContext(), 12.0f));
                            }
                            if (UserIdCompat.CC.compareEqual(((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).getCurrentUserIdStr(), user2.getIdStr())) {
                                c1686506cG.i.setVisibility(8);
                            }
                        }
                    }
                }
                WeakHandler weakHandler = new WeakHandler(c1686506cG.context.getMainLooper(), c1686506cG);
                QmiHandler.setName2(weakHandler, "MicRoomAnchorInfoWidget_prepareViewOnLoad_mWeakHandler");
                c1686506cG.q = weakHandler;
                LIZIZ(true);
            }

            {
                super("mic_anchor_widget_load");
            }
        };
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter2 = this.dataCenter;
        long id = this.c.getId();
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(id, dataCenter2);
        if (roomContextLIZ != null) {
            roomContextLIZ.qn1().LIZ(new AObjectS296S0100000_3(this, 12));
        }
    }
}
