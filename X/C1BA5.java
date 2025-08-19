package X;

import android.content.Context;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.cover.CoverLoadPresenter;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.player.video.VideoPlayerPresenter;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendFeedNewEntryExp;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BA5, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BA5 extends C2Section {
    public final VideoPlayerPresenter i = new VideoPlayerPresenter();

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<AbstractC2204171B8i> LJIILIIL() {
        return C2204521B9r.LIZ(this, C2204551B9u.LIZ, CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC2204171B8i[]{new C2204381B9d(), new CoverLoadPresenter(), new C2204361B9b(), this.i}));
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(context, "context");
        if (C2RecommendFeedNewEntryExp.LJII()) {
            return C1688390tve.LIZIZ(InterfaceC1688400tvf.LIZIZ, R.layout.__res_0x7f0d112f);
        }
        return C1688390tve.LIZIZ(InterfaceC1688400tvf.LIZIZ, R.layout.__res_0x7f0d112e);
    }
}
