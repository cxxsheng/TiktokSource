package X;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.alading.ScrollToOpenLayout;
import com.ss.android.ugc.aweme.discover.model.SearchMixCommodityData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y8n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC873540Y8n implements InterfaceC1220630hlC {
    public final C885400Yhb a;
    public final boolean b;
    public ItemMobParam c;

    public CharSequence LJIIL() {
        return "";
    }

    public int LJIILIIL() {
        return 5;
    }

    public void LJI() {
        if (!this.b) {
            return;
        }
        CharSequence charSequenceLJIIL = LJIIL();
        TextView textView = this.a.a;
        if (textView != null) {
            int i = 0;
            if (charSequenceLJIIL != null && charSequenceLJIIL.length() != 0) {
                TextView textView2 = this.a.a;
                if (textView2 != null) {
                    textView2.setText(charSequenceLJIIL);
                }
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    public AbstractC873540Y8n(C885400Yhb viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.a = viewHolder;
        this.b = true;
        ItemMobParam.LJLIL.getClass();
        this.c = new ItemMobParam();
    }

    public final void LJIIJ(List<? extends Object> list, RecyclerView.Adapter<?> adapter, ItemMobParam itemMobParam) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        LJIIJJI(list, adapter, itemMobParam, true);
    }

    public void LJIIJJI(List<? extends Object> list, RecyclerView.Adapter<?> adapter, ItemMobParam itemMobParam, boolean z) {
        int i;
        boolean z2;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        this.c = itemMobParam;
        if (list.size() < 10) {
            ScrollToOpenLayout scrollToOpenLayout = this.a.c;
            if (scrollToOpenLayout != null) {
                scrollToOpenLayout.setOnScrollToEndListener(null);
            }
        } else {
            ScrollToOpenLayout scrollToOpenLayout2 = this.a.c;
            if (scrollToOpenLayout2 != null) {
                scrollToOpenLayout2.setOnScrollToEndListener(this);
            }
        }
        ScrollToOpenLayout scrollToOpenLayout3 = this.a.c;
        if (scrollToOpenLayout3 != null) {
            if (list.size() >= LJIILIIL()) {
                z2 = true;
            } else {
                z2 = false;
            }
            scrollToOpenLayout3.setEnable(z2);
        }
        TextView textView = this.a.d;
        if (textView != null) {
            if (list.size() >= 10) {
                i = R.string.__res_0x7f112fea;
            } else {
                i = R.string.__res_0x7f11631a;
            }
            textView.setText(i);
        }
        LJI();
        if (z) {
            this.a.b.scrollToPosition(0);
        }
        this.a.h2(adapter);
        for (Object obj : list) {
            if ((obj instanceof Aweme) && !Intrinsics.areEqual(obj, SearchMixCommodityData.FAKE_AWEME)) {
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
