package X;

import com.ss.android.ugc.aweme.search.vos.component.VosComponent;
import com.ss.android.ugc.aweme.search.vos.constant.VosStateEnum;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gXh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1173820gXh {
    public final VosComponent LIZ;

    public C1173820gXh(VosComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.LIZ = component;
        component.LJII.i.observe(component.LIZIZ, new C871103Lu(new ALambdaS910S0100000_26(this, 673)));
        component.LJII.h.observe(component.LIZIZ, new C871103Lu(new ALambdaS910S0100000_26(this, 674)));
        C1173580gXJ.LIZ(component.LJII.k, VosStateEnum.IDLE.getState());
    }
}
