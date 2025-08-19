package X;

import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lz2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC564970Lz2 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BasePanelFragment a;
    public final /* synthetic */ String b;

    public RunnableC564970Lz2(BasePanelFragment basePanelFragment, String str) {
        this.a = basePanelFragment;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List<C2Model> mDataList;
        String aid;
        final RecyclerView.LayoutManager layoutManager;
        RecyclerView recyclerView;
        ViewTreeObserver viewTreeObserver;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        C1B9D c1b9d;
        C2Feed c2Feed = this.a.d;
        if (c2Feed != null && (mDataList = c2Feed.getMDataList()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = mDataList.iterator();
            while (true) {
                Aweme aweme = null;
                if (!it.hasNext()) {
                    break;
                }
                C2Model c2Model = (C2Model) it.next();
                if ((c2Model instanceof C565010Lz6) && (c1b9d = (C1B9D) c2Model) != null) {
                    aweme = c1b9d.b;
                }
                arrayList.add(aweme);
            }
            BasePanelFragment basePanelFragment = this.a;
            String str = this.b;
            basePanelFragment.getClass();
            Iterator it2 = arrayList.iterator();
            final int i = 0;
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                int i2 = i + 1;
                Aweme aweme2 = (Aweme) it2.next();
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(aid, str)) {
                    if (i >= 0) {
                        C2Feed c2Feed2 = this.a.d;
                        if (c2Feed2 != null && (recyclerView3 = c2Feed2.getRecyclerView()) != null) {
                            layoutManager = recyclerView3.getLayoutManager();
                        } else {
                            layoutManager = null;
                        }
                        if (layoutManager instanceof LinearLayoutManager) {
                            C2Feed c2Feed3 = this.a.d;
                            if (c2Feed3 != null && (recyclerView2 = c2Feed3.getRecyclerView()) != null && recyclerView2.getHeight() > 0) {
                                ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(i, 0);
                            } else {
                                C2Feed c2Feed4 = this.a.d;
                                if (c2Feed4 != null && (recyclerView = c2Feed4.getRecyclerView()) != null && (viewTreeObserver = recyclerView.getViewTreeObserver()) != null) {
                                    final BasePanelFragment basePanelFragment2 = this.a;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Lz3
                                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                                        public final void onGlobalLayout() {
                                            RecyclerView recyclerView4;
                                            ViewTreeObserver viewTreeObserver2;
                                            C2Feed c2Feed5 = basePanelFragment2.d;
                                            if (c2Feed5 != null && (recyclerView4 = c2Feed5.getRecyclerView()) != null && (viewTreeObserver2 = recyclerView4.getViewTreeObserver()) != null) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                                            }
                                            ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(i, 0);
                                        }
                                    });
                                }
                            }
                        }
                    }
                } else {
                    i = i2;
                }
            }
            this.a.e = null;
        }
    }
}
