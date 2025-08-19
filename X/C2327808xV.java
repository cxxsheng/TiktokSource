package X;

import com.bytedance.dux.gestureguide.GestureType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.common.ConstantsKt;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.model.LandscapeEnterParams;

/* renamed from: X.08xV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2327808xV implements InterfaceC2327708xU {
    public static final C2327808xV LIZ = new C2327808xV();
    public static final C2327908xW LIZIZ = new InterfaceC2329608xn() { // from class: X.08xW
        @Override // X.InterfaceC2329608xn
        public final int LIZ() {
            return R.string.__res_0x7f115566;
        }

        @Override // X.InterfaceC2329608xn
        public final int LJ() {
            return 1;
        }

        @Override // X.InterfaceC2329608xn
        public final String LJII() {
            return "gesture_images";
        }

        @Override // X.InterfaceC2329608xn
        public final int LJIIIIZZ() {
            return R.raw.longer_video_long_press_guide;
        }

        @Override // X.InterfaceC2329608xn
        public final int LJIIIZ(int i) {
            return 0;
        }

        @Override // X.InterfaceC2329608xn
        public final int LJIIJ(int i) {
            return 0;
        }

        @Override // X.InterfaceC2329608xn
        public final int type() {
            return 0;
        }

        @Override // X.InterfaceC2329608xn
        public final GestureType LJFF() {
            return GestureType.Dynamic;
        }
    };

    @Override // X.InterfaceC2327708xU
    public final boolean LIZJ() {
        return false;
    }

    @Override // X.InterfaceC2327708xU
    public final int getPriority() {
        return 30;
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
        if (ConstantsKt.LIZ().contains("key_long_press_guide_show")) {
            return;
        }
        ConstantsKt.LIZ().storeInt("key_long_press_guide_show", 1);
    }

    @Override // X.InterfaceC2327708xU
    public final boolean LIZ(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        LandscapeEnterParams enterParams;
        if (ConstantsKt.LIZ().contains("key_long_press_guide_show")) {
            return false;
        }
        if (qModel instanceof LandscapeFeedItem) {
            landscapeFeedItem = (LandscapeFeedItem) qModel;
        } else {
            landscapeFeedItem = null;
        }
        if (landscapeFeedItem != null && (enterParams = landscapeFeedItem.getEnterParams()) != null && enterParams.h) {
            return false;
        }
        return true;
    }
}
