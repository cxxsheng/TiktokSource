package X;

import android.view.View;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.BaseViewHolderContextAdapter;
import com.ss.android.ugc.aweme.service.PerfServiceImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14ck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20347114ck {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(AbstractFeedAdapter abstractFeedAdapter) {
        AbstractC2139608Jr abstractC2139608Jr;
        Intrinsics.checkNotNullParameter(abstractFeedAdapter, "<this>");
        View view = abstractFeedAdapter.K;
        if ((view instanceof VerticalViewPager) && (abstractC2139608Jr = (AbstractC2139608Jr) view) != null) {
            return abstractC2139608Jr.getCurrentItem();
        }
        return -1;
    }

    public static void LIZIZ(List list, BaseViewHolderContextAdapter context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C20347014cj c20347014cj = (C20347014cj) it.next();
            arrayList.add(new C20346514ce(c20347014cj.LIZ, c20347014cj.LIZIZ.getFactory()));
        }
        PerfServiceImpl.LIZ().getLoadManager().LIZ(arrayList, context);
    }
}
