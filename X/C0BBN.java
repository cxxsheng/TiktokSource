package X;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BBN, reason: invalid class name */
/* loaded from: classes52.dex */
public class C0BBN {

    @SerializedName("status_code")
    public int LIZ;

    @SerializedName("status_message")
    public String LIZIZ = "";

    @SerializedName("data")
    public List<C0BBR> LIZJ;

    @SerializedName("cursor")
    public long LIZLLL;

    @SerializedName("has_more")
    public boolean LJ;

    @SerializedName("log_pb")
    public JsonObject LJFF;

    @SerializedName("global_doodle_config")
    public JsonObject LJI;

    public final void LJIIL() {
        this.LJ = true;
    }

    public final long LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LJ;
    }

    public final List<C0BBR> LJFF() {
        return this.LIZJ;
    }

    public final JsonObject LJI() {
        return this.LJFF;
    }

    public final int LJIIIIZZ() {
        return this.LIZ;
    }

    public final String LJIIIZ() {
        return this.LIZIZ;
    }

    public C0BBN LIZ() {
        C0BBN c0bbn = new C0BBN();
        LIZIZ(c0bbn);
        return c0bbn;
    }

    public final String LJ() {
        JsonElement jsonElement;
        String asString;
        JsonObject jsonObject = this.LJFF;
        if (jsonObject == null || (jsonElement = jsonObject.get("impr_id")) == null || (asString = jsonElement.getAsString()) == null) {
            return "";
        }
        return asString;
    }

    public final boolean LJII() {
        JsonElement jsonElement;
        JsonObject jsonObject = this.LJI;
        if (jsonObject != null && (jsonElement = jsonObject.get("show_recommend")) != null) {
            return jsonElement.getAsBoolean();
        }
        return false;
    }

    public final void LJIIJJI(long j) {
        this.LIZLLL = j;
    }

    public final void LJIILIIL(List<C0BBR> list) {
        this.LIZJ = list;
    }

    public final void LJIILJJIL(JsonObject jsonObject) {
        this.LJFF = jsonObject;
    }

    public final C0BBN LJIIJ(C0BBN c0bbn) {
        List<C0BBR> list;
        List<C0BBR> list2;
        C0BBN c0bbnLIZ = LIZ();
        if (c0bbn != null && (list = c0bbn.LIZJ) != null && (list2 = c0bbnLIZ.LIZJ) != null) {
            list2.addAll(0, list);
        }
        return c0bbnLIZ;
    }

    public final void LIZIZ(C0BBN response) {
        Intrinsics.checkNotNullParameter(response, "response");
        response.LIZ = this.LIZ;
        response.LIZIZ = this.LIZIZ;
        ArrayList arrayList = new ArrayList();
        response.LIZJ = arrayList;
        List<C0BBR> list = this.LIZJ;
        if (list != null) {
            arrayList.addAll(list);
        }
        response.LIZLLL = this.LIZLLL;
        response.LJ = this.LJ;
        response.LJFF = this.LJFF;
        response.LJI = this.LJI;
    }
}
