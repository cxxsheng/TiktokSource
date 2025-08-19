package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04EG, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04EG extends RelativeLayout {
    public final Boolean a;
    public Map<Integer, View> b;
    public final List<Function1<Float, Unit>> c;

    public final String getText() {
        return ((DmtTextView) LIZ(R.id.title)).getText().toString();
    }

    public final String getUseCount() {
        CharSequence text;
        View viewLIZ = LIZ(R.id._3ak_res_0x7f0abe70);
        if (viewLIZ != null) {
            text = ((DmtTextView) viewLIZ).getText();
        } else {
            text = null;
        }
        return String.valueOf(text);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        LIZ(R.id._0n2_res_0x7f0aad9a).setBackgroundColor(i);
    }

    public final void setText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ((TextView) LIZ(R.id.title)).setText(value);
    }

    public final void setUseCount(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        View viewLIZ = LIZ(R.id._3ak_res_0x7f0abe70);
        if (viewLIZ != null) {
            ((TextView) viewLIZ).setText(value);
        }
    }

    public final View LIZ(int i) {
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.b.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.b.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.too2.com.v.TitleBarLayout", "com_ss_android_ugc_aweme_tools_detail_common_view_TitleBarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        if (Intrinsics.areEqual(this.a, Boolean.TRUE)) {
            float f2 = f * f * f;
            ((DmtTextView) LIZ(R.id.title)).setAlpha(f2);
            LIZ(R.id.ibs).setAlpha(f2);
            LIZ(R.id.x1q).setAlpha(f2);
            return;
        }
        LIZ(R.id._0n2_res_0x7f0aad9a).setAlpha(f);
        ((DmtTextView) LIZ(R.id.title)).setAlpha(f * f * f);
        if (LIZ(R.id.muf).isEnabled()) {
            LIZ(R.id.muf).setAlpha(1 - f);
            if (LIZ(R.id.muf).getAlpha() < 1.0E-6f) {
                ((ImageView) LIZ(R.id.muf)).setVisibility(8);
            } else {
                ((ImageView) LIZ(R.id.muf)).setVisibility(0);
            }
        }
        Iterator<Function1<Float, Unit>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().invoke(Float.valueOf(f));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new View.OnClickListener() { // from class: X.04dt
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1187004dt.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1187004dt viewOnClickListenerC1187004dt, View view) {
                String simpleName;
                viewOnClickListenerC1187004dt.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1187004dt.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.too2.com.v.TitleBarLayout$setAlpha$2", "com_ss_android_ugc_aweme_tools_detail_common_view_TitleBarLayout$setAlpha$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C04EG(Context context, Boolean bool, int i) throws Throwable {
        super(context, null, 0);
        bool = (i & 8) != 0 ? Boolean.FALSE : bool;
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = bool;
        this.b = new LinkedHashMap();
        this.c = new ArrayList();
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3754, this, true);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3753, this, true);
        }
        View viewLIZ = LIZ(R.id.back_btn);
        viewLIZ.setEnabled(false);
        viewLIZ.setVisibility(8);
        View viewLIZ2 = LIZ(R.id.x1q);
        viewLIZ2.setEnabled(false);
        viewLIZ2.setVisibility(8);
        View viewLIZ3 = LIZ(R.id.ibs);
        viewLIZ3.setEnabled(false);
        viewLIZ3.setVisibility(8);
        View viewLIZ4 = LIZ(R.id.muf);
        viewLIZ4.setEnabled(false);
        viewLIZ4.setVisibility(8);
    }
}
