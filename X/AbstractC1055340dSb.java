package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dSb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1055340dSb extends AbstractC1055280dSV<AbstractC1055540dSv> implements InterfaceC1055490dSq {
    public final String f;
    public InterfaceC1051000dLb g;
    public View h;

    public final InterfaceC1055610dT2 LJIIIZ() {
        return this.c.LJI();
    }

    @Override // X.AbstractC1055280dSV
    public /* bridge */ /* synthetic */ void LIZLLL(C1055440dSl c1055440dSl) {
        LIZLLL(c1055440dSl);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1055340dSb(C1055130dSG managerContext, String tag) {
        super(managerContext, tag);
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.f = getClass().getSimpleName();
    }
}
