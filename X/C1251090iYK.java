package X;

import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import com.ss.android.ugc.route_monitor.ComponentType;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0iYK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1251090iYK {
    @JvmStatic
    public static C1251120iYN LIZIZ(Intent intent, boolean z) {
        String className;
        String string;
        C1251120iYN c1251120iYN = new C1251120iYN(false, 7);
        String str = "";
        c1251120iYN.LIZIZ = "";
        c1251120iYN.LIZJ = z;
        c1251120iYN.LJI = new Intent(intent);
        ComponentName component = intent.getComponent();
        if (component == null || (className = component.getClassName()) == null) {
            className = "";
        }
        c1251120iYN.LJII = className;
        c1251120iYN.LJIIIIZZ = ComponentType.RECEIVER;
        Uri data = intent.getData();
        if (data != null && (string = data.toString()) != null) {
            str = string;
        }
        c1251120iYN.LJ = str;
        return c1251120iYN;
    }

    @JvmStatic
    public static C1251120iYN LIZJ(Intent intent, boolean z) {
        String className;
        String string;
        C1251120iYN c1251120iYN = new C1251120iYN(false, 7);
        String str = "";
        c1251120iYN.LIZIZ = "";
        c1251120iYN.LIZJ = z;
        c1251120iYN.LJI = new Intent(intent);
        ComponentName component = intent.getComponent();
        if (component == null || (className = component.getClassName()) == null) {
            className = "";
        }
        c1251120iYN.LJII = className;
        c1251120iYN.LJIIIIZZ = ComponentType.SERVICE;
        Uri data = intent.getData();
        if (data != null && (string = data.toString()) != null) {
            str = string;
        }
        c1251120iYN.LJ = str;
        return c1251120iYN;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013d A[PHI: r5
      0x013d: PHI (r5v9 boolean) = (r5v5 boolean), (r5v5 boolean), (r5v10 boolean) binds: [B:75:0x0150, B:77:0x0160, B:70:0x013c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0183  */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v7, types: [boolean] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1251120iYN LIZ(android.content.Context r10, android.content.Intent r11, java.lang.String r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1251090iYK.LIZ(android.content.Context, android.content.Intent, java.lang.String, java.lang.String):X.0iYN");
    }
}
