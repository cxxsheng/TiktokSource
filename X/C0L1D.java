package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import com.xiaomi.clientreport.data.Config;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0L1D, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L1D {
    public static final boolean LJFF(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        String str = message.getLocalExt().get("a:file_status");
        if (str == null) {
            str = message.getExt().get("a:file_status");
        }
        return Intrinsics.areEqual(str, ProfileManager.VERSION);
    }

    public static final boolean LJI(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        long jLIZIZ = LIZIZ(message);
        if (jLIZIZ != 0 && System.currentTimeMillis() + C1745330vPU.LIZ().LIZ() > jLIZIZ) {
            return true;
        }
        return false;
    }

    public static final String LJII(double d) {
        if (d % 1 == 0.0d) {
            return String.valueOf((long) d);
        }
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final long LIZIZ(Message message) {
        long jLongValue;
        long jLongValue2;
        Long longOrNull;
        Long longOrNull2;
        Intrinsics.checkNotNullParameter(message, "<this>");
        String str = message.getLocalExt().get("a:file_expire_time");
        if (str != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            jLongValue = longOrNull2.longValue();
        } else {
            jLongValue = 0;
        }
        long j = 1000;
        long j2 = jLongValue * j;
        String str2 = message.getExt().get("a:file_expire_time");
        if (str2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null) {
            jLongValue2 = longOrNull.longValue();
        } else {
            jLongValue2 = 0;
        }
        long j3 = jLongValue2 * j;
        if (j2 == 0) {
            return j3;
        }
        return j2;
    }

    public static final String LIZLLL(long j) {
        if (0 <= j && j < 1024) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(j);
            sb.append(" B");
            return StringBuilderCache.release(sb);
        }
        if (1024 <= j && j < Config.DEFAULT_MAX_FILE_LENGTH) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(LJII(j / 1024));
            sb2.append(" KB");
            return StringBuilderCache.release(sb2);
        }
        if (Config.DEFAULT_MAX_FILE_LENGTH <= j && j < 1073741824) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(LJII(j / Config.DEFAULT_MAX_FILE_LENGTH));
            sb3.append(" MB");
            return StringBuilderCache.release(sb3);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(LJII(j / 1073741824));
        sb4.append(" GB");
        return StringBuilderCache.release(sb4);
    }

    public static final int LIZJ(FileContent fileContent) {
        String format;
        if (fileContent != null && (format = fileContent.getFormat()) != null) {
            String lowerCase = format.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            switch (lowerCase.hashCode()) {
                case 98822:
                    if (!lowerCase.equals("csv")) {
                        return R.drawable.im_file_type_default;
                    }
                    return R.drawable.im_file_type_excel;
                case 99640:
                    if (!lowerCase.equals("doc")) {
                        return R.drawable.im_file_type_default;
                    }
                    return R.drawable.im_file_type_word;
                case 110834:
                    if (!lowerCase.equals("pdf")) {
                        return R.drawable.im_file_type_default;
                    }
                    return R.drawable.im_file_type_pdf;
                case 111220:
                    if (!lowerCase.equals("ppt")) {
                        return R.drawable.im_file_type_default;
                    }
                    return R.drawable.im_file_type_ppt;
                case 115312:
                    if (!lowerCase.equals("txt")) {
                        return R.drawable.im_file_type_default;
                    }
                    return R.drawable.im_file_type_txt;
                case 118783:
                    if (!lowerCase.equals("xls")) {
                        return R.drawable.im_file_type_default;
                    }
                    return R.drawable.im_file_type_excel;
                case 3088960:
                    if (!lowerCase.equals("docx")) {
                        return R.drawable.im_file_type_default;
                    }
                    return R.drawable.im_file_type_word;
                case 3447940:
                    if (!lowerCase.equals("pptx")) {
                        return R.drawable.im_file_type_default;
                    }
                    return R.drawable.im_file_type_ppt;
                case 3682393:
                    if (!lowerCase.equals("xlsx")) {
                        return R.drawable.im_file_type_default;
                    }
                    return R.drawable.im_file_type_excel;
                default:
                    return R.drawable.im_file_type_default;
            }
        }
        return R.drawable.im_file_type_default;
    }

    public static final String LIZ(int i, long j) {
        boolean z;
        double d = j;
        double d2 = (i / 100) * d;
        if (0 <= j && j < 1024) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJII(d2));
            sb.append(" / ");
            sb.append(LJII(d));
            sb.append(" B");
            return StringBuilderCache.release(sb);
        }
        if (1024 <= j && j < Config.DEFAULT_MAX_FILE_LENGTH) {
            StringBuilder sb2 = StringBuilderCache.get();
            double d3 = 1024L;
            sb2.append(LJII(d2 / d3));
            sb2.append(" / ");
            sb2.append(LJII(d / d3));
            sb2.append(" KB");
            return StringBuilderCache.release(sb2);
        }
        if (Config.DEFAULT_MAX_FILE_LENGTH <= j && j < 1073741824) {
            StringBuilder sb3 = StringBuilderCache.get();
            double d4 = Config.DEFAULT_MAX_FILE_LENGTH;
            sb3.append(LJII(d2 / d4));
            sb3.append(" / ");
            sb3.append(LJII(d / d4));
            sb3.append(" MB");
            return StringBuilderCache.release(sb3);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        double d5 = 1073741824L;
        sb4.append(LJII(d2 / d5));
        sb4.append(" / ");
        sb4.append(LJII(d / d5));
        sb4.append(" GB");
        return StringBuilderCache.release(sb4);
    }

    public static final String LJ(FileContent fileContent, long j, boolean z) {
        long jCoerceAtLeast;
        String string;
        if (z) {
            String string2 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113fc7);
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        if (fileContent != null) {
            jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(fileContent.getFileSize(), 0L);
        } else {
            jCoerceAtLeast = 0;
        }
        String strLIZLLL = LIZLLL(jCoerceAtLeast);
        long jCurrentTimeMillis = j - (System.currentTimeMillis() + C1745330vPU.LIZ().LIZ());
        if (j != 0 && jCurrentTimeMillis < 604800000) {
            string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113fc6, Long.valueOf(RangesKt___RangesKt.coerceAtLeast(MathKt__MathJVMKt.roundToLong(jCurrentTimeMillis / 86400000), 1L)));
        } else {
            string = "";
        }
        Intrinsics.checkNotNull(string);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZLLL);
        sb.append(string);
        return StringBuilderCache.release(sb);
    }
}
