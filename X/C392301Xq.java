package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* renamed from: X.01Xq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C392301Xq {
    public final List<String> LIZ;

    public C392301Xq() {
        this(null);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommandPatternsModel:%s", this.LIZ);
    }

    public C392301Xq(Object obj) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("10位中文口令");
        this.LIZ = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C392301Xq)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C392301Xq) obj).LIZ}, new Object[]{this.LIZ});
    }
}
