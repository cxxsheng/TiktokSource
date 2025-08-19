package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.12r5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19926412r5 {

    @SerializedName("required_scopes")
    public Map<String, String> LIZ = MapsKt__MapsKt.emptyMap();

    @SerializedName("optional_scope_check")
    public Map<String, String> LIZIZ = MapsKt__MapsKt.emptyMap();

    @SerializedName("optional_scope_uncheck")
    public Map<String, String> LIZJ = MapsKt__MapsKt.emptyMap();

    @SerializedName("sensitive_scopes")
    public Map<String, ? extends Object> LIZLLL = MapsKt__MapsKt.emptyMap();

    public final Map<String, String> LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, String> LIZIZ() {
        return this.LIZJ;
    }

    public final Map<String, String> LIZJ() {
        return this.LIZ;
    }

    public final Map<String, Object> LIZLLL() {
        return this.LIZLLL;
    }
}
