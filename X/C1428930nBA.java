package X;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nBA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1428930nBA {

    @SerializedName("value")
    public final Object LIZ;

    public C1428930nBA() {
        this(new JsonObject());
    }

    public C1428930nBA(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = value;
    }
}
