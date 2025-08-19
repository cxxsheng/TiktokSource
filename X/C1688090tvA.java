package X;

import android.content.Context;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tvA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1688090tvA extends C1688030tv4 {
    @Override // X.C1688030tv4, X.InterfaceC1687100ttZ
    public boolean LJ() {
        return true;
    }

    public boolean LJJJI() {
        return !C2384211IEu.LIZIZ.LJIIJ(LJIJ().c.getContext());
    }

    @Override // X.C1688030tv4, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
    public final boolean LJJIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (C1688430tvi.LJ(aweme) && LJJJI()) {
            return true;
        }
        return false;
    }

    @Override // X.C1688030tv4, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public /* bridge */ /* synthetic */ InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewGroup) {
        return LJIIZILJ(context, viewGroup);
    }

    @Override // X.C1688030tv4
    /* renamed from: LJJJ */
    public InterfaceC1688460tvl LJIIZILJ(Context context, ViewGroup viewParent) {
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(context, "context");
        return C1688470tvm.LIZ(InterfaceC1688460tvl.LIZ, R.layout.__res_0x7f0d260c);
    }
}
