package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oK3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1472880oK3 extends ConstraintLayout {
    public ImageView a;
    public TextView b;
    public TextView c;

    public abstract int getLayoutId();

    public final void D1() {
        setVisibility(8);
    }

    public final void E1(String errorTips) {
        Intrinsics.checkNotNullParameter(errorTips, "errorTips");
        C1472960oKB c1472960oKB = new C1472960oKB();
        c1472960oKB.LIZ = true;
        c1472960oKB.LIZIZ = R.drawable.__res_0x7f086f17;
        c1472960oKB.LIZJ = true;
        c1472960oKB.LIZLLL = errorTips;
        H1(c1472960oKB.LIZ());
    }

    public final void I1(View.OnClickListener onClickListener) {
        C1472960oKB c1472960oKB = new C1472960oKB();
        c1472960oKB.LIZ = true;
        c1472960oKB.LIZIZ = R.drawable.__res_0x7f086f1f;
        c1472960oKB.LIZJ = true;
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a65f);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        c1472960oKB.LIZLLL = strLJJIII;
        c1472960oKB.LJ = true;
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a660);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        c1472960oKB.LJFF = strLJJIII2;
        c1472960oKB.LJI = onClickListener;
        H1(c1472960oKB.LIZ());
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.cho1.v.er.AbsOpenPlatformErrorView", "com_bytedance_android_live_openplatform_impl_miniappanchor_choose_view_error_AbsOpenPlatformErrorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void H1(C1472980oKD errorViewConfig) {
        Intrinsics.checkNotNullParameter(errorViewConfig, "errorViewConfig");
        setVisibility(0);
        if (errorViewConfig.LIZ) {
            ImageView imageView = this.a;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            ImageView imageView2 = this.a;
            if (imageView2 != null) {
                imageView2.setImageResource(errorViewConfig.LIZIZ);
            }
        } else {
            ImageView imageView3 = this.a;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
        }
        if (errorViewConfig.LIZJ) {
            TextView textView = this.b;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = this.b;
            if (textView2 != null) {
                textView2.setText(errorViewConfig.LIZLLL);
            }
        } else {
            TextView textView3 = this.b;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
        }
        if (errorViewConfig.LJ) {
            TextView textView4 = this.c;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            TextView textView5 = this.c;
            if (textView5 != null) {
                textView5.setText(errorViewConfig.LJFF);
            }
            TextView textView6 = this.c;
            if (textView6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, errorViewConfig.LJI);
                return;
            }
            return;
        }
        TextView textView7 = this.c;
        if (textView7 == null) {
            return;
        }
        textView7.setVisibility(8);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC1472880oK3(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1472880oK3(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(getLayoutId(), this);
        this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hvo);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hv4);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hvd);
        setVisibility(8);
    }
}
