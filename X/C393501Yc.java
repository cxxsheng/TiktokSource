package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Yc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C393501Yc {

    @SerializedName("scenes")
    public final ArrayList<String> LIZ;

    public final ArrayList<String> LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CertUploadFailVideoConfig:%s", this.LIZ);
    }

    public C393501Yc() {
        this(new ArrayList());
    }

    public C393501Yc(ArrayList<String> scenes) {
        Intrinsics.checkNotNullParameter(scenes, "scenes");
        this.LIZ = scenes;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C393501Yc)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C393501Yc) obj).LIZ}, new Object[]{this.LIZ});
    }
}
