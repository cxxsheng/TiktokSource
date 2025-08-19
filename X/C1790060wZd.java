package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wZd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790060wZd {
    public static final /* synthetic */ int LJ = 0;

    @SerializedName(alternate = {"LIZ"}, value = "componentId")
    public final String LIZ;

    @SerializedName(alternate = {"LIZIZ"}, value = "uid")
    public final String LIZIZ;

    @SerializedName(alternate = {"LIZJ"}, value = "showCount")
    public int LIZJ;

    @SerializedName(alternate = {"LIZLLL"}, value = "domain")
    public final String LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1790060wZd) {
            return CheckNpe.checkEqual(((C1790060wZd) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PzComponentInfoEntity:%s,%s,%s,%s", LIZJ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C1790060wZd() {
        this("DEFAULT_COMPONENT_ID", "DEFAULT_UID", 0, "homepage");
    }

    public final void LJFF(int i) {
        this.LIZJ = i;
    }

    public C1790060wZd(String componentId, String uid, int i, String domain) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(domain, "domain");
        this.LIZ = componentId;
        this.LIZIZ = uid;
        this.LIZJ = i;
        this.LIZLLL = domain;
    }
}
