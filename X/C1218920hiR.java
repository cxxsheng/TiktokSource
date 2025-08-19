package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hiR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1218920hiR {

    @SerializedName("search_channel_list")
    public final List<String> LIZ;

    @SerializedName("scene_conf_v2")
    public final Map<String, C896080Yyp> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1218920hiR)) {
            return false;
        }
        C1218920hiR c1218920hiR = (C1218920hiR) obj;
        return Intrinsics.areEqual(this.LIZ, c1218920hiR.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1218920hiR.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Map<String, C896080Yyp> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SurlConfig(searchChannelList=");
        sb.append(this.LIZ);
        sb.append(", sceneConf=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, C896080Yyp> LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public C1218920hiR() {
        this(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"fe_lynx_main_search_card_v1", "fe_lynx_main_search_card_v2", "fe_lynx_main_v2_normal", "fe_lynx_main_v2_high", "fe_lynx_main_v2_activity", "morphling_normal", "morphling_high", "morphling_activity", "morphling_lego"}), MapsKt__MapsKt.mapOf(TuplesKt.to("general", new C896080Yyp(1, 0L, 0, null)), TuplesKt.to("music", new C896080Yyp(1, 0L, 0, null))));
    }

    public C1218920hiR(List<String> list, Map<String, C896080Yyp> map) {
        this.LIZ = list;
        this.LIZIZ = map;
    }
}
