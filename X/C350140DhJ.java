package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DhJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350140DhJ {

    @SerializedName("ex_params")
    public final Map<String, Object> LIZ;

    @SerializedName("query_params")
    public final String LIZIZ;

    @SerializedName("yata_version")
    public final String LIZJ;

    public final Map<String, Object> LIZ() {
        return this.LIZ;
    }

    public C350140DhJ() {
        this(null, null, "");
    }

    public C350140DhJ(Map<String, ? extends Object> map, String str, String yataVersion) {
        Intrinsics.checkNotNullParameter(yataVersion, "yataVersion");
        this.LIZ = map;
        this.LIZIZ = str;
        this.LIZJ = yataVersion;
    }
}
