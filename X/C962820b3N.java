package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b3N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962820b3N {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("config")
    public final C962830b3O LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C962820b3N)) {
            return false;
        }
        C962820b3N c962820b3N = (C962820b3N) obj;
        return this.LIZ == c962820b3N.LIZ && Intrinsics.areEqual(this.LIZIZ, c962820b3N.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        C962830b3O c962830b3O = this.LIZIZ;
        return i + (c962830b3O == null ? 0 : c962830b3O.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IndicatorDynamicABConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", config=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C962830b3O LIZ() {
        return this.LIZIZ;
    }

    public C962820b3N() {
        this(true, new C962830b3O(CollectionsKt__CollectionsJVMKt.listOf("IncentiveChat"), "sslocal://lynxview/?surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Ffe%2Fdouyin%2Fim%2Fim_commerce_card_normal%2Fwidget_incentive_chat_indicator%2Ftemplate.js&channel=im_commerce_card_normal&bundle=widget_incentive_chat_indicator%2Ftemplate.js&dynamic=1&show_loading=0&hunter_preload_loader=forest&loader_name=forest", "sslocal://lynxview/?surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Ffe%2Fdouyin%2Fim%2Fim_commerce_card_normal%2Fwidget_incentive_chat_indicator_group%2Ftemplate.js&channel=im_commerce_card_normal&bundle=widget_incentive_chat_indicator_group%2Ftemplate.js&dynamic=1&show_loading=0&hunter_preload_loader=forest&loader_name=forest&enable_preload=all&group=incentive_chat&ab_params=im_fe_incentive_chat_config,incentive_chat_circle_group_settings"));
    }

    public C962820b3N(boolean z, C962830b3O c962830b3O) {
        this.LIZ = z;
        this.LIZIZ = c962830b3O;
    }
}
