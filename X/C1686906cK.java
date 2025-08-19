package X;

import O.O;
import Y.ACListenerS17S0200000_3;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS174S0000000_3;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS296S0100000_3;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.AuthenticationInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.FitTextView;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.room.IMiddlewareMicRoomService;
import com.bytedance.android.live.room.api.follow.FollowUtil;
import com.bytedance.android.live.rowcontract.RowRecyclableWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.ui.RoomTimer;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.common.MarqueeTextView;
import com.bytedance.android.livesdk.common.MinMaxWidthLinearLayout;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindowManager;
import com.bytedance.android.livesdk.microom.enhance.MicRoomRowOneFollowEnhance;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;

/* renamed from: X.06cK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1686906cK extends RowRecyclableWidget implements Observer<KVData>, WeakHandler.IHandler {
    public static final /* synthetic */ int v = 0;
    public Room b;
    public boolean c;
    public View d;
    public View e;
    public View f;
    public VHeadView g;
    public TextView h;
    public TextView i;
    public View j;
    public LinearLayout k;
    public FragmentActivity l;

    /* renamed from: m, reason: collision with root package name */
    public WeakHandler f1209m;
    public String n;
    public MinMaxWidthLinearLayout o;
    public MarqueeTextView p;
    public HSImageView q;
    public final CompositeDisposable a = new CompositeDisposable();
    public final MicRoomRowOneFollowEnhance r = new MicRoomRowOneFollowEnhance();
    public final int s = C1687206cN.LIZ.getValue().LIZ();

    /* renamed from: t, reason: collision with root package name */
    public boolean f1210t = false;
    public final C1687006cL u = new RoomTimer.Listener() { // from class: X.06cL
        @Override // com.bytedance.android.livesdk.chatroom.ui.RoomTimer.Listener
        public final String getTag() {
            return "MicRoomChannelInfoWidget";
        }

        @Override // com.bytedance.android.livesdk.chatroom.ui.RoomTimer.Listener
        public final boolean onTick(long j, long j2, int i) {
            C04YG c04yg = RoomContext.R9;
            C1686906cK c1686906cK = this.LIZ;
            DataCenter dataCenter = c1686906cK.dataCenter;
            long id = c1686906cK.b.getId();
            c04yg.getClass();
            RoomContext roomContextLIZ = C04YG.LIZ(id, dataCenter);
            MarqueeTextView marqueeTextView = this.LIZ.p;
            if (marqueeTextView != null) {
                long j3 = j * j2;
                if (j3 >= PageSessionHandleDelay.DEFAULT && i == 0) {
                    marqueeTextView.startMarqueeIfNeed(new AObjectS296S0100000_3(roomContextLIZ, 14));
                    return true;
                }
                if (j3 >= 103000 && i == 1) {
                    marqueeTextView.startMarqueeIfNeed(new AObjectS296S0100000_3(roomContextLIZ, 15));
                    return true;
                }
                return false;
            }
            return false;
        }
    };

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3f5f;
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

    public final void Jg() {
        User user;
        OfficialChannelInfo officialChannelInfo = this.b.officialChannelInfo;
        if (officialChannelInfo != null && (user = officialChannelInfo.channelUser) != null) {
            UserProfileEvent userProfileEvent = new UserProfileEvent(user.getIdStr());
            userProfileEvent.mSource = "anchor_profile";
            if (user.getBorder() != null && user.getBorder().LIZIZ() != null) {
                userProfileEvent.wearId = user.getBorder().LIZIZ();
            }
            userProfileEvent.setClickUserPosition("live_open_top_left_anchor");
            userProfileEvent.setReportType("data_card_anchor");
            userProfileEvent.setExtraFollowParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.PROFILE_USER_INFO));
            RxBus.LIZJ().LIZ(userProfileEvent);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        RoomTimer value;
        this.a.clear();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        WeakHandler weakHandler = this.f1209m;
        if (weakHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(weakHandler, null);
        }
        MarqueeTextView marqueeTextView = this.p;
        if (marqueeTextView != null) {
            marqueeTextView.cancelAnimation();
        }
        RoomContext roomContextXo1 = RoomContext.xo1(this.dataCenter);
        if (roomContextXo1 != null && (value = roomContextXo1.Hm1().getValue()) != null) {
            value.removeListener(this.u);
        }
        try {
            VHeadView vHeadView = this.g;
            if (vHeadView != null) {
                vHeadView.setImageDrawable(null);
                this.g.setBackgroundDrawable(null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.mic1.mic5", "ounl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void Ig(boolean z) {
        int i;
        View view = this.j;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        UIUtils.setViewVisibility(view, i);
        if (C1689906co.LIZ().booleanValue()) {
            PropertyOwner<C1687406cP> propertyOwner = C1687606cR.LIZ(this.dataCenter).a;
            C1687406cP c1687406cP = propertyOwner.c;
            propertyOwner.LIZJ(new C1687406cP(z, c1687406cP.LIZIZ, c1687406cP.LIZJ));
        }
        if (new SSettingKey<Boolean>() { // from class: X.06cM
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            this.b.officialChannelInfo.channelUser.setFollowStatus(z ? 1 : 0);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (isViewValid() && kVData != null && !TextUtils.isEmpty(kVData.getKey())) {
            String key = kVData.getKey();
            key.getClass();
            int i = 8;
            if (!key.equals("data_keyboard_status_douyin")) {
                if (key.equals("data_keyboard_status")) {
                    boolean zBooleanValue = ((Boolean) kVData.getData()).booleanValue();
                    View view = this.d;
                    if (!zBooleanValue) {
                        i = 0;
                    }
                    view.setVisibility(i);
                    return;
                }
                return;
            }
            boolean zBooleanValue2 = ((Boolean) kVData.getData()).booleanValue();
            ViewGroup viewGroup = this.containerView;
            if (!zBooleanValue2) {
                i = 0;
            }
            UIUtils.setViewVisibility(viewGroup, i);
            notifyWidgetEnableState(!zBooleanValue2);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object... objArr) {
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.amf);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.amf);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.name_layout);
        this.g = (VHeadView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.kjk);
        this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.dcg);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jbj);
        this.k = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.jc_);
        if (C1688206cX.LIZ()) {
            this.o = (MinMaxWidthLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.r5x);
            this.p = (MarqueeTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.r94);
            this.q = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.r4o);
            if (this.o != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.user_name);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
                this.o.setVisibility(0);
                this.o.setMinWidth((int) UIUtils.dip2Px(getContext(), 48.0f));
            }
            MarqueeTextView marqueeTextView = this.p;
            if (marqueeTextView != null) {
                marqueeTextView.setMaxWidth((int) UIUtils.dip2Px(getContext(), 72.0f));
            }
        } else {
            this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.user_name);
            if (UIUtils.getScreenWidth(this.context) < 500) {
                this.h.setMaxWidth(100);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, new ACListenerS41S0100000_3(this, 208));
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object... objArr) {
        View view;
        OfficialChannelInfo officialChannelInfo;
        User user;
        String string;
        AuthenticationInfo authenticationInfo;
        AuthenticationInfo authenticationInfo2;
        HSImageView hSImageView;
        IMiddlewareMicRoomService iMiddlewareMicRoomService;
        TextView textView;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            this.n = (String) dataCenter.get("log_enter_live_source", "");
        }
        this.b = (Room) this.dataCenter.get("data_room");
        boolean zBooleanValue = ((Boolean) this.dataCenter.get("data_is_anchor")).booleanValue();
        this.c = zBooleanValue;
        this.l = (FragmentActivity) this.context;
        if (zBooleanValue) {
            int iDip2Px = (int) UIUtils.dip2Px(getContext(), 6.0f);
            ViewGroup.LayoutParams layoutParams = this.f.getLayoutParams();
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                ((LinearLayout.LayoutParams) layoutParams).rightMargin = iDip2Px;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f, layoutParams);
            }
            int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 12.0f);
            ViewGroup.LayoutParams layoutParams2 = this.f.getLayoutParams();
            if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                ((LinearLayout.LayoutParams) layoutParams2).rightMargin = iDip2Px2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f, layoutParams2);
            }
        }
        if (!this.c) {
            OfficialChannelInfo officialChannelInfo2 = this.b.officialChannelInfo;
            if (officialChannelInfo2 != null && officialChannelInfo2.channelUser != null) {
                if (C1694206dV.LIZ() && (iMiddlewareMicRoomService = (IMiddlewareMicRoomService) ServiceManager.getService(IMicRoomService.class)) != null && iMiddlewareMicRoomService.isMicRoom(this.b) && (textView = this.h) != null) {
                    ViewGroup.LayoutParams layoutParams3 = textView.getLayoutParams();
                    if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                        ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin = C1621630sBy.LIZJ(1.0f);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.h, layoutParams3);
                    }
                }
            } else {
                return;
            }
        }
        if (isViewValid() && (officialChannelInfo = this.b.officialChannelInfo) != null && (user = officialChannelInfo.channelUser) != null) {
            if (user.getAvatarThumb() == null) {
                string = "";
            } else {
                string = user.getAvatarThumb().toString();
            }
            ALogger.e("updateUserInfo", O.C("{\"uri\":\"", string, "\",\"anchor_id\":\"", user.getIdStr(), "\",\"name\":\"", user.getNickName(), "\"}"));
            this.g.setVAble(false);
            if (C1689906co.LIZ().booleanValue()) {
                IMiddlewareUserCenter iMiddlewareUserCenter = (IMiddlewareUserCenter) this.dataCenter.get("data_user_center");
                if (iMiddlewareUserCenter != null) {
                    this.a.add(iMiddlewareUserCenter.followStateChanged(user.getIdStr()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3(this, 535), new AConsumerS174S0000000_3(26)));
                }
                if (C1781506ra.LIZ.getValue().booleanValue()) {
                    FollowUtil.LIZJ(user, "MicRoomChannelInfoWidget", this.b, true, new AObjectS296S0100000_3(this, 19));
                } else {
                    Ig(user.isFollowing());
                }
                View view2 = this.j;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS17S0200000_3(this, user, 46));
                }
            } else {
                Ig(true);
            }
            LiveImageUtils.LJIJJLI(this.g, user.getAvatarThumb(), R.drawable.__res_0x7f086941);
            if (officialChannelInfo.channelIntroduction != null) {
                UIUtils.setViewVisibility(this.i, 0);
                this.i.setText(officialChannelInfo.channelIntroduction);
            }
            if (C1688206cX.LIZ()) {
                C04YG c04yg = RoomContext.R9;
                RoomContext roomContextLIZ = C04YG.LIZ(this.b.getId(), this.dataCenter);
                if (roomContextLIZ != null && this.p != null) {
                    if (roomContextLIZ.Ln1().getValue().booleanValue()) {
                        this.p.setTextWithEllipsis(user.getRemarkNameOrNickname());
                    } else {
                        this.p.setTextWithFading(user.getRemarkNameOrNickname());
                    }
                    this.p.setOnClickListener(new AObjectS296S0100000_3(this, 20));
                    RoomContext roomContextLIZ2 = C04YG.LIZ(this.b.getId(), this.dataCenter);
                    if (roomContextLIZ2 != null) {
                        InterfaceC1702406ep<RoomTimer> interfaceC1702406epHm1 = roomContextLIZ2.Hm1();
                        if (!interfaceC1702406epHm1.hasValue()) {
                            interfaceC1702406epHm1.LIZLLL(new RoomTimer(111L, 1000L));
                        }
                        interfaceC1702406epHm1.LIZ(new AObjectS296S0100000_3(this, 11));
                    }
                    if (user.isEnterpriseVerify() && (authenticationInfo2 = user.mAuthenticationInfo) != null && authenticationInfo2.authenticationBadge != null && (hSImageView = this.q) != null) {
                        hSImageView.setVisibility(0);
                        ImageLoader.LJFF(this.q, user.mAuthenticationInfo.authenticationBadge);
                    }
                }
            } else {
                this.h.setText(officialChannelInfo.channelName);
                if (user.isEnterpriseVerify() && (authenticationInfo = user.mAuthenticationInfo) != null) {
                    this.a.add(LiveImageUtils.LJIIJ(authenticationInfo.authenticationBadge).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3(this, 536), new AConsumerS174S0000000_3(23)));
                }
            }
        }
        WeakHandler weakHandler = new WeakHandler(this.context.getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "MicRoomChannelInfoWidget_onLoad_mWeakHandler");
        this.f1209m = weakHandler;
        DataCenter dataCenter2 = this.dataCenter;
        dataCenter2.observeForever("data_anchor_ticket_count", this);
        dataCenter2.observeForever("data_current_room_ticket_count", this);
        dataCenter2.observeForever("data_login_event", this);
        dataCenter2.observe("data_member_message", this);
        dataCenter2.observeForever("data_keyboard_status", this);
        dataCenter2.observeForever("data_keyboard_status_douyin", this);
        dataCenter2.observe("data_user_in_room", this);
        dataCenter2.observe("cmd_dismiss_dialog_end", this);
        dataCenter2.observe("data_xt_followed_change", this);
        dataCenter2.observe("cmd_wanna_follow_anchor", this);
        if (C1689906co.LIZ().booleanValue()) {
            this.r.LIZ(this.contentView, C1687606cR.LIZ(this.dataCenter), this.a);
        }
        int i = this.s;
        if (i != 0) {
            if (i == 1) {
                this.j.setBackgroundResource(R.drawable.__res_0x7f086306);
                return;
            }
            if (i == 2) {
                this.j.setBackgroundResource(R.drawable.__res_0x7f086307);
                View view3 = this.j;
                if (view3 == null || !(view3 instanceof FitTextView)) {
                    return;
                }
                ((TextView) view3).setTextColor(ViewCompat.MEASURED_STATE_MASK);
                return;
            }
            if (i != 3 || (view = this.j) == null || !(view instanceof FitTextView)) {
                return;
            }
            view.setBackgroundResource(R.drawable.__res_0x7f08729f);
            ((TextView) this.j).setText("");
            View view4 = this.j;
            ViewGroup.LayoutParams layoutParams4 = view4.getLayoutParams();
            layoutParams4.width = (int) C1621630sBy.LIZIZ(28);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams4);
            this.k.setBackgroundResource(R.drawable.__res_0x7f08638e);
        }
    }
}
