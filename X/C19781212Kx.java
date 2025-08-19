package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.draft.settings.DraftUINewMBFormatOpt;
import com.xiaomi.clientreport.data.Config;
import java.text.DecimalFormat;

/* renamed from: X.12Kx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19781212Kx {
    public static int LIZ;
    public static boolean LIZIZ;

    public static String LIZ(long j) {
        if (j / 1073741824 >= 1) {
            DecimalFormat decimalFormat = new DecimalFormat();
            decimalFormat.setMaximumFractionDigits(1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(decimalFormat.format((j * 1.0f) / 1073741824));
            sb.append("GB");
            return StringBuilderCache.release(sb);
        }
        long j2 = j / Config.DEFAULT_MAX_FILE_LENGTH;
        if (j2 >= 1) {
            if (((Boolean) DraftUINewMBFormatOpt.LIZ.getValue()).booleanValue()) {
                DecimalFormat decimalFormat2 = new DecimalFormat();
                decimalFormat2.setMaximumFractionDigits(1);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(decimalFormat2.format((j * 1.0f) / Config.DEFAULT_MAX_FILE_LENGTH));
                sb2.append("MB");
                return StringBuilderCache.release(sb2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(j2);
            sb3.append("MB");
            return StringBuilderCache.release(sb3);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(j / 1024);
        sb4.append("KB");
        return StringBuilderCache.release(sb4);
    }
}
