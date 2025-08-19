package X;

import android.view.View;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;

/* renamed from: X.0c4r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1002180c4r implements InterfaceC987520bhD {
    public int LIZ;

    public abstract int LIZJ();

    @Override // X.InterfaceC987520bhD
    public Integer LIZIZ() {
        Float fLIZ = LIZ();
        if (fLIZ != null) {
            int iFloatValue = (int) (fLIZ.floatValue() * 100);
            Log log = Log.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("calculateHeightRation = ");
            sb.append(iFloatValue);
            log.d("CalculateHeightStrategy", StringBuilderCache.release(sb));
            return Integer.valueOf(iFloatValue);
        }
        return null;
    }

    @Override // X.InterfaceC987520bhD
    public Float LIZ() {
        View tabView;
        int height;
        Integer numLIZ = C0NGV.LIZ();
        if (numLIZ != null) {
            int iIntValue = numLIZ.intValue();
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null && (tabView = topTabAbility.getTabView("homepage_groupon")) != null) {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(tabView, iArr);
                if (this.LIZ > 0) {
                    height = iArr[1] + (tabView.getHeight() / 2) + (DuxUnitExtensionKt.dp2px(this.LIZ) / 2);
                } else {
                    height = iArr[1] + tabView.getHeight();
                }
                return Float.valueOf(1 - ((height + LIZJ()) / iIntValue));
            }
        }
        return null;
    }
}
