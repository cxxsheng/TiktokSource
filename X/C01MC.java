package X;

import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* renamed from: X.01MC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01MC {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(String str) {
        if (str == null) {
            str = "";
        }
        return CollectionsKt__CollectionsJVMKt.listOf(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("scheme", str)));
    }
}
