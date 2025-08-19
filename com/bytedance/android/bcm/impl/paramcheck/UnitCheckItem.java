package com.bytedance.android.bcm.impl.paramcheck;

import X.C2302691Ey0;
import X.C2304061F0n;
import X.InterfaceC2302561Exn;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.impl.util.BtmFormatUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.text.Regex;

/* loaded from: classes47.dex */
public final class UnitCheckItem implements InterfaceC2302561Exn {
    public static final Regex LIZLLL = new Regex("\\.e.*$");
    public final Lazy LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    @Override // X.InterfaceC2302561Exn
    public final BcmParams getBcmParams() {
        return (BcmParams) this.LIZ.getValue();
    }

    @Override // X.InterfaceC2302561Exn
    public final String getBtm() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2302561Exn
    public final void LIZ(C2302691Ey0 c2302691Ey0) {
        String str = this.LIZIZ;
        C2304061F0n.LIZJ(3014, c2302691Ey0, BtmFormatUtils.LIZIZ(str), str, this.LIZJ, 96);
    }

    public UnitCheckItem(String str, String str2, BcmParams bcmParams) {
        this.LIZJ = str2;
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(bcmParams, 9));
        this.LIZIZ = LIZLLL.replace(str, "");
    }
}
