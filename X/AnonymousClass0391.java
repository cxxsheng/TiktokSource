package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0391, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0391 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("blockControl")
    public final List<Map<String, C1236970iBY>> LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnonymousClass0391) {
            return CheckNpe.checkEqual(((AnonymousClass0391) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BinderTrafficConfig:%s,%s", LIZJ());
    }

    public final List<Map<String, C1236970iBY>> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public AnonymousClass0391() {
        this(false, new ArrayList());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AnonymousClass0391(boolean z, List<? extends Map<String, C1236970iBY>> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
