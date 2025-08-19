package X;

import android.content.Context;
import com.ss.android.ugc.aweme.live.experiment.LiveLocalLifeMultiThreadOPT;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FnC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2321471FnC {
    public static C2321471FnC LJIIIIZZ;
    public final String LIZ;
    public C2321491FnE LIZIZ;
    public C2321491FnE LIZLLL;
    public C2321491FnE LJ;
    public boolean LJI;
    public boolean LJII;
    public final LinkedList<C2321491FnE> LIZJ = new LinkedList<>();
    public final CopyOnWriteArrayList<C2321491FnE> LJFF = new CopyOnWriteArrayList<>();

    public final void LJI() {
        LJIIIIZZ = null;
        C2321491FnE c2321491FnE = this.LIZIZ;
        if (c2321491FnE != null) {
            c2321491FnE.LIZLLL();
        }
        Iterator<C2321491FnE> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL();
        }
        this.LIZJ.clear();
        Iterator<C2321491FnE> it2 = this.LJFF.iterator();
        while (it2.hasNext()) {
            it2.next().LIZLLL();
        }
        this.LJFF.clear();
        C2321491FnE c2321491FnE2 = this.LIZLLL;
        if (c2321491FnE2 != null) {
            c2321491FnE2.LIZLLL();
        }
        C2321491FnE c2321491FnE3 = this.LJ;
        if (c2321491FnE3 != null) {
            c2321491FnE3.LIZLLL();
        }
    }

    public C2321471FnC(String str) {
        this.LIZ = str;
    }

    public final C2321491FnE LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.LIZLLL == null) {
            this.LIZLLL = new C2321491FnE(6, context, this.LIZ);
        }
        C2321491FnE c2321491FnE = this.LIZLLL;
        if (c2321491FnE == null) {
            return new C2321491FnE(6, context, this.LIZ);
        }
        return c2321491FnE;
    }

    public final C2321491FnE LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.LIZIZ == null) {
            this.LIZIZ = new C2321491FnE(6, context, this.LIZ);
        }
        C2321491FnE c2321491FnE = this.LIZIZ;
        if (c2321491FnE == null) {
            return new C2321491FnE(6, context, this.LIZ);
        }
        return c2321491FnE;
    }

    public final C2321491FnE LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.LJ == null) {
            this.LJ = new C2321491FnE(6, context, this.LIZ);
        }
        C2321491FnE c2321491FnE = this.LJ;
        if (c2321491FnE == null) {
            return new C2321491FnE(6, context, this.LIZ);
        }
        return c2321491FnE;
    }

    public final C2321491FnE LIZ(Context context) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        C2321491FnE c2321491FnE = (C2321491FnE) CollectionsKt__MutableCollectionsKt.removeFirstOrNull(this.LJFF);
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("location", "paging_lynx_view");
        if (c2321491FnE != null && c2321491FnE.getLoadStatus() == 2) {
            str = "success";
        } else {
            str = "fail";
        }
        pairArr[1] = TuplesKt.to("status", str);
        C2340401Gcd.LIZIZ("live_life_performance_pre_load_status", MapsKt__MapsKt.mutableMapOf(pairArr), false);
        return c2321491FnE;
    }

    public final void LJ(Context context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.LJII) {
            return;
        }
        this.LJII = true;
        String strLJIJI = C2342311Gfi.LJIJI();
        if (strLJIJI.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            C2321491FnE.LIZ(LIZJ(context), strLJIJI, null, 0, 6);
        }
        String strLJIJ = C2342311Gfi.LJIJ();
        if (strLJIJ.length() != 0) {
            C2321491FnE.LIZ(LIZIZ(context), strLJIJ, null, 0, 6);
        }
        if (!C3290019h.LIZ()) {
            String strLJII = C2342311Gfi.LJII();
            if (strLJII.length() != 0) {
                C2321491FnE.LIZ(LIZLLL(context), strLJII, null, 0, 6);
            }
        }
        LJFF(context);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("type", "other");
        C2322381Fof.LIZ("lynx_view_preload", linkedHashMap);
    }

    public final void LJFF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!C01JR.LIZ()) {
            return;
        }
        if (C3290019h.LIZ()) {
            String strLJIIIZ = C2342311Gfi.LJIIIZ();
            if (strLJIIIZ.length() != 0 && this.LJFF.isEmpty()) {
                C2321491FnE c2321491FnE = new C2321491FnE(6, context, this.LIZ);
                C2321491FnE.LIZ(c2321491FnE, strLJIIIZ, null, LiveLocalLifeMultiThreadOPT.LIZ(), 2);
                this.LJFF.add(c2321491FnE);
                return;
            }
            return;
        }
        String strLJ = C2342311Gfi.LJ();
        if (strLJ.length() == 0 || !this.LIZJ.isEmpty()) {
            return;
        }
        C2321491FnE c2321491FnE2 = new C2321491FnE(6, context, this.LIZ);
        C2321491FnE.LIZ(c2321491FnE2, strLJ, null, LiveLocalLifeMultiThreadOPT.LIZ(), 2);
        this.LIZJ.add(c2321491FnE2);
    }
}
