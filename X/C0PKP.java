package X;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0PKP, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PKP {

    @SerializedName("preRequestSuccess")
    public Boolean LIZ;

    @SerializedName("responseData")
    public JsonObject LIZIZ;

    @SerializedName("pendingIMArray")
    public List<String> LIZJ;

    @SerializedName("roomContext")
    public C0PKQ LIZLLL;

    public final void LIZ(List<String> list) {
        this.LIZJ = list;
    }

    public final void LIZIZ(Boolean bool) {
        this.LIZ = bool;
    }

    public final void LIZJ(JsonObject jsonObject) {
        this.LIZIZ = jsonObject;
    }

    public final void LIZLLL(C0PKQ c0pkq) {
        this.LIZLLL = c0pkq;
    }
}
