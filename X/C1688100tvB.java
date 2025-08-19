package X;

import android.content.Context;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tvB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1688100tvB extends C2Section {
    public final int i;
    public final InterfaceC1688340tvZ j;

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<AbstractC2204171B8i> LJIILIIL() {
        return CollectionsKt__CollectionsKt.mutableListOf(new C1688540tvt(this.j));
    }

    public C1688100tvB(int i, InterfaceC1688340tvZ config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.i = i;
        this.j = config;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(context, "context");
        C1688390tve c1688390tve = InterfaceC1688400tvf.LIZIZ;
        int i = this.i;
        c1688390tve.getClass();
        return new C1687450tu8(i);
    }
}
