package X;

import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10D1, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10D1 {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DuxWindowAdaptManager.INSTANCE.getClass();
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, DuxWindowAdaptManager.LJII(context).getHeight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (iRoundToInt < MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 704, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            return Math.min((int) (iRoundToInt * 0.73d), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 560, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 560, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public static int LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DuxWindowAdaptManager.INSTANCE.getClass();
        if (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, DuxWindowAdaptManager.LJII(context).getHeight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) >= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 705, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            return -1;
        }
        return (int) ((MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r3.getHeight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 0.73d) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 138, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public static int LIZ(BreakPointUpdate breakPointUpdate) {
        Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
        BreakPointClass horizontalBreakPoint = breakPointUpdate.getHorizontalBreakPoint();
        InterfaceC192417109k.LIZ.getClass();
        if (!Intrinsics.areEqual(horizontalBreakPoint, C192418109l.LIZIZ) && !Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LIZJ) && !Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LJ)) {
            if (!Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LJFF) && !Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LJI) && !Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LJII) && !Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LJIIIIZZ)) {
                return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, LivePhotoEditExperiments.DEFAULT, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 420, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, breakPointUpdate.getPageSize().getWidth(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public static BreakPointUpdate LIZIZ(Activity activity, BreakPointClass breakPointClass) {
        if (breakPointClass == null) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            BreakPointConfig breakPointConfig = new BreakPointConfig((Context) activity);
            breakPointConfig.setOrientation(1);
            duxWindowAdaptManager.getClass();
            breakPointClass = DuxWindowAdaptManager.LJIILIIL(breakPointConfig);
        }
        BreakPointConfig breakPointConfig2 = new BreakPointConfig((Context) activity);
        breakPointConfig2.setOrientation(2);
        DuxWindowAdaptManager.INSTANCE.getClass();
        return new BreakPointUpdate(1, breakPointClass, DuxWindowAdaptManager.LJIILIIL(breakPointConfig2), DuxWindowAdaptManager.LJI(null));
    }
}
