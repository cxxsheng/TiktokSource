package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FXu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C395990FXu {

    @SerializedName("type_black_list")
    public final Map<Integer, List<Integer>> LIZ;

    @SerializedName("ext_disallow")
    public final List<C395960FXr> LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C395990FXu) {
            return CheckNpe.checkEqual(((C395990FXu) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ConsecutiveChatFakeChatConfig$MessageConfig:%s,%s", LIZIZ());
    }

    public final List<C395960FXr> LIZ() {
        return this.LIZIZ;
    }

    public final Map<Integer, List<Integer>> LIZJ() {
        return this.LIZ;
    }

    public C395990FXu() {
        this(MapsKt__MapsKt.mapOf(TuplesKt.to(1, CollectionsKt__CollectionsJVMKt.listOf(-1)), TuplesKt.to(21, CollectionsKt__CollectionsJVMKt.listOf(2106)), TuplesKt.to(73, CollectionsKt__CollectionsJVMKt.listOf(-1)), TuplesKt.to(1001, CollectionsKt__CollectionsJVMKt.listOf(-1))), CollectionsKt__CollectionsKt.listOf((Object[]) new C395960FXr[]{new C395960FXr("a:is_from_robot", "contains", ""), new C395960FXr("s:is_recalled", "=", "true"), new C395960FXr("a:auto_msg", "contains", "")}));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C395990FXu(Map<Integer, ? extends List<Integer>> typeBlackList, List<C395960FXr> extDisallow) {
        Intrinsics.checkNotNullParameter(typeBlackList, "typeBlackList");
        Intrinsics.checkNotNullParameter(extDisallow, "extDisallow");
        this.LIZ = typeBlackList;
        this.LIZIZ = extDisallow;
    }
}
