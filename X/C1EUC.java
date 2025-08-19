package X;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.webkit.WebSettings;
import android.widget.OverScroller;
import androidx.core.view.NestedScrollingChild3;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.security.settings.WebViewCSRFSettings;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EUC, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EUC extends SSWebView implements NestedScrollingChild3 {
    public final int[] B;
    public final int[] C;
    public int D;
    public final NestedScrollingChildHelper E;
    public boolean F;
    public VelocityTracker G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f4814J;
    public final OverScroller K;
    public int L;
    public int M;
    public int N;

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return 2;
    }

    public final int getScrollRange() {
        return computeVerticalScrollRange();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean isNestedScrollingEnabled() {
        return this.E.isNestedScrollingEnabled();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final void stopNestedScroll() {
        stopNestedScroll(0);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean hasNestedScrollingParent() {
        return hasNestedScrollingParent(0);
    }

    @Override // com.bytedance.ies.bullet.kit.web.SSWebView, com.bytedance.webx.core.webview.WebViewContainer, X.C822450W8a, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        if (C0WN4.LIZIZ(this, HostLancetType.WebViewLancet)) {
            super.onDetachedFromWindow();
        } else {
            WebViewPageContextProvider.INSTANCE.removePageContainer(this);
            super.onDetachedFromWindow();
        }
    }

    @Override // com.bytedance.ies.bullet.kit.web.SSWebView, android.webkit.WebView, android.view.View
    public final void computeScroll() {
        if (this.K.isFinished()) {
            return;
        }
        this.K.computeScrollOffset();
        int currY = this.K.getCurrY();
        int i = currY - this.N;
        this.N = currY;
        int[] iArr = this.C;
        iArr[1] = 0;
        dispatchNestedPreScroll(0, i, iArr, null, 1);
        int i2 = i - this.C[1];
        if (i2 != 0) {
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            LLIIIZ(0, i2, getScrollX(), iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, 0, getScrollRange(), 0, 0, false);
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2 = i2 - (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
            int[] iArr2 = this.C;
            iArr2[1] = 0;
            dispatchNestedScroll(0, 0, 0, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2, this.B, 1, iArr2);
            if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2 - this.C[1] != 0) {
                this.K.abortAnimation();
                stopNestedScroll(1);
            }
        }
        if (!this.K.isFinished()) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean hasNestedScrollingParent(int i) {
        return this.E.hasNestedScrollingParent(i);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z) {
        this.E.setNestedScrollingEnabled(z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        VelocityTracker velocityTracker;
        if (z && (velocityTracker = this.G) != null) {
            velocityTracker.recycle();
            this.G = null;
        }
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean startNestedScroll(int i) {
        return startNestedScroll(i, 0);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final void stopNestedScroll(int i) {
        this.E.stopNestedScroll(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x021f  */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v8, types: [boolean, int] */
    @Override // com.bytedance.ies.bullet.kit.web.SSWebView, com.bytedance.webx.core.webview.WebViewContainer, X.C822450W8a, android.webkit.WebView, android.view.View, com.bytedance.webx.core.webview.IWebViewContainer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r20) {
        /*
            Method dump skipped, instructions count: 551
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1EUC.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return this.E.dispatchNestedPreFling(f, f2);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean startNestedScroll(int i, int i2) {
        return this.E.startNestedScroll(i, i2);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.E.dispatchNestedFling(f, f2, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1EUC(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.B = new int[2];
        this.C = new int[2];
        this.E = new NestedScrollingChildHelper(this);
        this.I = -1;
        this.K = new OverScroller(context);
        setOverScrollMode(2);
        setNestedScrollingEnabled(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.H = viewConfiguration.getScaledTouchSlop();
        this.L = viewConfiguration.getScaledMinimumFlingVelocity();
        this.M = viewConfiguration.getScaledMaximumFlingVelocity();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && WebViewCSRFSettings.INSTANCE.get()) {
            WebSettings settings = getSettings();
            String userAgentString = settings.getUserAgentString();
            if (!userAgentString.contains("BytedanceWebview/d8a21c6")) {
                StringBuilder sb = new StringBuilder(userAgentString);
                if (!TextUtils.isEmpty(sb)) {
                    sb.append(" ");
                }
                sb.append("BytedanceWebview/d8a21c6");
                GlobalProxyLancet.com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setUserAgentString(settings, sb.toString());
            }
        }
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return dispatchNestedPreScroll(i, i2, iArr, iArr2, 0);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return dispatchNestedScroll(i, i2, i3, i4, iArr, 0);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return this.E.dispatchNestedPreScroll(i, i2, iArr, iArr2, i3);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        return this.E.dispatchNestedScroll(i, i2, i3, i4, iArr, i5);
    }

    @Override // androidx.core.view.NestedScrollingChild3
    public final void dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] consumed) {
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        this.E.dispatchNestedScroll(i, i2, i3, i4, iArr, i5, consumed);
    }

    @Override // com.bytedance.ies.bullet.kit.web.SSWebView, com.bytedance.webx.core.webview.WebViewContainer, android.view.View
    public final boolean overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        if (!this.F) {
            LLIIIZ(i, i2, i3, i4, i5, i6, i7, i8, z);
            return true;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031 A[PHI: r1
      0x0031: PHI (r1v10 boolean) = (r1v2 boolean), (r1v11 boolean) binds: [B:12:0x002b, B:14:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LLIIIZ(int r14, int r15, int r16, int r17, int r18, int r19, int r20, int r21, boolean r22) {
        /*
            r13 = this;
            r2 = r20
            r3 = r21
            r8 = r17
            r7 = r16
            int r5 = r13.getOverScrollMode()
            int r1 = r13.computeHorizontalScrollRange()
            int r0 = r13.computeHorizontalScrollExtent()
            r9 = 0
            r4 = 1
            if (r1 <= r0) goto L76
            r6 = 1
        L19:
            int r1 = r13.computeVerticalScrollRange()
            int r0 = r13.computeVerticalScrollExtent()
            if (r1 <= r0) goto L74
            r0 = 1
        L24:
            if (r5 == 0) goto L2a
            if (r5 != r4) goto L72
            if (r6 == 0) goto L72
        L2a:
            r1 = 1
            if (r5 == 0) goto L31
        L2d:
            if (r5 != r4) goto L70
            if (r0 == 0) goto L70
        L31:
            r0 = 1
        L32:
            int r7 = r7 + r14
            if (r1 != 0) goto L36
            r2 = 0
        L36:
            int r8 = r8 + r15
            if (r0 != 0) goto L3a
            r3 = 0
        L3a:
            int r1 = -r2
            int r2 = r2 + r18
            int r0 = -r3
            int r3 = r3 + r19
            if (r7 <= r2) goto L69
            r7 = r2
            r2 = 1
        L44:
            if (r8 <= r3) goto L62
            r8 = r3
            r1 = 1
        L48:
            boolean r0 = r13.hasNestedScrollingParent(r4)
            if (r0 != 0) goto L59
            android.widget.OverScroller r6 = r13.K
            int r12 = r13.getScrollRange()
            r10 = r9
            r11 = r9
            r6.springBack(r7, r8, r9, r10, r11, r12)
        L59:
            r13.onOverScrolled(r7, r8, r2, r1)
            if (r2 != 0) goto L60
            if (r1 == 0) goto L61
        L60:
            r9 = 1
        L61:
            return r9
        L62:
            if (r8 >= r0) goto L67
            r1 = 1
            r8 = r0
            goto L48
        L67:
            r1 = 0
            goto L59
        L69:
            if (r7 >= r1) goto L6e
            r2 = 1
            r7 = r1
            goto L44
        L6e:
            r2 = 0
            goto L44
        L70:
            r0 = 0
            goto L32
        L72:
            r1 = 0
            goto L2d
        L74:
            r0 = 0
            goto L24
        L76:
            r6 = 0
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1EUC.LLIIIZ(int, int, int, int, int, int, int, int, boolean):boolean");
    }
}
