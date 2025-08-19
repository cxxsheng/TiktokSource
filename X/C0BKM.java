package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchMiddleFragment;
import com.ss.android.ugc.aweme.teen.search.model.TeenSearchHistoryLast;
import com.ss.android.ugc.aweme.teen.search.ui.adapter.TeenSearchHistoryDelegate;
import com.ss.android.ugc.aweme.teen.search.ui.adapter.TeenSearchHistoryLastDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0BKM, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BKM extends C1018100cUX<Object> {
    public final TeenAmeBaseFragment c;
    public TeenSearchHistoryLast d;
    public final Lazy e;
    public final Lazy f;

    public final void LLLLJI() {
        ArrayList arrayList = new ArrayList();
        if (!((ArrayList) this.e.getValue()).isEmpty()) {
            arrayList.add(this.e.getValue());
        }
        TeenSearchHistoryLast teenSearchHistoryLast = this.d;
        if (teenSearchHistoryLast != TeenSearchHistoryLast.TYPE_NULL) {
            arrayList.add(teenSearchHistoryLast);
        }
        if (!((ArrayList) this.f.getValue()).isEmpty()) {
            arrayList.add(this.f.getValue());
        }
        ((ArrayList) this.b).clear();
        ((ArrayList) this.b).addAll(arrayList);
        FragmentActivity activity = this.c.getActivity();
        if (activity != null) {
            TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.0BKN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.notifyDataSetChanged();
                }
            });
        }
    }

    public C0BKM(TeenSearchMiddleFragment fragment, final C0BKK vm) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.c = fragment;
        this.d = TeenSearchHistoryLast.TYPE_NULL;
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(357));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(356));
        LLLLIL(new TeenSearchHistoryDelegate(vm));
        LLLLIL(new TeenSearchHistoryLastDelegate(vm));
        LLLLIL(new AbstractC1018040cUR<List<? extends Object>>(vm) { // from class: X.0BIC
            public final C0BKK LIZ;

            {
                this.LIZ = vm;
            }

            @Override // X.AbstractC1018040cUR
            public final RecyclerView.ViewHolder LIZJ(ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d36e9, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C0BIA(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.LIZ);
            }

            @Override // X.AbstractC1018040cUR
            public final boolean LIZ(int i, Object obj) {
                List list;
                List items = (List) obj;
                Intrinsics.checkNotNullParameter(items, "items");
                Object obj2 = items.get(i);
                if ((obj2 instanceof List) && (list = (List) obj2) != null) {
                    return CollectionsKt___CollectionsKt.firstOrNull(list) instanceof C0BKD;
                }
                return false;
            }

            @Override // X.AbstractC1018040cUR
            public final void LIZIZ(int i, RecyclerView.ViewHolder holder, Object obj, List payloads) {
                final List<C0BKD> list;
                final C0BIA c0bia;
                List items = (List) obj;
                Intrinsics.checkNotNullParameter(items, "items");
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(payloads, "payloads");
                Object obj2 = items.get(i);
                if ((obj2 instanceof List) && (list = (List) obj2) != null && (holder instanceof C0BIA) && (c0bia = (C0BIA) holder) != null) {
                    if (c0bia.c.isComputingLayout()) {
                        TimonTransmit.android_view_View_post(c0bia.c, new Runnable() { // from class: X.0BIB
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C0BIA c0bia2 = c0bia;
                                c0bia2.b = list;
                                c0bia2.d.notifyDataSetChanged();
                            }
                        });
                    } else {
                        c0bia.b = list;
                        c0bia.d.notifyDataSetChanged();
                    }
                }
            }
        });
    }
}
