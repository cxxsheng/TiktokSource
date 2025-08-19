package X;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Bs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2118908Bs {

    @SerializedName("event")
    public final String LIZ;

    @SerializedName("data")
    public final JsonObject LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2118908Bs) {
            return CheckNpe.checkEqual(((C2118908Bs) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EventModel:%s,%s", LIZJ());
    }

    public final JsonObject LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C2118908Bs(String event, JsonObject data) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = event;
        this.LIZIZ = data;
    }
}
