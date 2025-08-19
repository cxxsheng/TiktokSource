package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.tab2.item_show.ItemVisibleObserver;
import com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1DZ2, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DZ2 {
    public final Fragment LIZ;
    public final boolean LIZIZ;
    public final C10UV LIZJ;
    public final RecyclerView LIZLLL;
    public final ItemVisibleObserver LJ;
    public final String LJFF;
    public C1DZ4 LJI;

    public final void LIZ() {
        ItemVisibleObserver itemVisibleObserver = this.LJ;
        TimonTransmit.android_view_View_postDelayed(itemVisibleObserver.LIZ, new RunnableC986950bgI(itemVisibleObserver), 500L);
    }

    public C1DZ2(AbstractC2262411Da8 fragment, boolean z, C10UV dampScrollableLayout, RecyclerView listView) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(dampScrollableLayout, "dampScrollableLayout");
        Intrinsics.checkNotNullParameter(listView, "listView");
        this.LIZ = fragment;
        this.LIZIZ = z;
        this.LIZJ = dampScrollableLayout;
        this.LIZLLL = listView;
        String simpleName = fragment.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.LJFF = simpleName;
        ItemVisibleObserver itemVisibleObserver = new ItemVisibleObserver(dampScrollableLayout, listView, fragment);
        this.LJ = itemVisibleObserver;
        itemVisibleObserver.LJFF = new InterfaceC986940bgH() { // from class: X.1DZ1
            @Override // X.InterfaceC986940bgH
            public final int LIZ() {
                FragmentActivity activity = this.LIZ.LIZ.getActivity();
                if (activity == null) {
                    return 0;
                }
                Lazy lazy = PandaViewUtils.LIZ;
                return PandaViewUtils.LIZIZ(activity, this.LIZ.LIZIZ);
            }
        };
        InterfaceC986970bgK interfaceC986970bgK = new InterfaceC986970bgK() { // from class: X.1DZ3
            @Override // X.InterfaceC986970bgK
            public final void LIZ(RecyclerView.ViewHolder holder, int i, ItemVisibleObserver.VisibleReason reason) {
                String aid;
                ProfileAwemeHolder profileAwemeHolder;
                Aweme aweme;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(reason, "reason");
                C1DZ4 c1dz4 = this.LIZ.LJI;
                if (c1dz4 != null) {
                    c1dz4.LIZ(holder, reason);
                }
                if (!(holder instanceof ProfileAwemeHolder) || (profileAwemeHolder = (ProfileAwemeHolder) holder) == null || (aweme = profileAwemeHolder.e) == null || (aid = aweme.getAid()) == null) {
                    aid = "";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fragment=[");
                sb.append(this.LIZ.LJFF);
                sb.append("],pos=[");
                sb.append(i);
                sb.append("],awemeId=[");
                sb.append(aid);
                sb.append("],holder=[");
                sb.append(holder.getClass().getSimpleName());
                sb.append("],reason=[");
                sb.append(reason);
                sb.append("],thread=[");
                sb.append(ThreadMethodProxy.currentThread().getName());
                sb.append(']');
                Logger.d("CommonTabItemVisibleObserver", StringBuilderCache.release(sb));
            }
        };
        if (!itemVisibleObserver.LJ.contains(interfaceC986970bgK)) {
            itemVisibleObserver.LJ.add(interfaceC986970bgK);
        }
    }
}
