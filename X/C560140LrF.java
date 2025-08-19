package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LrF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C560140LrF {

    @SerializedName("prefix_dictionary")
    public final Map<Integer, Map<String, String>> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C560140LrF) && Intrinsics.areEqual(this.LIZ, ((C560140LrF) obj).LIZ);
    }

    public final int hashCode() {
        Map<Integer, Map<String, String>> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImFTSOptimizeSearchTypeConfig(prefixDictionary=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<Integer, Map<String, String>> LIZ() {
        return this.LIZ;
    }

    public C560140LrF() {
        this(MapsKt__MapsKt.mapOf(TuplesKt.to(105, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("default_hint", "[分享评论]"))), TuplesKt.to(110, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("default_hint", "[卡片]"))), TuplesKt.to(118, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("default_hint", "[交换答案]"))), TuplesKt.to(19, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("default_hint", "[话题]"))), TuplesKt.to(21, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("default_hint", "[直播]"))), TuplesKt.to(22, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("default_hint", "[音乐]"))), TuplesKt.to(24, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("default_hint", "[游戏]"))), TuplesKt.to(26, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("default_hint", "[网页]"))), TuplesKt.to(5, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("default_hint", "[表情]"))), TuplesKt.to(502, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("default_hint", "[位置]"))), TuplesKt.to(77, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("default_hint", "[分享图文]"))), TuplesKt.to(8, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("default_hint", "[分享视频]")))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C560140LrF(Map<Integer, ? extends Map<String, String>> map) {
        this.LIZ = map;
    }
}
