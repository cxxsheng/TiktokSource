package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.uicomponent.loading.CircularProgressView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pp7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C660740Pp7 extends FrameLayout {
    public CircularProgressView a;
    public TextView b;
    public HSImageView c;
    public HSImageView d;

    public void setCancelListener(Function0<Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
    }

    public final HSImageView getProgressBgBlur() {
        return this.d;
    }

    public final HSImageView getProgressBgImage() {
        return this.c;
    }

    public final TextView getProgressText() {
        return this.b;
    }

    public final CircularProgressView getProgressView() {
        return this.a;
    }

    public final void setProgressBgBlur(HSImageView hSImageView) {
        this.d = hSImageView;
    }

    public final void setProgressBgImage(HSImageView hSImageView) {
        this.c = hSImageView;
    }

    public final void setProgressText(TextView textView) {
        this.b = textView;
    }

    public final void setProgressView(CircularProgressView circularProgressView) {
        this.a = circularProgressView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C660740Pp7(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZ(int i) {
        CircularProgressView circularProgressView = this.a;
        if (circularProgressView != null) {
            circularProgressView.setProgress(i);
        }
        TextView textView = this.b;
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append('%');
            textView.setText(StringBuilderCache.release(sb));
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.sol.fl.SaveProgressFloatView", "com_bytedance_android_live_soloktv_floatwindow_SaveProgressFloatView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
