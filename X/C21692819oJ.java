package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.link.settings.TokePrefixBean;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19oJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21692819oJ {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(String str) {
        if (str != null && SettingsManager.getInstance().getBooleanValue("enable_publish_video_joint_random_prefix", true)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(new SecureRandom().nextInt(10));
            sb.append(":/");
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    public static String LIZJ(int i) {
        boolean z;
        C21692919oK.LIZ.getClass();
        TokePrefixBean tokePrefixBean = C21692919oK.LIZJ;
        if (tokePrefixBean != null) {
            Intrinsics.checkNotNull(tokePrefixBean, "null cannot be cast to non-null type com.ss.android.ugc.aweme.link.settings.TokePrefixBean");
        } else {
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                TokePrefixBean tokePrefixBean2 = C21692919oK.LIZIZ;
                tokePrefixBean = (TokePrefixBean) settingsManager.getValueSafely("share_reflow_link_pasteboard_pattern_config", TokePrefixBean.class, tokePrefixBean2);
                if (tokePrefixBean == null) {
                    tokePrefixBean = tokePrefixBean2;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lin.set1.new92", "gva", "java/lang/Exception", ProfileManager.VERSION);
                tokePrefixBean = C21692919oK.LIZIZ;
            }
            C21692919oK.LIZJ = tokePrefixBean;
            Intrinsics.checkNotNull(tokePrefixBean, "null cannot be cast to non-null type com.ss.android.ugc.aweme.link.settings.TokePrefixBean");
        }
        StringBuffer stringBuffer = new StringBuffer();
        List<Integer> targetTypes = tokePrefixBean.getTargetTypes();
        if (targetTypes != null && targetTypes.contains(Integer.valueOf(i))) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            stringBuffer.append(" ");
            if (tokePrefixBean.getMoney() == 1) {
                int iNextInt = new SecureRandom().nextInt(9);
                stringBuffer.append("$");
                stringBuffer.append(String.valueOf(new Integer[]{1, 2, 3, 4, 5, 6, 7, 8, 9}[iNextInt].intValue()));
                stringBuffer.append(" ");
            }
            if (tokePrefixBean.getFlight() == 1) {
                Integer[] numArr = {0, 1, 2, 3, 4, 5, 7, 8, 9};
                int iNextInt2 = new SecureRandom().nextInt(9);
                int iNextInt3 = new SecureRandom().nextInt(9);
                int iNextInt4 = new SecureRandom().nextInt(9);
                int iNextInt5 = new SecureRandom().nextInt(9);
                stringBuffer.append("CA");
                stringBuffer.append(String.valueOf(numArr[iNextInt2].intValue()));
                stringBuffer.append(String.valueOf(numArr[iNextInt3].intValue()));
                stringBuffer.append(String.valueOf(numArr[iNextInt4].intValue()));
                stringBuffer.append(String.valueOf(numArr[iNextInt5].intValue()));
                stringBuffer.append(" ");
            }
            if (tokePrefixBean.getEmail() == 1) {
                Integer[] numArr2 = {0, 1, 2, 3, 4, 5, 7, 8, 9};
                int iNextInt6 = new SecureRandom().nextInt(9);
                int iNextInt7 = new SecureRandom().nextInt(9);
                stringBuffer.append(String.valueOf(numArr2[iNextInt6].intValue()));
                stringBuffer.append("@");
                stringBuffer.append(String.valueOf(numArr2[iNextInt7].intValue()));
                stringBuffer.append(".com ");
            }
            if (tokePrefixBean.getEvent() == 1) {
                String str = String.format(":%dpm", Arrays.copyOf(new Object[]{new Integer[]{0, 1, 2, 3, 4, 5, 7, 8, 9}[new SecureRandom().nextInt(9)]}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                stringBuffer.append(str);
            }
        }
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static String LIZ(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        C21693019oL.LIZ.getClass();
        int[] iArr = C21693019oL.LIZJ;
        if (iArr != null) {
            Intrinsics.checkNotNull(iArr, "null cannot be cast to non-null type kotlin.IntArray");
        } else {
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                int[] iArr2 = C21693019oL.LIZIZ;
                iArr = (int[]) settingsManager.getValueSafely("enable_link_token_joint_random_prefix_types", int[].class, iArr2);
                if (iArr == null) {
                    iArr = iArr2;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lin.set1.lin31", "gva", "java/lang/Exception", ProfileManager.VERSION);
                iArr = C21693019oL.LIZIZ;
            }
            C21693019oL.LIZJ = iArr;
            Intrinsics.checkNotNull(iArr, "null cannot be cast to non-null type kotlin.IntArray");
        }
        if (ArraysKt___ArraysKt.contains(iArr, i)) {
            int iNextInt = new SecureRandom().nextInt(9);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(new Integer[]{0, 1, 2, 3, 4, 5, 7, 8, 9}[iNextInt].intValue());
            sb.append("- ");
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return str;
    }
}
