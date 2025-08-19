package X;

import android.view.View;
import androidx.core.util.Consumer;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0YPv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class RunnableC878040YPv implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0YR8 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ View c;
    public final /* synthetic */ InterfaceC891850Ys0<?> d;
    public final /* synthetic */ String e;
    public final /* synthetic */ C0YR8 f;
    public final /* synthetic */ Consumer<InterfaceC880970YaS> g;

    public RunnableC878040YPv(int i, View view, Consumer consumer, C0YR8 c0yr8, C0YR8 c0yr82, InterfaceC891850Ys0 interfaceC891850Ys0, String str) {
        this.a = c0yr8;
        this.b = i;
        this.c = view;
        this.d = interfaceC891850Ys0;
        this.e = str;
        this.f = c0yr82;
        this.g = consumer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object next;
        List<Object> listLIZIZ;
        String aid;
        SearchBaseVideoStaggerViewHolder searchBaseVideoStaggerViewHolder;
        Aweme aweme;
        C0YR8 c0yr8 = this.a;
        AbstractC887460Ykv<?> abstractC887460YkvLIZJ = null;
        if (c0yr8 != null && (listLIZIZ = c0yr8.LIZIZ()) != null) {
            String str = this.e;
            Iterator<T> it = listLIZIZ.iterator();
            while (it.hasNext()) {
                next = it.next();
                if ((next instanceof SearchBaseVideoStaggerViewHolder) && (searchBaseVideoStaggerViewHolder = (SearchBaseVideoStaggerViewHolder) next) != null && (aweme = searchBaseVideoStaggerViewHolder.z) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(aid, str)) {
                    break;
                }
            }
            next = null;
        } else {
            next = null;
        }
        if (!(next instanceof SearchBaseVideoStaggerViewHolder)) {
            int i = this.b;
            if (i < 10) {
                View view = this.c;
                TimonTransmit.android_view_View_postDelayed(view, new RunnableC878040YPv(i + 1, view, this.g, this.a, this.f, this.d, this.e), r3 * 10);
                return;
            }
            return;
        }
        InterfaceC891850Ys0<?> interfaceC891850Ys0 = this.d;
        if (interfaceC891850Ys0 != null) {
            abstractC887460YkvLIZJ = interfaceC891850Ys0.LIZJ(((SearchBaseVideoStaggerViewHolder) next).LLLLLL());
        }
        if (!(abstractC887460YkvLIZJ instanceof InterfaceC880970YaS) || abstractC887460YkvLIZJ == null) {
            return;
        }
        this.g.accept(abstractC887460YkvLIZJ);
    }
}
