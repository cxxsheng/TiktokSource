package X;

import android.content.Context;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.ability.SightPresenter;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.lynx.LynxLoadPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.groot.service.IGrootFeedService;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B8p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2204241B8p extends C2Card {
    public final String n = "common_lynx";

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
    public final String LJJIJIIJIL() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<AbstractC2204171B8i> LJIILIIL() {
        ArrayList arrayList = new ArrayList();
        IGrootFeedService.LIZ.getClass();
        arrayList.addAll(C1671130tTo.LIZIZ.LJI(LJIL().getScene()));
        arrayList.add(new LynxLoadPresenter());
        arrayList.add(new SightPresenter());
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
    public final boolean LJJIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getAwemeType() == 145) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(context, "context");
        return C1688470tvm.LIZ(InterfaceC1688460tvl.LIZ, R.layout.__res_0x7f0d10f7);
    }
}
