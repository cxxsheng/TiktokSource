package X;

import com.google.gson.JsonObject;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ek1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C377300Ek1 {
    public final String LIZ;
    public final Map<String, JsonObject> LIZIZ;
    public final String LIZJ;

    public C377300Ek1(String rowId, Map<String, JsonObject> tableRowMap, String dbScene) {
        Intrinsics.checkNotNullParameter(rowId, "rowId");
        Intrinsics.checkNotNullParameter(tableRowMap, "tableRowMap");
        Intrinsics.checkNotNullParameter(dbScene, "dbScene");
        this.LIZ = rowId;
        this.LIZIZ = tableRowMap;
        this.LIZJ = dbScene;
    }
}
