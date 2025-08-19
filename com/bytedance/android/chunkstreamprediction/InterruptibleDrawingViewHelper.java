package com.bytedance.android.chunkstreamprediction;

import X.AbstractC1192980h2b;
import X.C1192930h2W;
import X.C1192940h2X;
import X.InterfaceC1192990h2c;
import X.InterfaceC1193000h2d;
import android.view.View;
import android.view.ViewParent;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.chunkstreamprediction.InterruptibleDrawingViewHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes20.dex */
public class InterruptibleDrawingViewHelper implements InterfaceC1193000h2d {
    public final View a;
    public boolean c;
    public boolean b = true;
    public final Lock d = new ReentrantLock();
    public final C1192930h2W<InterfaceC1192990h2c> e = new C1192930h2W<>();

    public static class DefaultMobRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public final String a;
        public final Runnable b;

        @Override // java.lang.Runnable
        public final void run() {
            Runnable runnable = this.b;
            if (runnable != null) {
                runnable.run();
            }
        }

        public DefaultMobRunnable(String str, Runnable runnable) {
            this.a = "";
            this.a = str;
            this.b = runnable;
        }
    }

    public final void LIZJ() {
        this.b = true;
        this.c = false;
        this.a.invalidate();
        C1192940h2X<InterfaceC1192990h2c> c1192940h2XLIZJ = this.e.LIZJ();
        try {
            int i = c1192940h2XLIZJ.LIZIZ;
            for (int i2 = 0; i2 < i; i2++) {
                ArrayList<InterfaceC1192990h2c> arrayList = c1192940h2XLIZJ.LIZ;
                if (arrayList != null) {
                    arrayList.get(i2).LIZ();
                } else {
                    "mData == null".toString();
                    throw new IllegalStateException("mData == null");
                }
            }
        } finally {
            this.e.LIZ();
        }
    }

    public InterruptibleDrawingViewHelper(View view) {
        this.a = view;
    }

    public static InterfaceC1193000h2d LIZ(View view) {
        if (view == null) {
            return null;
        }
        Object tag = view.getTag(R.id.mf4);
        if (tag != null) {
            return (InterfaceC1193000h2d) tag;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof InterfaceC1193000h2d) {
                view.setTag(R.id.mf4, parent);
                return (InterfaceC1193000h2d) parent;
            }
        }
        return null;
    }

    @Override // com.bytedance.android.chunkstreamprediction.SignalFeedViewReactor
    public void removeStateChangedListener(String str) {
        if (str != null && !str.isEmpty()) {
            C1192940h2X<InterfaceC1192990h2c> c1192940h2XLIZJ = this.e.LIZJ();
            try {
                int i = c1192940h2XLIZJ.LIZIZ;
                for (int i2 = 0; i2 < i; i2++) {
                    ArrayList<InterfaceC1192990h2c> arrayList = c1192940h2XLIZJ.LIZ;
                    if (arrayList != null) {
                        InterfaceC1192990h2c interfaceC1192990h2c = arrayList.get(i2);
                        if ((interfaceC1192990h2c instanceof AbstractC1192980h2b) && str.equals(((AbstractC1192980h2b) interfaceC1192990h2c).LIZ)) {
                            this.e.LIZIZ().remove(interfaceC1192990h2c);
                        }
                    } else {
                        "mData == null".toString();
                        throw new IllegalStateException("mData == null");
                    }
                }
            } finally {
                this.e.LIZ();
            }
        }
    }

    public static void LIZIZ(final View view, final Runnable runnable) {
        if (runnable == null) {
            return;
        }
        InterfaceC1193000h2d interfaceC1193000h2dLIZ = LIZ(view);
        if (interfaceC1193000h2dLIZ == null) {
            if (!ViewCompat.isAttachedToWindow(view)) {
                view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0h2Z
                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(View view2) {
                        view.removeOnAttachStateChangeListener(this);
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(View view2) {
                        view.removeOnAttachStateChangeListener(this);
                        InterfaceC1193000h2d interfaceC1193000h2dLIZ2 = InterruptibleDrawingViewHelper.LIZ(view);
                        View view3 = view;
                        Runnable runnable2 = runnable;
                        if (interfaceC1193000h2dLIZ2 != null) {
                            interfaceC1193000h2dLIZ2.LJIIZILJ(view3, runnable2);
                        } else {
                            runnable2.run();
                        }
                    }
                });
                return;
            } else {
                runnable.run();
                return;
            }
        }
        interfaceC1193000h2dLIZ.LJIIZILJ(view, runnable);
    }

    public final void LIZLLL(Runnable runnable, boolean z) {
        if (this.b) {
            runnable.run();
            return;
        }
        if (!z) {
            return;
        }
        try {
            if (!((ReentrantLock) this.d).tryLock(1000L, TimeUnit.MILLISECONDS)) {
                return;
            }
            ((ReentrantLock) this.d).unlock();
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.chunkstreamprediction.InterruptibleDrawingViewHelper", "wrapDraw", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.InterfaceC1193000h2d
    public final void LJIIZILJ(View view, final Runnable runnable) {
        final String str;
        if (runnable != null) {
            if (!this.b) {
                if (runnable instanceof DefaultMobRunnable) {
                    str = ((DefaultMobRunnable) runnable).a;
                } else {
                    str = "";
                }
                AbstractC1192980h2b abstractC1192980h2b = new AbstractC1192980h2b(str) { // from class: X.0h2Y
                    @Override // X.InterfaceC1192990h2c
                    public final void LIZ() {
                        runnable.run();
                        this.LIZJ.e.LIZIZ().remove(this);
                    }
                };
                if (!this.c) {
                    this.e.LIZIZ().add(abstractC1192980h2b);
                    return;
                }
                return;
            }
            runnable.run();
        }
    }
}
