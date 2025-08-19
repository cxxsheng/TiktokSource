package X;

import O.O;
import com.bytedance.android.ec.hybrid.card.event.ECJs2NativeEvent;
import com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFTabComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.event.EventActionImpl;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.tablayout.MallCategoryTabLogicComponent;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N7f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592920N7f implements ECJsEventSubscriber {
    public String LIZ;
    public final /* synthetic */ MCTFTabComponent LIZIZ;

    public C592920N7f(MCTFTabComponent mCTFTabComponent) {
        this.LIZIZ = mCTFTabComponent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber
    public void onReceiveJsEvent(ECJs2NativeEvent jsEvent) {
        Object obj;
        String string;
        String tabId;
        String string2;
        String name;
        Object obj2;
        Object obj3;
        Object obj4;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        Map<String, Object> params = jsEvent.getParams();
        if (params != null) {
            obj = params.get("scene_type");
        } else {
            obj = null;
        }
        if (!(obj instanceof String)) {
            obj = null;
        }
        if (!Intrinsics.areEqual(obj, "response")) {
            return;
        }
        Map<String, Object> params2 = jsEvent.getParams();
        if (params2 != null && (obj4 = params2.get("action_type")) != null) {
            string = obj4.toString();
        } else {
            string = null;
        }
        Map<String, Object> params3 = jsEvent.getParams();
        if (params3 != null && (obj3 = params3.get("tab_id")) != null) {
            tabId = obj3.toString();
        } else {
            tabId = null;
        }
        Map<String, Object> params4 = jsEvent.getParams();
        if (params4 != null && (obj2 = params4.get("result")) != null) {
            string2 = obj2.toString();
        } else {
            string2 = null;
        }
        if (tabId != null && tabId.length() != 0 && Intrinsics.areEqual(string2, "success")) {
            if (Intrinsics.areEqual(string, "hide")) {
                this.LIZ = null;
                this.LIZIZ.i.put(tabId, Boolean.TRUE);
                MallCategoryTabLogicComponent mallCategoryTabLogicComponent = this.LIZIZ.g;
                if (mallCategoryTabLogicComponent != null) {
                    mallCategoryTabLogicComponent.k.LIZJ();
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(string, "show")) {
                return;
            }
            this.LIZ = tabId;
            C593050N7s c593050N7s = (C593050N7s) ((C592960N7j) this.LIZIZ.getViewModel()).h.get((Object) tabId);
            if (c593050N7s != null) {
                c593050N7s.LIZLLL = true;
            }
            ((C592960N7j) this.LIZIZ.getViewModel()).c = true;
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            ConcurrentHashMap<String, List<String>> concurrentHashMap = C01YQ.LIZ;
            if (concurrentHashMap.isEmpty()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C01YQ.LIZ(linkedHashMap);
                concurrentHashMap.putAll(linkedHashMap);
            }
            List<String> arrayList = concurrentHashMap.get(tabId);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            arrayList.add(String.valueOf(jCurrentTimeMillis));
            concurrentHashMap.put(tabId, arrayList);
            final Map mutableMap = MapsKt__MapsKt.toMutableMap(concurrentHashMap);
            Single.fromCallable(new Callable() { // from class: X.01YP
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Map<String, List<String>> map = mutableMap;
                    try {
                        Keva keva = C01YR.LIZ;
                        String value = FormatExtensionKtKt.toJSONString(map);
                        Intrinsics.checkNotNullParameter(value, "value");
                        Keva keva2 = C01YR.LIZ;
                        if (keva2 != null) {
                            keva2.storeString("mall_category_tab_bubble", value);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.ut.CategoryTabBubbleKeva", "setMapToStorage", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e);
                        ALog.e("CategoryTabBubbleKeva", O.C("setMapToStorage error: ", e.getMessage()));
                    }
                    return Unit.INSTANCE;
                }
            }).subscribeOn(Schedulers.io()).subscribe();
            List<MallCategoryTab> list = ((MCTFMiddleware) this.LIZIZ.LIZLLL()).LJII.LIZ;
            if (list == null) {
                return;
            }
            Iterator<MallCategoryTab> it = list.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(tabId, it.next().getTabId())) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    i = -1;
                    break;
                }
            }
            Integer numValueOf = Integer.valueOf(i);
            if (numValueOf == null) {
                return;
            }
            MallCategoryTab mallCategoryTab = (MallCategoryTab) CollectionsKt___CollectionsKt.getOrNull(list, numValueOf.intValue());
            if (mallCategoryTab == null || (name = mallCategoryTab.getName()) == null) {
                name = "";
            }
            EventActionImpl eventActionImpl = ((MCTFMiddleware) this.LIZIZ.LIZLLL()).LJIILJJIL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("c698880.d15391_i");
            sb.append(numValueOf.intValue() + 1);
            sb.append("_w");
            sb.append(tabId);
            eventActionImpl.LIZ("mall_biz_tab_bubble_show", MapsKt__MapsKt.mapOf(TuplesKt.to("tab_id", tabId), TuplesKt.to("index", numValueOf), TuplesKt.to("tab_name", name), TuplesKt.to("btm", StringBuilderCache.release(sb))), true);
        }
    }
}
