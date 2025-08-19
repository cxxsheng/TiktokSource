package com.bytedance.android.live.room.api.messagewindow.builder.card;

import X.C1471820oIL;
import X.C1626160sJH;
import X.C1626240sJP;
import X.C1626380sJd;
import X.C1626420sJh;
import X.C1626430sJi;
import X.InterfaceC2395601IjT;
import com.bytedance.android.live.core.log.ALogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS412S0000000_52;
import kotlin.jvm.internal.AFLambdaS413S0000000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class CommonCardBuilder implements InterfaceC2395601IjT {
    public int LIZ;
    public Function1<? super C1626420sJh, Unit> LIZIZ = AFLambdaS412S0000000_52.get$arr$(7);
    public Function1<? super C1626430sJi, Unit> LIZJ = AFLambdaS413S0000000_53.get$arr$(52);
    public Function1<? super C1626380sJd, Unit> LIZLLL = AFLambdaS413S0000000_53.get$arr$(51);
    public Function1<? super C1626240sJP, Unit> LJ = AFLambdaS413S0000000_53.get$arr$(53);

    public final C1471820oIL LIZIZ() {
        if (this.LIZ == 0) {
            ALogger.e("CommonCardBuilder", "the value of type can't be 0");
        }
        int i = this.LIZ;
        C1626430sJi c1626430sJi = new C1626430sJi();
        this.LIZJ.invoke(c1626430sJi);
        C1626380sJd c1626380sJd = new C1626380sJd();
        this.LIZLLL.invoke(c1626380sJd);
        C1626420sJh c1626420sJh = new C1626420sJh();
        this.LIZIZ.invoke(c1626420sJh);
        C1626240sJP c1626240sJP = new C1626240sJP();
        this.LJ.invoke(c1626240sJP);
        return new C1471820oIL(new C1626160sJH(i, c1626430sJi, c1626380sJd, c1626420sJh, c1626240sJP));
    }

    @Override // X.InterfaceC2395601IjT
    public final CommonCardBuilder LIZ(Function1 init) {
        Intrinsics.checkNotNullParameter(init, "init");
        init.invoke(this);
        return this;
    }
}
