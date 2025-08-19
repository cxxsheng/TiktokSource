package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FLH, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1FLH {

    @SerializedName("entry_id")
    public final String LIZ;

    @SerializedName("resource_id")
    public final String LIZIZ;

    @SerializedName("cycle_id")
    public final String LIZJ;

    @SerializedName("version")
    public int LIZLLL;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public C1FLH() {
        this("", "", "", 0);
    }

    public C1FLH(String entryId, String resourceId, String cycleId, int i) {
        Intrinsics.checkNotNullParameter(entryId, "entryId");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(cycleId, "cycleId");
        this.LIZ = entryId;
        this.LIZIZ = resourceId;
        this.LIZJ = cycleId;
        this.LIZLLL = i;
    }
}
