package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bB3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967580bB3 {

    @SerializedName("star_status")
    public final int LIZ;

    @SerializedName("star_info")
    public final C958540awT LIZIZ;

    @SerializedName("star_tasks")
    public final List<C368340EPl> LIZJ;

    @SerializedName("is_show_icon")
    public final int LIZLLL;

    @SerializedName("has_new_task")
    public final int LJ;

    @SerializedName("is_show_yellow")
    public final int LJFF;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C967580bB3) {
            return CheckNpe.checkEqual(((C967580bB3) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GetAnchorStarStatusResponseData:%s,%s,%s,%s,%s,%s", LIZJ());
    }

    public final C958540awT LIZ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final boolean LJI() {
        if (this.LIZLLL != 0) {
            return true;
        }
        return false;
    }

    public final boolean LJFF() {
        return !this.LIZJ.isEmpty();
    }

    public final boolean LJII() {
        if (this.LJ != 0 || this.LJFF == 1) {
            return true;
        }
        return false;
    }

    public final C368340EPl LIZIZ() {
        Object next;
        Iterator<T> it = this.LIZJ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C368340EPl) next).LIZJ() == 1) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (C368340EPl) next;
    }

    public final List<String> LJ() {
        List<C368340EPl> list = this.LIZJ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C368340EPl) it.next()).LIZ());
        }
        return arrayList;
    }

    public C967580bB3(int i, C958540awT anchorStarOpenInfo, List<C368340EPl> starTasks, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(anchorStarOpenInfo, "anchorStarOpenInfo");
        Intrinsics.checkNotNullParameter(starTasks, "starTasks");
        this.LIZ = i;
        this.LIZIZ = anchorStarOpenInfo;
        this.LIZJ = starTasks;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = i4;
    }
}
