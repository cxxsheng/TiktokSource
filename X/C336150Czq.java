package X;

import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Czq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C336150Czq {
    public static SlcCommonAction LIZ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        return new SlcCommonAction("openSchema", MapsKt__MapsKt.mapOf(TuplesKt.to("schema", schema), TuplesKt.to("btm_fields", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("btm_code", "a1.b8094.c7963.d8736")))));
    }
}
