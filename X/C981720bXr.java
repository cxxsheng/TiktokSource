package X;

import Y.AObjectS161S0100000_23;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bXr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C981720bXr implements InterfaceC991700bnx {
    public final InterfaceC982810bZc LIZ;
    public final InterfaceC973680bKt LIZIZ;
    public boolean LIZJ;
    public C981740bXt LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public final AObjectS161S0100000_23 LJII;

    @Override // X.InterfaceC991700bnx
    public final void LIZLLL(int i) {
    }

    @Override // X.InterfaceC991700bnx
    public final void LIZJ() {
        int i;
        String str;
        String str2;
        String str3;
        String str4;
        Map<String, String> mapJe;
        C981740bXt c981740bXt = this.LIZLLL;
        if (c981740bXt != null) {
            if (!c981740bXt.LIZLLL) {
                return;
            } else {
                c981740bXt.LIZLLL = false;
            }
        }
        int i2 = !this.LJI ? 1 : 0;
        Pair[] pairArr = new Pair[9];
        pairArr[0] = TuplesKt.to("enter_from", C979750bUg.LJIIJ(this.LIZIZ.getPageType()));
        pairArr[1] = TuplesKt.to("life_homepage_fresh_type", C997300bwz.LIZIZ(this.LIZIZ.getPageType()));
        C981740bXt c981740bXt2 = this.LIZLLL;
        if (c981740bXt2 != null) {
            if (Math.abs(c981740bXt2.LIZIZ) > Math.abs(c981740bXt2.LIZ)) {
                i = c981740bXt2.LIZIZ;
            } else {
                i = c981740bXt2.LIZ;
            }
        } else {
            i = 0;
        }
        pairArr[2] = TuplesKt.to("sliding_distance", String.valueOf((int) Math.ceil(UtilityKotlinExtentionsKt.LIZIZ(i))));
        if (this.LIZJ) {
            str = "up";
        } else {
            str = "down";
        }
        pairArr[3] = TuplesKt.to("slide_action_type", str);
        if (this.LJFF) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        pairArr[4] = TuplesKt.to("is_tip_show", str2);
        pairArr[5] = TuplesKt.to("auto_slide", String.valueOf(i2));
        C980760bWJ c980760bWJ = (C980760bWJ) this.LIZIZ.LIZJ(C980760bWJ.class);
        String strLJIIIIZZ = null;
        if (c980760bWJ != null) {
            str3 = c980760bWJ.b;
        } else {
            str3 = null;
        }
        pairArr[6] = TuplesKt.to("groupon_session_id", str3);
        C980760bWJ c980760bWJ2 = (C980760bWJ) this.LIZIZ.LIZJ(C980760bWJ.class);
        if (c980760bWJ2 != null) {
            str4 = c980760bWJ2.c;
        } else {
            str4 = null;
        }
        pairArr[7] = TuplesKt.to("fresh_session_id", str4);
        C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
        NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(this.LIZIZ.getPageType());
        if (nearbyC2FmpManagerLIZIZ != null) {
            strLJIIIIZZ = nearbyC2FmpManagerLIZIZ.LJIIIIZZ();
        }
        pairArr[8] = TuplesKt.to("cache_mode", strLJIIIIZZ);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        InterfaceC980900bWX interfaceC980900bWXLIZ = C984700bcf.LIZIZ.LIZ(this.LIZIZ);
        if (interfaceC980900bWXLIZ != null && (mapJe = interfaceC980900bWXLIZ.Je()) != null) {
            mapMutableMapOf.putAll(mapJe);
        }
        HashMap map = new HashMap();
        C975230bNO.LIZ(map, this.LIZIZ.getPageType());
        mapMutableMapOf.putAll(map);
        mapMutableMapOf.put("life_extra_info", C987290bgq.LIZIZ(this.LIZIZ.getPageType()));
        C1002310c54.LIZJ("life_fresh_dual_slide", mapMutableMapOf);
        this.LJFF = false;
        this.LJI = false;
    }

    public C981720bXr(InterfaceC982810bZc guessLikeAbility, InterfaceC973680bKt c2Context) {
        Intrinsics.checkNotNullParameter(guessLikeAbility, "guessLikeAbility");
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        this.LIZ = guessLikeAbility;
        this.LIZIZ = c2Context;
        this.LIZJ = true;
        this.LJII = new AObjectS161S0100000_23(this, 90);
    }

    @Override // X.InterfaceC991700bnx
    public final void LIZ(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        boolean z = true;
        if (this.LJ) {
            this.LJFF = true;
        }
        C981740bXt c981740bXt = this.LIZLLL;
        if (c981740bXt != null && c981740bXt.LIZLLL) {
            int i2 = c981740bXt.LIZJ + i;
            c981740bXt.LIZJ = i2;
            if (i2 > 0) {
                if (i2 > c981740bXt.LIZIZ) {
                    c981740bXt.LIZIZ = i2;
                }
            } else if (i2 < 0 && i2 < c981740bXt.LIZ) {
                c981740bXt.LIZ = i2;
            }
        }
        if (i < 0) {
            z = false;
        }
        this.LIZJ = z;
    }

    @Override // X.InterfaceC991700bnx
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        int i2;
        String str;
        String str2;
        String str3;
        String str4;
        Map<String, String> mapJe;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i != 0) {
            if (i == 1) {
                C981740bXt c981740bXt = this.LIZLLL;
                if (c981740bXt == null || !c981740bXt.LIZLLL) {
                    this.LIZLLL = new C981740bXt(0);
                }
                this.LJI = true;
                return;
            }
            return;
        }
        C981740bXt c981740bXt2 = this.LIZLLL;
        if (c981740bXt2 != null) {
            c981740bXt2.LIZLLL = false;
        }
        int i3 = !this.LJI ? 1 : 0;
        Pair[] pairArr = new Pair[9];
        pairArr[0] = TuplesKt.to("enter_from", C979750bUg.LJIIJ(this.LIZIZ.getPageType()));
        pairArr[1] = TuplesKt.to("life_homepage_fresh_type", C997300bwz.LIZIZ(this.LIZIZ.getPageType()));
        C981740bXt c981740bXt3 = this.LIZLLL;
        if (c981740bXt3 != null) {
            if (Math.abs(c981740bXt3.LIZIZ) > Math.abs(c981740bXt3.LIZ)) {
                i2 = c981740bXt3.LIZIZ;
            } else {
                i2 = c981740bXt3.LIZ;
            }
        } else {
            i2 = 0;
        }
        pairArr[2] = TuplesKt.to("sliding_distance", String.valueOf((int) Math.ceil(UtilityKotlinExtentionsKt.LIZIZ(i2))));
        if (this.LIZJ) {
            str = "up";
        } else {
            str = "down";
        }
        pairArr[3] = TuplesKt.to("slide_action_type", str);
        if (this.LJFF) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        pairArr[4] = TuplesKt.to("is_tip_show", str2);
        pairArr[5] = TuplesKt.to("auto_slide", String.valueOf(i3));
        C980760bWJ c980760bWJ = (C980760bWJ) this.LIZIZ.LIZJ(C980760bWJ.class);
        String strLJIIIIZZ = null;
        if (c980760bWJ != null) {
            str3 = c980760bWJ.b;
        } else {
            str3 = null;
        }
        pairArr[6] = TuplesKt.to("groupon_session_id", str3);
        C980760bWJ c980760bWJ2 = (C980760bWJ) this.LIZIZ.LIZJ(C980760bWJ.class);
        if (c980760bWJ2 != null) {
            str4 = c980760bWJ2.c;
        } else {
            str4 = null;
        }
        pairArr[7] = TuplesKt.to("fresh_session_id", str4);
        C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
        NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(this.LIZIZ.getPageType());
        if (nearbyC2FmpManagerLIZIZ != null) {
            strLJIIIIZZ = nearbyC2FmpManagerLIZIZ.LJIIIIZZ();
        }
        pairArr[8] = TuplesKt.to("cache_mode", strLJIIIIZZ);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        InterfaceC980900bWX interfaceC980900bWXLIZ = C984700bcf.LIZIZ.LIZ(this.LIZIZ);
        if (interfaceC980900bWXLIZ != null && (mapJe = interfaceC980900bWXLIZ.Je()) != null) {
            mapMutableMapOf.putAll(mapJe);
        }
        HashMap map = new HashMap();
        C975230bNO.LIZ(map, this.LIZIZ.getPageType());
        mapMutableMapOf.putAll(map);
        mapMutableMapOf.put("life_extra_info", C987290bgq.LIZIZ(this.LIZIZ.getPageType()));
        C1002310c54.LIZJ("life_fresh_dual_slide", mapMutableMapOf);
        this.LJFF = false;
        this.LJI = false;
    }
}
