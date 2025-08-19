package Y;

import android.view.View;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.commerce.OfflineInfo;
import com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout;

/* loaded from: classes33.dex */
public class ACListenerS0S2201000_38 implements View.OnClickListener {
    public final int $t;
    public int i4;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS0S2201000_38 aCListenerS0S2201000_38, View view) {
        EnterpriseTransformLayout enterpriseTransformLayout = (EnterpriseTransformLayout) aCListenerS0S2201000_38.l2;
        OfflineInfo offlineInfo = (OfflineInfo) aCListenerS0S2201000_38.l3;
        String str = aCListenerS0S2201000_38.s0;
        String str2 = aCListenerS0S2201000_38.s1;
        int i = aCListenerS0S2201000_38.i4;
        SmartRouter.buildRoute(enterpriseTransformLayout.i, offlineInfo.getAction()).open();
        enterpriseTransformLayout.LJIIL(i, str, null, str2, offlineInfo.getMobParams());
    }

    public static final void onClick$1(ACListenerS0S2201000_38 aCListenerS0S2201000_38, View view) {
        EnterpriseTransformLayout enterpriseTransformLayout = (EnterpriseTransformLayout) aCListenerS0S2201000_38.l2;
        OfflineInfo offlineInfo = (OfflineInfo) aCListenerS0S2201000_38.l3;
        String str = aCListenerS0S2201000_38.s0;
        String str2 = aCListenerS0S2201000_38.s1;
        int i = aCListenerS0S2201000_38.i4;
        SmartRouter.buildRoute(enterpriseTransformLayout.i, offlineInfo.getAction()).open();
        enterpriseTransformLayout.LJIIL(i, str, null, str2, offlineInfo.getMobParams());
    }

    public static final void onClick$2(ACListenerS0S2201000_38 aCListenerS0S2201000_38, View view) {
        EnterpriseTransformLayout enterpriseTransformLayout = (EnterpriseTransformLayout) aCListenerS0S2201000_38.l2;
        OfflineInfo offlineInfo = (OfflineInfo) aCListenerS0S2201000_38.l3;
        String str = aCListenerS0S2201000_38.s0;
        String str2 = aCListenerS0S2201000_38.s1;
        int i = aCListenerS0S2201000_38.i4;
        SmartRouter.buildRoute(enterpriseTransformLayout.i, offlineInfo.getAction()).open();
        enterpriseTransformLayout.LJIIL(i, str, null, str2, offlineInfo.getMobParams());
    }

    public ACListenerS0S2201000_38(EnterpriseTransformLayout enterpriseTransformLayout, OfflineInfo offlineInfo, String str, String str2, int i, int i2) {
        this.$t = i2;
        this.l2 = enterpriseTransformLayout;
        this.l3 = offlineInfo;
        this.s0 = str;
        this.s1 = str2;
        this.i4 = i;
    }
}
