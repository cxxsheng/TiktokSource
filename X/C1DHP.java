package X;

import com.ss.ugc.live.sdk.message.data.IMessage;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DHP, reason: invalid class name */
/* loaded from: classes44.dex */
public abstract class C1DHP<T> implements InterfaceC2257401DHb, C1DHU {
    public C1DHQ a;
    public final C1DHS b;
    public final C1DGS<T> c;

    public void LIZ(boolean z) {
    }

    public void onInit() {
    }

    public void onRelease() {
    }

    public void onResume() {
    }

    public void onStart() {
    }

    public C1DHP(C1DGO messageDecoder) {
        Intrinsics.checkNotNullParameter(messageDecoder, "messageDecoder");
        this.c = messageDecoder;
        this.b = new C1DHS(this);
    }

    @Override // X.InterfaceC2257401DHb
    public final void LIZJ(C1DIW whatResult) {
        Intrinsics.checkNotNullParameter(whatResult, "whatResult");
        AbstractC2257781DIn abstractC2257781DIn = whatResult.LIZ;
        if (abstractC2257781DIn instanceof C1DIO) {
            AbstractC1607270roo<?, Throwable> result = whatResult.LIZIZ;
            abstractC2257781DIn.getClass();
            Intrinsics.checkNotNullParameter(result, "result");
            if (result instanceof C1607250rom) {
                List<? extends IMessage> messages = (List) ((C1607250rom) result).LIZIZ;
                Intrinsics.checkNotNullParameter(messages, "messages");
                C1DHQ c1dhq = this.a;
                if (c1dhq != null) {
                    C1DHW c1dhw = c1dhq.b;
                    if (c1dhw == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("messageConsumer");
                    }
                    c1dhw.LIZ(messages);
                    return;
                }
                return;
            }
            if (result instanceof C1607260ron) {
                result.getClass();
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }
}
