package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.13qr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20179813qr implements InvocationHandler {
    public final /* synthetic */ C20179713qq a;

    public C20179813qr(C20179713qq c20179713qq) {
        this.a = c20179713qq;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, final Method method, final Object[] objArr) {
        if (!this.a.LJ.booleanValue()) {
            AsyncStackHandler.postAtFrontOfQueue(this.a.LIZJ, new Runnable() { // from class: X.13qs
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                    try {
                        String name = method.getName();
                        if ("positionChanged".equals(name)) {
                            Method method2 = C20179713qq.LJIILLIIL;
                            Object obj2 = this.c.a.LIZ;
                            Object[] objArr2 = objArr;
                            method2.invoke(obj2, objArr2[0], objArr2[1], objArr2[2], objArr2[3], objArr2[4]);
                        }
                        if ("positionLost".equals(name)) {
                            C20179713qq.LJIIZILJ.invoke(this.c.a.LIZ, objArr[0]);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.vid7.SurfaceViewPositionChangeListenerProxy$3$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            return null;
        }
        try {
            String name = method.getName();
            if ("positionChanged".equals(name)) {
                C20179713qq c20179713qq = this.a;
                QmiHandler.removeCallbacks2(c20179713qq.LIZJ, c20179713qq.LJIIIIZZ);
                C20179713qq c20179713qq2 = this.a;
                c20179713qq2.getClass();
                System.arraycopy(objArr, 0, c20179713qq2.LIZLLL, 0, 5);
                C20179713qq c20179713qq3 = this.a;
                AsyncStackHandler.postAtFrontOfQueue(c20179713qq3.LIZJ, c20179713qq3.LJIIIIZZ);
            } else if ("positionLost".equals(name)) {
                C20179713qq c20179713qq4 = this.a;
                QmiHandler.removeCallbacks2(c20179713qq4.LIZJ, c20179713qq4.LJIIIIZZ);
                System.arraycopy(objArr, 0, this.a.LIZLLL, 0, 1);
                C20179713qq c20179713qq5 = this.a;
                AsyncStackHandler.postAtFrontOfQueue(c20179713qq5.LIZJ, c20179713qq5.LJIIIZ);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.vid7.SurfaceViewPositionChangeListenerProxy$3", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
