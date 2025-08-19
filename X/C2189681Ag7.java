package X;

import Y.ACListenerS18S0200000_4;
import Y.ACListenerS43S0100000_6;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener;
import com.ss.android.ugc.aweme.dsp.guide.ui.MusicDiversionCanvasBanner;
import com.ss.android.ugc.aweme.dsp.playpage.widget.MDErrorView;
import com.ss.android.ugc.aweme.music.model.CollectDiversion;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ag7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2189681Ag7 extends C1018110cUY<List<? extends Object>> {
    public final ICollectClickListener LIZJ;
    public ArrayList<Object> LIZLLL;
    public final ArrayList<Object> LJ;

    public final List<Object> LJII() {
        ArrayList<Object> arrayList = this.LIZLLL;
        ArrayList arrayList2 = new ArrayList();
        Iterator<Object> it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof C2194521Anv) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    public final int LJIIIZ() {
        Iterator<Object> it = this.LIZLLL.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (!(it.next() instanceof C1363620lTp)) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    public final int LJIIJJI() {
        Iterator<Object> it = this.LIZLLL.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (!(it.next() instanceof C2189911AgU)) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    public final int LJIIL() {
        Iterator<Object> it = this.LIZLLL.iterator();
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

    public final int LJIIIIZZ() {
        Iterator<Object> it = this.LIZLLL.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            if ((next instanceof C2194521Anv) && ((C2194521Anv) next).LIZ()) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final List<Object> LJIIJ() {
        ArrayList<Object> arrayList = this.LIZLLL;
        ArrayList arrayList2 = new ArrayList();
        Iterator<Object> it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if ((next instanceof C2194521Anv) && ((C2194521Anv) next).LIZ()) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    public final Pair<Integer, Integer> LJIILL() {
        int iLJIIJJI = LJIIJJI();
        int size = this.LIZLLL.size() - LJIIJJI();
        Pair<Integer, Integer> pair = TuplesKt.to(Integer.valueOf(iLJIIJJI), Integer.valueOf(size));
        this.LJ.clear();
        for (int i = 0; i < size; i++) {
            this.LJ.add(this.LIZLLL.get(iLJIIJJI));
            iLJIIJJI++;
        }
        this.LIZLLL.removeAll(this.LJ);
        return pair;
    }

    public final int LJI(Object data) {
        C2194581Ao1 c2194581Ao1;
        Intrinsics.checkNotNullParameter(data, "data");
        if (data instanceof C2194521Anv) {
            Iterator<Object> it = this.LIZLLL.iterator();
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

    public final Pair LJIILJJIL(C2194521Anv data) {
        Intrinsics.checkNotNullParameter(data, "data");
        int iLJI = LJI(data);
        this.LIZLLL.remove(iLJI);
        if (LJIIIIZZ() == -1) {
            int iLJIIIZ = LJIIIZ();
            this.LIZLLL.remove(iLJIIIZ);
            return TuplesKt.to(Integer.valueOf(iLJIIIZ), 2);
        }
        return TuplesKt.to(Integer.valueOf(iLJI), 1);
    }

    public final Pair LJIILIIL(C2194521Anv data) {
        Intrinsics.checkNotNullParameter(data, "data");
        int iLJIIIIZZ = LJIIIIZZ();
        if (iLJIIIIZZ == -1) {
            int iLJIIIZ = LJIIIZ();
            if (iLJIIIZ == -1) {
                int iLJIIL = LJIIL() + 1;
                this.LIZLLL.add(iLJIIL, new C1363620lTp(0L, PlayMode.LIST_LOOP));
                this.LIZLLL.add(iLJIIL + 1, data);
                return TuplesKt.to(Integer.valueOf(iLJIIL), 2);
            }
            int i = iLJIIIZ + 1;
            this.LIZLLL.add(i, data);
            return TuplesKt.to(Integer.valueOf(i), 1);
        }
        this.LIZLLL.add(iLJIIIIZZ, data);
        return TuplesKt.to(Integer.valueOf(iLJIIIIZZ), 1);
    }

    public C2189681Ag7(final ICollectClickListener iCollectClickListener, final InterfaceC2161408Sb interfaceC2161408Sb, RecyclerView.RecycledViewPool viewPool) {
        Intrinsics.checkNotNullParameter(viewPool, "viewPool");
        this.LIZJ = iCollectClickListener;
        this.LIZLLL = new ArrayList<>();
        this.LJ = new ArrayList<>();
        LIZ(2, new C301210Bka(iCollectClickListener, viewPool));
        LIZ(0, new C1363610lTo(iCollectClickListener));
        LIZ(1, new C2190041Agh(iCollectClickListener));
        LIZ(3, new AbstractC1018040cUR<List<? extends Object>>(iCollectClickListener) { // from class: X.0BIR
            public final ICollectClickListener LIZ;

            {
                this.LIZ = iCollectClickListener;
            }

            @Override // X.AbstractC1018040cUR
            public final RecyclerView.ViewHolder LIZJ(ViewGroup parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                C0BIS c0bis = new C0BIS(parent);
                c0bis.b = this.LIZ;
                return c0bis;
            }

            @Override // X.AbstractC1018040cUR
            public final boolean LIZ(int i, Object items) {
                Intrinsics.checkNotNullParameter(items, "items");
                return true;
            }

            @Override // X.AbstractC1018040cUR
            public final void LIZIZ(int i, RecyclerView.ViewHolder holder, Object items, List payload) {
                C0BIS c0bis;
                MDErrorView mDErrorView;
                Intrinsics.checkNotNullParameter(items, "items");
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(payload, "payload");
                if ((holder instanceof C0BIS) && (mDErrorView = (c0bis = (C0BIS) holder).c) != null) {
                    mDErrorView.LIZJ("", mDErrorView.getContext().getString(R.string.__res_0x7f11573e), mDErrorView.getContext().getString(R.string.__res_0x7f1156ff));
                    mDErrorView.setRetryClickListener(new ACListenerS43S0100000_6(c0bis, 441));
                }
            }
        });
        LIZ(4, new AbstractC1018040cUR<List<? extends Object>>() { // from class: X.0BKb
            @Override // X.AbstractC1018040cUR
            public final RecyclerView.ViewHolder LIZJ(ViewGroup parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new C290490BKa(parent);
            }

            @Override // X.AbstractC1018040cUR
            public final boolean LIZ(int i, Object items) {
                Intrinsics.checkNotNullParameter(items, "items");
                return true;
            }

            @Override // X.AbstractC1018040cUR
            public final void LIZIZ(int i, RecyclerView.ViewHolder holder, Object items, List payload) {
                C290490BKa c290490BKa;
                TextView textView;
                Intrinsics.checkNotNullParameter(items, "items");
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(payload, "payload");
                if ((holder instanceof C290490BKa) && (textView = (c290490BKa = (C290490BKa) holder).c) != null) {
                    textView.setText(c290490BKa.d);
                }
            }
        });
        LIZ(5, new AbstractC1018040cUR<List<? extends Object>>(interfaceC2161408Sb) { // from class: X.1AgF
            public final InterfaceC2161408Sb LIZ;

            {
                this.LIZ = interfaceC2161408Sb;
            }

            @Override // X.AbstractC1018040cUR
            public final RecyclerView.ViewHolder LIZJ(ViewGroup parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                C2189781AgH c2189781AgH = new C2189781AgH(parent);
                c2189781AgH.c = this.LIZ;
                return c2189781AgH;
            }

            @Override // X.AbstractC1018040cUR
            public final boolean LIZ(int i, Object items) {
                Intrinsics.checkNotNullParameter(items, "items");
                return true;
            }

            @Override // X.AbstractC1018040cUR
            public final void LIZIZ(int i, RecyclerView.ViewHolder holder, Object items, List payload) {
                Intrinsics.checkNotNullParameter(items, "items");
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(payload, "payload");
                if (holder instanceof C2189781AgH) {
                    final C2189781AgH c2189781AgH = (C2189781AgH) holder;
                    SmartImageView smartImageView = c2189781AgH.d;
                    if (smartImageView != null) {
                        smartImageView.setImageURI(C2189741AgD.LIZ().LIZ());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new DebounceOnClickListener() { // from class: X.1AgJ
                            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                            public final void doClick(View view) {
                                InterfaceC2161408Sb interfaceC2161408Sb2 = c2189781AgH.c;
                                if (interfaceC2161408Sb2 != null) {
                                    interfaceC2161408Sb2.b5();
                                }
                            }
                        });
                    }
                    InterfaceC2161408Sb interfaceC2161408Sb2 = c2189781AgH.c;
                    if (interfaceC2161408Sb2 != null) {
                        interfaceC2161408Sb2.bB();
                    }
                }
            }
        });
        LIZ(6, new AbstractC1018040cUR<List<? extends Object>>(interfaceC2161408Sb) { // from class: X.1AgG
            public final InterfaceC2161408Sb LIZ;

            {
                this.LIZ = interfaceC2161408Sb;
            }

            @Override // X.AbstractC1018040cUR
            public final RecyclerView.ViewHolder LIZJ(ViewGroup parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                C2189791AgI c2189791AgI = new C2189791AgI(parent);
                c2189791AgI.c = this.LIZ;
                return c2189791AgI;
            }

            @Override // X.AbstractC1018040cUR
            public final boolean LIZ(int i, Object items) {
                Intrinsics.checkNotNullParameter(items, "items");
                return true;
            }

            @Override // X.AbstractC1018040cUR
            public final void LIZIZ(int i, RecyclerView.ViewHolder holder, Object obj, List payload) {
                C2189731AgC c2189731AgC;
                CollectDiversion collectDiversion;
                List items = (List) obj;
                Intrinsics.checkNotNullParameter(items, "items");
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(payload, "payload");
                if (holder instanceof C2189791AgI) {
                    C2189791AgI c2189791AgI = (C2189791AgI) holder;
                    Object obj2 = items.get(i);
                    if (obj2 instanceof C2189731AgC) {
                        c2189731AgC = (C2189731AgC) obj2;
                    } else {
                        c2189731AgC = null;
                    }
                    MusicDiversionCanvasBanner musicDiversionCanvasBanner = c2189791AgI.d;
                    if (musicDiversionCanvasBanner != null) {
                        if (c2189731AgC != null && (collectDiversion = c2189731AgC.LIZIZ) != null) {
                            musicDiversionCanvasBanner.bindData(collectDiversion, c2189731AgC.LIZJ);
                        }
                        musicDiversionCanvasBanner.bindDiversionClick(new ACListenerS18S0200000_4(c2189791AgI, c2189731AgC, 118));
                    }
                    InterfaceC2161408Sb interfaceC2161408Sb2 = c2189791AgI.c;
                    if (interfaceC2161408Sb2 != null) {
                        interfaceC2161408Sb2.vl(c2189731AgC);
                    }
                }
            }
        });
    }
}
