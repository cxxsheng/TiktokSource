package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04AF, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04AF extends FrameLayout {
    public final String a;
    public final String b;
    public int c;
    public final View d;
    public final TextView e;
    public final int f;

    public final int getContainerWidth() {
        return this.c;
    }

    public final int getMinimumProgress() {
        return this.f;
    }

    public final void setContainerWidth(int i) {
        this.c = i;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.sol.v.SoloKtvStartSingBtn", "com_bytedance_android_live_soloktv_view_SoloKtvStartSingBtn_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C04AF(Context context) throws Resources.NotFoundException {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawable = getResources().getDrawable(R.drawable.__res_0x7f0871d6);
        Drawable drawable2 = getResources().getDrawable(R.drawable.__res_0x7f0871d7);
        String string = getResources().getString(R.string.__res_0x7f11afb6);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.a = string;
        String string2 = getResources().getString(R.string.__res_0x7f11afb7);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.b = string2;
        View view = new View(context);
        view.setBackground(drawable);
        addView(view, new FrameLayout.LayoutParams(0, -1));
        this.d = view;
        TextView textView = new TextView(context);
        addView(textView, new FrameLayout.LayoutParams(-1, -1));
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
        textView.setGravity(17);
        textView.setText(R.string.__res_0x7f11afb8);
        this.e = textView;
        setBackground(drawable2);
        this.f = 18;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.c = i;
    }
}
