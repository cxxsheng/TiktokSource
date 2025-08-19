package X;

import com.bytedance.android.ec.yata.chain.event.EventContext;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.error.YataErrorManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.1GLS, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GLS extends C1GLO {
    public YataErrorManager LIZ;
    public final IYaTaInstance LIZIZ;

    @Override // X.C1GLO
    public final YataErrorManager LIZIZ() {
        return this.LIZ;
    }

    public C1GLS(IYaTaInstance iYaTaInstance) {
        this.LIZIZ = iYaTaInstance;
        this.LIZ = iYaTaInstance.LIZLLL();
    }

    @Override // X.C1GLO
    public final AbstractC400460FgH LIZ(C1GLK c1glk) {
        Object obj;
        Map<Object, Object> map = c1glk.LIZLLL.LIZ.LIZLLL;
        if (map != null && (obj = map.get("event_input_params")) != null) {
            String str = ((C363390E6k) obj).LIZJ;
            IYaTaInstance iYaTaInstance = this.LIZIZ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map<String, Object> mapEmptyMap = c1glk.LIZLLL.LIZ.LIZJ;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            linkedHashMap.putAll(mapEmptyMap);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            Map<String, Object> mapEmptyMap2 = c1glk.LIZLLL.LIZ.LIZJ;
            if (mapEmptyMap2 == null) {
                mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
            }
            linkedHashMap2.putAll(mapEmptyMap2);
            return new C363800E7z(iYaTaInstance, str, linkedHashMap, linkedHashMap2, MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap(), new ArrayList());
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.ec.yata.event.common.EventInputParams");
    }

    @Override // X.C1GLO
    public final void LIZJ(C363660E7l c363660E7l, EventContext eventContext) {
        C363340E6f.LIZIZ(c363660E7l, C1GLT.LIZ(eventContext));
    }
}
