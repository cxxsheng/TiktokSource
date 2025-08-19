package X;

import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.recharge.platform.business.model.diamond.IPanelExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.IPrePayCashierInfo;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17lK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21164717lK {
    public static final InterfaceC647230PKc LIZ;

    static {
        InterfaceC21154717ji interfaceC21154717jiLIZIZ = C21163017l3.LIZIZ();
        Intrinsics.checkNotNullParameter(interfaceC21154717jiLIZIZ, "<this>");
        LIZ = (InterfaceC647230PKc) interfaceC21154717jiLIZIZ.LJIIIZ(Reflection.getOrCreateKotlinClass(InterfaceC647230PKc.class));
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [X.17oc, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.17lR] */
    public static final C21165417lR LIZ(InterfaceC21156717k2 dealSet) {
        Intrinsics.checkNotNullParameter(dealSet, "dealSet");
        ?? r5 = new Object() { // from class: X.17lR

            @SerializedName("default_id")
            public long LIZ;

            @SerializedName("regular_deals")
            public List<? extends InterfaceC21165717lU> LIZIZ;

            @SerializedName("custom_deals")
            public List<C21185117oc> LIZJ;

            @SerializedName("is_combination_pay")
            public boolean LIZLLL;

            @SerializedName("need_manually_accept_agreement")
            public boolean LJ;

            @SerializedName("allow_diamond_exchange")
            public boolean LJFF;

            @SerializedName("recommend_diamond_id")
            public Long LJI;

            @SerializedName("recommend_custom_prices")
            public List<Integer> LJII;

            @SerializedName("panel_extra_info_map")
            public Map<Long, ? extends IPanelExtraInfo> LJIIIIZZ;

            @SerializedName("pre_pay_cashier_info")
            public IPrePayCashierInfo LJIIIZ;

            public final void LIZ(boolean z) {
                this.LJFF = z;
            }

            public final void LIZIZ(boolean z) {
                this.LIZLLL = z;
            }

            public final void LIZJ(List<C21185117oc> list) {
                this.LIZJ = list;
            }

            public final void LIZLLL(List<? extends InterfaceC21165717lU> list) {
                this.LIZIZ = list;
            }

            public final void LJ(long j) {
                this.LIZ = j;
            }

            public final void LJFF(boolean z) {
                this.LJ = z;
            }

            public final void LJI(Map<Long, ? extends IPanelExtraInfo> map) {
                this.LJIIIIZZ = map;
            }

            public final void LJII(IPrePayCashierInfo iPrePayCashierInfo) {
                this.LJIIIZ = iPrePayCashierInfo;
            }

            public final void LJIIIIZZ(List<Integer> list) {
                this.LJII = list;
            }

            public final void LJIIIZ(Long l) {
                this.LJI = l;
            }
        };
        List<C21156817k3> listLIZJ = dealSet.LIZJ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZJ, 10));
        for (C21156817k3 c21156817k3 : listLIZJ) {
            InterfaceC21165717lU interfaceC21165717lU = (InterfaceC21165717lU) C647240PKd.LIZIZ(LIZ, c21156817k3, new AObjectS46S0000000_43(NitaOptAB.OPEN_ALL));
            interfaceC21165717lU.setDealId(c21156817k3.LIZIZ);
            interfaceC21165717lU.setPrice((int) c21156817k3.LIZJ);
            interfaceC21165717lU.setDiamondCount(c21156817k3.LIZLLL);
            interfaceC21165717lU.setDiscountPrice(c21156817k3.LJIIIIZZ);
            interfaceC21165717lU.setExchangePrice(c21156817k3.LJIIIZ);
            interfaceC21165717lU.setGivingCount(c21156817k3.LJ);
            interfaceC21165717lU.setDescription(c21156817k3.LJFF);
            arrayList.add(interfaceC21165717lU);
        }
        r5.LIZLLL(arrayList);
        List<C21165317lQ> listLJIILIIL = dealSet.LJIILIIL();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIILIIL, 10));
        for (C21165317lQ c21165317lQ : listLJIILIIL) {
            ?? r3 = new Object() { // from class: X.17oc

                @SerializedName("id")
                public long LIZ;

                @SerializedName("price_min")
                public long LIZIZ;

                @SerializedName("price_max")
                public long LIZJ;

                public final void LIZ(long j) {
                    this.LIZ = j;
                }

                public final void LIZIZ(long j) {
                    this.LIZJ = j;
                }

                public final void LIZJ(long j) {
                    this.LIZIZ = j;
                }
            };
            r3.LIZ(c21165317lQ.LIZIZ);
            r3.LIZJ(c21165317lQ.LJI);
            r3.LIZIZ(c21165317lQ.LJII);
            arrayList2.add(r3);
        }
        r5.LIZJ(arrayList2);
        r5.LJ(dealSet.LJIIIIZZ());
        r5.LIZIZ(dealSet.LIZIZ());
        boolean z = true;
        if (dealSet.LIZLLL() != 1) {
            z = false;
        }
        r5.LJFF(z);
        r5.LIZ(dealSet.LJIIL());
        r5.LJIIIZ(Long.valueOf(dealSet.LJIILJJIL()));
        List<Long> listLIZ = dealSet.LIZ();
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
        Iterator<T> it = listLIZ.iterator();
        while (it.hasNext()) {
            arrayList3.add(Integer.valueOf((int) ((Number) it.next()).longValue()));
        }
        r5.LJIIIIZZ(arrayList3);
        r5.LJI(dealSet.getPanelExtraInfo());
        r5.LJII(dealSet.LJII());
        return r5;
    }
}
