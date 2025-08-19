package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C301210Bka extends AbstractC1018040cUR<List<? extends Object>> {
    public final ICollectClickListener LIZ;
    public final RecyclerView.RecycledViewPool LIZIZ;

    @Override // X.AbstractC1018040cUR
    public final RecyclerView.ViewHolder LIZJ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C301220Bkb c301220Bkb = new C301220Bkb(parent);
        c301220Bkb.b = this.LIZ;
        RecyclerView.RecycledViewPool viewPool = this.LIZIZ;
        Intrinsics.checkNotNullParameter(viewPool, "viewPool");
        c301220Bkb.f.setRecycledViewPool(viewPool);
        return c301220Bkb;
    }

    @Override // X.AbstractC1018040cUR
    public final boolean LIZ(int i, Object items) {
        Intrinsics.checkNotNullParameter(items, "items");
        return true;
    }

    public C301210Bka(ICollectClickListener iCollectClickListener, RecyclerView.RecycledViewPool viewPool) {
        Intrinsics.checkNotNullParameter(viewPool, "viewPool");
        this.LIZ = iCollectClickListener;
        this.LIZIZ = viewPool;
    }

    @Override // X.AbstractC1018040cUR
    public final void LIZIZ(int i, RecyclerView.ViewHolder holder, Object obj, List payload) {
        C301240Bkd c301240Bkd;
        boolean z;
        List items = (List) obj;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (holder instanceof C301220Bkb) {
            final C301220Bkb c301220Bkb = (C301220Bkb) holder;
            Object obj2 = items.get(i);
            if ((obj2 instanceof C301240Bkd) && (c301240Bkd = (C301240Bkd) obj2) != null) {
                boolean z2 = true;
                c301220Bkb.d.setText(c301220Bkb.itemView.getContext().getString(R.string.__res_0x7f11607e, Long.valueOf(c301240Bkd.LIZ)));
                ICollectClickListener iCollectClickListener = c301220Bkb.b;
                if (iCollectClickListener != null && iCollectClickListener.w8()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    c301220Bkb.c.setText(c301220Bkb.itemView.getContext().getString(R.string.__res_0x7f115734));
                    if (c301240Bkd.LIZ <= 2) {
                        c301220Bkb.e.setVisibility(4);
                    } else {
                        c301220Bkb.e.setVisibility(0);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c301220Bkb.e, new DebounceOnClickListener() { // from class: X.0BKY
                        {
                            super(1000L);
                        }

                        @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                        public final void doClick(View view) {
                            ICollectClickListener iCollectClickListener2 = c301220Bkb.b;
                            if (iCollectClickListener2 != null) {
                                iCollectClickListener2.Bn(null, null, null, null);
                            }
                        }
                    });
                } else {
                    c301220Bkb.c.setText(c301220Bkb.itemView.getContext().getString(R.string.__res_0x7f11570e));
                    c301220Bkb.e.setVisibility(8);
                }
                C301150BkU c301150BkU = c301220Bkb.g;
                ICollectClickListener iCollectClickListener2 = c301220Bkb.b;
                c301150BkU.c = iCollectClickListener2;
                ArrayList<Object> data = c301240Bkd.LIZIZ;
                long j = c301240Bkd.LIZ;
                if (iCollectClickListener2 == null || !iCollectClickListener2.w8()) {
                    z2 = false;
                }
                Intrinsics.checkNotNullParameter(data, "data");
                if (!Intrinsics.areEqual(c301150BkU.b, data)) {
                    if (c301150BkU.b == null) {
                        c301150BkU.b = new ArrayList<>();
                    }
                    c301150BkU.a.clear();
                    c301150BkU.a.addAll(data);
                    ArrayList<Object> arrayList = c301150BkU.b;
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                    ArrayList<Object> arrayList2 = c301150BkU.b;
                    if (arrayList2 != null) {
                        arrayList2.addAll(data);
                    }
                    if (j > 6) {
                        c301150BkU.a.add(new C301200BkZ());
                    } else if (j <= 2 && z2) {
                        c301150BkU.a.add(new C301190BkY());
                    }
                    c301150BkU.notifyDataSetChanged();
                    return;
                }
                return;
            }
            c301220Bkb.getClass();
        }
    }
}
