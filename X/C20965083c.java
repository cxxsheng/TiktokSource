package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.083c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C20965083c {

    @SerializedName("interface")
    public final String LIZ;

    @SerializedName("methods")
    public final List<String> LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20965083c) {
            return CheckNpe.checkEqual(((C20965083c) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShareBinder:%s,%s", LIZJ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C20965083c() {
        this("", CollectionsKt__CollectionsKt.emptyList());
    }

    public C20965083c(String str, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
