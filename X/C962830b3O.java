package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b3O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962830b3O {

    @SerializedName("biz_key_list")
    public final List<String> LIZ;

    @SerializedName("schema")
    public final String LIZIZ;

    @SerializedName("group_chat_schema")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C962830b3O)) {
            return false;
        }
        C962830b3O c962830b3O = (C962830b3O) obj;
        return Intrinsics.areEqual(this.LIZ, c962830b3O.LIZ) && Intrinsics.areEqual(this.LIZIZ, c962830b3O.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c962830b3O.LIZJ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IndicatorDynamicConfig(bizKeyList=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(", groupChatSchema=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C962830b3O() {
        this(CollectionsKt__CollectionsJVMKt.listOf("IncentiveChat"), "sslocal://lynxview/?surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Ffe%2Fdouyin%2Fim%2Fim_commerce_card_normal%2Fwidget_incentive_chat_indicator%2Ftemplate.js&channel=im_commerce_card_normal&bundle=widget_incentive_chat_indicator%2Ftemplate.js&dynamic=1&show_loading=0&hunter_preload_loader=forest&loader_name=forest", "sslocal://lynxview/?surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Ffe%2Fdouyin%2Fim%2Fim_commerce_card_normal%2Fwidget_incentive_chat_indicator_group%2Ftemplate.js&channel=im_commerce_card_normal&bundle=widget_incentive_chat_indicator_group%2Ftemplate.js&dynamic=1&show_loading=0&hunter_preload_loader=forest&loader_name=forest&enable_preload=all&group=incentive_chat&ab_params=im_fe_incentive_chat_config,incentive_chat_circle_group_settings");
    }

    public C962830b3O(List<String> list, String str, String str2) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
