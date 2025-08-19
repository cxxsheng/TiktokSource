package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mate.feedcard.insert.FluencyScene;
import com.ss.android.ugc.aweme.mate.feedcard.insert.MateObdPageShowFluencyStrategy;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10mr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19390610mr {
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZ = true;
    public static String LIZLLL = "";

    public static void LIZIZ(FluencyScene fluencyScene) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("上报obd的行为操作");
        sb.append(fluencyScene.name());
        RelationLog.i("MateObdCardInserter", StringBuilderCache.release(sb));
        Integer num = C19390710ms.LIZ.get(fluencyScene);
        if (num != null) {
            C19362310iI.LIZIZ.LJIILL().LIZ(new C03WM(num.intValue(), null)).subscribe();
        }
    }

    public static void LIZ(FluencyScene fluencyScene) {
        if (fluencyScene == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("获取obd的行为操作");
        sb.append(fluencyScene.name());
        RelationLog.i("MateObdCardInserter", StringBuilderCache.release(sb));
        int i = C19390510mq.LIZ[fluencyScene.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            if (LIZ && !LIZJ) {
                                LIZIZ(fluencyScene);
                                LIZJ = true;
                                return;
                            }
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    LIZ = false;
                    return;
                }
                LIZ = false;
                LIZIZ(fluencyScene);
                return;
            }
            if (!Intrinsics.areEqual(C19390810mt.LIZIZ(), LIZLLL)) {
                LIZ = true;
                LIZIZ = false;
                LIZJ = false;
            }
            LIZLLL = C19390810mt.LIZIZ();
            if (LIZIZ) {
                return;
            }
            LIZIZ(fluencyScene);
            LIZIZ = true;
            return;
        }
        MateObdPageShowFluencyStrategy.LJ.getClass();
        ((C1D5L) MateObdPageShowFluencyStrategy.LJFF.getValue()).trigger();
    }
}
