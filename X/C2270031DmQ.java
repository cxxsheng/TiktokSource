package X;

import android.util.Pair;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.ipc.annotation.Event;
import com.bytedance.bdp.bdpbase.ipc.annotation.NotDispatched;
import com.bytedance.bdp.bdpbase.ipc.annotation.OneWay;
import com.bytedance.bdp.bdpbase.ipc.annotation.SyncIpc;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* renamed from: X.1DmQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2270031DmQ {
    public final Method LIZ;
    public final Annotation[][] LIZIZ;
    public final Type[] LIZJ;
    public boolean LJFF;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public byte[] LJIIJJI;
    public String LJIILIIL;
    public final Class<?> LJIILJJIL;
    public String LIZLLL = "";
    public String LJ = "";
    public String LJI = "";
    public int LJIIJ = -1;
    public int LJIIL = -1;

    public final C2270021DmP LIZ() {
        boolean z;
        byte bLJII;
        Event event;
        Pair<String, String> pairLJIIZILJ = C2270161Dmd.LJIIZILJ(this.LIZ.getDeclaringClass(), true);
        this.LIZLLL = (String) pairLJIIZILJ.first;
        this.LJ = (String) pairLJIIZILJ.second;
        this.LJFF = !C2270161Dmd.LJIIJ((String) r1);
        this.LJI = C2270161Dmd.LJIJ(this.LIZ);
        this.LJII = this.LIZ.isAnnotationPresent(OneWay.class);
        boolean zIsAnnotationPresent = this.LIZ.isAnnotationPresent(SyncIpc.class);
        this.LJIIIZ = zIsAnnotationPresent;
        if (!zIsAnnotationPresent && !this.LJII && !this.LIZ.isAnnotationPresent(NotDispatched.class)) {
            z = false;
        } else {
            z = true;
        }
        this.LJIIIIZZ = z;
        if (this.LIZ.isAnnotationPresent(Event.class) && (event = (Event) this.LIZ.getAnnotation(Event.class)) != null) {
            this.LJIIJ = event.type();
        }
        int length = this.LIZIZ.length;
        this.LJIIJJI = new byte[length];
        for (int i = 0; i < length; i++) {
            Type type = this.LIZJ[i];
            if (!C2270161Dmd.LJIIIIZZ(type)) {
                Annotation[] annotationArr = this.LIZIZ[i];
                byte[] bArr = this.LJIIJJI;
                Class<?> clsLJI = C2270161Dmd.LJI(type);
                if (annotationArr != null && annotationArr.length != 0) {
                    for (Annotation annotation : annotationArr) {
                        if (annotation instanceof Callback) {
                            if (this.LJIIL == -1) {
                                this.LJIIL = i;
                            } else {
                                BdpLogger.e("IPC_ServiceMethod", "Only one @Callback parameter is allowed! Please put the @Callback parameter in the last position");
                                if (C2270161Dmd.LJIIIZ()) {
                                    throw new IllegalArgumentException("Only one @Callback parameter is allowed! Please put the @Callback parameter in the last position");
                                }
                            }
                            this.LJIILIIL = clsLJI.getSimpleName();
                            bLJII = 27;
                        }
                    }
                    throw LIZIZ(i, "No support annotation found.", new Object[0]);
                }
                bLJII = C2270161Dmd.LJII(clsLJI);
                bArr[i] = bLJII;
            } else {
                throw LIZIZ(i, "Parameter type must not include a type variable or wildcard: %s", type);
            }
        }
        int i2 = this.LJIIL;
        if (i2 != -1 && i2 != length - 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Please put the @Callback parameter in the last position, current position is ");
            sb.append(this.LJIIL + 1);
            String strRelease = StringBuilderCache.release(sb);
            BdpLogger.e("IPC_ServiceMethod", strRelease);
            if (C2270161Dmd.LJIIIZ()) {
                throw new IllegalArgumentException(strRelease);
            }
        }
        return new C2270021DmP(this);
    }

    public C2270031DmQ(Method method) {
        this.LIZ = method;
        this.LJIILJJIL = method.getReturnType();
        this.LIZIZ = method.getParameterAnnotations();
        this.LIZJ = method.getGenericParameterTypes();
    }

    public final RuntimeException LIZIZ(int i, String str, Object... objArr) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" (parameter #");
        sb.append(i + 1);
        sb.append(")");
        String str2 = String.format(StringBuilderCache.release(sb), objArr);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str2);
        sb2.append("\n    for method ");
        sb2.append(this.LIZ.getDeclaringClass().getSimpleName());
        sb2.append(".");
        sb2.append(this.LIZ.getName());
        return new IllegalArgumentException(StringBuilderCache.release(sb2), null);
    }
}
