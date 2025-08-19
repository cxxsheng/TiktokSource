package X;

import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0vxO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1766350vxO {
    public static String LIZ = "VESDK-";
    public static byte LIZIZ = 7;
    public static volatile InterfaceC1766140vx3 LIZJ = new C1766360vxP();

    public static void LIZ(String str, String str2) {
        if ((LIZIZ & 8) != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZ);
            sb.append(str);
            LIZJ.Log((byte) 8, StringBuilderCache.release(sb), str2);
        }
    }

    public static void LIZIZ(String str, String str2) {
        if ((LIZIZ & 1) != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZ);
            sb.append(str);
            LIZJ.Log((byte) 1, StringBuilderCache.release(sb), str2);
        }
    }

    public static void LIZLLL(String str, String str2) {
        if ((LIZIZ & 4) != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZ);
            sb.append(str);
            LIZJ.Log((byte) 4, StringBuilderCache.release(sb), str2);
        }
    }

    public static void LJ(String str, String str2) {
        if ((LIZIZ & 2) != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZ);
            sb.append(str);
            LIZJ.Log((byte) 2, StringBuilderCache.release(sb), str2);
        }
    }

    public static void LIZJ(String str, String str2, Throwable th) {
        if ((LIZIZ & 1) != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZ);
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            InterfaceC1766140vx3 interfaceC1766140vx3 = LIZJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str2);
            sb2.append("\n***StackTrace***\n");
            sb2.append(Log.getStackTraceString(th));
            interfaceC1766140vx3.Log((byte) 1, strRelease, StringBuilderCache.release(sb2));
        }
    }

    public static void LJFF(String str, String str2, Throwable th) {
        if ((LIZIZ & 2) != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZ);
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            InterfaceC1766140vx3 interfaceC1766140vx3 = LIZJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str2);
            sb2.append("\n***StackTrace***\n");
            sb2.append(Log.getStackTraceString(th));
            interfaceC1766140vx3.Log((byte) 2, strRelease, StringBuilderCache.release(sb2));
        }
    }
}
