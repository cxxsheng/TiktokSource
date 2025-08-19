package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.detail.extensions.DetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M1O, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M1O extends AbsDetailFeedComponent<FeedParam> implements ActivityStack.OnAppBackGroundListener {
    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityDestroy() {
        super.onActivityDestroy();
        ActivityStack.removeAppBackGroundListener(this);
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
        C03D3 c03d3 = C03D3.c;
        List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf(getDetailFeedContext().LJJIL().getAid());
        c03d3.getClass();
        Intrinsics.checkNotNullParameter(listListOf, "<set-?>");
        C03D3.d = listListOf;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityCreate(Bundle bundle) {
        super.onActivityCreate(bundle);
        ActivityStack.addAppBackGroundListener(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0M1O(DetailFeedContext detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
    }
}
