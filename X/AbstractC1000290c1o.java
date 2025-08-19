package X;

import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.viewmodel.NearbyC2BridgeViewModel;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c1o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1000290c1o extends AbstractC993470bqo implements JsEventSubscriber {
    public final NearbyC2BridgeViewModel d;

    public abstract String LIZLLL();

    public abstract boolean LJ(String str, Map<String, String> map);

    public AbstractC1000290c1o(NearbyC2BridgeViewModel bridgeViewModel) {
        Intrinsics.checkNotNullParameter(bridgeViewModel, "bridgeViewModel");
        this.d = bridgeViewModel;
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        Map<String, Object> map;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        HashMap map2 = new HashMap();
        XReadableMap params = jsEvent.getParams();
        if (params != null && (map = params.toMap()) != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (entry.getValue() instanceof Map) {
                    map2.put(entry.getKey(), C021S.LJIIIIZZ(entry.getValue()));
                } else {
                    map2.put(entry.getKey(), String.valueOf(entry.getValue()));
                }
            }
        }
        LJ(LIZLLL(), map2);
    }

    @Override // X.AbstractC993470bqo
    public final void LIZJ(final String str, Map<String, Object> map) {
        if (str != null) {
            final HashMap map2 = new HashMap();
            if (map != null) {
                ArrayList arrayList = new ArrayList(map.size());
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    map2.put(entry.getKey(), entry.getValue().toString());
                    arrayList.add(Unit.INSTANCE);
                }
            }
            QExecutor.INSTANCE.main().post(new Runnable() { // from class: X.0c1t
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC1000290c1o abstractC1000290c1o = this.a;
                    String str2 = str;
                    if (str2 == null) {
                        str2 = "";
                    }
                    abstractC1000290c1o.LJ(str2, map2);
                }
            });
        }
    }
}
