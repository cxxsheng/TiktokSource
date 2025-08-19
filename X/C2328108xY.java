package X;

import com.bytedance.dux.gestureguide.GestureType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.common.ConstantsKt;

/* renamed from: X.08xY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2328108xY implements InterfaceC2327708xU {
    public static boolean LIZIZ;
    public static final C2328108xY LIZ = new C2328108xY();
    public static final C2328008xX LIZJ = new InterfaceC2329608xn() { // from class: X.08xX
        @Override // X.InterfaceC2329608xn
        public final int LIZ() {
            return R.string.__res_0x7f11554b;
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
            return R.raw.longer_video_landscape_swipe_anim;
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
        return 10;
    }

    @Override // X.InterfaceC2327708xU
    public final int getTrigger() {
        return 0;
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
        if (ConstantsKt.LIZ().contains("key_swipe_guide_show")) {
            return;
        }
        ConstantsKt.LIZ().storeInt("key_swipe_guide_show", 1);
    }

    @Override // X.InterfaceC2327708xU
    public final boolean LIZ(QModel qModel) {
        if (!LIZIZ || ConstantsKt.LIZ().contains("key_swipe_guide_show")) {
            return false;
        }
        return true;
    }
}
