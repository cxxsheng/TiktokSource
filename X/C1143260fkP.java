package X;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fkP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1143260fkP {

    @SerializedName("calendar")
    public final List<C1143290fkS> LIZ;

    @SerializedName("polaris_data")
    public final JsonElement LIZIZ;

    public final List<C1143290fkS> LIZ() {
        return this.LIZ;
    }

    public final JsonElement LIZIZ() {
        return this.LIZIZ;
    }

    public C1143260fkP() {
        this(new ArrayList(), null);
    }

    public C1143260fkP(List<C1143290fkS> calendars, JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(calendars, "calendars");
        this.LIZ = calendars;
        this.LIZIZ = jsonElement;
    }
}
