package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.deeplink.IZlinkDepend;

/* renamed from: X.0HyX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C462740HyX {
    public static void LIZ(String str, String str2) {
        LIZLLL(3, str, str2, null);
    }

    public static void LIZIZ(String str, String str2) {
        LIZLLL(6, str, str2, null);
    }

    public static void LIZJ(String str, String str2) {
        LIZLLL(4, str, str2, null);
    }

    public static void LIZLLL(int i, String str, String str2, Throwable th) {
        if (C21721219st.LIZ() != null) {
            IZlinkDepend iZlinkDependLIZ = C21721219st.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ZlinkApi_");
            sb.append(str);
            iZlinkDependLIZ.log(i, StringBuilderCache.release(sb), str2, th);
        }
    }
}
