package X;

import android.content.Context;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.card.AnnieCard$getBaseLifecycle$1;
import com.bytedance.android.annie.card.web.WebComponent;
import com.bytedance.android.annie.scheme.vo.refactor.CardParamVoNew;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0off, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1486280off {
    public final Map<IHybridComponent.HybridType, InterfaceC1486300ofh> LIZ;

    public C1486280off() {
        HashMap map = new HashMap();
        this.LIZ = map;
        IHybridComponent.HybridType hybridType = IHybridComponent.HybridType.H5;
        InterfaceC1486300ofh interfaceC1486300ofh = new InterfaceC1486300ofh() { // from class: X.0ofe
            @Override // X.InterfaceC1486300ofh
            public final IHybridComponent LIZ(Context context, CardParamVoNew cardParamVoNew, AnnieCard$getBaseLifecycle$1 annieCard$getBaseLifecycle$1, C1538380q1h c1538380q1h) {
                this.LIZ.getClass();
                return new WebComponent(context, cardParamVoNew, annieCard$getBaseLifecycle$1, new C1483390ob0(c1538380q1h, context), c1538380q1h);
            }
        };
        if (!map.containsKey(hybridType)) {
            map.put(hybridType, interfaceC1486300ofh);
        }
    }
}
