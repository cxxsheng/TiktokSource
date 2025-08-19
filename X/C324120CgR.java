package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CgR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C324120CgR extends LinearLayout {
    public final Lazy a;

    private final View getSpaceView() {
        return (View) this.a.getValue();
    }

    public final void LIZ(boolean z) {
        int i;
        View spaceView = getSpaceView();
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        spaceView.setVisibility(i);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sl.ele.ov.SpecificationTitleView", "com_bytedance_android_shopping_slice_elements_overlay_SpecificationTitleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C324120CgR(final Context context, String str, SlcDisplayMetrics metrics) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        TextView textView = new TextView(context);
        TextView textView2 = new TextView(context);
        this.a = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.bytedance.android.shopping.slice.elements.overlay.SpecificationTitleView$spaceView$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ View invoke() {
                return new View(context);
            }
        });
        View spaceView = getSpaceView();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        gradientDrawable.setColors(new int[]{C333640Cvn.LIZIZ(R.color.__res_0x7f061d0d), -1});
        spaceView.setBackground(gradientDrawable);
        spaceView.setVisibility(4);
        addView(spaceView, new LinearLayout.LayoutParams(SlcDimensExtensionsKt.slcDp((Number) 24, metrics), -1));
        textView.setBackgroundColor(-1);
        textView.setText(str);
        textView.setGravity(16);
        textView.setTextColor(C333640Cvn.LIZIZ(R.color.__res_0x7f061a18));
        textView.setTextSize(2, 12.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        layoutParams.gravity = 16;
        addView(textView, layoutParams);
        textView.setMaxWidth(SlcDimensExtensionsKt.slcDp((Number) 180, metrics));
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine(true);
        textView2.setText(C333640Cvn.LIZJ(R.string.__res_0x7f118262));
        textView2.setBackgroundColor(-1);
        textView2.setGravity(16);
        textView2.setTextColor(C333640Cvn.LIZIZ(R.color.__res_0x7f061a18));
        textView2.setTextSize(2, 12.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -1);
        layoutParams2.gravity = 16;
        addView(textView2, layoutParams2);
    }
}
