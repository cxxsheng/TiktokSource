package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.anchor.AnchorType;
import com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor;
import com.ss.android.ugc.aweme.poi.anchor.category.flavor.CategoryCommentAnchor;
import com.ss.android.ugc.aweme.poi.anchor.category.flavor.CategoryFeedAnchor;
import com.ss.android.ugc.aweme.poi.anchor.goods.flavor.GoodsCommentAnchor;
import com.ss.android.ugc.aweme.poi.anchor.goods.flavor.GoodsFeedsAnchor;
import com.ss.android.ugc.aweme.poi.anchor.poi.flavor.PoiCommentAnchor;
import com.ss.android.ugc.aweme.poi.anchor.poi.flavor.PoiFeedAnchor;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16Av, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20774216Av {
    public static final AtomicInteger LIZ = new AtomicInteger();

    public static String LIZIZ(AnchorType anchorType) {
        int i = C1495150oty.LIZ[anchorType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return String.valueOf(anchorType.getValue());
                }
                return "goods";
            }
            return "category";
        }
        return "poi";
    }

    public static AnchorType LIZLLL(C16CL c16cl) {
        if (!(c16cl instanceof PoiFeedAnchor) && !(c16cl instanceof PoiCommentAnchor)) {
            if (!(c16cl instanceof GoodsCommentAnchor) && !(c16cl instanceof GoodsFeedsAnchor)) {
                if (!(c16cl instanceof CategoryFeedAnchor) && !(c16cl instanceof CategoryCommentAnchor)) {
                    return null;
                }
                return AnchorType.Category;
            }
            return AnchorType.Goods;
        }
        return AnchorType.Poi;
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            eventMapBuilder.appendParam(next, jSONObject.optString(next));
        }
    }

    public static void LIZJ(String eventType, AnchorType type, PoiBaseAnchor poiBaseAnchor, boolean z, boolean z2) {
        String str;
        int i;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.currentTimeMillis());
        sb.append('_');
        sb.append(LIZ.incrementAndGet());
        String strRelease = StringBuilderCache.release(sb);
        if (poiBaseAnchor != null) {
            poiBaseAnchor.LJJIJLIJ(strRelease);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        eventMapBuilderNewBuilder.appendParam("step", "create");
        eventMapBuilderNewBuilder.appendParam("life_anchor_type", LIZIZ(type));
        if (poiBaseAnchor != null) {
            str = poiBaseAnchor.l;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("session", str);
        if (poiBaseAnchor != null) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_success", i);
        eventMapBuilderNewBuilder.appendParam("is_reused", z2 ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_comment", z ? 1 : 0);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("life_anchor_build", mapBuilder);
    }
}
