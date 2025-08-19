package X;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.021e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5627021e {
    public static final Map<String, Integer> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("uid", 0), TuplesKt.to("did", 1), TuplesKt.to("session_id", 2), TuplesKt.to("http", 3), TuplesKt.to("url_like", 5));

    public static final String LIZ(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 5 ? "unknown_data_type" : "url_like" : "http" : "session_id" : "did" : "uid";
    }
}
