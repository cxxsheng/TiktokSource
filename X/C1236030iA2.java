package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iA2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1236030iA2 {

    @SerializedName("appjump_security")
    public final C1235920i9r LIZ;

    @SerializedName("route_security")
    public final C1235920i9r LIZIZ;

    @SerializedName("exported_mgr_security")
    public final C1235920i9r LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1236030iA2) {
            return CheckNpe.checkEqual(((C1236030iA2) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SquirtleSensitiveFilter:%s,%s,%s", LIZJ());
    }

    public final C1235920i9r LIZ() {
        return this.LIZ;
    }

    public final C1235920i9r LIZIZ() {
        return this.LIZJ;
    }

    public final C1235920i9r LIZLLL() {
        return this.LIZIZ;
    }

    public C1236030iA2() {
        this(new C1235920i9r(CollectionsKt__CollectionsJVMKt.listOf("none"), CollectionsKt__CollectionsJVMKt.listOf("none")), new C1235920i9r(CollectionsKt__CollectionsJVMKt.listOf("none"), CollectionsKt__CollectionsJVMKt.listOf("none")), new C1235920i9r(CollectionsKt__CollectionsJVMKt.listOf("none"), CollectionsKt__CollectionsJVMKt.listOf("none")));
    }

    public C1236030iA2(C1235920i9r appjump_security, C1235920i9r route_security, C1235920i9r exported_mgr_security) {
        Intrinsics.checkNotNullParameter(appjump_security, "appjump_security");
        Intrinsics.checkNotNullParameter(route_security, "route_security");
        Intrinsics.checkNotNullParameter(exported_mgr_security, "exported_mgr_security");
        this.LIZ = appjump_security;
        this.LIZIZ = route_security;
        this.LIZJ = exported_mgr_security;
    }
}
