package X;

import Y.AObjectS161S0100000_23;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.basic.component.nearbyfragment.NFNearbyDiamondPoiStatusHelper;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0c06, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC999230c06 implements InterfaceC999270c0A, InterfaceC999290c0C {
    public final NearbyPageType a;
    public boolean b;
    public C1005470cAA c;
    public NearbySyncData d;
    public final C999240c07 e;
    public final C999220c05 f;
    public final AObjectS161S0100000_23 g;

    public void LIZIZ() {
    }

    public abstract Fragment LIZJ();

    public abstract boolean LJ();

    public void LJFF() {
    }

    public abstract void LJIIIIZZ();

    public void LJIIIZ() {
        int i = NFNearbyDiamondPoiStatusHelper.LJ;
        NFNearbyDiamondPoiStatusHelper nFNearbyDiamondPoiStatusHelperLIZ = C998670bzC.LIZ(this.a);
        if (nFNearbyDiamondPoiStatusHelperLIZ != null) {
            nFNearbyDiamondPoiStatusHelperLIZ.LIZJ = null;
            nFNearbyDiamondPoiStatusHelperLIZ.LIZLLL = null;
        }
    }

    public void LIZ() {
        int i = NFNearbyDiamondPoiStatusHelper.LJ;
        NFNearbyDiamondPoiStatusHelper nFNearbyDiamondPoiStatusHelperLIZ = C998670bzC.LIZ(this.a);
        if (nFNearbyDiamondPoiStatusHelperLIZ != null) {
            nFNearbyDiamondPoiStatusHelperLIZ.LIZJ = this.e;
            nFNearbyDiamondPoiStatusHelperLIZ.LIZLLL = this.f;
        }
    }

    public final void LIZLLL(float f) {
        FragmentActivity fragmentActivityRequireActivity = LIZJ().requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        InterfaceC1676930tdA interfaceC1676930tdA = (InterfaceC1676930tdA) C787770UoW.LIZ(fragmentActivityRequireActivity, InterfaceC1676930tdA.class);
        if (interfaceC1676930tdA != null) {
            interfaceC1676930tdA.zP0(f, "NearbyDiamondStrategy_handleTitleShadowAlpha");
        }
    }

    public final void LJIIJ(boolean z) {
        Integer numValueOf;
        int i = NFNearbyDiamondPoiStatusHelper.LJ;
        NFNearbyDiamondPoiStatusHelper nFNearbyDiamondPoiStatusHelperLIZ = C998670bzC.LIZ(this.a);
        if (nFNearbyDiamondPoiStatusHelperLIZ != null) {
            numValueOf = Integer.valueOf(nFNearbyDiamondPoiStatusHelperLIZ.LIZ);
        } else {
            numValueOf = null;
        }
        int i2 = 0;
        if (z) {
            if (numValueOf != null) {
                if (numValueOf.intValue() == 2) {
                    i2 = 4;
                } else if (numValueOf.intValue() != 3) {
                    return;
                }
                nFNearbyDiamondPoiStatusHelperLIZ.LIZ = i2;
                if (Intrinsics.areEqual(nFNearbyDiamondPoiStatusHelperLIZ.LIZIZ, "0")) {
                    nFNearbyDiamondPoiStatusHelperLIZ.LIZIZ = "4";
                }
                LJII(nFNearbyDiamondPoiStatusHelperLIZ.LIZIZ, this.c, this.d);
                return;
            }
            return;
        }
        if (nFNearbyDiamondPoiStatusHelperLIZ != null) {
            if (nFNearbyDiamondPoiStatusHelperLIZ.LIZ == 2 || nFNearbyDiamondPoiStatusHelperLIZ.LIZ == 3) {
                nFNearbyDiamondPoiStatusHelperLIZ.LIZ = 0;
                if (Intrinsics.areEqual(nFNearbyDiamondPoiStatusHelperLIZ.LIZIZ, "0")) {
                    nFNearbyDiamondPoiStatusHelperLIZ.LIZIZ = "4";
                }
                LJI("req_failed", nFNearbyDiamondPoiStatusHelperLIZ.LIZIZ, this.c, this.d);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0c07] */
    public AbstractC999230c06(Fragment fragment, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.a = pageType;
        this.e = new InterfaceC993300bqX() { // from class: X.0c07
            @Override // X.InterfaceC993300bqX
            public final void LIZIZ(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                int i = NFNearbyDiamondPoiStatusHelper.LJ;
                NFNearbyDiamondPoiStatusHelper nFNearbyDiamondPoiStatusHelperLIZ = C998670bzC.LIZ(this.LIZ.a);
                String str = null;
                if (StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) "top_poi_card/template.js", false, 2, (Object) null) && nFNearbyDiamondPoiStatusHelperLIZ != null) {
                    if (nFNearbyDiamondPoiStatusHelperLIZ.LIZ == 4) {
                        nFNearbyDiamondPoiStatusHelperLIZ.LIZ = 0;
                    } else if (nFNearbyDiamondPoiStatusHelperLIZ.LIZ == 2) {
                        nFNearbyDiamondPoiStatusHelperLIZ.LIZ = 3;
                    } else {
                        if (nFNearbyDiamondPoiStatusHelperLIZ.LIZ != 1) {
                            return;
                        }
                        nFNearbyDiamondPoiStatusHelperLIZ.LIZ = 0;
                        if (Intrinsics.areEqual(nFNearbyDiamondPoiStatusHelperLIZ.LIZIZ, "0")) {
                            nFNearbyDiamondPoiStatusHelperLIZ.LIZIZ = "3";
                        }
                        AbstractC999230c06 abstractC999230c06 = this.LIZ;
                        AbstractC999230c06.LJII(nFNearbyDiamondPoiStatusHelperLIZ.LIZIZ, abstractC999230c06.c, abstractC999230c06.d);
                    }
                    AbstractC999230c06 abstractC999230c062 = this.LIZ;
                    if (nFNearbyDiamondPoiStatusHelperLIZ != null) {
                        str = nFNearbyDiamondPoiStatusHelperLIZ.LIZIZ;
                    }
                    C1005470cAA c1005470cAA = abstractC999230c062.c;
                    NearbySyncData nearbySyncData = abstractC999230c062.d;
                    if (c1005470cAA != null && c1005470cAA.LIZLLL == 2) {
                        C1005460cA9.LIZJ("poi_shop_card_show_result", 1, null, str, url, c1005470cAA, nearbySyncData);
                    }
                }
            }

            @Override // X.InterfaceC993300bqX
            public final void LIZ(String url, Throwable e) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(e, "e");
                int i = NFNearbyDiamondPoiStatusHelper.LJ;
                NFNearbyDiamondPoiStatusHelper nFNearbyDiamondPoiStatusHelperLIZ = C998670bzC.LIZ(this.LIZ.a);
                if (StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) "top_poi_card/template.js", false, 2, (Object) null) && nFNearbyDiamondPoiStatusHelperLIZ != null) {
                    if (nFNearbyDiamondPoiStatusHelperLIZ.LIZ == 4) {
                        nFNearbyDiamondPoiStatusHelperLIZ.LIZ = 0;
                    } else if (nFNearbyDiamondPoiStatusHelperLIZ.LIZ == 2) {
                        nFNearbyDiamondPoiStatusHelperLIZ.LIZ = 3;
                    } else {
                        if (nFNearbyDiamondPoiStatusHelperLIZ.LIZ != 1) {
                            return;
                        }
                        nFNearbyDiamondPoiStatusHelperLIZ.LIZ = 0;
                        if (Intrinsics.areEqual(nFNearbyDiamondPoiStatusHelperLIZ.LIZIZ, "0")) {
                            nFNearbyDiamondPoiStatusHelperLIZ.LIZIZ = "3";
                        }
                        AbstractC999230c06 abstractC999230c06 = this.LIZ;
                        AbstractC999230c06.LJII(nFNearbyDiamondPoiStatusHelperLIZ.LIZIZ, abstractC999230c06.c, abstractC999230c06.d);
                    }
                    AbstractC999230c06 abstractC999230c062 = this.LIZ;
                    String str = nFNearbyDiamondPoiStatusHelperLIZ.LIZIZ;
                    C1005470cAA c1005470cAA = abstractC999230c062.c;
                    NearbySyncData nearbySyncData = abstractC999230c062.d;
                    if (c1005470cAA != null && c1005470cAA.LIZLLL == 2) {
                        C1005460cA9.LIZJ("poi_shop_card_show_result", 0, "load_url_fail", str, url, c1005470cAA, nearbySyncData);
                    }
                }
            }
        };
        this.f = new C999220c05(this);
        this.g = new AObjectS161S0100000_23(this, 17);
    }

    public static void LJII(String str, C1005470cAA c1005470cAA, NearbySyncData nearbySyncData) {
        if (c1005470cAA != null && c1005470cAA.LIZLLL == 2) {
            C1005460cA9.LIZJ("poi_shop_client_refresh_diamond", 1, null, str, null, c1005470cAA, nearbySyncData);
        }
    }

    @Override // X.InterfaceC999270c0A
    public final void LJJJLL(int i, C1005470cAA poiMessage, NearbySyncData syncData) {
        boolean zZ70;
        Intrinsics.checkNotNullParameter(poiMessage, "poiMessage");
        Intrinsics.checkNotNullParameter(syncData, "syncData");
        IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
        if (iMFPageAbility != null) {
            zZ70 = iMFPageAbility.z70();
        } else {
            zZ70 = false;
        }
        int i2 = NFNearbyDiamondPoiStatusHelper.LJ;
        NFNearbyDiamondPoiStatusHelper nFNearbyDiamondPoiStatusHelperLIZ = C998670bzC.LIZ(this.a);
        C1005470cAA c1005470cAA = this.c;
        if (c1005470cAA != null && nFNearbyDiamondPoiStatusHelperLIZ != null && nFNearbyDiamondPoiStatusHelperLIZ.LIZ == 1 && NFNearbyDiamondPoiStatusHelper.LJ == 1 && i == 2 && Intrinsics.areEqual(c1005470cAA.LIZIZ(), poiMessage.LIZIZ())) {
            this.c = poiMessage;
            this.d = syncData;
            NFNearbyDiamondPoiStatusHelper.LJ = i;
            NFNearbyDiamondPoiStatusHelper.LJFF = poiMessage.LIZLLL;
            nFNearbyDiamondPoiStatusHelperLIZ.LIZ = 0;
            nFNearbyDiamondPoiStatusHelperLIZ.LIZIZ = "0";
            LJI("leave_but_not_show", "0", poiMessage, syncData);
            return;
        }
        this.c = poiMessage;
        this.d = syncData;
        NFNearbyDiamondPoiStatusHelper.LJ = i;
        NFNearbyDiamondPoiStatusHelper.LJFF = poiMessage.LIZLLL;
        if (nFNearbyDiamondPoiStatusHelperLIZ != null) {
            nFNearbyDiamondPoiStatusHelperLIZ.LIZ = 1;
            nFNearbyDiamondPoiStatusHelperLIZ.LIZIZ = "0";
        }
        if (C994500bsT.LIZ()) {
            if (nFNearbyDiamondPoiStatusHelperLIZ != null) {
                nFNearbyDiamondPoiStatusHelperLIZ.LIZ = 0;
            }
            LJI("is_not_full_screen", "0", poiMessage, this.d);
            if (i != 1 || !zZ70 || !LJ()) {
                return;
            }
            C998760bzL.LJ(1, "is_not_full_screen");
            return;
        }
        if (C1006140cBF.LJIIIZ() != null) {
            if (nFNearbyDiamondPoiStatusHelperLIZ != null) {
                nFNearbyDiamondPoiStatusHelperLIZ.LIZ = 0;
            }
            LJI("is_roam", "0", poiMessage, this.d);
            if (i != 1 || !zZ70 || !LJ()) {
                return;
            }
            C998760bzL.LJ(1, "is_roam");
            return;
        }
        if (!zZ70 || !this.b) {
            return;
        }
        if (LJ() && nFNearbyDiamondPoiStatusHelperLIZ != null && nFNearbyDiamondPoiStatusHelperLIZ.LIZ == 1) {
            nFNearbyDiamondPoiStatusHelperLIZ.LIZ = 2;
            C998760bzL.LJ = 3;
            nFNearbyDiamondPoiStatusHelperLIZ.LIZIZ = ProfileManager.VERSION;
            LJIIIIZZ();
        }
        if (i != 1 || LJ()) {
            return;
        }
        C998760bzL.LJ(1, "skylight_close");
    }

    public static void LJI(String str, String str2, C1005470cAA c1005470cAA, NearbySyncData nearbySyncData) {
        if (c1005470cAA != null && c1005470cAA.LIZLLL == 2) {
            C1005460cA9.LIZJ("poi_shop_client_refresh_diamond", 0, str, str2, null, c1005470cAA, nearbySyncData);
        }
    }
}
