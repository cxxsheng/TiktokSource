package X;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Ftc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2325451Ftc extends C2325721Fu3 {
    public static int LIZLLL;
    public static String LJ;
    public static long LJI;
    public static final C2325451Ftc LIZJ = new C2325451Ftc();
    public static final CopyOnWriteArrayList<C2325821FuD> LJFF = new CopyOnWriteArrayList<>();

    @Override // X.C14YN, X.InterfaceC2325731Fu4
    public final void LIZJ() {
    }

    @Override // X.C14YN, X.InterfaceC2325731Fu4
    public final void LJ() {
    }

    @Override // X.C14YN, X.InterfaceC2325731Fu4
    public final void LJFF() {
    }

    @Override // X.C14YN, X.InterfaceC2325731Fu4
    public final void LJII(int i) {
    }

    @Override // X.C14YN, X.InterfaceC2325731Fu4
    public final void LJIILLIIL() {
    }

    @Override // X.InterfaceC2325731Fu4
    public final void LJIIIIZZ() {
        this.LIZIZ = "";
        this.LIZ = new JSONObject();
        LJFF.clear();
        LJ = null;
        LJI = 0L;
        LIZLLL = 0;
        LJI = System.currentTimeMillis();
    }

    @Override // X.C14YN, X.InterfaceC2325731Fu4
    public final void LIZLLL(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        LJI = System.currentTimeMillis();
    }

    @Override // X.InterfaceC2325731Fu4
    public final void LJIIL(String str) {
        if (str != null && str.length() > 0) {
            LJ = str;
        }
    }

    @Override // X.C14YN, X.InterfaceC2325731Fu4
    public final void LJI(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LJIJ(-1, data, "try_asking");
        LJI = System.currentTimeMillis();
    }

    @Override // X.C14YN, X.InterfaceC2325731Fu4
    public final void LJIIJJI(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LJIJ(-1, data, "search_info");
        LJI = System.currentTimeMillis();
    }

    @Override // X.C14YN, X.InterfaceC2325731Fu4
    public final void LJIILJJIL(C14QC data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LJIJ(-1, data, "more_info");
        LJI = System.currentTimeMillis();
    }

    public static void LJIJI(Object obj) {
        C2325821FuD next;
        if (obj == null) {
            return;
        }
        Iterator<C2325821FuD> it = LJFF.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.LIZJ, obj)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C2325821FuD c2325821FuD = next;
        if (c2325821FuD != null) {
            LJFF.remove(c2325821FuD);
            String str = c2325821FuD.LIZ;
            C2325971FuS.LJFF(str, "timing_card_render_end");
            C2325971FuS.LJFF(str, "timing_card_end");
            C2325971FuS.LIZLLL(str);
        }
    }

    @Override // X.C14YN, X.InterfaceC2325731Fu4
    public final void LIZIZ(List<C2324321Frn> cardList) {
        Intrinsics.checkNotNullParameter(cardList, "cardList");
        for (C2324321Frn c2324321Frn : cardList) {
            C2325451Ftc c2325451Ftc = LIZJ;
            String strLIZLLL = C2324991Fss.LIZLLL(c2324321Frn.LIZIZ);
            if (strLIZLLL == null) {
                strLIZLLL = String.valueOf(c2324321Frn.LIZIZ);
            }
            c2325451Ftc.LJIJ(c2324321Frn.LIZIZ, c2324321Frn, strLIZLLL);
        }
        LJI = System.currentTimeMillis();
    }

    public static void LJIJJ(AbstractC2324341Frp uiData, Object cardData) {
        C2325821FuD next;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Iterator<C2325821FuD> it = LJFF.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.LIZIZ, cardData)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C2325821FuD c2325821FuD = next;
        if (c2325821FuD != null) {
            c2325821FuD.LIZJ = uiData;
            String str = c2325821FuD.LIZ;
            if (str != null) {
                C2325971FuS.LJFF(str, "timing_card_render_waiting_end");
                C2325971FuS.LJFF(str, "timing_card_render_start");
            }
        }
    }

    public final void LJIJ(int i, Object obj, String str) {
        LIZLLL++;
        String strLIZ = C2325971FuS.LIZ("ec_perf_duration_shopping_guide_card");
        C2325971FuS.LJ(LJI, strLIZ, "timing_card_start");
        C2325971FuS.LJ(LJI, strLIZ, "timing_card_waiting_start");
        C2325971FuS.LJFF(strLIZ, "timing_card_waiting_end");
        C2325971FuS.LJFF(strLIZ, "timing_card_render_waiting_start");
        C2325971FuS.LIZJ(Integer.valueOf(i), strLIZ, "card_type");
        C2325971FuS.LIZJ(str, strLIZ, "card_name");
        Object obj2 = LJ;
        if (obj2 == null) {
            obj2 = -1;
        }
        C2325971FuS.LIZJ(obj2, strLIZ, "intent_type");
        C2325971FuS.LIZJ(Integer.valueOf(LIZLLL), strLIZ, "index");
        LJIIZILJ(strLIZ);
        LJFF.add(new C2325821FuD(strLIZ, obj));
    }
}
