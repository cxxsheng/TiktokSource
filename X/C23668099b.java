package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.common.ConstantsKt;
import com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.099b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23668099b implements InterfaceC2327708xU {
    public static Integer LIZIZ;
    public static Integer LIZJ;
    public static Integer LIZLLL;
    public static Integer LJ;
    public static volatile boolean LJI;
    public static boolean LJII;
    public static boolean LJIIIIZZ;
    public static final C23668099b LIZ = new C23668099b();
    public static final C2329508xm LJFF = new InterfaceC2312508v2() { // from class: X.08xm
        @Override // X.InterfaceC2312508v2
        public final String LIZLLL() {
            return "可以设置自动旋转啦";
        }

        @Override // X.InterfaceC2312508v2
        public final float LJI() {
            return 400.0f;
        }

        @Override // X.InterfaceC2312508v2
        public final int LIZIZ() {
            return -MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 110, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
    };

    @Override // X.InterfaceC2327708xU
    public final boolean LIZJ() {
        return false;
    }

    @Override // X.InterfaceC2327708xU
    public final int getPriority() {
        return 40;
    }

    @Override // X.InterfaceC2327708xU
    public final int getTrigger() {
        return 0;
    }

    @Override // X.InterfaceC2327708xU
    public final InterfaceC2312308v0 getView() {
        return LJFF;
    }

    @Override // X.InterfaceC2327708xU
    public final boolean LIZIZ() {
        return LIZ(null);
    }

    @Override // X.InterfaceC2327708xU
    public final void onShow() {
        if (ConstantsKt.LIZ().contains("key_auto_rotate_guide_show_count")) {
            return;
        }
        ConstantsKt.LIZ().storeInt("key_auto_rotate_guide_show_count", 1);
    }

    @Override // X.InterfaceC2327708xU
    public final boolean LIZ(QModel qModel) {
        int i;
        if (!LongerVideoProxyService.landscapeService().LJFF().LJIIJ() || ConstantsKt.LIZ().contains("key_auto_rotate_guide_show_count") || (i = ConstantsKt.LIZ().getInt("enable_auto_rotate", -1)) == 0 || i == 1 || !LongerVideoProxyService.landscapeService().LJFF().LIZIZ()) {
            return false;
        }
        return true;
    }
}
