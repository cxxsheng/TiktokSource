package Y;

import X.C0NH2;
import X.C0OP6;
import X.C622130OLo;
import X.C623360OQh;
import X.C623390OQk;
import android.app.Dialog;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.backview.MallBackViewComponent;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public class AObjectS305S0100000_14 implements Function1 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public AObjectS305S0100000_14(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object invoke$0(AObjectS305S0100000_14 aObjectS305S0100000_14, Object obj) {
        ((Fragment[]) aObjectS305S0100000_14.l0)[0] = obj;
        return null;
    }

    public static final Object invoke$1(AObjectS305S0100000_14 aObjectS305S0100000_14, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            C0NH2 c0nh2 = ((MallBackViewComponent) aObjectS305S0100000_14.l0).LIZLLL;
            if (c0nh2 != null) {
                c0nh2.LIZJ();
            }
            C0NH2 c0nh22 = ((MallBackViewComponent) aObjectS305S0100000_14.l0).LJ;
            if (c0nh22 != null) {
                c0nh22.LIZJ();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS305S0100000_14 aObjectS305S0100000_14, Object obj) {
        String str;
        Dialog dialog;
        C623390OQk c623390OQk = (C623390OQk) aObjectS305S0100000_14.l0;
        C0OP6 c0op6 = (C0OP6) obj;
        boolean zLJJJLZIJ = c623390OQk.LJFF.LJJJLZIJ();
        Map<String, String> mapLJJJJLL = c623390OQk.LJFF.LJJJJLL();
        C623360OQh c623360OQh = new C623360OQh(c623390OQk.LIZJ, c623390OQk.LIZIZ, C622130OLo.LIZLLL(Integer.valueOf(c0op6.getFlashType())), "not_report", null);
        if (zLJJJLZIJ) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        c623360OQh.LIZLLL("screen_type", str);
        c623360OQh.LJIIJJI(mapLJJJJLL);
        c623360OQh.LJIIL(c0op6.getPromotionId(), c0op6.getEventItemType(), c0op6.getProductId(), c0op6.getEventParams(), null);
        c623360OQh.LIZLLL("label_name", c0op6.getTrackLabelName());
        c623360OQh.LIZLLL("base_verified_category", c0op6.getBaseVerifiedCategory());
        c623360OQh.LIZLLL("ecom_entrance_form", "buynow_part");
        WeakReference<Dialog> weakReference = c623390OQk.LIZ;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        if (weakReference != null && (dialog = weakReference.get()) != null && dialog.getWindow() != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(dialog.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(dialog.getWindow());
            c623360OQh.LJIIJ(BtmSDK.INSTANCE.getPageId(PageFinder.via(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView)));
        }
        c623360OQh.LJIIIIZZ("c29961.d60805", BtmSDK.INSTANCE.getPageId(PageFinder.via(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView)));
        return Unit.INSTANCE;
    }
}
