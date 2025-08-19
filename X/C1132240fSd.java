package X;

import android.view.ViewGroup;
import com.ss.android.ugc.pendant.normalize.NormalizedConstants$TextType;
import com.ss.android.ugc.pendant.pendant_optimize.block.BlockType;
import com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent;
import java.text.Format;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fSd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132240fSd extends AbsBlockComponent<AbstractC1130440fPj> implements InterfaceC1132280fSh {
    public final Lazy c;
    public final Lazy d;

    @Override // X.AbstractC1133610fUq
    public final String LJJLIIJ() {
        return "new_user_normalized_adapter";
    }

    @Override // com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent
    public final AbstractC1130440fPj LLLFF(ViewGroup pendant, InterfaceC1136760fZv bContext) {
        Intrinsics.checkNotNullParameter(pendant, "pendant");
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        return null;
    }

    @Override // com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent
    public final BlockType LJJLJ() {
        return BlockType.MAIN_BODY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1132240fSd(C1126400fJD ctx) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(606));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 459));
    }

    @Override // X.InterfaceC1132280fSh
    public final void LJII(Long l) {
        if (l != null && l.longValue() > 0) {
            long jLongValue = 99999;
            if (l.longValue() < 99999) {
                jLongValue = l.longValue();
            }
            String str = ((Format) this.c.getValue()).format(Float.valueOf(jLongValue / 100.0f));
            InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) this.d.getValue();
            if (interfaceC1132230fSc != null) {
                interfaceC1132230fSc.LLLZIL(NormalizedConstants$TextType.AMOUNT.getType(), str);
            }
        }
    }
}
