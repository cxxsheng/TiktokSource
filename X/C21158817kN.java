package X;

import com.bytedance.android.live.recharge.panel.aio.PanelMode;
import com.bytedance.android.live.recharge.panel.aio.PanelProperties;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.17kN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21158817kN<T> {
    public final InterfaceC21159217kR<T> LIZ;

    public final Object LIZ(KProperty property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return this.LIZ.getValue();
    }

    public final void LIZIZ(KProperty property, Object obj) {
        Intrinsics.checkNotNullParameter(property, "property");
        if (obj == null) {
            return;
        }
        this.LIZ.setValue(obj);
    }

    public C21158817kN(final C21158717kM c21158717kM, InterfaceC21159217kR<T> target) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.LIZ = target;
        C21148117ie.LIZ(target.LIZ(new InterfaceC21158017kF() { // from class: X.17kO
            @Override // X.InterfaceC21158017kF
            public final void LIZ(Object newValue) {
                C21158717kM c21158717kM2 = c21158717kM;
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                c21158717kM2.getClass();
                PanelProperties panelProperties = new PanelProperties(null, null, null, null, null, PanelMode.NORMAL_MODE.getMode());
                C2401691ItI.LIZ(panelProperties, c21158717kM2);
                c21158717kM2.LIZIZ.onNext(panelProperties);
            }
        }), c21158717kM.LIZ.Tg());
    }
}
