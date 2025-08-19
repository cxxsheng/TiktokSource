package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent;
import com.ss.android.ugc.aweme.teen.detailfeed.mine.work.TeenMineWorkFeedViewHolder;
import com.ss.android.ugc.aweme.teen.detailfeed.mine.work.component.common.TeenBaseFeedViewPagerComponent;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jyr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1305980jyr extends TeenBaseFeedViewPagerComponent {
    public final Lazy q = TeenBaseFragmentComponent.LLIFFJFJJ(this, C1306160jz9.class);

    @Override // com.ss.android.ugc.aweme.teen.detailfeed.mine.work.component.common.TeenBaseFeedViewPagerComponent
    public final void LLILLIZIL() {
    }

    @Override // com.ss.android.ugc.aweme.teen.detailfeed.mine.work.component.common.TeenBaseFeedViewPagerComponent
    public final void LLILZ(boolean z, Aweme aweme, Aweme aweme2) {
    }

    @Override // com.ss.android.ugc.aweme.teen.detailfeed.mine.work.component.common.TeenBaseFeedViewPagerComponent
    public final void LLILZIL(Aweme aweme, Aweme aweme2, int i, Boolean bool) {
    }

    @Override // com.ss.android.ugc.aweme.teen.detailfeed.mine.work.component.common.TeenBaseFeedViewPagerComponent
    public final AbstractC1305930jym LLIL() {
        final Context context = getContext();
        final int iLJIIIIZZ = ((C1306160jz9) this.q.getValue()).LJIIIIZZ();
        return new AbstractC1305930jym(context, iLJIIIIZZ) { // from class: X.0jyq
            @Override // X.AbstractC1305930jym
            public final int LJJII() {
                return R.layout.__res_0x7f0d363e;
            }

            @Override // X.AbstractC1305930jym
            public final InterfaceC1306000jyt LJJI(int i, View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                Fragment fragment = this.b.getFragment();
                Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
                return new TeenMineWorkFeedViewHolder(itemView, fragment, ((C1306160jz9) this.b.q.getValue()).LJFF(), this.b.f);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNull(context);
            }
        };
    }
}
