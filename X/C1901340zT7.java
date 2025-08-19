package X;

import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zT7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1901340zT7<T> {
    public final Class<T> LIZ;
    public final String LIZIZ;
    public final Class<?>[] LIZJ;
    public Method LIZLLL;
    public WeakReference<Object> LJ;

    public final Method LIZ() {
        if (this.LIZLLL == null) {
            try {
                Class<T> cls = this.LIZ;
                String str = this.LIZIZ;
                Class<?>[] clsArr = this.LIZJ;
                this.LIZLLL = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.mon1.uti.ref12", "gmet", "java/lang/Throwable", ProfileManager.VERSION);
                ExceptionUtil.handleException(th);
            }
        }
        return this.LIZLLL;
    }

    public final Object LIZIZ(Object... args) {
        boolean z;
        Object obj;
        Intrinsics.checkNotNullParameter(args, "args");
        if (LIZ() != null) {
            z = true;
        } else {
            z = false;
        }
        Object objInvoke = null;
        if (!z) {
            return null;
        }
        try {
            Method methodLIZ = LIZ();
            if (methodLIZ == null) {
                return null;
            }
            WeakReference<Object> weakReference = this.LJ;
            if (weakReference != null) {
                obj = weakReference.get();
            } else {
                obj = null;
            }
            objInvoke = methodLIZ.invoke(obj, Arrays.copyOf(args, args.length));
            return objInvoke;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.uti.ref12", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
            return objInvoke;
        }
    }

    public C1901340zT7(Object obj, String methodName, Class[] paramTypes, Class clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(paramTypes, "paramTypes");
        this.LIZ = clazz;
        this.LIZIZ = methodName;
        this.LIZJ = paramTypes;
        this.LJ = new WeakReference<>(obj);
    }
}
