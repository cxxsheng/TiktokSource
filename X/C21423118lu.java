package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18lu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21423118lu {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("is_positive")
    public final boolean LIZJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C21423118lu() {
        this("", "", false);
    }

    public C21423118lu(String id, String name, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = id;
        this.LIZIZ = name;
        this.LIZJ = z;
    }
}
