package X;

import Y.ATListenerS653S0100000_49;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeRecyclerView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.lynx.tasm.behavior.ui.scroll.AndroidScrollView;
import com.lynx.tasm.behavior.ui.scroll.UIScrollView;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EU7, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EU7 implements InterfaceC991760bo3 {
    public final GuessLikeRecyclerView a;
    public final UIScrollView b;
    public final Method c;
    public InterfaceC985200bdT d;

    @Override // X.InterfaceC991760bo3
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.InterfaceC991760bo3
    public final void LIZ(C991630bnq listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d = listener;
    }

    @Override // X.InterfaceC991760bo3
    public final boolean dispatchTouchEvent(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e.getActionMasked() == 0) {
            this.a.getParent().requestDisallowInterceptTouchEvent(true);
        }
        return this.a.LJJI(e);
    }

    @Override // X.InterfaceC991760bo3
    public final boolean LIZJ(int i, int i2) {
        int memberScrollY = i - this.b.getMemberScrollY();
        Method method = this.c;
        if (method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.a, new Object[]{0, Integer.valueOf(memberScrollY), null, Integer.valueOf(i2), Boolean.TRUE});
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.con12.nes.lyn34", "trnesscr1ttop", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View] */
    public C1EU7(final GuessLikeRecyclerView recyclerView, UIScrollView parent) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.a = recyclerView;
        this.b = parent;
        NestedScrollingChildHelper nestedScrollingChildHelper = new NestedScrollingChildHelper(this, recyclerView) { // from class: X.1EU8
            public final View LIZ;
            public final /* synthetic */ C1EU7 LIZIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(recyclerView);
                Intrinsics.checkNotNullParameter(recyclerView, "view");
                this.LIZIZ = this;
                this.LIZ = recyclerView;
            }

            @Override // androidx.core.view.NestedScrollingChildHelper
            public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
                int i4;
                int i5;
                if (i2 < 0) {
                    return super.dispatchNestedPreScroll(i, i2, iArr, iArr2, i3);
                }
                if (i == 0 && i2 == 0) {
                    if (iArr2 != null) {
                        iArr2[0] = 0;
                        iArr2[1] = 0;
                    }
                    return false;
                }
                if (iArr2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.LIZ, iArr2);
                    i4 = iArr2[0];
                    i5 = iArr2[1];
                } else {
                    i4 = 0;
                    i5 = 0;
                }
                if (iArr == null) {
                    iArr = new int[2];
                }
                iArr[0] = 0;
                iArr[1] = 0;
                float[] fArrScrollBy = this.LIZIZ.b.scrollBy(i, i2);
                float f = fArrScrollBy[0];
                float f2 = fArrScrollBy[1];
                iArr[0] = (int) f;
                iArr[1] = (int) f2;
                if (iArr2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.LIZ, iArr2);
                    iArr2[0] = iArr2[0] - i4;
                    iArr2[1] = iArr2[1] - i5;
                }
                if (iArr[0] != 0 || iArr[1] != 0) {
                    return true;
                }
                return false;
            }
        };
        nestedScrollingChildHelper.setNestedScrollingEnabled(true);
        ((AndroidScrollView) parent.getView()).addOnScrollListener(new AndroidScrollView.OnScrollListener() { // from class: X.1EU9
            @Override // com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.OnScrollListener
            public final void onFling(int i) {
            }

            @Override // com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.OnScrollListener
            public final void onScrollStart() {
            }

            @Override // com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.OnScrollListener
            public final void onScrollStateChanged(int i) {
            }

            @Override // com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.OnScrollListener
            public final void onScrollStop() {
                InterfaceC985200bdT interfaceC985200bdT = this.LIZ.d;
                if (interfaceC985200bdT != null) {
                    interfaceC985200bdT.LIZJ();
                }
            }

            @Override // com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.OnScrollListener
            public final void onScrollChanged(int i, int i2, int i3, int i4) {
                InterfaceC985200bdT interfaceC985200bdT = this.LIZ.d;
                if (interfaceC985200bdT != null) {
                    interfaceC985200bdT.LIZIZ(0, i4 - i2);
                }
            }
        });
        try {
            Field declaredField = RecyclerView.class.getDeclaredField("mScrollingChildHelper");
            declaredField.setAccessible(true);
            declaredField.set(recyclerView, nestedScrollingChildHelper);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.con12.nes.lyn34", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        try {
            Class cls = Integer.TYPE;
            Method declaredMethod = RecyclerView.class.getDeclaredMethod("smoothScrollBy", cls, cls, Interpolator.class, cls, Boolean.TYPE);
            this.c = declaredMethod;
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.lo.aw.groupon.gue.con12.nes.lyn34", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.b.getView(), new ATListenerS653S0100000_49(this, 6));
    }
}
