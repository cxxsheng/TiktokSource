package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.common.ConstantsKt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeFullScreenExperiment;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils;

/* renamed from: X.08v7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2313008v7 implements InterfaceC2327708xU {
    public static boolean LIZIZ;
    public static final C2313008v7 LIZ = new C2313008v7();
    public static final C2313108v8 LIZJ = new InterfaceC2330308xu() { // from class: X.08v8
        @Override // X.InterfaceC2330308xu
        public final int LIZ() {
            return R.string.__res_0x7f115577;
        }

        @Override // X.InterfaceC2330308xu
        public final void LIZJ() {
        }
    };

    @Override // X.InterfaceC2327708xU
    public final boolean LIZJ() {
        return true;
    }

    @Override // X.InterfaceC2327708xU
    public final int getPriority() {
        return 80;
    }

    @Override // X.InterfaceC2327708xU
    public final int getTrigger() {
        return 4;
    }

    @Override // X.InterfaceC2327708xU
    public final InterfaceC2312308v0 getView() {
        return LIZJ;
    }

    @Override // X.InterfaceC2327708xU
    public final boolean LIZIZ() {
        return LIZ(null);
    }

    @Override // X.InterfaceC2327708xU
    public final void onShow() {
        if (ConstantsKt.LIZ().contains("key_pinch_scale_guide_show")) {
            return;
        }
        ConstantsKt.LIZ().storeInt("key_pinch_scale_guide_show", 1);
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
        if (ConstantsKt.LIZ().contains("key_pinch_scale_guide_show")) {
            return false;
        }
        return true;
    }
}
