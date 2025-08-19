package X;

import Y.AObjectS161S0100000_23;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bXq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C981710bXq extends RecyclerView.OnScrollListener {
    public final C2Feed a;
    public final InterfaceC973680bKt b;
    public boolean c;
    public C981740bXt d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final AObjectS161S0100000_23 h;

    public final void LLJJIJIL() {
        MutableLiveData mutableLiveData;
        this.a.LIZIZ(this);
        C980760bWJ c980760bWJ = (C980760bWJ) this.b.LIZJ(C980760bWJ.class);
        if (c980760bWJ != null && (mutableLiveData = c980760bWJ.g) != null) {
            mutableLiveData.observe(this.b.getLifecycleOwner(), this.h);
        }
    }

    public C981710bXq(InterfaceC973680bKt c2Context, C2Feed c2Feed) {
        Intrinsics.checkNotNullParameter(c2Feed, "c2Feed");
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        this.a = c2Feed;
        this.b = c2Context;
        this.c = true;
        this.h = new AObjectS161S0100000_23(this, 91);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        int i2;
        String str;
        String str2;
        String str3;
        String str4;
        String strLIZ;
        Map<String, String> mapJe;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0) {
            if (i == 1) {
                C981740bXt c981740bXt = this.d;
                if (c981740bXt == null || !c981740bXt.LIZLLL) {
                    this.d = new C981740bXt(0);
                }
                this.g = true;
                return;
            }
            return;
        }
        C981740bXt c981740bXt2 = this.d;
        if (c981740bXt2 != null) {
            c981740bXt2.LIZLLL = false;
        }
        int i3 = !this.g ? 1 : 0;
        Pair[] pairArr = new Pair[11];
        pairArr[0] = TuplesKt.to("enter_from", C979750bUg.LJIIJ(this.b.getPageType()));
        pairArr[1] = TuplesKt.to("life_homepage_fresh_type", C997300bwz.LIZIZ(this.b.getPageType()));
        C981740bXt c981740bXt3 = this.d;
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
        if (this.c) {
            str = "up";
        } else {
            str = "down";
        }
        pairArr[3] = TuplesKt.to("slide_action_type", str);
        if (this.f) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        pairArr[4] = TuplesKt.to("is_tip_show", str2);
        pairArr[5] = TuplesKt.to("auto_slide", String.valueOf(i3));
        C980760bWJ c980760bWJ = (C980760bWJ) this.b.LIZJ(C980760bWJ.class);
        String strLJIIIIZZ = null;
        if (c980760bWJ != null) {
            str3 = c980760bWJ.b;
        } else {
            str3 = null;
        }
        pairArr[6] = TuplesKt.to("groupon_session_id", str3);
        C980760bWJ c980760bWJ2 = (C980760bWJ) this.b.LIZJ(C980760bWJ.class);
        if (c980760bWJ2 != null) {
            str4 = c980760bWJ2.c;
        } else {
            str4 = null;
        }
        pairArr[7] = TuplesKt.to("fresh_session_id", str4);
        boolean z = NearbyEnterStatusHelper.LIZLLL;
        NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(this.b.getPageType());
        if (nearbyEnterStatusHelperLIZ != null) {
            strLIZ = nearbyEnterStatusHelperLIZ.LIZ().LIZ();
        } else {
            strLIZ = null;
        }
        String str5 = "";
        if (strLIZ == null) {
            strLIZ = "";
        }
        pairArr[8] = TuplesKt.to("previous_enter_from", strLIZ);
        NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ2 = C975750bOE.LIZ(this.b.getPageType());
        if (nearbyEnterStatusHelperLIZ2 != null && (strLIZIZ = nearbyEnterStatusHelperLIZ2.LIZ().LIZIZ()) != null) {
            str5 = strLIZIZ;
        }
        pairArr[9] = TuplesKt.to("previous_enter_method", str5);
        C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
        NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(this.b.getPageType());
        if (nearbyC2FmpManagerLIZIZ != null) {
            strLJIIIIZZ = nearbyC2FmpManagerLIZIZ.LJIIIIZZ();
        }
        pairArr[10] = TuplesKt.to("cache_mode", strLJIIIIZZ);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        InterfaceC980900bWX interfaceC980900bWXLIZ = C984700bcf.LIZIZ.LIZ(this.b);
        if (interfaceC980900bWXLIZ != null && (mapJe = interfaceC980900bWXLIZ.Je()) != null) {
            mapMutableMapOf.putAll(mapJe);
        }
        HashMap map = new HashMap();
        C975230bNO.LIZ(map, this.b.getPageType());
        mapMutableMapOf.putAll(map);
        mapMutableMapOf.put("life_extra_info", C987290bgq.LIZIZ(this.b.getPageType()));
        C1002310c54.LIZJ("life_fresh_dual_slide", mapMutableMapOf);
        this.f = false;
        this.g = false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        boolean z = true;
        if (this.e) {
            this.f = true;
        }
        C981740bXt c981740bXt = this.d;
        if (c981740bXt != null && c981740bXt.LIZLLL) {
            int i3 = c981740bXt.LIZJ + i2;
            c981740bXt.LIZJ = i3;
            if (i3 > 0) {
                if (i3 > c981740bXt.LIZIZ) {
                    c981740bXt.LIZIZ = i3;
                }
            } else if (i3 < 0 && i3 < c981740bXt.LIZ) {
                c981740bXt.LIZ = i3;
            }
        }
        if (i2 < 0) {
            z = false;
        }
        this.c = z;
    }
}
