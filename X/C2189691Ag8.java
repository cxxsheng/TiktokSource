package X;

import Y.ACListenerS42S0100000_4;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener;
import com.ss.android.ugc.aweme.dsp.guide.ui.MusicDiversionCanvasBanner;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ag8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2189691Ag8 extends C1018110cUY<List<? extends Object>> {
    public ArrayList<Object> LIZJ;

    public final int LJII() {
        Iterator<Object> it = this.LIZJ.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (!(it.next() instanceof C301240Bkd)) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    public final int LJI(Object data) {
        C2194581Ao1 c2194581Ao1;
        Intrinsics.checkNotNullParameter(data, "data");
        if (data instanceof C2194521Anv) {
            Iterator<Object> it = this.LIZJ.iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                String id = null;
                if ((next instanceof C2194521Anv) && (c2194581Ao1 = (C2194581Ao1) next) != null) {
                    id = c2194581Ao1.getId();
                }
                if (Intrinsics.areEqual(id, ((C2194581Ao1) data).getId())) {
                    return i;
                }
                i++;
            }
        }
        return -1;
    }

    public C2189691Ag8(ICollectClickListener iCollectClickListener, final C08PB c08pb, RecyclerView.RecycledViewPool viewPool) {
        Intrinsics.checkNotNullParameter(viewPool, "viewPool");
        this.LIZJ = new ArrayList<>();
        LIZ(2, new C301210Bka(iCollectClickListener, viewPool));
        LIZ(0, new C1363610lTo(iCollectClickListener));
        LIZ(1, new C2190041Agh(iCollectClickListener));
        LIZ(3, new AbstractC1018040cUR<List<? extends Object>>(c08pb) { // from class: X.1AgX
            public final C08PB LIZ;

            {
                this.LIZ = c08pb;
            }

            @Override // X.AbstractC1018040cUR
            public final RecyclerView.ViewHolder LIZJ(ViewGroup parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                C2189951AgY c2189951AgY = new C2189951AgY(parent);
                c2189951AgY.c = this.LIZ;
                return c2189951AgY;
            }

            @Override // X.AbstractC1018040cUR
            public final boolean LIZ(int i, Object items) {
                Intrinsics.checkNotNullParameter(items, "items");
                return true;
            }

            @Override // X.AbstractC1018040cUR
            public final void LIZIZ(int i, RecyclerView.ViewHolder holder, Object obj, List payload) {
                C2189931AgW c2189931AgW;
                List items = (List) obj;
                Intrinsics.checkNotNullParameter(items, "items");
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(payload, "payload");
                if (holder instanceof C2189951AgY) {
                    C2189951AgY c2189951AgY = (C2189951AgY) holder;
                    Object obj2 = items.get(i);
                    if (obj2 instanceof C2189931AgW) {
                        c2189931AgW = (C2189931AgW) obj2;
                    } else {
                        c2189931AgW = null;
                    }
                    MusicDiversionCanvasBanner musicDiversionCanvasBanner = c2189951AgY.d;
                    if (musicDiversionCanvasBanner != null) {
                        C2189971Aga c2189971AgaLIZ = C807740Vfd.LIZ();
                        String strLJIILIIL = c2189971AgaLIZ.LJIILIIL();
                        if (strLJIILIIL == null) {
                            strLJIILIIL = "去听歌";
                        }
                        String strLJIILL = c2189971AgaLIZ.LJIILL();
                        if (strLJIILL == null) {
                            strLJIILL = "去体验我的汽水";
                        }
                        String strLJIILJJIL = c2189971AgaLIZ.LJIILJJIL();
                        if (strLJIILJJIL == null) {
                            strLJIILJJIL = "畅听更多高品质歌曲";
                        }
                        musicDiversionCanvasBanner.bindData(new C1033520ctP(strLJIILIIL, strLJIILL, strLJIILJJIL));
                        musicDiversionCanvasBanner.bindDiversionClick(new ACListenerS42S0100000_4(c2189951AgY, c2189931AgW, 626));
                    }
                    C08PB c08pb2 = c2189951AgY.c;
                    if (c08pb2 != null) {
                        c08pb2.Kz();
                    }
                }
            }
        });
    }
}
