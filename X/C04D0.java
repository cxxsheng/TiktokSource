package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.04D0, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04D0 extends LinearLayout {
    public final View.OnClickListener a;
    public ImageView b;
    public DmtTextView c;
    public DmtTextView d;
    public View e;

    public final View.OnClickListener getMOnClickListener() {
        return this.a;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.sta12.VisualSearchStatusView", "com_ss_android_ugc_aweme_search_vision_result_status_VisualSearchStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C04D0(Context context, Boolean bool, View.OnClickListener onClickListener) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = onClickListener;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d322f, this, true);
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hvo);
        this.c = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_title);
        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_desc);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bl9);
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            C1214150hak.LJIIIIZZ(this.b, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 110, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            ImageView imageView = this.b;
            if (imageView != null) {
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                imageView.setImageDrawable(ThemeHelperKt.getLightDrawable(context2, R.drawable.__res_0x7f08186d));
            }
            DmtTextView dmtTextView = this.c;
            if (dmtTextView != null) {
                dmtTextView.setText(R.string.__res_0x7f117874);
            }
            DmtTextView dmtTextView2 = this.d;
            if (dmtTextView2 != null) {
                ViewExtensionsKt.LJIIIIZZ(dmtTextView2);
            }
            DmtTextView dmtTextView3 = this.d;
            if (dmtTextView3 != null) {
                dmtTextView3.setText(R.string.__res_0x7f117873);
            }
            View view = this.e;
            if (view != null) {
                ViewExtensionsKt.makeGone(view);
                return;
            }
            return;
        }
        C1214150hak.LJIIIIZZ(this.b, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 86, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        ImageView imageView2 = this.b;
        if (imageView2 != null) {
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            imageView2.setImageDrawable(ThemeHelperKt.getLightDrawable(context3, R.drawable.__res_0x7f0816fe));
        }
        DmtTextView dmtTextView4 = this.c;
        if (dmtTextView4 != null) {
            dmtTextView4.setText(R.string.__res_0x7f11786d);
        }
        DmtTextView dmtTextView5 = this.d;
        if (dmtTextView5 != null) {
            ViewExtensionsKt.makeGone(dmtTextView5);
        }
        View view2 = this.e;
        if (view2 != null) {
            ViewExtensionsKt.LJIIIIZZ(view2);
        }
        View view3 = this.e;
        if (view3 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(this, 4568));
    }
}
