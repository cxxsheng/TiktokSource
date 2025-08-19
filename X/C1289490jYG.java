package X;

import android.content.Context;
import java.io.File;

/* renamed from: X.0jYG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1289490jYG {
    public static File[] LIZ(Context context) {
        return context.getExternalCacheDirs();
    }

    public static File[] LIZJ(Context context) {
        return context.getObbDirs();
    }

    public static File[] LIZIZ(Context context, String str) {
        return context.getExternalFilesDirs(str);
    }
}
