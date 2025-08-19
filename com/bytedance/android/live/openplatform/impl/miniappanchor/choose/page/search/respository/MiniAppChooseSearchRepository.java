package com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.search.respository;

import X.AbstractC1465370o7w;
import X.C12M5;
import X.C1474120oM3;
import X.C1637570sbg;
import X.C268930AZc;
import X.C285300B0b;
import X.C945080aal;
import Y.AFunctionS463S0100000_30;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.utils.LiveOpenPlatformClient;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.api.ChooseApi;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model.MiniAppEntranceCell;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model.MiniAppSearchEntranceResponse;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.utils.MutableMember;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class MiniAppChooseSearchRepository extends AbstractC1465370o7w {
    public final C285300B0b a;
    public final MutableMember<LinkedList<String>> b;

    @Override // X.AbstractC1465370o7w
    public final void onDestroy() {
        super.onDestroy();
        C268930AZc.LIZJ("choose_search", "destroy MiniAppChooseSearchRepository");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppChooseSearchRepository(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.a = new C285300B0b();
        this.b = new MutableMember<>();
        C268930AZc.LIZJ("choose_search", "init MiniAppChooseSearchRepository");
    }

    public final Observable<List<MiniAppEntranceCell>> LJI(long j, long j2, String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start search mini app, keyword: ");
        sb.append(keyword);
        C268930AZc.LIZJ("choose_search", StringBuilderCache.release(sb));
        LinkedList<String> linkedList = this.b.LIZ;
        if (linkedList != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("add keyword to history: ");
            sb2.append(keyword);
            sb2.append(", size: ");
            sb2.append(linkedList.size());
            C268930AZc.LIZJ("choose_search", StringBuilderCache.release(sb2));
            if (linkedList.contains(keyword)) {
                linkedList.remove(keyword);
            }
            linkedList.add(keyword);
            if (linkedList.size() > 5) {
                linkedList.poll();
            }
            this.b.LIZ(linkedList);
        }
        Lazy<LiveOpenPlatformClient> lazy = LiveOpenPlatformClient.LIZJ;
        Observable<C12M5<MiniAppSearchEntranceResponse>> observableSearchMiniApp = ((ChooseApi) C1474120oM3.LIZ().LIZ(ChooseApi.class)).searchMiniApp(j, Long.valueOf(j2), keyword);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Observable<List<MiniAppEntranceCell>> map = observableSearchMiniApp.compose(new C945080aal()).map(new AFunctionS463S0100000_30((Function1) AFLambdaS357S0000000_5.get$arr$(33), 29));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
