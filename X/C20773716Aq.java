package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.anchor.AnchorType;
import com.ss.android.ugc.aweme.poi.anchor.v2.goods.GoodsFeedAnchorV2;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16Aq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20773716Aq {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new AtomicInteger();
    }

    public static AnchorType LIZJ(InterfaceC21564619Kv interfaceC21564619Kv) {
        if (interfaceC21564619Kv instanceof C169A) {
            return AnchorType.Poi;
        }
        if (interfaceC21564619Kv instanceof GoodsFeedAnchorV2) {
            return AnchorType.Goods;
        }
        if (interfaceC21564619Kv instanceof C169B) {
            return AnchorType.Category;
        }
        return null;
    }

    public static String LIZIZ(AnchorType anchorType) {
        int i = C1495140otx.LIZ[anchorType.ordinal()];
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
}
