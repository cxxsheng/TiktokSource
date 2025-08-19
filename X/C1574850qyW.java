package X;

import com.bytedance.ies.android.loki_api.event.ILokiBus;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qyW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574850qyW implements ILokiBus {
    public final HashMap<Object, Object> LIZ;
    public final C1574750qyM LIZIZ;

    @Override // com.bytedance.ies.android.loki_api.event.ILokiBus
    public final void LIZIZ(C21507818zZ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZIZ.LIZIZ(event);
    }

    public C1574850qyW(C1574750qyM bus) {
        Intrinsics.checkNotNullParameter(bus, "bus");
        this.LIZIZ = bus;
        this.LIZ = new HashMap<>();
    }

    @Override // com.bytedance.ies.android.loki_api.event.ILokiBus
    public final void LJ(String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZIZ.LIZIZ(new C1574400qxn(event, (String) null, jSONObject, 12));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.android.loki_api.event.ILokiBus
    public final void LIZJ(Class eventClass, final C21507618zX observer) {
        Object obj;
        Intrinsics.checkNotNullParameter(eventClass, "eventClass");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Object obj2 = null;
        Object[] objArr = 0;
        if (this.LIZ.containsKey(observer)) {
            obj = this.LIZ.get(observer);
        } else {
            final Object[] objArr2 = objArr == true ? 1 : 0;
            obj = new AbstractC1574740qyL<Object>() { // from class: X.0qya
                @Override // X.AbstractC1574740qyL
                public void onEvent(AbstractC1574710qyI<Object> event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    Function1 function1 = objArr2;
                    if (function1 != null) {
                        function1.invoke(event);
                    }
                    observer.onEvent(event);
                }
            };
            this.LIZ.put(observer, obj);
        }
        if (obj instanceof AbstractC1574740qyL) {
            obj2 = obj;
        }
        AbstractC1574740qyL abstractC1574740qyL = (AbstractC1574740qyL) obj2;
        if (abstractC1574740qyL != null) {
            this.LIZIZ.LIZ(eventClass, abstractC1574740qyL);
        }
    }

    @Override // com.bytedance.ies.android.loki_api.event.ILokiBus
    public final void LIZ(String event, String targetComponentId, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(targetComponentId, "targetComponentId");
        this.LIZIZ.LIZIZ(new C1574400qxn(event, targetComponentId, jSONObject, 8));
    }
}
