package Y;

import X.AbstractC999230c06;
import X.C1003150c6Q;
import X.C2227308hI;
import X.C998670bzC;
import X.C998760bzL;
import X.C999200c03;
import X.C999260c09;
import X.C999330c0G;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.basic.component.nearbyfragment.NFNearbyDiamondPoiStatusHelper;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.NearbyFullScreenSkyLightManager;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.NearbySkyLightEnterManager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyChannelGuideStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.model.nearby.SkylightCapsule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;

/* loaded from: classes17.dex */
public class AObjectS79S0200000_23 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
        }
    }

    public static final void onChanged$2(AObjectS79S0200000_23 aObjectS79S0200000_23, Object obj) {
        ((Observer) aObjectS79S0200000_23.l0).onChanged(obj);
        ((QLiveData) aObjectS79S0200000_23.l1).removeObserver(aObjectS79S0200000_23);
    }

    public static final void onChanged$0(AObjectS79S0200000_23 aObjectS79S0200000_23, Object obj) {
        NearbySettingResponse nearbySettingResponse = (NearbySettingResponse) obj;
        if (!C1003150c6Q.LJFF) {
            if (nearbySettingResponse != null && nearbySettingResponse.isCache && nearbySettingResponse.hasUpdate) {
                return;
            }
            ((NearbyFullScreenSkyLightManager) aObjectS79S0200000_23.l0).LJ((Fragment) aObjectS79S0200000_23.l1, nearbySettingResponse);
        }
    }

    public static final void onChanged$4(AObjectS79S0200000_23 aObjectS79S0200000_23, Object obj) {
        int i = NFNearbyDiamondPoiStatusHelper.LJ;
        NFNearbyDiamondPoiStatusHelper nFNearbyDiamondPoiStatusHelperLIZ = C998670bzC.LIZ((NearbyPageType) aObjectS79S0200000_23.l0);
        if (((C999260c09) obj).LIZIZ == 2 && nFNearbyDiamondPoiStatusHelperLIZ != null && nFNearbyDiamondPoiStatusHelperLIZ.LIZ == 1) {
            nFNearbyDiamondPoiStatusHelperLIZ.LIZ = 2;
            C999200c03 c999200c03 = (C999200c03) aObjectS79S0200000_23.l1;
            AbstractC999230c06.LJII("3", c999200c03.c, c999200c03.d);
        }
    }

    public static final void onChanged$1(AObjectS79S0200000_23 aObjectS79S0200000_23, Object obj) {
        UrlModel icon;
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 1) {
                C999330c0G.LIZ.getClass();
                NearbyChannelGuideStruct nearbyChannelGuideStruct = C999330c0G.LIZIZ;
                if (nearbyChannelGuideStruct != null) {
                    Fragment fragment = (Fragment) aObjectS79S0200000_23.l1;
                    NearbySkyLightEnterManager nearbySkyLightEnterManager = (NearbySkyLightEnterManager) aObjectS79S0200000_23.l0;
                    SkylightCapsule skylightCapsule = nearbyChannelGuideStruct.getSkylightCapsule();
                    String customText = null;
                    if (skylightCapsule != null) {
                        icon = skylightCapsule.getIcon();
                    } else {
                        icon = null;
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(icon));
                    lightenImageRequestBuilderLoad.with(fragment.getContext());
                    lightenImageRequestBuilderLoad.into(nearbySkyLightEnterManager.LJIIJ);
                    lightenImageRequestBuilderLoad.LJIJI = R.drawable.__res_0x7f084a14;
                    lightenImageRequestBuilderLoad.display();
                    DmtTextView dmtTextView = nearbySkyLightEnterManager.LJIIJJI;
                    SkylightCapsule skylightCapsule2 = nearbyChannelGuideStruct.getSkylightCapsule();
                    if (skylightCapsule2 != null) {
                        customText = skylightCapsule2.getCustomText();
                    }
                    dmtTextView.setText(customText);
                    nearbySkyLightEnterManager.LJI(nearbySkyLightEnterManager.LJI, nearbySkyLightEnterManager.LJIIIZ);
                    return;
                }
                return;
            }
            if (num.intValue() != 2) {
                return;
            }
            NearbySkyLightEnterManager nearbySkyLightEnterManager2 = (NearbySkyLightEnterManager) aObjectS79S0200000_23.l0;
            nearbySkyLightEnterManager2.LJI(nearbySkyLightEnterManager2.LJIIIZ, nearbySkyLightEnterManager2.LJI);
        }
    }

    public static final void onChanged$3(AObjectS79S0200000_23 aObjectS79S0200000_23, Object obj) {
        float f;
        Integer num = (Integer) obj;
        int i = NFNearbyDiamondPoiStatusHelper.LJ;
        NFNearbyDiamondPoiStatusHelper nFNearbyDiamondPoiStatusHelperLIZ = C998670bzC.LIZ((NearbyPageType) aObjectS79S0200000_23.l0);
        if (num != null) {
            if (num.intValue() == 1 && nFNearbyDiamondPoiStatusHelperLIZ != null && nFNearbyDiamondPoiStatusHelperLIZ.LIZ == 1) {
                nFNearbyDiamondPoiStatusHelperLIZ.LIZ = 2;
                nFNearbyDiamondPoiStatusHelperLIZ.LIZIZ = "2";
                ((C999200c03) aObjectS79S0200000_23.l1).LJIIIIZZ();
            } else if (num.intValue() == 1 && C998760bzL.LJ == 4 && C998760bzL.LIZ() != 0) {
                C998760bzL.LJ(3, "status_error");
            }
        }
        C999200c03 c999200c03 = (C999200c03) aObjectS79S0200000_23.l1;
        if (num != null && (num.intValue() == 1 || num.intValue() == 3)) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        c999200c03.LIZLLL(f);
    }

    public AObjectS79S0200000_23(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
