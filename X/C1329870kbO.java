package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0kbO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1329870kbO {

    @SerializedName("label_name")
    public String LIZ;

    @SerializedName("tab_name")
    public String LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1329870kbO) {
            return CheckNpe.checkEqual(((C1329870kbO) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TopicDetailTab:%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C1329870kbO() {
        this("", "");
    }

    public C1329870kbO(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
