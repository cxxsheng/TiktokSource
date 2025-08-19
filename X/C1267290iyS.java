package X;

import bytedance.io.BdFile;
import java.io.File;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.0iyS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1267290iyS {
    public final List<InterfaceC1267250iyO> LIZ = new LinkedList();

    public static BdFile LIZ(File file) {
        if (file instanceof BdFile) {
            return (BdFile) file;
        }
        return new BdFile(file.getPath());
    }

    public final String LIZIZ(String str) {
        if (str == null) {
            return str;
        }
        C1267240iyN c1267240iyN = new C1267240iyN(str);
        return new C1267260iyP(this.LIZ, 0, c1267240iyN).LIZ(c1267240iyN).LIZ;
    }

    public final String LIZJ(String str, String str2) {
        if (str2 == null) {
            return str2;
        }
        if (str != null && !str.isEmpty()) {
            if (!str2.isEmpty() && !str2.equals("/")) {
                if (str2.charAt(0) == '/' && str.equals("/")) {
                    return LIZIZ(str2);
                }
                C1267240iyN c1267240iyN = new C1267240iyN(str, str2);
                return new C1267260iyP(this.LIZ, 0, c1267240iyN).LIZ(c1267240iyN).LIZ;
            }
            return LIZIZ(str);
        }
        return LIZIZ(str2);
    }
}
