package X;

import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14sr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20447014sr {
    public final String LIZ;
    public final Map<String, C20447314su> LIZIZ;
    public final List<String> LIZJ;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C20447014sr(String name, Map<String, C20447314su> columnMap, String createSql) {
        this(name, columnMap, (List<String>) CollectionsKt__CollectionsJVMKt.listOf(createSql));
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(columnMap, "columnMap");
        Intrinsics.checkNotNullParameter(createSql, "createSql");
    }

    public C20447014sr(String name, Map<String, C20447314su> columnMap, List<String> createSql) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(columnMap, "columnMap");
        Intrinsics.checkNotNullParameter(createSql, "createSql");
        this.LIZ = name;
        this.LIZIZ = columnMap;
        this.LIZJ = createSql;
    }
}
