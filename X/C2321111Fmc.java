package X;

import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fmc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2321111Fmc {
    public final C1510800pJD LIZ;

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0pJD, com.bytedance.ies.xbridge.event.JsEventSubscriber] */
    public C2321111Fmc(final WeakReference<LiveLocalLifeViewModel> viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ?? r1 = new JsEventSubscriber() { // from class: X.0pJD
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Map<Number, LiveGoodsShelvesViewModel> map;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                LiveLocalLifeViewModel liveLocalLifeViewModel = viewModel.get();
                if (liveLocalLifeViewModel != null && (map = liveLocalLifeViewModel.c) != null) {
                    Iterator it = ((LinkedHashMap) map).entrySet().iterator();
                    while (it.hasNext()) {
                        for (C2321491FnE c2321491FnE : ((LiveGoodsShelvesViewModel) ((Map.Entry) it.next()).getValue()).bl1()) {
                            XReadableMap params = jsEvent.getParams();
                            if (params != null) {
                                c2321491FnE.onEvent(jsEvent.getEventName(), CollectionsKt__CollectionsJVMKt.listOf(params.toMap()));
                            }
                        }
                    }
                }
            }
        };
        this.LIZ = r1;
        EventCenter.registerJsEventSubscriber("event_shopping_add_cart_animation", r1);
        EventCenter.registerJsEventSubscriber("event_shopping_add_cart_change_count", r1);
        EventCenter.registerJsEventSubscriber("event_shopping_sku_add_cart_finish", r1);
    }
}
