package X;

import com.bytedance.android.live.broadcast.api.model.component.ComponentDescription;

/* renamed from: X.0nXc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1442850nXc implements InterfaceC1443210nYC {
    public static final /* synthetic */ int LIZIZ = 0;
    public final ComponentDescription LIZ;

    public C1442850nXc(ComponentDescription componentDescription) {
        this.LIZ = componentDescription;
    }

    @Override // X.InterfaceC1443210nYC
    public final boolean LIZ(int i) {
        Integer num;
        ComponentDescription componentDescription = this.LIZ;
        if (componentDescription == null || (num = componentDescription.needHide) == null || num.intValue() != 1) {
            return false;
        }
        return true;
    }
}
