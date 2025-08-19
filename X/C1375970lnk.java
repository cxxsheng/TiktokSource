package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lnk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1375970lnk {
    public final String LIZ;
    public final List<C1376170lo4> LIZIZ;

    public C1375970lnk() {
        this((String) null, 3);
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1375970lnk) {
            return CheckNpe.checkEqual(((C1375970lnk) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EraseMosaicSelectInfo:%s,%s", LIZIZ());
    }

    public static C1375970lnk LIZ(C1375970lnk c1375970lnk) {
        String uuid = c1375970lnk.LIZ;
        List<C1376170lo4> selected = c1375970lnk.LIZIZ;
        c1375970lnk.getClass();
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(selected, "selected");
        List selected2 = CollectionsKt___CollectionsKt.toMutableList((Collection) selected);
        Intrinsics.checkNotNullParameter(selected2, "selected");
        return new C1375970lnk(uuid, (List<C1376170lo4>) selected2);
    }

    public C1375970lnk(String uuid, List<C1376170lo4> selected) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(selected, "selected");
        this.LIZ = uuid;
        this.LIZIZ = selected;
    }

    public /* synthetic */ C1375970lnk(String str, int i) {
        ArrayList arrayList;
        str = (i & 1) != 0 ? UUID.randomUUID().toString() : str;
        if ((i & 2) != 0) {
            arrayList = new ArrayList();
        } else {
            arrayList = null;
        }
        this(str, arrayList);
    }
}
