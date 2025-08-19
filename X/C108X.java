package X;

import Y.ACallableS59S0101000_38;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.anchor.api.model.AnchorCell;
import com.ss.android.ugc.aweme.anchor.api.model.AnchorTab;
import com.ss.android.ugc.aweme.anchor.api.resp.AnchorSelectionResponse;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.108X, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C108X extends AbstractC1023460cdB<Object, AnchorSelectionResponse> {
    public final int a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final String f;
    public final boolean g;
    public int h;
    public final List<Object> i;
    public final List<C106G> j;
    public final List<AnchorTab> k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3862m;
    public String n;

    @Override // X.AbstractC1023460cdB
    public final List<Object> getItems() {
        return this.i;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return this.l;
    }

    public final int LJIIZILJ() {
        Integer numLIZLLL;
        Iterator it = ((ArrayList) this.i).iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            if ((next instanceof C106G) && (numLIZLLL = ((C106G) next).LIZLLL()) != null && numLIZLLL.intValue() == 2) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final void LJIILIIL() {
        C106G next;
        ArrayList<AnchorCell> arrayListLIZ;
        Iterator<C106G> it = this.j.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                Integer numLIZLLL = next.LIZLLL();
                if (numLIZLLL != null && numLIZLLL.intValue() == 2) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C106G c106g = next;
        if (c106g != null && (arrayListLIZ = c106g.LIZ()) != null) {
            arrayListLIZ.clear();
        }
        Pair<Integer, Integer> pairLJIJJ = LJIJJ();
        ((ArrayList) this.i).subList(pairLJIJJ.getFirst().intValue(), pairLJIJJ.getSecond().intValue()).clear();
    }

    public final Pair<Integer, Integer> LJIJJ() {
        Integer numLIZLLL;
        int iLJIIZILJ = LJIIZILJ();
        Iterator it = ((ArrayList) this.i).iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                Object next = it.next();
                if ((next instanceof C106G) && (numLIZLLL = ((C106G) next).LIZLLL()) != null && numLIZLLL.intValue() == 1) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (iLJIIZILJ > i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error module range, from=");
            sb.append(iLJIIZILJ);
            sb.append(", to=");
            sb.append(i);
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
            return new Pair<>(0, 0);
        }
        return new Pair<>(Integer.valueOf(iLJIIZILJ), Integer.valueOf(i));
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 1) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS59S0101000_38(this, this.h, 0), 0);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS59S0101000_38(this, 0, 0), 0);
    }

    public final int LJIILL(AnchorCell cell) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        int iLJIIZILJ = LJIIZILJ();
        int iIndexOf = ((ArrayList) this.i).indexOf(cell);
        if (iIndexOf < 0) {
            return iIndexOf;
        }
        if (iLJIIZILJ < 0) {
            return iIndexOf - 1;
        }
        if (!(((ArrayList) this.i).get(iLJIIZILJ) instanceof C106G)) {
            return iIndexOf - 1;
        }
        return iIndexOf - 2;
    }

    public final boolean LJIL(AnchorCell cell) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        Pair<Integer, Integer> pairLJIJJ = LJIJJ();
        int iIndexOf = ((ArrayList) this.i).indexOf(cell);
        if (iIndexOf >= pairLJIJJ.getFirst().intValue() && iIndexOf < pairLJIJJ.getSecond().intValue()) {
            return true;
        }
        return false;
    }

    public final void LJIIJJI(Object item) {
        Object next;
        List listEmptyList;
        ArrayList<AnchorCell> arrayListLIZ;
        ArrayList<AnchorCell> arrayListLIZ2;
        Intrinsics.checkNotNullParameter(item, "item");
        ((ArrayList) this.i).indexOf(item);
        Iterator it = ((ArrayList) this.j).iterator();
        while (true) {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
            Integer numLIZLLL = ((C106G) next).LIZLLL();
            if (numLIZLLL != null && numLIZLLL.intValue() == 2) {
                break;
            }
        }
        C106G c106g = (C106G) next;
        if (c106g != null && (arrayListLIZ2 = c106g.LIZ()) != null) {
            TypeIntrinsics.asMutableCollection(arrayListLIZ2).remove(item);
        }
        Pair<Integer, Integer> pairLJIJJ = LJIJJ();
        ((ArrayList) this.i).subList(pairLJIJJ.getFirst().intValue() + 1, pairLJIJJ.getSecond().intValue()).clear();
        List<Object> list = this.i;
        int iIntValue = pairLJIJJ.getFirst().intValue() + 1;
        if (c106g == null || (arrayListLIZ = c106g.LIZ()) == null || (listEmptyList = CollectionsKt___CollectionsKt.take(arrayListLIZ, 3)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ((ArrayList) list).addAll(iIntValue, listEmptyList);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00f8  */
    @Override // X.C0G80
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleData(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C108X.handleData(java.lang.Object):void");
    }

    public C108X(int i, int i2, String shootWay, int i3, String taskParams, String appId, boolean z) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(taskParams, "taskParams");
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.a = i;
        this.b = shootWay;
        this.c = i2;
        this.d = taskParams;
        this.e = i3;
        this.f = appId;
        this.g = z;
        this.h = 1;
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new ArrayList();
    }
}
