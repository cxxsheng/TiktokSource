package com.bytedance.android.ec.core.slice.ectag;

import X.C599240NVn;
import android.content.Context;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECTagTemplatePreload {
    public static volatile boolean LIZ;
    public static final List<Map<String, String>> LIZIZ;

    static {
        List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"bgc_text", "border_image_text", "border_image_text_splitter_text", "border_image_text_splitter_text_v2", "border_splitter_text", "border_splitter_text_v2", "border_splitter_text_v3", "border_text", "border_text_v2", "image", "image_bgc_text", "image_bgc_text_v2", "image_bgc_text_v3", "image_bgc_text_v4", "image_only_text", "image_only_text_splitter", "image_text_splitter_border", "image_text_splitter_border_v2", "live_border_splitter_text", "live_image_only_text_splitter", "only_text", "only_text_splitter"});
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
        for (String str : listListOf) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/etag_template/");
            sb.append(str);
            sb.append("/main.json");
            arrayList.add(MapsKt__MapsKt.mapOf(TuplesKt.to("name", str), TuplesKt.to("url", StringBuilderCache.release(sb))));
        }
        LIZIZ = arrayList;
    }

    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ECTagTemplatePreload");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start preload,hasPreload:");
        sb.append(LIZ);
        eCLoggerTag.i(StringBuilderCache.release(sb));
        if (LIZ) {
            return;
        }
        SlcGeckoTemplateMgr.initBiz$default(SlcGeckoTemplateMgr.INSTANCE, "native_ectag", "etag_template", C599240NVn.LIZIZ(context), AFLambdaS303S0000000_7.get$arr$(157), null, 16, null);
        LIZ = true;
    }
}
