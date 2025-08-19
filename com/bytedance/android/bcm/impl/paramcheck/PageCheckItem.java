package com.bytedance.android.bcm.impl.paramcheck;

import X.C2302691Ey0;
import X.C2304061F0n;
import X.InterfaceC2302561Exn;
import com.bytedance.android.bcm.api.model.BcmParams;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes47.dex */
public final class PageCheckItem implements InterfaceC2302561Exn {
    public final String LIZ;
    public final Lazy LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    @Override // X.InterfaceC2302561Exn
    public final BcmParams getBcmParams() {
        return (BcmParams) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC2302561Exn
    public final String getBtm() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2302561Exn
    public final void LIZ(C2302691Ey0 c2302691Ey0) {
        C2304061F0n.LIZJ(3015, c2302691Ey0, this.LIZJ, null, this.LIZLLL, 104);
    }

    public PageCheckItem(String str, String str2, Map<String, ? extends BcmParams> map) {
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LIZ = StringsKt__StringsJVMKt.replace$default(str, ".c0.d0", "", false, 4, (Object) null);
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50((Map) map, 8));
    }
}
