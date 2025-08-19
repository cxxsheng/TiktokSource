package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.ss.android.ugc.aweme.discover.alading.ScrollToOpenLayout;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoSubHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.xsearch.horizontallist.SearchHorizontalSubHolder;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yc5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C881980Yc5 extends SearchHorizontalSubHolder {
    public static final /* synthetic */ int v = 0;
    public final C882000Yc7 u;

    /* JADX WARN: Type inference failed for: r5v0, types: [X.0Yc6] */
    @Override // com.ss.android.ugc.aweme.xsearch.horizontallist.SearchHorizontalSubHolder
    public final SearchMultiVideoSubHolder LJIJJLI() {
        return new C881940Yc1(LJIIZILJ(), LJIILL(), this.e, this.d, new InterfaceC881440YbD() { // from class: X.0Yc6
            @Override // X.InterfaceC881440YbD
            public final int LIZ() {
                int i;
                long jCurrentTimeMillis = System.currentTimeMillis();
                C882000Yc7 c882000Yc7 = this.LIZ.u;
                if (jCurrentTimeMillis - c882000Yc7.LIZ >= 1000 || (i = c882000Yc7.LIZIZ) < 0) {
                    return -1;
                }
                return i;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.xsearch.horizontallist.SearchHorizontalSubHolder
    public final void LJIJJ(boolean z) {
        ScrollToOpenLayout scrollToOpenLayout = this.a.c;
        if (scrollToOpenLayout != null) {
            scrollToOpenLayout.setOnScrollToEndListener(null);
            scrollToOpenLayout.setEnable(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.xsearch.horizontallist.SearchHorizontalSubHolder, com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoAladdinCard
    public void onVideoEvent(C21629419e5 event) {
        Aweme aweme;
        int iLJIL;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!ViewCompat.isAttachedToWindow(this.a.itemView)) {
            if (C873440Y8d.LIZ) {
                ActivityUtil activityUtilActivity = AhaUtil.Companion.activity();
                Context context = this.a.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Activity activityByContext = activityUtilActivity.getActivityByContext(context);
                if ((activityByContext == null || activityByContext.hashCode() != event.LJIJJ) && event.LJIJJ != -1) {
                    return;
                }
            } else {
                return;
            }
        }
        if (event.LIZ == 21) {
            if (LJIILL() != null) {
                C878160YQh.LIZ.LIZ(null);
            }
            Object obj = event.LIZIZ;
            if (!(obj instanceof Aweme) || (aweme = (Aweme) obj) == null || (iLJIL = LJIL(aweme)) < 0) {
                return;
            }
            this.u.LIZ = System.currentTimeMillis();
            C882000Yc7 c882000Yc7 = this.u;
            c882000Yc7.LIZIZ = iLJIL;
            c882000Yc7.getClass();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C881980Yc5(Context context, C885400Yhb viewHolder, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11) {
        super(context, viewHolder, interfaceC872300Y3t, c0y11);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        viewHolder.itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Yc8
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v2) {
                Intrinsics.checkNotNullParameter(v2, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v2) {
                Intrinsics.checkNotNullParameter(v2, "v");
            }
        });
        this.u = new C882000Yc7();
    }

    @Override // com.ss.android.ugc.aweme.xsearch.horizontallist.SearchHorizontalSubHolder, X.AbstractC873540Y8n
    public final void LJIIJJI(List<? extends Object> list, RecyclerView.Adapter<?> adapter, ItemMobParam itemMobParam, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        this.c = itemMobParam;
        this.a.b.setOverScrollMode(2);
        this.a.b.setNestedScrollingEnabled(false);
        RecyclerView recyclerView = this.a.b;
        recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), 2));
        this.a.h2(adapter);
        for (Object obj : list) {
            if (obj instanceof Aweme) {
                C878160YQh.LIZ.getClass();
                ConcurrentHashMap<String, WeakReference<ItemMobParam>> concurrentHashMap = C878160YQh.LJJJJ;
                String aid = ((Aweme) obj).getAid();
                if (aid == null) {
                    aid = "";
                }
                concurrentHashMap.put(aid, new WeakReference<>(itemMobParam));
            }
        }
    }
}
