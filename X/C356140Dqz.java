package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dqz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C356140Dqz {

    @SerializedName("ex_params")
    public final Map<String, Object> LIZ;

    @SerializedName("query_params")
    public final String LIZIZ;

    @SerializedName("yata_param")
    public final String LIZJ;

    @SerializedName("yata_version")
    public final String LIZLLL;

    public C356140Dqz() {
        this(MapsKt__MapsKt.emptyMap(), "", "", "");
    }

    public C356140Dqz(Map<String, ? extends Object> exParams, String queryParams, String yataParam, String yataVersion) {
        Intrinsics.checkNotNullParameter(exParams, "exParams");
        Intrinsics.checkNotNullParameter(queryParams, "queryParams");
        Intrinsics.checkNotNullParameter(yataParam, "yataParam");
        Intrinsics.checkNotNullParameter(yataVersion, "yataVersion");
        this.LIZ = exParams;
        this.LIZIZ = queryParams;
        this.LIZJ = yataParam;
        this.LIZLLL = yataVersion;
    }
}
