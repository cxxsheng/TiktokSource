package X;

import Y.ACListenerS35S0200000_22;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBroadcastConfig;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileSkin;
import com.bytedance.android.live.profile.p008enum.TrackArea;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateUtil;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateViewInfo;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ac9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C945940ac9 extends FrameLayout implements InterfaceC953320ao3<C951280akl> {
    public final TextView a;
    public final TextView b;
    public boolean c;
    public String d;
    public InterfaceC954850aqW e;
    public Disposable f;
    public boolean g;
    public final String h;
    public final LinkedList<NewProfileUser> i;

    public final TextView getAnnounceActionView() {
        return this.b;
    }

    public final TextView getAnnounceDescView() {
        return this.a;
    }

    public final boolean getCanClick() {
        return this.c;
    }

    public final String getComponentViewName() {
        return this.h;
    }

    public final boolean getCurSubscribeStatus() {
        return this.g;
    }

    public final String getEnterFromMerge() {
        return this.d;
    }

    public final Disposable getNetworkDisposable() {
        return this.f;
    }

    public final InterfaceC954850aqW getProfileContext() {
        return this.e;
    }

    public final LinkedList<NewProfileUser> getUgDialogDataList() {
        return this.i;
    }

    public final void setCanClick(boolean z) {
        this.c = z;
    }

    public final void setCurSubscribeStatus(boolean z) {
        this.g = z;
    }

    public final void setNetworkDisposable(Disposable disposable) {
        this.f = disposable;
    }

    public final void setProfileContext(InterfaceC954850aqW interfaceC954850aqW) {
        this.e = interfaceC954850aqW;
    }

    public final void setEnterFromMerge(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.d = str;
    }

    @Override // X.InterfaceC953320ao3
    public final void LJI(C951280akl data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!this.c) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
            setClickable(false);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.v.ProfileAnnounceView", "com_bytedance_android_live_profile_ui_component_view_ProfileAnnounceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C945940ac9(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = true;
        this.d = "";
        this.h = "live_profile_announce";
        this.i = new LinkedList<>();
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
    }

    public final Map<String, String> LIZLLL(NewProfileUser newProfileUser) {
        String str;
        String str2;
        Long appointmentId;
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("enter_method", "profile_card");
        pairArr[1] = TuplesKt.to("enter_from_merge", this.d);
        pairArr[2] = TuplesKt.to("anchor_id", newProfileUser.baseProfileInfo.getIdStr());
        List<Integer> scheduledWeekDays = newProfileUser.anchorLiveConfig.getScheduledWeekDays();
        if (scheduledWeekDays != null && !scheduledWeekDays.isEmpty()) {
            str = "multiple";
        } else {
            str = "single";
        }
        pairArr[3] = TuplesKt.to("announce_type", str);
        if (this.g) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        pairArr[4] = TuplesKt.to("is_able_click", str2);
        IBroadcastConfig iBroadcastConfig = newProfileUser.anchorLiveConfig;
        if (iBroadcastConfig != null) {
            appointmentId = iBroadcastConfig.getAppointmentId();
        } else {
            appointmentId = null;
        }
        pairArr[5] = TuplesKt.to("appointment_id", String.valueOf(appointmentId));
        pairArr[6] = TuplesKt.to("is_anchor", "0");
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    @Override // X.InterfaceC953320ao3
    public final void LIZ(C951280akl c951280akl, NewProfileUser user) {
        ProfileCustomSkin profileCustomSkin;
        C951280akl data = c951280akl;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(user, "user");
        LIZIZ(data, user);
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

    public final void LJII(NewProfileUser newProfileUser, boolean z) {
        String str;
        Map<String, String> mapLIZLLL = LIZLLL(newProfileUser);
        if (z) {
            str = "booking";
        } else {
            str = "cancel";
        }
        mapLIZLLL.put("booking_status", str);
        String displayName = newProfileUser.getDisplayName();
        Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
        mapLIZLLL.put("event_author_name", displayName);
        String idStr = newProfileUser.baseProfileInfo.getIdStr();
        Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
        mapLIZLLL.put("event_author_id", idStr);
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_announce_card_click", mapLIZLLL, new Object[0]);
    }

    @Override // X.InterfaceC953320ao3
    /* renamed from: LJ, reason: merged with bridge method [inline-methods] */
    public final void LIZIZ(C951280akl data, NewProfileUser user) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(user, "user");
        data.getClass();
        TextView textView = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("直播预告：");
        sb.append(user.anchorLiveConfig.getScheduledTimeText());
        textView.setText(StringBuilderCache.release(sb));
        Boolean subscribeStatus = user.anchorLiveConfig.getSubscribeStatus();
        if (subscribeStatus != null) {
            zBooleanValue = subscribeStatus.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.g = zBooleanValue;
        if (zBooleanValue) {
            this.b.setText("已预约");
            this.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061ecc));
        } else {
            this.b.setText("预约");
            this.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0620b5));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new ACListenerS35S0200000_22(this, user, 7));
    }

    @Override // X.InterfaceC953320ao3
    public final void LIZJ(C951280akl data, NewProfileUser user, InterfaceC945950acA logUseCase) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(logUseCase, "logUseCase");
        logUseCase.bi(TrackArea.BottomOperatingArea, this.h);
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_announce_card_show", LIZLLL(user), new Object[0]);
    }
}
