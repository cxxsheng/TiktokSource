package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.text.SimpleDateFormat;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bfm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C298230Bfm extends FrameLayout {
    public static final Set<String> e = SetsKt__SetsKt.setOf((Object[]) new String[]{"modify_time", "sync_time"});
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;

    private final SimpleDateFormat getFormatter() {
        return (SimpleDateFormat) this.d.getValue();
    }

    private final TextView getTvLeft() {
        return (TextView) this.a.getValue();
    }

    private final TextView getTvRight() {
        return (TextView) this.b.getValue();
    }

    private final TextView getTvRightSubtitle() {
        return (TextView) this.c.getValue();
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
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.localize.deb.rowdetail.LocalRowDataItemView", "com_ss_android_ugc_aweme_localize_debug_rowdetail_LocalRowDataItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C298230Bfm(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 308));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 309));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 310));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(344));
        View.inflate(context, R.layout.__res_0x7f0d22c1, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setContent(X.C298240Bfn r10) {
        /*
            r9 = this;
            android.widget.TextView r1 = r9.getTvLeft()
            r8 = 0
            if (r1 == 0) goto Le
            if (r10 == 0) goto L2f
            java.lang.String r0 = r10.LIZ
        Lb:
            r1.setText(r0)
        Le:
            android.widget.TextView r1 = r9.getTvRight()
            if (r1 == 0) goto L1b
            if (r10 == 0) goto L2d
            java.lang.String r0 = r10.LIZIZ
        L18:
            r1.setText(r0)
        L1b:
            java.util.Set<java.lang.String> r1 = X.C298230Bfm.e
            if (r10 == 0) goto L2b
            java.lang.String r0 = r10.LIZ
        L21:
            boolean r0 = kotlin.collections.CollectionsKt.contains(r1, r0)
            r6 = 0
            if (r0 == 0) goto L9d
            if (r10 == 0) goto L31
            goto L33
        L2b:
            r0 = r8
            goto L21
        L2d:
            r0 = r8
            goto L18
        L2f:
            r0 = r8
            goto Lb
        L31:
            r7 = r8
            goto L3f
        L33:
            java.lang.String r0 = r10.LIZIZ     // Catch: java.lang.Throwable -> L43
            if (r0 == 0) goto L31
            long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Throwable -> L43
            java.lang.Long r7 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L43
        L3f:
            kotlin.Result.m1866constructorimpl(r7)     // Catch: java.lang.Throwable -> L43
            goto L56
        L43:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.localize.deb.rowdetail.LocalRowDataItemView"
            java.lang.String r0 = "secon2"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r7)
        L56:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r7)
            if (r0 == 0) goto L5d
            r7 = r8
        L5d:
            java.lang.Long r7 = (java.lang.Long) r7
            android.widget.TextView r5 = r9.getTvRightSubtitle()
            if (r5 == 0) goto L9d
            if (r7 == 0) goto L75
            r3 = 0
            long r1 = r7.longValue()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto L85
            java.lang.String r8 = r7.toString()
        L75:
            r0 = 0
        L76:
            r5.setText(r8)
            if (r0 == 0) goto L9d
            android.widget.TextView r0 = r9.getTvRightSubtitle()
            if (r0 == 0) goto La8
            r0.setVisibility(r6)
            return
        L85:
            long r2 = r7.longValue()
            java.text.SimpleDateFormat r1 = r9.getFormatter()
            java.util.Date r0 = new java.util.Date
            r0.<init>(r2)
            java.lang.String r8 = r1.format(r0)
            java.lang.String r0 = "format(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)
            r0 = 1
            goto L76
        L9d:
            android.widget.TextView r1 = r9.getTvRightSubtitle()
            if (r1 == 0) goto La8
            r0 = 8
            r1.setVisibility(r0)
        La8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C298230Bfm.setContent(X.0Bfn):void");
    }
}
