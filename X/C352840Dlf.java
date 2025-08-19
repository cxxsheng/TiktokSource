package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.event.common.AbsYataEventCenter;
import com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dlf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C352840Dlf {
    public final YaTaInstance LIZ;
    public final BuyNowViewModel LIZIZ;
    public final View LIZJ;
    public final View LIZLLL;
    public final RecyclerView LJ;
    public boolean LJFF;
    public final boolean LJI;
    public final int LJII;

    public final void LIZ(boolean z) {
        Object obj;
        int i;
        String str;
        Map map;
        String str2;
        String str3;
        AbsYataEventCenter absYataEventCenterLJIIJJI;
        String str4;
        Map<String, Object> mapLJIIIZ;
        YaTaInstance yaTaInstance = this.LIZ;
        String strLJIJJ = null;
        if (yaTaInstance != null && (mapLJIIIZ = yaTaInstance.LJIIIZ()) != null) {
            obj = mapLJIIIZ.get("header_ceiling");
        } else {
            obj = null;
        }
        if ((obj instanceof Map) && (map = (Map) obj) != null) {
            Object obj2 = map.get("target_component_name");
            if ((obj2 instanceof String) && (str2 = (String) obj2) != null) {
                Object obj3 = map.get("target_yata_key");
                if ((obj3 instanceof String) && (str3 = (String) obj3) != null) {
                    C0E6Y c0e6yLIZ = C352880Dlj.LIZ(this.LIZ, str2, str3);
                    YaTaInstance yaTaInstance2 = this.LIZ;
                    if (yaTaInstance2 != null && (absYataEventCenterLJIIJJI = yaTaInstance2.LJIIJJI()) != null) {
                        C0E63 c0e63 = C0E62.LIZIZ;
                        YaTaInstance yaTaInstance3 = this.LIZ;
                        if (c0e6yLIZ != null) {
                            strLJIJJ = c0e6yLIZ.LJIJJ();
                        }
                        if (z) {
                            str4 = "exchangeToCeiling";
                        } else {
                            str4 = "exchangToNoCeiling";
                        }
                        absYataEventCenterLJIIJJI.LJII(c0e63.LIZ(yaTaInstance3, null, strLJIJJ, str4, null, "calcVisibility"));
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } else {
            View view = this.LIZLLL;
            int i2 = 0;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
            View view2 = this.LIZJ;
            if (z) {
                i2 = 8;
            }
            view2.setVisibility(i2);
        }
        C353740Dn7 c353740Dn7 = this.LIZIZ.c;
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        Map<String, ? extends Object> customParams = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_ceiling", str));
        c353740Dn7.getClass();
        Intrinsics.checkNotNullParameter(customParams, "customParams");
        c353740Dn7.LJ.LIZ(customParams);
    }

    public C352840Dlf(YaTaInstance yaTaInstance, BuyNowViewModel viewModel, View headerContainer, View ceilingHeaderContainer, RecyclerView bodyContainer) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(headerContainer, "headerContainer");
        Intrinsics.checkNotNullParameter(ceilingHeaderContainer, "ceilingHeaderContainer");
        Intrinsics.checkNotNullParameter(bodyContainer, "bodyContainer");
        this.LIZ = yaTaInstance;
        this.LIZIZ = viewModel;
        this.LIZJ = headerContainer;
        this.LIZLLL = ceilingHeaderContainer;
        this.LJ = bodyContainer;
        this.LJI = ECSettingKeys.getENABLE_UPDATE_ULTIMATE_BUY_RECYCLERVIEW_PADDING();
        this.LJII = ECSettingKeys.getULTIMATE_BUY_RECYCLERVIEW_PADDING();
    }
}
