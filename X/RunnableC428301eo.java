package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.01eo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC428301eo implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ List<QUIModule> b;

    /* JADX WARN: Multi-variable type inference failed */
    public RunnableC428301eo(String str, List<? extends QUIModule> list) {
        this.a = str;
        this.b = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("from", this.a);
        List<QUIModule> list = this.b;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((QUIModule) it.next()).moduleName());
        }
        pairArr[1] = TuplesKt.to("list", arrayList.toString());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_bottom_monitor", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomMonitor", "com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomMonitor$record$1", "run", "()V", "0");
    }
}
