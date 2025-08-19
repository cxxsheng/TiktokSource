package X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Build;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IFE, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IFE {
    public static volatile Field LIZ;
    public static volatile Field LIZIZ;
    public static boolean LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(final Context context) {
        Field declaredField;
        Field declaredField2;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        if (Build.VERSION.SDK_INT >= 33 || context == 0 || LIZJ) {
            return;
        }
        if (LIZ == null) {
            try {
                declaredField = ConnectivityManager.class.getDeclaredField("sInstance");
                declaredField.setAccessible(true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ut.con75", "finsins1fie", "java/lang/Throwable", ProfileManager.VERSION);
                IMLog.LIZLLL("CMLeakFixer", "findSInstanceField failed", th);
                declaredField = null;
            }
            LIZ = declaredField;
            if (LIZ == null) {
                IMLog.e("CMLeakFixer", "ConnectivityManagerLeakFixer init failed ,not found instance");
                LIZJ = true;
                return;
            }
        }
        if (LIZIZ == null) {
            try {
                declaredField2 = ConnectivityManager.class.getDeclaredField("mContext");
                declaredField2.setAccessible(true);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.ut.con75", "findContextField", "java/lang/Throwable", ProfileManager.VERSION);
                IMLog.LIZLLL("CMLeakFixer", "findContextField failed", th2);
                declaredField2 = null;
            }
            LIZIZ = declaredField2;
            if (LIZIZ == null) {
                IMLog.e("CMLeakFixer", "ConnectivityManagerLeakFixer init failed ,not found instance");
                LIZJ = true;
                return;
            }
        }
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(new LifecycleEventObserver() { // from class: X.0IFF
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                    ConnectivityManager connectivityManager;
                    Object obj;
                    Object obj2;
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        try {
                            Object systemService = C1740710vI2.LIZJ().getSystemService("connectivity");
                            if ((systemService instanceof ConnectivityManager) && (connectivityManager = (ConnectivityManager) systemService) != null) {
                                Field field = C0IFE.LIZ;
                                if (field != null) {
                                    obj = field.get(connectivityManager);
                                } else {
                                    obj = null;
                                }
                                Field field2 = C0IFE.LIZIZ;
                                if (field2 != null) {
                                    obj2 = field2.get(obj);
                                } else {
                                    obj2 = null;
                                }
                                if (Intrinsics.areEqual(obj2, context)) {
                                    IMLog.i("CMLeakFixer", "context matched, clear sInstance");
                                    Field field3 = C0IFE.LIZ;
                                    if (field3 != null) {
                                        field3.set(null, connectivityManager);
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.i.ut.ConnectivityManagerLeakFixer$init$1", "osta1cha1", "java/lang/Throwable", ProfileManager.VERSION);
                            IMLog.LIZLLL("CMLeakFixer", "", th3);
                        }
                    }
                }
            });
        }
    }
}
