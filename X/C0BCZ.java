package X;

import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SearchHistory;
import com.ss.android.ugc.aweme.widget.flowlayout.FlowLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BCZ, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BCZ extends AbstractC1018040cUR<List<? extends Object>> {
    public C0BCT LIZ;

    @Override // X.AbstractC1018040cUR
    public final RecyclerView.ViewHolder LIZJ(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i = C0BCY.h;
        C0BCT c0bct = this.LIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3082, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C0BCY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c0bct);
    }

    @Override // X.AbstractC1018040cUR
    public final boolean LIZ(int i, Object obj) {
        List items = (List) obj;
        Intrinsics.checkNotNullParameter(items, "items");
        Object obj2 = items.get(i);
        if ((obj2 instanceof List) && (CollectionsKt___CollectionsKt.firstOrNull((List) obj2) instanceof SearchHistory)) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1018040cUR
    public final void LIZIZ(int i, RecyclerView.ViewHolder holder, Object obj, List payloads) {
        List items = (List) obj;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Object obj2 = items.get(i);
        if (!(holder instanceof C288420BCb)) {
            if (holder instanceof C0BCY) {
                C0BCY c0bcy = (C0BCY) holder;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.List<com.ss.android.ugc.aweme.discover.model.SearchHistory>");
                List<? extends SearchHistory> list = (List) obj2;
                c0bcy.g = list;
                C0BCW c0bcw = c0bcy.f;
                ((ArrayList) c0bcw.e).clear();
                if (list != null) {
                    ((ArrayList) c0bcw.e).addAll(list);
                }
                c0bcw.LLLLIL(c0bcw.e);
                c0bcy.i2();
                return;
            }
            return;
        }
        final C288420BCb c288420BCb = (C288420BCb) holder;
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.List<com.ss.android.ugc.aweme.discover.model.SearchHistory>");
        final List histories = (List) obj2;
        c288420BCb.getClass();
        Intrinsics.checkNotNullParameter(histories, "histories");
        new C0O6E<SearchHistory>(histories) { // from class: X.0BCe
            @Override // X.C0O6E
            public final View LIZ(FlowLayout parent, final int i2, SearchHistory searchHistory) throws Throwable {
                final SearchHistory item = searchHistory;
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(item, "item");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c288420BCb.itemView.getContext()), R.layout.__res_0x7f0d3049, parent, false);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2fv_res_0x7f0ab8f4)).setText(item.LIZLLL());
                final C288420BCb c288420BCb2 = c288420BCb;
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new AbstractC1070060dqL(item, i2) { // from class: X.0BCf
                    @Override // X.AbstractC1070060dqL
                    public final void LIZLLL(MotionEvent event, View view) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(event, "event");
                        this.b.getClass();
                    }
                });
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        };
        throw null;
    }
}
