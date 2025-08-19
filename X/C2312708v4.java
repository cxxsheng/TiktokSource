package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.common.ConstantsKt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeFullScreenExperiment;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.08v4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2312708v4 implements InterfaceC2327708xU {
    public static final C2312708v4 LIZ = new C2312708v4();
    public static final C2312608v3 LIZIZ = new InterfaceC2312508v2() { // from class: X.08v3
        @Override // X.InterfaceC2312508v2
        public final String LIZLLL() {
            return "可以一键满屏啦";
        }

        @Override // X.InterfaceC2312508v2
        public final float LJI() {
            return 400.0f;
        }

        @Override // X.InterfaceC2312508v2
        public final int LIZIZ() {
            return -MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 90, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
    };

    @Override // X.InterfaceC2327708xU
    public final boolean LIZJ() {
        return false;
    }

    @Override // X.InterfaceC2327708xU
    public final int getPriority() {
        return 90;
    }

    @Override // X.InterfaceC2327708xU
    public final int getTrigger() {
        return 1;
    }

    @Override // X.InterfaceC2327708xU
    public final InterfaceC2312308v0 getView() {
        return LIZIZ;
    }

    @Override // X.InterfaceC2327708xU
    public final boolean LIZIZ() {
        return LIZ(null);
    }

    @Override // X.InterfaceC2327708xU
    public final void onShow() {
        if (ConstantsKt.LIZ().contains("key_full_screen_guide_show")) {
            return;
        }
        ConstantsKt.LIZ().storeInt("key_full_screen_guide_show", 1);
    }

    @Override // X.InterfaceC2327708xU
    public final boolean LIZ(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        if (!LandscapeFullScreenExperiment.LIZ()) {
            return false;
        }
        if (qModel != null) {
            Aweme aweme = null;
            if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
                aweme = landscapeFeedItem.getAweme();
            }
            if (!LongerVideoSizeUtils.isHorizontal(aweme)) {
                return false;
            }
        }
        if (ConstantsKt.LIZ().contains("key_full_screen_guide_show")) {
            return false;
        }
        return true;
    }
}
