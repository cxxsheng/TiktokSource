package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* renamed from: X.0Ddo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C347970Ddo {
    public static final /* synthetic */ int LIZLLL = 0;

    @SerializedName("schema")
    public final String LIZ;

    @SerializedName("params")
    public final C347980Ddp LIZIZ;

    @SerializedName("update_params")
    public final Map<String, String> LIZJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final C347980Ddp LIZIZ() {
        return this.LIZIZ;
    }

    public final Map<String, String> LIZJ() {
        return this.LIZJ;
    }

    public C347970Ddo() {
        this(null, null, null);
    }

    public C347970Ddo(String str, C347980Ddp c347980Ddp, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = c347980Ddp;
        this.LIZJ = map;
    }
}
