package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.abtest.UnderAgeDialogShowExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.UnderAgeDialogShowTimeSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0uoN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1722320uoN {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZIZ(int i) {
        User userLIZIZ;
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i != 5 || (userLIZIZ = C0FQE.LIZIZ()) == null || userLIZIZ.getAgeStage() != 1231 || !LIZ(5)) {
                    return false;
                }
            } else if (!UnderAgeDialogShowExperiment.LIZ() || !LIZ(i)) {
                return false;
            }
        } else {
            User userLIZIZ2 = C0FQE.LIZIZ();
            if (userLIZIZ2 == null || userLIZIZ2.getAgeStage() != 1 || !UnderAgeDialogShowExperiment.LIZ() || !LIZ(i)) {
                return false;
            }
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZ(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = true;
        if (i == 5) {
            Keva keva = C1754050vdY.LJ().LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_old_man_dialog_show_type_");
            sb.append(5);
            long j = keva.getLong(StringBuilderCache.release(sb), 0L);
            if ((jCurrentTimeMillis - j) / 1000 <= 604800) {
                z = false;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("previousShowTime:");
            sb2.append(j);
            sb2.append(" now:");
            sb2.append(jCurrentTimeMillis);
            sb2.append(" interval:604800 result:");
            sb2.append(z);
            IMLog.i(StringBuilderCache.release(sb2));
            return z;
        }
        long jLJJJZ = C1754050vdY.LJ().LJJJZ(i);
        long j2 = (jCurrentTimeMillis - jLJJJZ) / 1000;
        Lazy lazy = UnderAgeDialogShowTimeSetting.LIZ;
        if (j2 <= ((Number) lazy.getValue()).intValue()) {
            z = false;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("previousShowTime:");
        sb3.append(jLJJJZ);
        sb3.append(" now:");
        sb3.append(jCurrentTimeMillis);
        sb3.append(" interval:");
        sb3.append(((Number) lazy.getValue()).intValue());
        sb3.append(" result:");
        sb3.append(z);
        IMLog.i(StringBuilderCache.release(sb3));
        return z;
    }
}
