package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0iT6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1247850iT6 {

    @SerializedName("default_api_info")
    public final C1247820iT3 LIZ;

    @SerializedName("api_info_list")
    public final CopyOnWriteArrayList<C1247820iT3> LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1247850iT6) {
            return CheckNpe.checkEqual(((C1247850iT6) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ApiConfig:%s,%s", LIZJ());
    }

    public final CopyOnWriteArrayList<C1247820iT3> LIZ() {
        return this.LIZIZ;
    }

    public final C1247820iT3 LIZIZ() {
        return this.LIZ;
    }

    public C1247850iT6() {
        this(new C1247820iT3(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), null, null, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList()), new CopyOnWriteArrayList());
    }

    public C1247850iT6(C1247820iT3 c1247820iT3, CopyOnWriteArrayList<C1247820iT3> copyOnWriteArrayList) {
        this.LIZ = c1247820iT3;
        this.LIZIZ = copyOnWriteArrayList;
    }
}
