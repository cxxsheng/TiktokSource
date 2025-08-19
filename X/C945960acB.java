package X;

import Y.ACListenerS35S0200000_22;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.Appointment;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileSkin;
import com.bytedance.android.live.profile.p008enum.TrackArea;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateUtil;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateViewInfo;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedList;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0acB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C945960acB extends FrameLayout implements InterfaceC953320ao3<C951280akl>, InterfaceC1407340mcL {
    public final TextView a;
    public final TextView b;
    public final ImageView c;
    public boolean d;
    public String e;
    public String f;
    public String g;
    public InterfaceC954850aqW h;
    public boolean i;
    public long j;
    public IRoom k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final String f2748m;
    public final long n;
    public final long o;
    public final long p;
    public final String q;
    public final String r;
    public final String s;

    /* renamed from: t, reason: collision with root package name */
    public final LinkedList<NewProfileUser> f2749t;

    public final long getDEFAULT_PUSH_STATUS() {
        return 0L;
    }

    public final long getALL_PUSH_STATUS() {
        return this.n;
    }

    public final boolean getCanClick() {
        return this.d;
    }

    public final String getComponentViewName() {
        return this.l;
    }

    public final boolean getCurSubscribeStatus() {
        return this.i;
    }

    public final String getENTER_FROM_LONG_PRESS() {
        return this.s;
    }

    public final String getENTER_FROM_OTHERS_HOMEPAGE() {
        return this.r;
    }

    public final String getENTER_FROM_SETTING() {
        return this.q;
    }

    public final String getEVENT_PAGE() {
        return this.f2748m;
    }

    public final String getEnterFromMerge() {
        return this.e;
    }

    public final IRoom getLiveRoom() {
        return this.k;
    }

    public final String getLiveType() {
        return this.g;
    }

    public final long getNO_PUSH_STATUS() {
        return this.p;
    }

    public final long getPERSONALISE_PUSH_STATUS() {
        return this.o;
    }

    public final InterfaceC954850aqW getProfileContext() {
        return this.h;
    }

    public final TextView getPushActionView() {
        return this.b;
    }

    public final TextView getPushDescView() {
        return this.a;
    }

    public final ImageView getPushImageView() {
        return this.c;
    }

    public final long getPushStatus() {
        return this.j;
    }

    public final String getRequestId() {
        return this.f;
    }

    public final LinkedList<NewProfileUser> getUgDialogDataList() {
        return this.f2749t;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        IMiddlewareLiveService iMiddlewareLiveService = (IMiddlewareLiveService) ServiceManager.getService(IMiddlewareLiveService.class);
        if (iMiddlewareLiveService != null) {
            iMiddlewareLiveService.unRegisterUgDialog(this);
        }
    }

    public final void setCanClick(boolean z) {
        this.d = z;
    }

    public final void setCurSubscribeStatus(boolean z) {
        this.i = z;
    }

    public final void setLiveRoom(IRoom iRoom) {
        this.k = iRoom;
    }

    public final void setProfileContext(InterfaceC954850aqW interfaceC954850aqW) {
        this.h = interfaceC954850aqW;
    }

    public final void setPushStatus(long j) {
        this.j = j;
    }

    public final void setEnterFromMerge(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.e = str;
    }

    public final void setLiveType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.g = str;
    }

    public final void setRequestId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f = str;
    }

    @Override // X.InterfaceC953320ao3
    public final void LJI(C951280akl data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!this.d) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
            setClickable(false);
        }
    }

    @Override // X.InterfaceC1407340mcL
    public final void LE(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        if (this.f2749t.isEmpty()) {
            return;
        }
        while (!this.f2749t.isEmpty()) {
            NewProfileUser newProfileUserPop = this.f2749t.pop();
            if (zBooleanValue) {
                Intrinsics.checkNotNull(newProfileUserPop);
                LJ(newProfileUserPop, false);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.v.ProfilePushView", "com_bytedance_android_live_profile_ui_component_view_ProfilePushView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJII(long j) {
        if (j == this.n) {
            setVisibility(0);
            this.b.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a311));
            this.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061ecc));
        } else {
            if (j != this.p && j != this.o) {
                setVisibility(8);
                return;
            }
            setVisibility(0);
            this.b.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a310));
            this.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0620b5));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C945960acB(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = true;
        this.e = "";
        this.f = "";
        this.g = "";
        this.l = "live_profile_push";
        this.f2748m = "profile_card";
        this.n = 1L;
        this.o = 2L;
        this.p = 3L;
        this.q = "setting";
        this.r = "others_homepage";
        this.s = "long_press";
        this.f2749t = new LinkedList<>();
        if (ProfilePreInflateUtil.LIZ()) {
            ProfilePreInflateViewInfo profilePreInflateViewInfo = ProfilePreInflateViewInfo.TTLIVE_PROFILE_TEXT_INFO;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            ProfilePreInflateUtil.LIZJ(profilePreInflateViewInfo, context, layoutInflaterFrom, this, true);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4064, this, true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1og_res_0x7f0ab409);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1oe_res_0x7f0ab407);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r6v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }

    public final Map<String, String> LIZLLL(NewProfileUser newProfileUser) {
        String requestId;
        String str;
        InterfaceC955840as7 room;
        Pair[] pairArr = new Pair[9];
        pairArr[0] = TuplesKt.to("room_id", String.valueOf(newProfileUser.getLiveRoomId()));
        pairArr[1] = TuplesKt.to("author_id", newProfileUser.baseProfileInfo.getIdStr());
        pairArr[2] = TuplesKt.to("enter_method", "profile_card");
        pairArr[3] = TuplesKt.to("enter_from_merge", this.e);
        InterfaceC954850aqW interfaceC954850aqW = this.h;
        if (interfaceC954850aqW == null || (room = interfaceC954850aqW.getRoom()) == null || (requestId = room.getRequestId()) == null) {
            requestId = "";
        }
        pairArr[4] = TuplesKt.to("request_id", requestId);
        pairArr[5] = TuplesKt.to("action_type", "click");
        pairArr[6] = TuplesKt.to("anchor_id", newProfileUser.baseProfileInfo.getIdStr());
        pairArr[7] = TuplesKt.to("event_page", this.f2748m);
        if (!this.i) {
            str = "set";
        } else {
            str = "not_set";
        }
        pairArr[8] = TuplesKt.to("status", str);
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    @Override // X.InterfaceC953320ao3
    public final void LIZ(C951280akl data, NewProfileUser user) {
        ProfileCustomSkin profileCustomSkin;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(user, "user");
        ProfileSkin profileSkin = user.mProfileSkin;
        if (profileSkin != null && (profileCustomSkin = profileSkin.skin) != null) {
            C953670aoc.LJ(this.a, profileCustomSkin.signatureColor);
        }
    }

    @Override // X.InterfaceC953320ao3
    public final void LJFF(C951280akl data, ProfileSkin skin) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(skin, "skin");
        ProfileCustomSkin profileCustomSkin = skin.skin;
        if (profileCustomSkin != null) {
            C953670aoc.LJ(this.a, profileCustomSkin.signatureColor);
        }
    }

    public final void LJ(final NewProfileUser user, boolean z) {
        long notificationOppositeValue;
        Intrinsics.checkNotNullParameter(user, "user");
        IMiddlewareLiveService iMiddlewareLiveService = (IMiddlewareLiveService) ServiceManager.getService(IMiddlewareLiveService.class);
        if (iMiddlewareLiveService != null) {
            Context context = getContext();
            String idStr = user.baseProfileInfo.getIdStr();
            IMiddlewareLiveService iMiddlewareLiveService2 = (IMiddlewareLiveService) ServiceManager.getService(IMiddlewareLiveService.class);
            if (iMiddlewareLiveService2 != null) {
                notificationOppositeValue = iMiddlewareLiveService2.getNotificationOppositeValue(this.j);
            } else {
                notificationOppositeValue = this.n;
            }
            iMiddlewareLiveService.notificationSettingModify(context, idStr, notificationOppositeValue, this.r, new InterfaceC944200aZL() { // from class: X.0acC
                @Override // X.InterfaceC944200aZL
                public final void onFailure() {
                }

                @Override // X.InterfaceC944200aZL
                public final void onSuccess(String anchorId, long j) {
                    boolean z2;
                    NewProfileUser newProfileUserI;
                    Appointment appointment;
                    Intrinsics.checkNotNullParameter(anchorId, "anchorId");
                    this.LIZ.setPushStatus(j);
                    C945960acB c945960acB = this.LIZ;
                    if (j == c945960acB.n) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    c945960acB.setCurSubscribeStatus(z2);
                    C945960acB c945960acB2 = this.LIZ;
                    c945960acB2.LJII(c945960acB2.getPushStatus());
                    InterfaceC954850aqW profileContext = this.LIZ.getProfileContext();
                    if (profileContext != null && (newProfileUserI = profileContext.I()) != null && (appointment = newProfileUserI.appointment) != null) {
                        appointment.PushStates = this.LIZ.getPushStatus();
                    }
                    C945960acB c945960acB3 = this.LIZ;
                    NewProfileUser newProfileUser = user;
                    boolean curSubscribeStatus = c945960acB3.getCurSubscribeStatus();
                    Map<String, String> mapLIZLLL = c945960acB3.LIZLLL(newProfileUser);
                    if (curSubscribeStatus) {
                        mapLIZLLL.put("click_type", "watch");
                    } else {
                        mapLIZLLL.put("click_type", "cancel");
                    }
                    mapLIZLLL.put("event_author_name", newProfileUser.getDisplayName());
                    mapLIZLLL.put("event_author_id", newProfileUser.baseProfileInfo.getIdStr());
                    MiddlewareLiveLogger.inst().sendLog("livesdk_watch_express_click", mapLIZLLL, new Object[0]);
                }
            }, z);
        }
    }

    @Override // X.InterfaceC953320ao3
    public final void LIZIZ(C951280akl c951280akl, NewProfileUser user) {
        boolean z;
        C951280akl data = c951280akl;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(user, "user");
        data.getClass();
        this.c.setBackground(null);
        this.c.setImageResource(R.drawable.__res_0x7f086b09);
        ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
        layoutParams.width = C1621630sBy.LIZJ(12.0f);
        layoutParams.height = C1621630sBy.LIZJ(12.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, layoutParams);
        this.a.setText(data.LIZIZ);
        Appointment appointment = user.appointment;
        if (appointment != null) {
            long j = appointment.PushStates;
            this.j = j;
            if (j == this.n) {
                z = true;
            } else {
                z = false;
            }
            this.i = z;
        }
        LJII(this.j);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new ACListenerS35S0200000_22(this, user, 8));
    }

    @Override // X.InterfaceC953320ao3
    public final void LIZJ(C951280akl data, NewProfileUser user, InterfaceC945950acA logUseCase) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(logUseCase, "logUseCase");
        IMiddlewareLiveService iMiddlewareLiveService = (IMiddlewareLiveService) ServiceManager.getService(IMiddlewareLiveService.class);
        if (iMiddlewareLiveService != null) {
            iMiddlewareLiveService.registerUgDialog(this);
        }
        logUseCase.bi(TrackArea.BottomOperatingArea, this.l);
        Map<String, String> mapLIZLLL = LIZLLL(user);
        mapLIZLLL.put("event_author_name", user.getDisplayName());
        mapLIZLLL.put("event_author_id", user.baseProfileInfo.getIdStr());
        MiddlewareLiveLogger.inst().sendLog("livesdk_watch_express_show", mapLIZLLL, new Object[0]);
    }
}
