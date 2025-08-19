package X;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O0Y, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O0Y extends C0O1N {

    @SerializedName("children")
    public final JsonArray LJFF;

    @SerializedName("group_options")
    public final JsonObject LJI;

    public final JsonArray LJI() {
        return this.LJFF;
    }

    public final JsonObject LJII() {
        return this.LJI;
    }

    @Override // X.C0O1N
    public final AbstractC616920O1n LJFF(C0O1N c0o1n, List siblings) {
        Intrinsics.checkNotNullParameter(siblings, "siblings");
        return C0O1M.LIZ(c0o1n, this, siblings);
    }

    public C0O0Y(String str, String str2, String str3, C617000O1v c617000O1v, JsonObject jsonObject, JsonArray jsonArray, JsonObject jsonObject2) {
        super(str, str2, str3, c617000O1v, jsonObject);
        this.LJFF = jsonArray;
        this.LJI = jsonObject2;
    }
}
