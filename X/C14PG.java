package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.notification.ab.GeneralNoticeMigrationConfigExitExperiment;
import com.ss.android.ugc.aweme.notification.ab.GeneralNoticeMigrationConfigExitInfoExperiment;
import com.ss.android.ugc.aweme.notification.ab.GeneralNoticeMigrationConfigExitTypeExperiment;
import kotlin.collections.ArraysKt___ArraysKt;

/* renamed from: X.14PG, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14PG {
    public static final Keva LIZ = Keva.getRepo("general_notice_migration_v2");

    public static int LIZIZ(int i) {
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C1857550yKU.LIZIZ());
        sb2.append("_click_count_");
        sb.append(StringBuilderCache.release(sb2));
        sb.append(i);
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }

    public static int LIZJ(int i) {
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C1857550yKU.LIZIZ());
        sb2.append("_close_count_");
        sb.append(StringBuilderCache.release(sb2));
        sb.append(i);
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }

    public static int LIZLLL(int i) {
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C1857550yKU.LIZIZ());
        sb2.append("_show_count_");
        sb.append(StringBuilderCache.release(sb2));
        sb.append(i);
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }

    public static boolean LIZ(int i) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C1857550yKU.LIZIZ());
        sb2.append("_server_exit_");
        sb.append(StringBuilderCache.release(sb2));
        sb.append(i);
        if (keva.getBoolean(StringBuilderCache.release(sb), false)) {
            IMModuleTag iMModuleTag = IMModuleTag.MESSAGE_SPLIT;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(i);
            sb3.append(", server exit, can not show");
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb3), null);
            return false;
        }
        C319800CYt c319800CYt = (C319800CYt) GeneralNoticeMigrationConfigExitExperiment.LIZIZ.getValue();
        Integer numLIZ = c319800CYt.LIZ();
        if (numLIZ != null && numLIZ.intValue() == 0) {
            return true;
        }
        Integer numLIZIZ = c319800CYt.LIZIZ();
        int[] iArr = (int[]) GeneralNoticeMigrationConfigExitTypeExperiment.LIZIZ.getValue();
        if (numLIZIZ != null && numLIZIZ.intValue() == 1 && (iArr.length == 0 || ArraysKt___ArraysKt.contains(iArr, i))) {
            IMLog2.LIZ(IMModuleTag.MESSAGE_SPLIT, "notice migration session force hide", null);
            return false;
        }
        C14PF c14pf = (C14PF) GeneralNoticeMigrationConfigExitInfoExperiment.LIZIZ.getValue();
        Integer numLIZIZ2 = c14pf.LIZIZ();
        if (numLIZIZ2 != null) {
            iIntValue = numLIZIZ2.intValue();
        } else {
            iIntValue = 1;
        }
        Integer numLIZ2 = c14pf.LIZ();
        if (numLIZ2 != null) {
            iIntValue2 = numLIZ2.intValue();
        } else {
            iIntValue2 = 1;
        }
        Integer numLIZJ = c14pf.LIZJ();
        if (numLIZJ != null) {
            iIntValue3 = numLIZJ.intValue();
        } else {
            iIntValue3 = 5;
        }
        IMModuleTag iMModuleTag2 = IMModuleTag.MESSAGE_SPLIT;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("notice migration session, showCount:");
        sb4.append(LIZLLL(i));
        sb4.append(", clickCount:");
        sb4.append(LIZIZ(i));
        sb4.append(", closeCount");
        sb4.append(LIZJ(i));
        IMLog2.LIZ(iMModuleTag2, StringBuilderCache.release(sb4), null);
        if (LIZJ(i) < iIntValue && LIZIZ(i) < iIntValue2 && LIZLLL(i) < iIntValue3) {
            return true;
        }
        IMLog2.LIZ(iMModuleTag2, "notice migration session need hide", null);
        return false;
    }
}
