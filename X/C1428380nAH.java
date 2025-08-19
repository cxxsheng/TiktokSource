package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nAH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1428380nAH {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Map<String, String> LJ;

    public C1428380nAH(String itemId, String itemType, String str, String str2, Map map, int i) {
        str = (i & 4) != 0 ? null : str;
        str2 = (i & 8) != 0 ? null : str2;
        map = (i & 16) != 0 ? null : map;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        this.LIZ = itemId;
        this.LIZIZ = itemType;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = map;
    }
}
