package X;

import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0LS7, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LS7 {
    public final String LIZ;
    public final String LIZIZ;

    public final Map<String, String> LIZ() {
        Pair[] pairArr = new Pair[1];
        String str = this.LIZ;
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("item_id", str);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        String str2 = this.LIZIZ;
        if (str2 != null) {
            mapMutableMapOf.put("text", str2);
        }
        return mapMutableMapOf;
    }

    public C0LS7(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
