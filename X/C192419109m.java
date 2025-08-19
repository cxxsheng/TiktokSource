package X;

import android.content.Context;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.pad_api.business.homepage.grid.PadHomepageGridStyle;
import java.util.HashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.109m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192419109m {
    public final int LIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final int LIZIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final String LIZJ = "PadHomepageGridStyleController";
    public final HashMap<Pair<Integer, Integer>, Integer> LIZLLL = new HashMap<>();
    public final HashMap<String, Integer> LJ = new HashMap<>();
    public int LJFF = -1;
    public BreakPointClass LJI;
    public boolean LJII;

    public C192419109m() {
        InterfaceC192417109k.LIZ.getClass();
        this.LJI = C192418109l.LIZIZ;
    }

    public static int LIZ(PadHomepageGridStyle padHomepageGridStyle, BreakPointClass breakPointClass) {
        int i = C774870ULa.LIZ[padHomepageGridStyle.ordinal()];
        if (i != 1) {
            if (i == 2) {
                if (!Intrinsics.areEqual(breakPointClass, BreakPointClass.LIZJ) && !Intrinsics.areEqual(breakPointClass, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(breakPointClass, BreakPointClass.LJ) && !Intrinsics.areEqual(breakPointClass, BreakPointClass.LJFF) && !Intrinsics.areEqual(breakPointClass, BreakPointClass.LJI) && !Intrinsics.areEqual(breakPointClass, BreakPointClass.LJII) && !Intrinsics.areEqual(breakPointClass, BreakPointClass.LJIIIIZZ) && !Intrinsics.areEqual(breakPointClass, BreakPointClass.LJIIIZ)) {
                    if (Intrinsics.areEqual(breakPointClass, BreakPointClass.LJIIJ) || Intrinsics.areEqual(breakPointClass, BreakPointClass.LJIIJJI)) {
                        return 16;
                    }
                    return 9;
                }
                return 9;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!Intrinsics.areEqual(breakPointClass, BreakPointClass.LIZJ) && !Intrinsics.areEqual(breakPointClass, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(breakPointClass, BreakPointClass.LJ) && !Intrinsics.areEqual(breakPointClass, BreakPointClass.LJFF) && !Intrinsics.areEqual(breakPointClass, BreakPointClass.LJI)) {
            if (!Intrinsics.areEqual(breakPointClass, BreakPointClass.LJII) && !Intrinsics.areEqual(breakPointClass, BreakPointClass.LJIIIIZZ) && !Intrinsics.areEqual(breakPointClass, BreakPointClass.LJIIIZ)) {
                if (Intrinsics.areEqual(breakPointClass, BreakPointClass.LJIIJ) || Intrinsics.areEqual(breakPointClass, BreakPointClass.LJIIJJI)) {
                    return 10;
                }
                return 9;
            }
            return 8;
        }
        return 9;
    }

    public final int LIZIZ(int i, BreakPointClass breakPointClass, int i2, Context context) {
        int iIntValue;
        float fLJFF;
        Integer num;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            sb.append('_');
            sb.append(this.LJII);
            String string = sb.toString();
            Integer num2 = this.LJ.get(string);
            if (num2 == null || num2.intValue() < 0) {
                HashMap<String, Integer> map = this.LJ;
                if (this.LJII) {
                    C815570VsG c815570VsG = this.LJI.LIZIZ;
                    int i3 = c815570VsG.LIZJ;
                    fLJFF = ((this.LJFF - (i3 * 2)) - ((r5 - 1) * c815570VsG.LIZIZ)) / c815570VsG.LIZ;
                } else {
                    DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
                    BreakPointConfig breakPointConfig = new BreakPointConfig(context);
                    duxWindowAdaptManager.getClass();
                    fLJFF = DuxWindowAdaptManager.LJFF(breakPointConfig);
                }
                map.put(string, Integer.valueOf((int) fLJFF));
            }
            num = this.LJ.get(string);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.ho.gri.pad15", "gbascol4wid1", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e(this.LIZJ, "get column width error, " + e.getMessage());
        }
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        return (iIntValue * i2) + (breakPointClass.LIZIZ.LIZIZ * (i2 - 1));
    }
}
