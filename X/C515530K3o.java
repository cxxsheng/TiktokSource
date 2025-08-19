package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0K3o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C515530K3o implements InterfaceC2359281HGx {
    public static final C515530K3o a = new C515530K3o();
    public static final List<InterfaceC515550K3q> b = new ArrayList();

    @Override // X.InterfaceC2359281HGx
    public final void A1() {
    }

    @Override // X.InterfaceC2359281HGx
    public final void LJJJLIIL() {
    }

    @Override // X.InterfaceC2359281HGx
    public final void f9(String eventName, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        onNewEvent(eventName, params);
    }

    public final void onNewEvent(final String eventKey, Map<String, String> eventParams) {
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        final Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("event_info.name", eventKey));
        for (Map.Entry<String, String> entry : eventParams.entrySet()) {
            String value = entry.getValue();
            if (value != null) {
                mapMutableMapOf.put(entry.getKey(), value);
            }
        }
        AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0K3p
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<InterfaceC515550K3q> list = C515530K3o.b;
                String str = eventKey;
                Map<String, Object> map = mapMutableMapOf;
                Iterator<InterfaceC515550K3q> it = list.iterator();
                while (it.hasNext()) {
                    it.next().onNewEvent(str, map);
                }
            }
        });
    }
}
