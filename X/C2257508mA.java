package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IErrorView;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08mA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2257508mA extends LinearLayout implements IErrorView {
    public Map<Integer, View> a;

    @Override // com.bytedance.ies.bullet.service.base.IErrorView
    public final void hide() {
        setVisibility(8);
    }

    @Override // com.bytedance.ies.bullet.service.base.IErrorView
    public final void show() {
        setVisibility(0);
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.vie3.BulletPopupErrorView", "com_ss_android_ugc_aweme_bullet_views_BulletPopupErrorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2257508mA(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d05cf, this);
        DmtStatusView dmtStatusView = (DmtStatusView) LIZ(R.id.csp);
        if (dmtStatusView != null) {
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
            builder.title(R.string.__res_0x7f110ea2);
            builder.desc(R.string.__res_0x7f110ea1);
            DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
            DmtDefaultView dmtDefaultView = new DmtDefaultView(context, null);
            dmtDefaultView.setStatus(dmtDefaultStatusBuild);
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
            builderCreateDefaultBuilder.setErrorView(dmtDefaultView);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            dmtStatusView.showError(false);
        }
        if (TiktokSkinHelper.isNightMode()) {
            DmtStatusView dmtStatusView2 = (DmtStatusView) LIZ(R.id.csp);
            if (dmtStatusView2 != null) {
                dmtStatusView2.setForceDarkTheme(Boolean.TRUE);
            }
            setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse));
            return;
        }
        DmtStatusView dmtStatusView3 = (DmtStatusView) LIZ(R.id.csp);
        if (dmtStatusView3 != null) {
            dmtStatusView3.setForceLightTheme(Boolean.TRUE);
        }
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060005));
    }

    @Override // com.bytedance.ies.bullet.service.base.IErrorView
    public final View getView(Function0<Unit> function0, Function0<Unit> function02) {
        View viewLIZ = LIZ(R.id.cso);
        if (viewLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new ACListenerS40S0100000_2(function0, 4572));
        }
        return this;
    }
}
