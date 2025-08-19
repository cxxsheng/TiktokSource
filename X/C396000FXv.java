package X;

import com.bytedance.im.core.client.IMEnum;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FXv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C396000FXv {

    @SerializedName("privilege")
    public final Map<Integer, List<Integer>> LIZ;

    @SerializedName("messages")
    public final C395990FXu LIZIZ;

    @SerializedName("achieve")
    public final Map<Integer, Integer> LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C396000FXv) {
            return CheckNpe.checkEqual(((C396000FXv) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ConsecutiveChatFakeChatConfig$ChatConfig:%s,%s,%s", LIZJ());
    }

    public final Map<Integer, Integer> LIZ() {
        return this.LIZJ;
    }

    public final C395990FXu LIZIZ() {
        return this.LIZIZ;
    }

    public final Map<Integer, List<Integer>> LIZLLL() {
        return this.LIZ;
    }

    public C396000FXv() {
        this(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(1, CollectionsKt__CollectionsJVMKt.listOf(193))), new C395990FXu(MapsKt__MapsKt.mapOf(TuplesKt.to(1, CollectionsKt__CollectionsJVMKt.listOf(-1)), TuplesKt.to(21, CollectionsKt__CollectionsJVMKt.listOf(2106)), TuplesKt.to(73, CollectionsKt__CollectionsJVMKt.listOf(-1)), TuplesKt.to(1001, CollectionsKt__CollectionsJVMKt.listOf(-1))), CollectionsKt__CollectionsKt.listOf((Object[]) new C395960FXr[]{new C395960FXr("a:is_from_robot", "contains", ""), new C395960FXr("s:is_recalled", "=", "true"), new C395960FXr("a:auto_msg", "contains", "")})), MapsKt__MapsKt.mapOf(TuplesKt.to(Integer.valueOf(IMEnum.ConversationType.SINGLE_CHAT), 2), TuplesKt.to(Integer.valueOf(IMEnum.ConversationType.GROUP_CHAT), 2)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C396000FXv(Map<Integer, ? extends List<Integer>> privilege, C395990FXu messages, Map<Integer, Integer> achieveConfig) {
        Intrinsics.checkNotNullParameter(privilege, "privilege");
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(achieveConfig, "achieveConfig");
        this.LIZ = privilege;
        this.LIZIZ = messages;
        this.LIZJ = achieveConfig;
    }
}
