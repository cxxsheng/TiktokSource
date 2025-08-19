package X;

import android.view.Surface;
import android.view.SurfaceView;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.0ZUh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C904680ZUh {
    public static Field LJIIL;
    public static Class LJIILIIL;
    public static Field LJIILJJIL;
    public static Method LJIILL;
    public static Method LJIILLIIL;
    public static Class LJIIZILJ;
    public static Method LJIJ;
    public static Method LJIJI;
    public Object LIZ;
    public Object LIZIZ;
    public final TransmitHandler LIZJ;
    public final Object[] LIZLLL;
    public Boolean LJ;
    public Boolean LJFF;
    public SurfaceView LJI;
    public long LJII;
    public Object LJIIIIZZ;
    public Surface LJIIIZ;
    public final RunnableC904690ZUi LJIIJ;
    public final RunnableC904710ZUk LJIIJJI;

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0ZUi] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0ZUk] */
    public C904680ZUh() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SurfaceViewPositionChangeListenerProxy_<init>_mHandler");
        this.LIZJ = transmitHandler;
        this.LIZLLL = new Object[5];
        Boolean bool = Boolean.FALSE;
        this.LJ = bool;
        this.LJFF = bool;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = new Runnable() { // from class: X.0ZUi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                Surface surface;
                try {
                    if (this.a.LJFF.booleanValue()) {
                        this.a.getClass();
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("positionChanged, further do calling, surface = ");
                    SurfaceView surfaceView = this.a.LJI;
                    if (surfaceView != null) {
                        surface = surfaceView.getHolder().getSurface();
                    } else {
                        surface = null;
                    }
                    sb.append(surface);
                    sb.append(", positionchanged times = ");
                    sb.append(this.a.LJII);
                    StringBuilderCache.release(sb);
                    if (this.a.LIZ()) {
                        Method method = C904680ZUh.LJIJ;
                        C904680ZUh c904680ZUh = this.a;
                        Object obj = c904680ZUh.LIZ;
                        Object[] objArr = c904680ZUh.LIZLLL;
                        method.invoke(obj, objArr[0], objArr[1], objArr[2], objArr[3], objArr[4]);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.li.pre2.sur.SurfaceViewPositionChangeListenerProxy$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        this.LJIIJJI = new Runnable() { // from class: X.0ZUk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                Surface surface;
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("positionLost, do calling, surface = ");
                    SurfaceView surfaceView = this.a.LJI;
                    if (surfaceView != null) {
                        surface = surfaceView.getHolder().getSurface();
                    } else {
                        surface = null;
                    }
                    sb.append(surface);
                    StringBuilderCache.release(sb);
                    if (this.a.LIZ()) {
                        Method method = C904680ZUh.LJIJI;
                        C904680ZUh c904680ZUh = this.a;
                        method.invoke(c904680ZUh.LIZ, c904680ZUh.LIZLLL[0]);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.li.pre2.sur.SurfaceViewPositionChangeListenerProxy$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
    }

    public final boolean LIZ() throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        try {
            if (this.LJIIIIZZ == null) {
                Method declaredMethod = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
                declaredMethod.setAccessible(true);
                this.LJIIIIZZ = declaredMethod.invoke(this.LJI, new Object[0]);
            }
            if (this.LJIIIZ == null) {
                Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.ViewRootImpl").getDeclaredField("mSurface");
                declaredField.setAccessible(true);
                this.LJIIIZ = (Surface) declaredField.get(this.LJIIIIZZ);
            }
            return this.LJIIIZ.isValid();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.li.pre2.sur.sur3", "ismaisurval", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}
