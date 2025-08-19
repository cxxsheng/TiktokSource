package X;

import X.C355810DqS;
import X.InterfaceC354840Dot;
import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Doz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractC354900Doz<STATE extends InterfaceC354840Dot, PROPS extends C355810DqS> extends AbsASyncHandleFunction {
    public final C355550Dq2<STATE, PROPS> LIZ;

    public abstract String LIZLLL();

    public abstract void LJ(C354880Dox c354880Dox);

    public AbstractC354900Doz(C355550Dq2<STATE, PROPS> containerContext) {
        Intrinsics.checkNotNullParameter(containerContext, "containerContext");
        this.LIZ = containerContext;
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
    public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
        LJ(new C354880Dox(input, chainNextCallback));
    }
}
