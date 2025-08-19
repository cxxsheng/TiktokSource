package X;

import android.content.Context;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tu2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1687390tu2 extends AbstractC1687380tu1 {
    public final C1687370tu0 i;
    public final Integer j = null;
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 660));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 659));

    public C1687390tu2(C1687370tu0 c1687370tu0) {
        this.i = c1687370tu0;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(context, "context");
        C1688390tve c1688390tve = InterfaceC1688400tvf.LIZIZ;
        Integer num = this.j;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = R.layout.__res_0x7f0d25db;
        }
        return C1688390tve.LIZIZ(c1688390tve, iIntValue);
    }
}
