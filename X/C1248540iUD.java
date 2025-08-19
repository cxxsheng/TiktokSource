package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0iUD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248540iUD {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;
    public final HashMap<String, Set<String>> LJ;
    public final List<String> LJFF;
    public final List<String> LJI;

    public C1248540iUD() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1248540iUD) {
            return CheckNpe.checkEqual(((C1248540iUD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BinderConfigManager$ShareConfig:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1248540iUD(Object obj) {
        HashMap<String, Set<String>> map = new HashMap<>();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
        this.LIZ = false;
        this.LIZIZ = false;
        this.LIZJ = false;
        this.LIZLLL = "legacy";
        this.LJ = map;
        this.LJFF = copyOnWriteArrayList;
        this.LJI = copyOnWriteArrayList2;
    }
}
