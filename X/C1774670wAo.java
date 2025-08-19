package X;

import Y.ATListenerS641S0100000_35;
import android.content.Context;
import android.content.res.Resources;
import android.os.Message;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.0wAo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1774670wAo implements WeakHandler.IHandler {
    public final long a;
    public final boolean b;
    public int c;
    public final ViewPager d;
    public boolean e;
    public final WeakHandler f;
    public final Method g;
    public final ATListenerS641S0100000_35 h = new ATListenerS641S0100000_35(this, 8);

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    public final void LIZ() {
        if (this.e) {
            return;
        }
        this.e = true;
        QmiHandler.removeCallbacksAndMessages2(this.f, null);
        WeakHandler weakHandler = this.f;
        final long j = this.a;
        weakHandler.postDelayed(new Runnable(this, j) { // from class: X.0wAn
            public CallbackRunnable _d_p;
            public final long a;
            public final WeakReference<C1774670wAo> b;

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                C1774670wAo c1774670wAo;
                int i;
                WeakReference<C1774670wAo> weakReference = this.b;
                if (weakReference != null && weakReference.get() != null && (c1774670wAo = this.b.get()) != null && c1774670wAo.f != null && c1774670wAo.e) {
                    int currentItem = c1774670wAo.d.getCurrentItem();
                    if (c1774670wAo.b) {
                        i = -1;
                    } else {
                        i = 1;
                    }
                    int i2 = currentItem + i;
                    if (i2 < 0) {
                        i2 += c1774670wAo.c;
                    }
                    Method method = c1774670wAo.g;
                    if (method != null) {
                        try {
                            ViewPager viewPager = c1774670wAo.d;
                            Boolean bool = Boolean.TRUE;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, viewPager, new Object[]{Integer.valueOf(i2), bool, bool, 1});
                        } catch (IllegalAccessException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.ut.vie13", "nexpag", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        } catch (InvocationTargetException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mu.uip.ut.vie13", "nexpag", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                    } else {
                        c1774670wAo.d.setCurrentItem(i2, true);
                    }
                    if (!c1774670wAo.e) {
                        QmiHandler.removeCallbacksAndMessages2(c1774670wAo.f, null);
                    } else {
                        c1774670wAo.f.postDelayed(this, this.a);
                    }
                }
            }

            {
                this.b = new WeakReference<>(this);
                this.a = j;
            }
        }, this.a);
    }

    public C1774670wAo(ViewPager viewPager) throws NoSuchMethodException, SecurityException {
        this.a = 5000L;
        this.d = viewPager;
        this.a = PageSessionHandleDelay.DEFAULT;
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "ViewPagerSwitchHelper_<init>_mHandler");
        this.f = weakHandler;
        try {
            Class cls = Integer.TYPE;
            Class cls2 = Boolean.TYPE;
            Method declaredMethod = ViewPager.class.getDeclaredMethod("setCurrentItemInternal", cls, cls2, cls2, cls);
            this.g = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.ut.vie13", "<i", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewPager, this.h);
        Context context = viewPager.getContext();
        this.b = context != null && context.getResources().getConfiguration().getLayoutDirection() == 1;
    }
}
