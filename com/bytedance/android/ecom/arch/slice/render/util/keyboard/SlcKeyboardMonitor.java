package com.bytedance.android.ecom.arch.slice.render.util.keyboard;

import X.C1896530zLM;
import X.InterfaceC1896300zKz;
import X.ViewTreeObserverOnGlobalLayoutListenerC1896380zL7;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.util.SlcOsUtils;
import com.bytedance.android.ecom.arch.slice.render.util.keyboard.SlcKeyboardMonitor;
import com.bytedance.android.ecom.arch.slice.utils.SlcLogUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.TypeCastException;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;

/* loaded from: classes32.dex */
public final class SlcKeyboardMonitor {
    public static final /* synthetic */ int LJIIJ = 0;
    public final ArrayList<IKeyboardBehaviorListener> LIZ = new ArrayList<>(2);
    public int LIZIZ;
    public ViewTreeObserverOnGlobalLayoutListenerC1896380zL7 LIZJ;
    public volatile boolean LIZLLL;
    public volatile boolean LJ;
    public final C1896530zLM LJFF;
    public boolean LJI;
    public final View LJII;
    public final boolean LJIIIIZZ;
    public final InterfaceC1896300zKz LJIIIZ;

    public interface IKeyboardBehaviorListener {
        void onKeyboardHide();

        void onKeyboardShow(int i);
    }

    public final void LIZ() {
        SlcLogUtil.INSTANCE.d(AFLambdaS395S0000000_37.get$arr$(4));
        Object[] array = this.LIZ.toArray(new IKeyboardBehaviorListener[0]);
        if (array != null) {
            for (IKeyboardBehaviorListener iKeyboardBehaviorListener : (IKeyboardBehaviorListener[]) array) {
                iKeyboardBehaviorListener.onKeyboardHide();
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public final void LIZIZ(int i) {
        SlcLogUtil.INSTANCE.d(AFLambdaS395S0000000_37.get$arr$(5));
        Object[] array = this.LIZ.toArray(new IKeyboardBehaviorListener[0]);
        if (array != null) {
            for (IKeyboardBehaviorListener iKeyboardBehaviorListener : (IKeyboardBehaviorListener[]) array) {
                iKeyboardBehaviorListener.onKeyboardShow(i);
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0zL7] */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0zLM] */
    public SlcKeyboardMonitor(View view, boolean z, InterfaceC1896300zKz interfaceC1896300zKz) {
        this.LJII = view;
        this.LJIIIIZZ = z;
        this.LJIIIZ = interfaceC1896300zKz;
        try {
            if (z) {
                ?? r1 = new OnApplyWindowInsetsListener(new WeakReference(this)) { // from class: X.0zLM
                    public final WeakReference<SlcKeyboardMonitor> a;

                    {
                        this.a = weakReference;
                    }

                    @Override // androidx.core.view.OnApplyWindowInsetsListener
                    public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                        boolean z2;
                        SlcKeyboardMonitor slcKeyboardMonitor = this.a.get();
                        if (slcKeyboardMonitor != null) {
                            int i = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.ime()).bottom - windowInsetsCompat.getInsets(WindowInsetsCompat.Type.navigationBars()).bottom;
                            if (i > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (slcKeyboardMonitor.LJI != z2) {
                                if (z2) {
                                    slcKeyboardMonitor.LIZIZ(i);
                                } else {
                                    slcKeyboardMonitor.LIZ();
                                }
                                slcKeyboardMonitor.LJI = z2;
                            }
                        }
                        return windowInsetsCompat;
                    }
                };
                if (interfaceC1896300zKz != 0) {
                    interfaceC1896300zKz.LIZIZ(r1);
                    this.LJFF = r1;
                    return;
                } else {
                    SlcDebug.assertNotPossible(null, AFLambdaS335S0000000_37.get$arr$(55));
                    return;
                }
            }
            final WeakReference weakReference = new WeakReference(this);
            this.LIZJ = new ViewTreeObserver.OnGlobalLayoutListener(weakReference) { // from class: X.0zL7
                public final WeakReference<SlcKeyboardMonitor> a;

                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    try {
                        SlcKeyboardMonitor slcKeyboardMonitor = this.a.get();
                        if (slcKeyboardMonitor != null) {
                            View view2 = slcKeyboardMonitor.LJII;
                            Rect rect = new Rect();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(view2, rect);
                            int i = rect.bottom - rect.top;
                            if (i != slcKeyboardMonitor.LIZIZ) {
                                int height = slcKeyboardMonitor.LJII.getHeight();
                                if (height - i > height / 4) {
                                    slcKeyboardMonitor.LIZIZ(slcKeyboardMonitor.LIZIZ - i);
                                } else {
                                    slcKeyboardMonitor.LIZ();
                                }
                                slcKeyboardMonitor.LIZIZ = i;
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.uti.ke.SlcKeyboardMonitor$SlcKeyboardGlobalLayoutListener", "onGlobalLayout", "java/lang/Throwable", ProfileManager.VERSION);
                        SlcDebug.ensureNotReachHere(th, "Slice AndroidBug5497Workaround OnGlobalLayoutListener happen error");
                    }
                }

                {
                    this.a = weakReference;
                }
            };
            if (!this.LIZLLL && !this.LJ) {
                SlcOsUtils.executeOnUIThread(new ALambdaS868S0100000_37(this, 23));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.uti.ke.SlcKeyboardMonitor", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            SlcDebug.ensureNotReachHere(th, "Slice AndroidBug5497Workaround init fail");
        }
    }
}
