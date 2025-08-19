package X;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0PKJ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PKJ {

    @SerializedName("preRequestSuccess")
    public Boolean LIZ;

    @SerializedName("responseData")
    public JsonObject LIZIZ;

    @SerializedName("pendingIMArray")
    public List<String> LIZJ;

    @SerializedName("roomContext")
    public C0PKM LIZLLL;

    @SerializedName("toolbarData")
    public JsonObject LJ;

    @SerializedName("settings")
    public JsonObject LJFF;

    @SerializedName("isAudienceEntranceShow")
    public Boolean LJI;

    public final void LIZ(Boolean bool) {
        this.LJI = bool;
    }

    public final void LIZIZ(List<String> list) {
        this.LIZJ = list;
    }

    public final void LIZJ(Boolean bool) {
        this.LIZ = bool;
    }

    public final void LIZLLL(JsonObject jsonObject) {
        this.LIZIZ = jsonObject;
    }

    public final void LJ(C0PKM c0pkm) {
        this.LIZLLL = c0pkm;
    }

    public final void LJFF(JsonObject jsonObject) {
        this.LJFF = jsonObject;
    }

    public final void LJI(JsonObject jsonObject) {
        this.LJ = jsonObject;
    }
}
