package X;

import android.content.Context;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.common.profilesdk.ProfileManager;
import dagger.internal.Preconditions;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OWM, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OWM {
    public final C2400301Ir3 LIZ;
    public final C1477340oRF LIZIZ;
    public final C2400311Ir4 LIZJ;
    public final C2400331Ir6 LIZLLL;
    public final C1477350oRG LJ;
    public final C2400291Ir2 LJFF;
    public final C0OH5 LJI;
    public final C0OWM LJII = this;
    public InterfaceC343270DRa<C625010OWq> LJIIIIZZ;

    public final C620820OGn LIZ() {
        return new C620820OGn(this.LJII);
    }

    public C0OWM(C2400291Ir2 c2400291Ir2, final C625030OWs c625030OWs, C2400301Ir3 c2400301Ir3, C0OH5 c0oh5, C2400331Ir6 c2400331Ir6, C2400311Ir4 c2400311Ir4, C1477350oRG c1477350oRG, C1477340oRF c1477340oRF) {
        this.LIZ = c2400301Ir3;
        this.LIZIZ = c1477340oRF;
        this.LIZJ = c2400311Ir4;
        this.LIZLLL = c2400331Ir6;
        this.LJ = c1477350oRG;
        this.LJFF = c2400291Ir2;
        this.LJI = c0oh5;
        this.LJIIIIZZ = C548560LWp.LIZ(new InterfaceC343630DSk<C625010OWq>(c625030OWs) { // from class: X.0OWr
            public final C625030OWs LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                C625010OWq c625010OWqLIZ;
                String str;
                this.LIZ.getClass();
                ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
                if (eCAppInfoService.isDouyinAndDefault()) {
                    c625010OWqLIZ = C625030OWs.LIZ();
                } else if (eCAppInfoService.isDyLite()) {
                    c625010OWqLIZ = new C625010OWq();
                    c625010OWqLIZ.LJJI("https://lianmengapi.snssdk.com");
                    c625010OWqLIZ.LJIILJJIL = new C347340Dcn();
                    c625010OWqLIZ.LJIILL = new C1553620qQH();
                    Boolean bool = Boolean.FALSE;
                    c625010OWqLIZ.LJJIII(bool);
                    c625010OWqLIZ.LJJIIZ(bool);
                    c625010OWqLIZ.LJIL(null);
                    c625010OWqLIZ.LJJII(null);
                    Boolean bool2 = Boolean.TRUE;
                    c625010OWqLIZ.LJIJJLI(bool2);
                    c625010OWqLIZ.LJJIJIIJI(bool);
                    c625010OWqLIZ.LJJIJIIJIL(bool);
                    c625010OWqLIZ.LJIIZILJ(bool2);
                    c625010OWqLIZ.LJIJ(bool2);
                    c625010OWqLIZ.LJIJJ(bool2);
                    c625010OWqLIZ.LJJIJ(bool);
                    c625010OWqLIZ.LJIJI(bool);
                    c625010OWqLIZ.LJJIFFI(bool2);
                } else if (eCAppInfoService.isHuoshan()) {
                    c625010OWqLIZ = new C625010OWq();
                    c625010OWqLIZ.LJJI("https://lianmengapi.snssdk.com");
                    c625010OWqLIZ.LJIILJJIL = new InterfaceC624990OWo() { // from class: X.0Dco
                        @Override // X.InterfaceC624990OWo
                        public final void LIZ() {
                        }

                        @Override // X.InterfaceC624990OWo
                        public final void checkLawHint(Context context, long j, Function2<? super Boolean, ? super Boolean, Unit> callback) {
                            Intrinsics.checkNotNullParameter(callback, "callback");
                            IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
                            if (iEShoppingService != null) {
                                iEShoppingService.checkLawHint(context, j, null, callback);
                            }
                        }
                    };
                    c625010OWqLIZ.LJIILL = new InterfaceC622220OLx() { // from class: X.0OWt
                        @Override // X.InterfaceC622220OLx
                        public final String LIZ() {
                            return "2";
                        }

                        @Override // X.InterfaceC622220OLx
                        public final String getBioType() {
                            return ProfileManager.VERSION;
                        }

                        @Override // X.InterfaceC622220OLx
                        public final String getSdkVersion() {
                            return "";
                        }
                    };
                    Boolean bool3 = Boolean.FALSE;
                    c625010OWqLIZ.LJJIII(bool3);
                    c625010OWqLIZ.LJJIIZ(bool3);
                    c625010OWqLIZ.LJIL(null);
                    c625010OWqLIZ.LJJII(null);
                    Boolean bool4 = Boolean.TRUE;
                    c625010OWqLIZ.LJIJJLI(bool4);
                    c625010OWqLIZ.LJJIJIIJI(bool3);
                    c625010OWqLIZ.LJJIJIIJIL(bool3);
                    c625010OWqLIZ.LJIIZILJ(bool4);
                    c625010OWqLIZ.LJIJ(bool4);
                    c625010OWqLIZ.LJIJJ(bool4);
                    c625010OWqLIZ.LJJIJ(bool3);
                    c625010OWqLIZ.LJIJI(bool3);
                    c625010OWqLIZ.LJJIFFI(bool4);
                } else if (eCAppInfoService.isSaas()) {
                    c625010OWqLIZ = new C625010OWq();
                    if (eCAppInfoService.isTobSaas()) {
                        str = "https://saas.ecombdapi.com";
                    } else {
                        str = "https://isaas.ecombdapi.com";
                    }
                    c625010OWqLIZ.LJJI(str);
                    c625010OWqLIZ.LJIILJJIL = new InterfaceC624990OWo() { // from class: X.0OJS
                        @Override // X.InterfaceC624990OWo
                        public final void LIZ() {
                            IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
                            if (iEShoppingService != null) {
                                iEShoppingService.agreeXiaoDianLaw();
                            }
                        }

                        @Override // X.InterfaceC624990OWo
                        public final void checkLawHint(Context context, long j, Function2<? super Boolean, ? super Boolean, Unit> callback) {
                            Intrinsics.checkNotNullParameter(callback, "callback");
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            String strLJFF = C622130OLo.LJFF();
                            Intrinsics.checkNotNullExpressionValue(strLJFF, "getEventEnterFromMerge(...)");
                            linkedHashMap.put("carrier_source", strLJFF);
                            if (j == 1) {
                                linkedHashMap.put("ecom_entrance_form", "live_popup_card");
                            } else {
                                linkedHashMap.put("ecom_entrance_form", "live_list_card");
                            }
                            IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
                            if (iEShoppingService != null) {
                                iEShoppingService.checkLawHint(context, j, linkedHashMap, callback);
                            }
                        }
                    };
                    c625010OWqLIZ.LJIILL = new InterfaceC622220OLx() { // from class: X.0qQG
                        @Override // X.InterfaceC622220OLx
                        public final String LIZ() {
                            return "2";
                        }

                        @Override // X.InterfaceC622220OLx
                        public final String getBioType() {
                            return ProfileManager.VERSION;
                        }

                        @Override // X.InterfaceC622220OLx
                        public final String getSdkVersion() {
                            return TTCJPayUtils.Companion.getInstance().getSDKVersion();
                        }
                    };
                    Boolean bool5 = Boolean.TRUE;
                    c625010OWqLIZ.LJJIII(bool5);
                    c625010OWqLIZ.LJJIIZ(bool5);
                    c625010OWqLIZ.LJIL("tobsdk_");
                    c625010OWqLIZ.LJJII("ec_open_local_cache_sp");
                    Boolean bool6 = Boolean.FALSE;
                    c625010OWqLIZ.LJIJJLI(bool6);
                    c625010OWqLIZ.LJJIJIIJI(bool5);
                    c625010OWqLIZ.LJJIJIIJIL(bool5);
                    c625010OWqLIZ.LJIIZILJ(bool6);
                    c625010OWqLIZ.LJIJ(Boolean.valueOf(EComABUtils.enableSaasPromotionCardOpt()));
                    c625010OWqLIZ.LJIJJ(Boolean.valueOf(EComABUtils.enableSaasDeviceDegrade()));
                    c625010OWqLIZ.LJJIJ(Boolean.valueOf(eCAppInfoService.isTobSaas()));
                    c625010OWqLIZ.LJIJI(bool6);
                    c625010OWqLIZ.LJJ(bool5);
                    c625010OWqLIZ.LJJIIZI(bool5);
                    c625010OWqLIZ.LJJIIJ(bool5);
                    c625010OWqLIZ.LJJIFFI(bool6);
                } else {
                    c625010OWqLIZ = C625030OWs.LIZ();
                }
                Preconditions.checkNotNullFromProvides(c625010OWqLIZ);
                return c625010OWqLIZ;
            }

            {
                this.LIZ = c625030OWs;
            }
        });
    }
}
