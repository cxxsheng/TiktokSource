package X;

import android.os.Handler;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.13XX, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13XX {
    public static final WeakHashMap<Surface, SurfaceHolder> LIZ = new WeakHashMap<>();
    public static final WeakHashMap<Surface, Boolean> LIZIZ = new WeakHashMap<>();
    public static final WeakHashMap<Surface, InterfaceC20067813Xd> LIZJ = new WeakHashMap<>();
    public static Field LIZLLL;

    public static final String LJIIIIZZ(Surface surface) {
        return C13Y0.LJ(surface);
    }

    public static final SurfaceHolder LIZIZ(Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        return LIZ.get(surface);
    }

    public static final boolean LIZLLL(boolean z) {
        if (PlayerSettingCenter.INSTANCE.getEnableSpecialSceneSkipSetSurface() && !z) {
            return false;
        }
        return true;
    }

    public static final void LJFF(Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        LIZIZ.remove(surface);
    }

    public static final C13XY LIZJ(Surface surface) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Object obj;
        try {
            if (LIZLLL == null) {
                Field declaredField = Surface.class.getDeclaredField("mLock");
                LIZLLL = declaredField;
                if (declaredField != null) {
                    declaredField.setAccessible(true);
                }
            }
            if (surface != null) {
                Field field = LIZLLL;
                if (field != null) {
                    obj = field.get(surface);
                } else {
                    obj = null;
                }
                if (!(obj instanceof C13XY)) {
                    return null;
                }
                return (C13XY) obj;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.uti.sur7", "gsurifsurob", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, X.13XY] */
    public static final void LJ(Surface surface) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Handler handler;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? LIZJ2 = LIZJ(surface);
        objectRef.element = LIZJ2;
        if (LIZJ2 != 0) {
            if (LIZJ2.LIZLLL != null) {
                if (LIZJ2 != 0 && (handler = LIZJ2.LIZLLL) != null) {
                    handler.post(new Runnable() { // from class: X.13XG
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            WeakReference<C13XF> weakReference;
                            C13XF c13xf;
                            C13XY c13xy = objectRef.element;
                            if (c13xy != null && (weakReference = c13xy.LIZJ) != null && (c13xf = weakReference.get()) != null) {
                                c13xf.LIZ();
                            }
                            C13XY c13xy2 = objectRef.element;
                            if (c13xy2 != null) {
                                c13xy2.LIZJ = null;
                            }
                        }
                    });
                }
                C13XY c13xy = (C13XY) objectRef.element;
                if (c13xy != null) {
                    c13xy.LIZLLL = null;
                    return;
                }
                return;
            }
            if (LIZJ2 == 0) {
                return;
            }
            LIZJ2.LIZJ = null;
        }
    }

    public static final void LIZ(Surface surface, boolean z) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        LIZIZ.put(surface, Boolean.valueOf(z));
    }

    public static final void LJI(Surface surface, boolean z) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        C13XY c13xyLIZJ = LIZJ(surface);
        if (c13xyLIZJ != null) {
            c13xyLIZJ.LIZ = z;
        }
    }

    public static final void LJII(Surface surface, C13XY surfaceInfo) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(surface, "surface");
        Intrinsics.checkNotNullParameter(surfaceInfo, "surfaceInfo");
        try {
            if (LIZLLL == null) {
                Field declaredField = Surface.class.getDeclaredField("mLock");
                LIZLLL = declaredField;
                if (declaredField != null) {
                    declaredField.setAccessible(true);
                }
            }
            Field field = LIZLLL;
            if (field != null) {
                field.set(surface, surfaceInfo);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.uti.sur7", "sesuritsurob", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
