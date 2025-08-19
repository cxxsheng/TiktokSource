package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17nw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21180917nw {

    @SerializedName("balance_info")
    public Map<String, C21191417pd> LIZ = MapsKt__MapsKt.emptyMap();

    @SerializedName("rebate_info")
    public C21185017ob LIZIZ;

    public final void LIZIZ(C21185017ob c21185017ob) {
        this.LIZIZ = c21185017ob;
    }

    public final void LIZ(Map<String, C21191417pd> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.LIZ = map;
    }
}
