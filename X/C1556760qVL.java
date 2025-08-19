package X;

import android.content.Context;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* renamed from: X.0qVL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1556760qVL implements SSWebView.WebViewEventDelegate {
    public final SSWebView LIZ;
    public final Context LIZIZ;
    public final C21558619In LIZJ;
    public final CoroutineScope LIZLLL;
    public final Function2<Float, Float, Boolean> LJ;
    public final Function0<Boolean> LJFF;
    public float LJI;
    public float LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public Job LJIIJ;
    public final long LJIIJJI;
    public boolean LJIIL;

    @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebViewEventDelegate
    public final boolean hasClickInTimeInterval() {
        return SSWebView.WebViewEventDelegate.DefaultImpls.hasClickInTimeInterval(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0076  */
    @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebViewEventDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        /*
            r11 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            int r1 = r12.getActionMasked()
            r4 = 0
            r3 = 1
            r6 = 0
            if (r1 == 0) goto L7e
            if (r1 == r3) goto L76
            r0 = 2
            if (r1 == r0) goto L25
            r0 = 3
            if (r1 == r0) goto L76
            r0 = 5
            if (r1 != r0) goto L20
            kotlinx.coroutines.Job r0 = r11.LJIIJ
            if (r0 == 0) goto L20
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r0, r6, r3, r6)
        L20:
            boolean r0 = com.bytedance.ies.bullet.kit.web.SSWebView.WebViewEventDelegate.DefaultImpls.onTouchEvent(r11, r12)
            return r0
        L25:
            float r0 = r12.getX()
            r11.LJIIIIZZ = r0
            float r0 = r12.getY()
            r11.LJIIIZ = r0
            float r1 = r11.LJI
            float r0 = r11.LJIIIIZZ
            float r1 = r1 - r0
            float r5 = java.lang.Math.abs(r1)
            float r1 = r11.LJII
            float r0 = r11.LJIIIZ
            float r1 = r1 - r0
            float r2 = java.lang.Math.abs(r1)
            android.content.Context r1 = r11.LIZIZ
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            android.view.ViewConfiguration r0 = android.view.ViewConfiguration.get(r1)
            int r0 = r0.getScaledTouchSlop()
            float r1 = (float) r0
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 > 0) goto L5b
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 <= 0) goto L5c
        L5b:
            r4 = 1
        L5c:
            boolean r0 = r11.LJIIL
            if (r0 == 0) goto L6c
            com.bytedance.ies.bullet.kit.web.SSWebView r0 = r11.LIZ
            r0.requestDisallowInterceptTouchEvent(r3)
            kotlinx.coroutines.Job r0 = r11.LJIIJ
            if (r0 == 0) goto L6c
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r0, r6, r3, r6)
        L6c:
            if (r4 == 0) goto L20
            kotlinx.coroutines.Job r0 = r11.LJIIJ
            if (r0 == 0) goto L20
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r0, r6, r3, r6)
            goto L20
        L76:
            kotlinx.coroutines.Job r0 = r11.LJIIJ
            if (r0 == 0) goto L20
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r0, r6, r3, r6)
            goto L20
        L7e:
            r11.LJIIL = r4
            float r0 = r12.getX()
            r11.LJI = r0
            float r0 = r12.getY()
            r11.LJII = r0
            X.19In r0 = r11.LIZJ
            if (r0 == 0) goto Laa
            X.0qVM r1 = r0.h
            if (r1 == 0) goto Laa
            boolean r0 = r1.LIZ()
            if (r0 == 0) goto Laa
            kotlinx.coroutines.CoroutineScope r5 = r11.LIZLLL
            if (r5 == 0) goto Laa
            com.ss.android.ugc.aweme.playable.feed.utils.FeedPlayableWebViewTouchDelegate$createLongPressJob$1 r8 = new com.ss.android.ugc.aweme.playable.feed.utils.FeedPlayableWebViewTouchDelegate$createLongPressJob$1
            r8.<init>(r11, r1, r6)
            r9 = 3
            r7 = r6
            r10 = r6
            kotlinx.coroutines.Job r6 = kotlinx.coroutines.BuildersKt.launch$default(r5, r6, r7, r8, r9, r10)
        Laa:
            r11.LJIIJ = r6
            kotlin.jvm.functions.Function2<java.lang.Float, java.lang.Float, java.lang.Boolean> r2 = r11.LJ
            float r0 = r12.getRawX()
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
            float r0 = r12.getRawY()
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r2.invoke(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r11.LJIIL = r0
            if (r0 == 0) goto L20
            com.bytedance.ies.bullet.kit.web.SSWebView r0 = r11.LIZ
            r0.requestDisallowInterceptTouchEvent(r3)
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1556760qVL.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebViewEventDelegate
    public final boolean canScrollVertically(int i, boolean z) {
        return SSWebView.WebViewEventDelegate.DefaultImpls.canScrollVertically(this, i, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1556760qVL(SSWebView webView, Context context, C21558619In c21558619In, CoroutineScope coroutineScope, Function2<? super Float, ? super Float, Boolean> shouldDisableIntercept, Function0<Boolean> isMaskShowing) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shouldDisableIntercept, "shouldDisableIntercept");
        Intrinsics.checkNotNullParameter(isMaskShowing, "isMaskShowing");
        this.LIZ = webView;
        this.LIZIZ = context;
        this.LIZJ = c21558619In;
        this.LIZLLL = coroutineScope;
        this.LJ = shouldDisableIntercept;
        this.LJFF = isMaskShowing;
        this.LJIIJJI = 500L;
    }
}
