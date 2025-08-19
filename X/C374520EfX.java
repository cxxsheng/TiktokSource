package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EfX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C374520EfX {
    public final String LIZ;
    public final Map<String, String> LIZIZ;

    public final String LIZ(String column) {
        Intrinsics.checkNotNullParameter(column, "column");
        String str = this.LIZIZ.get(column);
        if (str == null) {
            return "";
        }
        return str;
    }

    public C374520EfX(String id, Map<String, String> dataMap) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(dataMap, "dataMap");
        this.LIZ = id;
        this.LIZIZ = dataMap;
    }
}
