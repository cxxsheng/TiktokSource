package X;

import com.ss.android.ugc.aweme.search.voice.component.AbsVosComponent;
import com.ss.android.ugc.aweme.search.voice.constant.VosStateEnum;
import com.ss.android.ugc.aweme.search.voice.viewmodel.VosViewModel;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gWj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1173220gWj {
    public final AbsVosComponent LIZ;

    public final VosViewModel LIZ() {
        return this.LIZ.LJIIIZ();
    }

    public C1173220gWj(AbsVosComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.LIZ = component;
        LIZ().w.observe(component.a.LIZIZ, new C871003Lt(new ALambdaS910S0100000_26(this, 658)));
        LIZ().x.observe(component.a.LIZIZ, new C871003Lt(new ALambdaS910S0100000_26(this, 659)));
        C1172920gWF.LIZ(LIZ().v, VosStateEnum.IDLE.getState());
    }
}
