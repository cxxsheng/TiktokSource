package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TM6, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TM6 {

    @SerializedName("beautify_used_info")
    public final List<C0TM5> LIZ;

    public final List<C0TM5> LIZIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BeautifyUsedInfo:%s", this.LIZ);
    }

    public C0TM6() {
        this(new CopyOnWriteArrayList());
    }

    public final C0TM6 LIZ() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(this.LIZ);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            C0TM5 c0tm5 = (C0TM5) it.next();
            arrayList.add(new C0TM5(c0tm5.LJII(), c0tm5.LIZIZ(), c0tm5.LIZ(), c0tm5.LIZLLL(), c0tm5.LJ(), "", ""));
        }
        return new C0TM6(arrayList);
    }

    public C0TM6(List<C0TM5> info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.LIZ = info;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0TM6)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0TM6) obj).LIZ}, new Object[]{this.LIZ});
    }
}
