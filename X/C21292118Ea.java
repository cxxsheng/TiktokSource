package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18Ea, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21292118Ea {
    public final String LIZ;
    public final long LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public String LJ;
    public String LJFF;
    public JSONObject LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21292118Ea) {
            return CheckNpe.checkEqual(((C21292118Ea) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NovelPluginReportParams:%s,%s", LIZ());
    }

    public C21292118Ea(String enterFrom, long j) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = enterFrom;
        this.LIZIZ = j;
        this.LIZJ = "";
        this.LJ = "";
        this.LJI = new JSONObject();
    }
}
