package X;

import X.InterfaceC1406270mac;
import X.InterfaceC19346010ff;
import X.InterfaceC19371610jn;
import X.InterfaceC19374810kJ;
import X.InterfaceC19374910kK;
import com.ss.android.ugc.aweme.userview.avatar.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10kG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public abstract class AbstractC19374510kG<UI extends InterfaceC19374910kK<VIEW>, LOGIC extends j<STATE, DATA, CONFIG>, VIEW extends InterfaceC19371610jn, DATA extends InterfaceC1406270mac, CONFIG extends InterfaceC19346010ff, STATE extends InterfaceC19374810kJ<DATA>> implements InterfaceC19374710kI<DATA, CONFIG, VIEW> {
    public final UI LIZ;
    public final LOGIC LIZIZ;

    @Override // X.InterfaceC19374710kI
    public final VIEW view() {
        return (VIEW) this.LIZ.view();
    }

    @Override // X.InterfaceC19374710kI
    public final void LIZIZ(DATA data) {
        this.LIZIZ.LIZIZ(data);
    }

    @Override // X.InterfaceC19374710kI
    public final void LIZJ(Function1<? super CONFIG, ? extends CONFIG> reducer) {
        Intrinsics.checkNotNullParameter(reducer, "reducer");
        this.LIZIZ.LIZJ(reducer);
    }

    public AbstractC19374510kG(UI ui, LOGIC logic) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(logic, "logic");
        this.LIZ = ui;
        this.LIZIZ = logic;
    }
}
