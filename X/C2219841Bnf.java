package X;

import android.content.Context;
import java.io.File;

/* renamed from: X.1Bnf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2219841Bnf {
    public static Context LIZ(Context context) {
        return context.createDeviceProtectedStorageContext();
    }

    public static File LIZIZ(Context context) {
        return context.getDataDir();
    }

    public static boolean LIZJ(Context context) {
        return context.isDeviceProtectedStorage();
    }
}
