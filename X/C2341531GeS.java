package X;

import android.content.Context;
import com.bytedance.locallife.live.experiment.LiveLocalLifeMultiThreadOPT;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GeS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2341531GeS {
    public static C2341531GeS LJIIIIZZ;
    public final String LIZ;
    public C2321541FnJ LIZIZ;
    public C2321541FnJ LIZLLL;
    public C2321541FnJ LJ;
    public boolean LJI;
    public boolean LJII;
    public final LinkedList<C2321541FnJ> LIZJ = new LinkedList<>();
    public final CopyOnWriteArrayList<C2321541FnJ> LJFF = new CopyOnWriteArrayList<>();

    public final void LJI() {
        LJIIIIZZ = null;
        C2321541FnJ c2321541FnJ = this.LIZIZ;
        if (c2321541FnJ != null) {
            c2321541FnJ.LIZLLL();
        }
        Iterator<C2321541FnJ> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL();
        }
        this.LIZJ.clear();
        Iterator<C2321541FnJ> it2 = this.LJFF.iterator();
        while (it2.hasNext()) {
            it2.next().LIZLLL();
        }
        this.LJFF.clear();
        C2321541FnJ c2321541FnJ2 = this.LIZLLL;
        if (c2321541FnJ2 != null) {
            c2321541FnJ2.LIZLLL();
        }
        C2321541FnJ c2321541FnJ3 = this.LJ;
        if (c2321541FnJ3 != null) {
            c2321541FnJ3.LIZLLL();
        }
    }

    public C2341531GeS(String str) {
        this.LIZ = str;
    }

    public final C2321541FnJ LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.LIZLLL == null) {
            this.LIZLLL = new C2321541FnJ(6, context, this.LIZ);
        }
        C2321541FnJ c2321541FnJ = this.LIZLLL;
        if (c2321541FnJ == null) {
            return new C2321541FnJ(6, context, this.LIZ);
        }
        return c2321541FnJ;
    }

    public final C2321541FnJ LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.LIZIZ == null) {
            this.LIZIZ = new C2321541FnJ(6, context, this.LIZ);
        }
        C2321541FnJ c2321541FnJ = this.LIZIZ;
        if (c2321541FnJ == null) {
            return new C2321541FnJ(6, context, this.LIZ);
        }
        return c2321541FnJ;
    }

    public final C2321541FnJ LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.LJ == null) {
            this.LJ = new C2321541FnJ(6, context, this.LIZ);
        }
        C2321541FnJ c2321541FnJ = this.LJ;
        if (c2321541FnJ == null) {
            return new C2321541FnJ(6, context, this.LIZ);
        }
        return c2321541FnJ;
    }

    public final void LJFF(C2321541FnJ view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (C5828028x.LIZ()) {
            if (!this.LJFF.contains(view)) {
                this.LJFF.add(view);
                return;
            }
            return;
        }
        this.LIZJ.add(view);
    }

    public final void LIZLLL(Context context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.LJII) {
            return;
        }
        this.LJII = true;
        String strLJIILIIL = C2342301Gfh.LJIILIIL();
        if (strLJIILIIL.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            C2321541FnJ.LIZ(LIZIZ(context), strLJIILIIL, null, 0, 6);
        }
        String strLJIIL = C2342301Gfh.LJIIL();
        if (strLJIIL.length() != 0) {
            C2321541FnJ.LIZ(LIZ(context), strLJIIL, null, 0, 6);
        }
        if (!C5828028x.LIZ()) {
            String strLJI = C2342301Gfh.LJI();
            if (strLJI.length() != 0) {
                C2321541FnJ.LIZ(LIZJ(context), strLJI, null, 0, 6);
            }
        }
        LJ(context);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("type", "other");
        C2322351Foc.LIZ("lynx_view_preload", linkedHashMap);
    }

    public final void LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!AnonymousClass0290.LIZ()) {
            return;
        }
        if (C5828028x.LIZ()) {
            String strLJII = C2342301Gfh.LJII();
            if (strLJII.length() != 0 && this.LJFF.isEmpty()) {
                C2321541FnJ c2321541FnJ = new C2321541FnJ(6, context, this.LIZ);
                C2321541FnJ.LIZ(c2321541FnJ, strLJII, null, LiveLocalLifeMultiThreadOPT.LIZ(), 2);
                this.LJFF.add(c2321541FnJ);
                return;
            }
            return;
        }
        String strLIZJ = C2342301Gfh.LIZJ();
        if (strLIZJ.length() == 0 || !this.LIZJ.isEmpty()) {
            return;
        }
        C2321541FnJ c2321541FnJ2 = new C2321541FnJ(6, context, this.LIZ);
        C2321541FnJ.LIZ(c2321541FnJ2, strLIZJ, null, LiveLocalLifeMultiThreadOPT.LIZ(), 2);
        this.LIZJ.add(c2321541FnJ2);
    }
}
