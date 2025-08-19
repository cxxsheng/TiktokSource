package X;

import com.bytedance.im.core.model.Message;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v3n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1731880v3n extends AbstractC1730540v1d {
    public final String LIZIZ;
    public final int[] LIZJ;
    public final int LIZLLL;
    public final Lazy LJ;

    @Override // X.AbstractC1730540v1d
    public final void LJFF() {
        LJI().unregister();
    }

    public final void LJII() {
        LJI().loadNewerMessageList();
    }

    public final void LJIIIIZZ() {
        LJI().loadOlderMessageList();
    }

    @Override // X.AbstractC1730540v1d
    public final List<Message> LIZIZ() {
        List<Message> listLJII = LJI().LJII();
        Intrinsics.checkNotNullExpressionValue(listLJII, "getInnerList(...)");
        return listLJII;
    }

    public final InterfaceC1731890v3o LJI() {
        return (InterfaceC1731890v3o) this.LJ.getValue();
    }

    @Override // X.AbstractC1730540v1d
    public final void LIZLLL(int i) {
        LJI().LLLLZIL(i);
    }

    @Override // X.AbstractC1730540v1d
    public final void LJ(int i) {
        LJI().LLJJ(i);
    }

    @Override // X.AbstractC1730540v1d
    public final void LIZ(InterfaceC534120KqN observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        LJI().LLF(observer);
    }

    @Override // X.AbstractC1730540v1d
    public final List<String> LIZJ(long j) {
        List<String> listH2 = LJI().h2(j);
        Intrinsics.checkNotNullExpressionValue(listH2, "loadMsgUuidListOlderSync(...)");
        return listH2;
    }

    public C1731880v3n(int i, String conversationId, int[] iArr) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZIZ = conversationId;
        this.LIZJ = iArr;
        this.LIZLLL = i;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 4));
    }
}
