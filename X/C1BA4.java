package X;

import android.content.Context;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.api.C2NitaViewTag;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.cover.CoverLoadPresenter;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BA4, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BA4 extends C2Section {
    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<AbstractC2204171B8i> LJIILIIL() {
        return C2204521B9r.LIZ(this, C2204551B9u.LIZ, CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC2204171B8i[]{new C2204381B9d(), new CoverLoadPresenter(), new C2204361B9b()}));
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(context, "context");
        C1688390tve c1688390tve = InterfaceC1688400tvf.LIZIZ;
        String tag = C2NitaViewTag.COVER_NITA_VIEW.getTag();
        c1688390tve.getClass();
        return new C2204231B8o(R.layout.__res_0x7f0d1105, tag);
    }
}
