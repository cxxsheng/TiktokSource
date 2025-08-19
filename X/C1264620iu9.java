package X;

import android.content.Context;
import com.bytedance.crash.ensure.EnsureApi;
import java.io.File;

/* renamed from: X.0iu9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1264620iu9 {
    public static boolean LIZ;
    public static volatile int LIZIZ;
    public static volatile String LIZJ;
    public static boolean LIZLLL;

    public static boolean LIZLLL() {
        if (C1264630iuA.LIZ != null) {
            return true;
        }
        return false;
    }

    public static void LIZJ() {
        if (C1264680iuF.LIZ == null) {
            synchronized (C1264680iuF.class) {
                if (C1264680iuF.LIZ == null) {
                    C1264680iuF.LIZ = new C1264680iuF();
                }
            }
        }
    }

    public static void LIZ() {
        if (C1263980it7.LIZIZ == null) {
            synchronized (C1263980it7.class) {
                if (C1263980it7.LIZIZ == null) {
                    C1263980it7.LIZIZ = new C1263980it7(C1264990iuk.LJ());
                }
            }
        }
        C1265590ivi c1265590iviLIZ = C1265590ivi.LIZ();
        if (c1265590iviLIZ != null) {
            c1265590iviLIZ.LIZIZ();
        }
        EnsureApi.LIZ();
    }

    public static void LIZIZ(Context context, File file) {
        if (C1264630iuA.LIZ == null) {
            synchronized (C1264630iuA.class) {
                if (C1264630iuA.LIZ == null) {
                    C1264630iuA.LIZ = new C1264630iuA(context, file);
                }
            }
        }
    }
}
