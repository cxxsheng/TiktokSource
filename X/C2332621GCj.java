package X;

import com.coremedia.iso.boxes.MetaBox;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GCj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2332621GCj {

    @SerializedName("maxAge")
    public final Number LIZ;

    @SerializedName("version")
    public final String LIZIZ;

    @SerializedName(MetaBox.TYPE)
    public final JsonObject LIZJ;

    @SerializedName("expire")
    public Number LIZLLL;

    @SerializedName("marked")
    public Boolean LJ;

    public final Number LIZ() {
        return this.LIZLLL;
    }

    public final Boolean LIZIZ() {
        return this.LJ;
    }

    public final Number LIZJ() {
        return this.LIZ;
    }

    public final JsonObject LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C2332621GCj() {
        this(null, null, null, null, null);
    }

    public final String toString() {
        String string = LJII().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toJsonObject().toString()");
        return string;
    }

    public final JsonObject LJII() {
        JsonObject jsonObject = new JsonObject();
        Number number = this.LIZ;
        if (number != null) {
            jsonObject.addProperty("maxAge", number);
        }
        String str = this.LIZIZ;
        if (str != null) {
            jsonObject.addProperty("version", str);
        }
        Number number2 = this.LIZLLL;
        if (number2 != null) {
            jsonObject.addProperty("expire", number2);
        }
        JsonObject jsonObject2 = this.LIZJ;
        if (jsonObject2 != null) {
            jsonObject.add(MetaBox.TYPE, jsonObject2);
        }
        Boolean bool = this.LJ;
        if (bool != null) {
            bool.booleanValue();
            jsonObject.addProperty("marked", this.LJ);
        }
        return jsonObject;
    }

    public final void LJFF(Number number) {
        this.LIZLLL = number;
    }

    public final void LJI(Boolean bool) {
        this.LJ = bool;
    }

    public C2332621GCj(Number number, String str, JsonObject jsonObject, Number number2, Boolean bool) {
        this.LIZ = number;
        this.LIZIZ = str;
        this.LIZJ = jsonObject;
        this.LIZLLL = number2;
        this.LJ = bool;
    }
}
