package X;

import android.view.MotionEvent;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.viewpager.foldview.LynxFoldViewNG;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeRecyclerView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.android.material.appbar.AppBarLayout;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EU5, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EU5 implements InterfaceC991760bo3 {
    public final GuessLikeRecyclerView a;
    public final Method b;
    public InterfaceC985200bdT c;
    public int d;

    @Override // X.InterfaceC991760bo3
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.InterfaceC991760bo3
    public final void LIZ(C991630bnq listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c = listener;
    }

    @Override // X.InterfaceC991760bo3
    public final boolean dispatchTouchEvent(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return this.a.LJJI(e);
    }

    @Override // X.InterfaceC991760bo3
    public final boolean LIZJ(int i, int i2) {
        Method method = this.b;
        if (method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.a, new Object[]{0, Integer.valueOf(i), null, Integer.valueOf(i2), Boolean.TRUE});
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.con12.nes.lyn49", "trnesscr1ttop", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1EU5(GuessLikeRecyclerView recyclerView, LynxFoldViewNG parent) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.a = recyclerView;
        try {
            ((AbstractC2235581CVd) parent.getView()).getAppBarLayout().addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: X.1EU6
                @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
                public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                    C1EU5 c1eu5 = this.a;
                    int i2 = i - c1eu5.d;
                    c1eu5.d = i;
                    InterfaceC985200bdT interfaceC985200bdT = c1eu5.c;
                    if (interfaceC985200bdT != null) {
                        interfaceC985200bdT.LIZIZ(0, i2);
                    }
                }
            });
            Class cls = Integer.TYPE;
            Method declaredMethod = RecyclerView.class.getDeclaredMethod("smoothScrollBy", cls, cls, Interpolator.class, cls, Boolean.TYPE);
            this.b = declaredMethod;
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
            }
        } catch (NoSuchMethodException e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.con12.nes.lyn49", "<i", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
