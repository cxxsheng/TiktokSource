package X;

import android.os.Build;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.13qq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20179713qq {
    public static Field LJIIJ;
    public static Class LJIIJJI;
    public static Field LJIIL;
    public static Method LJIILIIL;
    public static Method LJIILJJIL;
    public static Class LJIILL;
    public static Method LJIILLIIL;
    public static Method LJIIZILJ;
    public Object LIZ;
    public Object LIZIZ;
    public final TransmitHandler LIZJ;
    public final Object[] LIZLLL;
    public Boolean LJ;
    public SurfaceView LJFF;
    public Object LJI;
    public Surface LJII;
    public final RunnableC20180013qt LJIIIIZZ;
    public final RunnableC20180113qu LJIIIZ;

    /* JADX WARN: Type inference failed for: r0v6, types: [X.13qt] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.13qu] */
    public C20179713qq() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SurfaceViewPositionChangeListenerProxy_<init>_mHandler");
        this.LIZJ = transmitHandler;
        this.LIZLLL = new Object[5];
        this.LJ = Boolean.FALSE;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = new Runnable() { // from class: X.13qt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                try {
                    if (this.a.LIZ()) {
                        Method method = C20179713qq.LJIILLIIL;
                        C20179713qq c20179713qq = this.a;
                        Object obj = c20179713qq.LIZ;
                        Object[] objArr = c20179713qq.LIZLLL;
                        method.invoke(obj, objArr[0], objArr[1], objArr[2], objArr[3], objArr[4]);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.vid7.SurfaceViewPositionChangeListenerProxy$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        this.LJIIIZ = new Runnable() { // from class: X.13qu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                try {
                    if (this.a.LIZ()) {
                        Method method = C20179713qq.LJIIZILJ;
                        C20179713qq c20179713qq = this.a;
                        method.invoke(c20179713qq.LIZ, c20179713qq.LIZLLL[0]);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.vid7.SurfaceViewPositionChangeListenerProxy$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
    }

    public final boolean LIZ() throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        try {
            if (this.LJI == null) {
                Method declaredMethod = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
                declaredMethod.setAccessible(true);
                this.LJI = declaredMethod.invoke(this.LJFF, new Object[0]);
            }
            if (this.LJII == null) {
                Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.ViewRootImpl").getDeclaredField("mSurface");
                declaredField.setAccessible(true);
                this.LJII = (Surface) declaredField.get(this.LJI);
            }
            return this.LJII.isValid();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.vid7.sur3", "ismaisurval", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public final void LIZIZ(SurfaceView surfaceView) {
        int i = Build.VERSION.SDK_INT;
        if (i != 29 && i != 30) {
            return;
        }
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("proxyPositionChangeListener， surface = ");
            sb.append(C13Y0.LJ(surfaceView.getHolder().getSurface()));
            PlayerLog.LIZIZ("SurfaceView", StringBuilderCache.release(sb));
        }
        this.LJFF = surfaceView;
        this.LJ = Boolean.valueOf(PlayerSettingCenter.isOptimizePositionChangeProxy());
        try {
            if (LJIIJ == null) {
                Field declaredField = SurfaceView.class.getDeclaredField("mPositionListener");
                LJIIJ = declaredField;
                declaredField.setAccessible(true);
            }
            if (this.LIZ == null) {
                this.LIZ = LJIIJ.get(surfaceView);
            }
            if (LJIIL == null) {
                Field declaredField2 = View.class.getDeclaredField("mRenderNode");
                LJIIL = declaredField2;
                declaredField2.setAccessible(true);
            }
            if (LJIIJJI == null) {
                LJIIJJI = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.graphics.RenderNode");
            }
            if (LJIILL == null) {
                LJIILL = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.graphics.RenderNode$PositionUpdateListener");
            }
            if (LJIILJJIL == null) {
                Method declaredMethod = LJIIJJI.getDeclaredMethod("addPositionUpdateListener", LJIILL);
                LJIILJJIL = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            if (LJIILIIL == null) {
                Method declaredMethod2 = LJIIJJI.getDeclaredMethod("removePositionUpdateListener", LJIILL);
                LJIILIIL = declaredMethod2;
                declaredMethod2.setAccessible(true);
            }
            if (LJIILLIIL == null) {
                Class cls = LJIILL;
                Class<?> cls2 = Integer.TYPE;
                Method declaredMethod3 = cls.getDeclaredMethod("positionChanged", Long.TYPE, cls2, cls2, cls2, cls2);
                LJIILLIIL = declaredMethod3;
                declaredMethod3.setAccessible(true);
            }
            if (LJIIZILJ == null) {
                Method declaredMethod4 = LJIILL.getDeclaredMethod("positionLost", Long.TYPE);
                LJIIZILJ = declaredMethod4;
                declaredMethod4.setAccessible(true);
            }
            if (this.LIZIZ == null) {
                this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(LJIILL.getClassLoader(), new Class[]{LJIILL}, new C20179813qr(this));
            }
            LJIILIIL.invoke(LJIIL.get(surfaceView), this.LIZ);
            LJIILJJIL.invoke(LJIIL.get(surfaceView), this.LIZIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.vid7.sur3", "pro3poschalis", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
