package X;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.01QX, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01QX {

    @SerializedName("eventMap")
    public final Map<String, JsonObject> LIZ;

    public final Map<String, JsonObject> LIZ() {
        return this.LIZ;
    }

    public C01QX() {
        this(MapsKt__MapsKt.hashMapOf(TuplesKt.to("wallet_pay_by_sdk", new JsonObject())));
    }

    public C01QX(Map<String, JsonObject> map) {
        this.LIZ = map;
    }
}
