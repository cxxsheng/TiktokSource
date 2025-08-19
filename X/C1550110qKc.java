package X;

import com.bytedance.ies.xbridge.XReadableMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qKc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1550110qKc {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final XReadableMap LJI;
    public final Map<String, Object> LJII;

    public C1550110qKc(String label, String tag, String str, String str2, String str3, String str4, XReadableMap xReadableMap, Map map, int i) {
        str = (i & 4) != 0 ? null : str;
        str2 = (i & 8) != 0 ? null : str2;
        str3 = (i & 16) != 0 ? null : str3;
        str4 = (i & 32) != 0 ? null : str4;
        xReadableMap = (i & 64) != 0 ? null : xReadableMap;
        map = (i & 128) != 0 ? null : map;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = label;
        this.LIZIZ = tag;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = xReadableMap;
        this.LJII = map;
    }
}
