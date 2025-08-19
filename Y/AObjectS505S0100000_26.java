package Y;

import X.C1166390gLi;
import X.C1169180gQD;
import X.C1175810gau;
import X.C1181120gjT;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment;
import com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment;
import com.ss.android.ugc.aweme.search.icon.SearchImageHelper;
import com.ss.android.ugc.aweme.setting.ResetAppThemeSetting;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class AObjectS505S0100000_26 implements Function0 {
    public final int $t;
    public Object l0;

    public static final Object invoke$5(AObjectS505S0100000_26 aObjectS505S0100000_26) {
        return Integer.valueOf(C1175810gau.JV((C1175810gau) aObjectS505S0100000_26.l0));
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS505S0100000_26 aObjectS505S0100000_26) {
        return Boolean.valueOf(((ResetAppThemeSetting) aObjectS505S0100000_26.l0).isEnable());
    }

    public static final Object invoke$3(AObjectS505S0100000_26 aObjectS505S0100000_26) {
        C1175810gau c1175810gau = (C1175810gau) aObjectS505S0100000_26.l0;
        int i = C1175810gau.P0;
        return Boolean.valueOf(c1175810gau.fW());
    }

    public static final Object invoke$4(AObjectS505S0100000_26 aObjectS505S0100000_26) {
        return Integer.valueOf(((SearchIntermediateFragment) aObjectS505S0100000_26.l0).getPageIndex());
    }

    public static final Object invoke$2(AObjectS505S0100000_26 aObjectS505S0100000_26) {
        Context context = (Context) aObjectS505S0100000_26.l0;
        Intrinsics.checkNotNullParameter(context, "context");
        return C1166390gLi.LIZLLL(context, 0, SearchImageHelper.LIZIZ(context, "search_scan_icon", false, false, 12));
    }

    public static final Object invoke$7(AObjectS505S0100000_26 aObjectS505S0100000_26) {
        int width;
        C1175810gau c1175810gau = (C1175810gau) aObjectS505S0100000_26.l0;
        int i = C1175810gau.P0;
        if (c1175810gau.fW()) {
            width = c1175810gau.G.LJ().getWidth();
        } else {
            width = 0;
        }
        return Integer.valueOf(width);
    }

    public static final Object invoke$6(AObjectS505S0100000_26 aObjectS505S0100000_26) {
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(((BaseDiscoveryAndSearchFragment) aObjectS505S0100000_26.l0).l, iArr);
        return new Pair(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[0] + ((BaseDiscoveryAndSearchFragment) aObjectS505S0100000_26.l0).l.getWidth()));
    }

    public static final Object invoke$1(AObjectS505S0100000_26 aObjectS505S0100000_26) {
        KitType kitType;
        KitType kitType2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchIntermediateBulletDelegate, onKitViewCreate: kitView = ");
        IKitViewService iKitViewService = (IKitViewService) aObjectS505S0100000_26.l0;
        if (iKitViewService != null) {
            kitType = iKitViewService.getKitType();
        } else {
            kitType = null;
        }
        sb.append(kitType);
        C1181120gjT.LIZLLL("SearchLog", StringBuilderCache.release(sb));
        IKitViewService iKitViewService2 = (IKitViewService) aObjectS505S0100000_26.l0;
        if (iKitViewService2 == null || (kitType2 = iKitViewService2.getKitType()) == null) {
            kitType2 = KitType.UNKNOWN;
        }
        int i = C1169180gQD.LIZ[kitType2.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return "web";
            }
            return "rn";
        }
        return "lynx";
    }

    public AObjectS505S0100000_26(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
