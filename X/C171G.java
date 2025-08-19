package X;

import Y.AObjectS144S0100000_4;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.revlink.impl.multianchor.dynamic.FormatType;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.171G, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C171G {
    public final HashMap<String, LiveData<?>> LIZ;
    public final HashMap<CallContext, List<String>> LIZIZ;
    public final HashMap<Object, CallContext> LIZJ;
    public final Map<String, LiveData<Pair<String, JSONObject>>> LIZLLL;
    public final AObjectS144S0100000_4 LJ;

    public final void LIZ() {
        for (String str : this.LIZ.keySet()) {
            Intrinsics.checkNotNullExpressionValue(str, "next(...)");
            LiveData liveData = (LiveData) ((LinkedHashMap) this.LIZLLL).get(str);
            if (liveData != null) {
                C20964416u7.LJII(liveData, this.LJ);
            }
        }
    }

    public final void LIZIZ() {
        for (String str : this.LIZ.keySet()) {
            Intrinsics.checkNotNullExpressionValue(str, "next(...)");
            LiveData liveData = (LiveData) ((LinkedHashMap) this.LIZLLL).get(str);
            if (liveData != null) {
                liveData.removeObserver(this.LJ);
            }
        }
        HashMap<CallContext, List<String>> map = this.LIZIZ;
        if (map != null) {
            map.clear();
        }
        HashMap<Object, CallContext> map2 = this.LIZJ;
        if (map2 != null) {
            map2.clear();
        }
    }

    public final void LIZLLL(CallContext callContext) {
        Intrinsics.checkNotNullParameter(callContext, "callContext");
        if (this.LIZJ.containsKey(callContext.getHybridView())) {
            this.LIZIZ.remove(this.LIZJ.get(callContext.getHybridView()));
            this.LIZJ.remove(callContext.getHybridView());
        }
    }

    public C171G(HashMap<String, LiveData<?>> dataMap) {
        Intrinsics.checkNotNullParameter(dataMap, "dataMap");
        this.LIZ = dataMap;
        this.LIZIZ = new HashMap<>();
        this.LIZJ = new HashMap<>();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(dataMap.size()));
        Iterator<T> it = dataMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), C20972216vN.LIZIZ((LiveData) entry.getValue(), (String) entry.getKey(), FormatType.NEW));
        }
        this.LIZLLL = linkedHashMap;
        this.LJ = new AObjectS144S0100000_4(this, 292);
    }

    public final void LIZJ(CallContext context, List<String> tags) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tags, "tags");
        if (tags.isEmpty()) {
            return;
        }
        if (this.LIZJ.containsKey(context.getHybridView())) {
            this.LIZIZ.remove(this.LIZJ.get(context.getHybridView()));
            this.LIZJ.remove(context.getHybridView());
        }
        this.LIZJ.put(context.getHybridView(), context);
        this.LIZIZ.put(context, tags);
        Map<String, LiveData<Pair<String, JSONObject>>> map = this.LIZLLL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (tags.contains(entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            entry2.getKey();
            Pair pair = (Pair) ((LiveData) entry2.getValue()).getValue();
            if (pair != null) {
                pair.getFirst();
                Object value = pair.getSecond();
                Intrinsics.checkNotNullParameter(value, "value");
                context.sendJsEvent("H5_revenueInteractData", value);
            }
        }
    }
}
