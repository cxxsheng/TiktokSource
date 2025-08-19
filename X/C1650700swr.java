package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.GiftPanelPreloadView;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0swr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1650700swr {
    public final Context LIZ;
    public final ConcurrentHashMap<GiftPanelPreloadView, LinkedList<View>> LIZIZ;
    public final Map<Integer, GiftPanelPreloadView> LIZJ;

    public C1650700swr(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = new ConcurrentHashMap<>();
        GiftPanelPreloadView[] giftPanelPreloadViewArrValues = GiftPanelPreloadView.values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(giftPanelPreloadViewArrValues.length), 16));
        for (GiftPanelPreloadView giftPanelPreloadView : giftPanelPreloadViewArrValues) {
            linkedHashMap.put(Integer.valueOf(giftPanelPreloadView.getLayoutId()), giftPanelPreloadView);
        }
        this.LIZJ = linkedHashMap;
    }
}
