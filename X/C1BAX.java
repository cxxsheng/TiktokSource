package X;

import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.live.genre.LiveGenrePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BAX, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1BAX extends C1BAA {
    public final String o = "static_live";

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
    public String LJJIJIIJIL() {
        return this.o;
    }

    @Override // X.C1BAA, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public List<AbstractC2204171B8i> LJIILIIL() {
        List<AbstractC2204171B8i> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) super.LJIILIIL());
        mutableList.add(new C1BB8());
        return mutableList;
    }

    @Override // X.C1BAA, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public List<C2Section> LJIILL() {
        List<C2Section> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) super.LJIILL());
        mutableList.add(new C1BAM(new LiveGenrePresenter()));
        C2204521B9r.LIZIZ(mutableList, this);
        return mutableList;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
    public boolean LJJIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return C2204521B9r.LJ(aweme);
    }
}
