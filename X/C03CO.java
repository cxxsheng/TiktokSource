package X;

import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.friends_story.card.holder.Story2FeedHunterRootModule;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.Story2ContentRootModule;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03CO, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03CO extends AbstractC1677700teP {
    public FrameLayout q;

    @Override // com.ss.android.ugc.aweme.familiar.friends_story.card.holder.Story2FeedBaseHolder
    public final String getLogTag() {
        return "Story2FeedLynxVH";
    }

    @Override // X.AbstractC1677700teP
    public final Class<? extends QUIModule> l2() {
        return Story2FeedHunterRootModule.class;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C03CO(InterfaceC972203kL storyContext) {
        super(storyContext);
        Intrinsics.checkNotNullParameter(storyContext, "storyContext");
    }

    @Override // com.ss.android.ugc.aweme.familiar.friends_story.card.holder.Story2FeedBaseHolder, X.AbstractC1677870teg
    public final void onViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onViewCreated(itemView);
        this.q = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.y83);
    }

    @Override // X.AbstractC1677700teP, com.ss.android.ugc.aweme.familiar.friends_story.card.holder.Story2FeedBaseHolder, X.AbstractC1677870teg
    public final void i2(int i, FamiliarFeed item) {
        Intrinsics.checkNotNullParameter(item, "item");
        super.i2(i, item);
    }

    @Override // X.AbstractC1677700teP
    public final Story2ContentRootModule k2(View view, LegacyParams legacyParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(legacyParams, "legacyParams");
        return new Story2FeedHunterRootModule(view, legacyParams);
    }
}
