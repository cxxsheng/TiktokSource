package X;

import android.text.InputFilter;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.widget.TextView;
import com.bytedance.dux.utils.EmojiLoadCallbackImpl;
import com.bytedance.dux.utils.ReplaceStrategy;
import com.ss.android.ugc.aweme.emoji.systememoji.SystemEmojiResManager;
import com.ss.android.ugc.aweme.emoji.view.EmojiSpan;
import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.0vLy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1743150vLy {
    public static final Set<Character> LIZ = new HashSet();

    public static boolean LIZJ(long j, char c) {
        if (c < 55356 || c > 55358) {
            return j != 0 && ((-4294967296L) & j) == 0 && (j & EnvExperiment.INTERVAL_MASK) == 55356 && c >= 56806 && c <= 56831;
        }
        return true;
    }

    static {
        char[] cArr = {169, 174, 8252, 8265, 8482, 8505, 8596, 8597, 8598, 8599, 8600, 8601, 8617, 8618, 8986, 8987, 9000, 9167, 9193, 9194, 9195, 9196, 9197, 9198, 9199, 9200, 9201, 9202, 9203, 9208, 9209, 9210, 9410, 9642, 9643, 9654, 9664, 9723, 9724, 9725, 9726, 9728, 9729, 9730, 9731, 9732, 9742, 9745, 9748, 9749, 9752, 9757, 9760, 9762, 9763, 9766, 9770, 9774, 9775, 9784, 9785, 9786, 9792, 9794, 9800, 9801, 9802, 9803, 9804, 9805, 9806, 9807, 9808, 9809, 9810, 9811, 9823, 9824, 9827, 9829, 9830, 9832, 9851, 9854, 9855, 9874, 9875, 9876, 9877, 9878, 9879, 9881, 9883, 9884, 9888, 9889, 9895, 9898, 9899, 9904, 9905, 9917, 9918, 9924, 9925, 9928, 9934, 9935, 9937, 9939, 9940, 9961, 9962, 9968, 9969, 9970, 9971, 9972, 9973, 9975, 9976, 9977, 9978, 9981, 9986, 9989, 9992, 9993, 9994, 9995, 9996, 9997, 9999, 10002, 10004, 10006, 10013, 10017, 10024, 10035, 10036, 10052, 10055, 10060, 10062, 10067, 10068, 10069, 10071, 10083, 10084, 10133, 10134, 10135, 10145, 10160, 10175, 10548, 10549, 11013, 11014, 11015, 11035, 11036, 11088, 11093, 12336, 12349, 12951, 12953};
        int i = 0;
        do {
            ((HashSet) LIZ).add(Character.valueOf(cArr[i]));
            i++;
        } while (i < 170);
    }

    public static boolean LIZIZ(long j, char c) {
        if (j <= 0 || (61440 & c) != 53248) {
            if (!((HashSet) LIZ).contains(Character.valueOf(c))) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean LIZLLL(StringBuilder sb, char c) {
        if (sb.length() < 2 || sb.charAt(0) != 55356 || sb.charAt(1) != 57332 || c != 56128) {
            return false;
        }
        return true;
    }

    public static CharSequence LJFF(TextView textView, CharSequence charSequence) {
        if (textView != null && charSequence != null && charSequence.length() > 0) {
            SystemEmojiResManager systemEmojiResManager = SystemEmojiResManager.LJ;
            if (!systemEmojiResManager.LIZLLL) {
                systemEmojiResManager.LIZJ.add(new EmojiLoadCallbackImpl(textView, (InputFilter) null, false));
                return charSequence;
            }
            return LJ(textView.getContext(), charSequence, C404880FnP.LIZJ, ReplaceStrategy.SYSTEM_EMOJI, textView);
        }
        return charSequence;
    }

    public static C0FPE LIZ(CharSequence charSequence, int i, boolean z) {
        if (!z && !(charSequence instanceof Spannable)) {
            if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, i + 1, EmojiSpan.class) <= i) {
                return new C0FPE(charSequence);
            }
            return new C0FPE((Spannable) new SpannableString(charSequence));
        }
        return new C0FPE((Spannable) charSequence);
    }

    /* JADX WARN: Code restructure failed: missing block: B:168:0x0271, code lost:
    
        com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZJ("parseSystemEmoji lineHeight <= 0");
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x018d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01aa A[Catch: Exception -> 0x0279, all -> 0x027d, TRY_ENTER, TRY_LEAVE, TryCatch #6 {Exception -> 0x0279, blocks: (B:21:0x007b, B:26:0x0089, B:42:0x00ad, B:45:0x00bb, B:51:0x00cd, B:54:0x00db, B:56:0x00e1, B:61:0x00f0, B:63:0x00f4, B:72:0x0112, B:73:0x011c, B:75:0x0122, B:77:0x0128, B:78:0x012f, B:80:0x0137, B:81:0x013e, B:83:0x0148, B:85:0x0151, B:89:0x0158, B:91:0x015c, B:93:0x0164, B:98:0x016f, B:104:0x0183, B:103:0x0180, B:111:0x0193, B:119:0x01aa, B:126:0x01c6, B:128:0x01d2, B:130:0x01e4, B:115:0x019b), top: B:208:0x007b }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01bb A[Catch: all -> 0x027d, Exception -> 0x027f, TryCatch #0 {Exception -> 0x027f, blocks: (B:117:0x019f, B:120:0x01ae, B:122:0x01bb), top: B:197:0x019f }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0261 A[Catch: Exception -> 0x027b, all -> 0x02c4, TryCatch #4 {all -> 0x02c4, blocks: (B:180:0x0282, B:163:0x0269, B:132:0x01ea, B:134:0x01f2, B:136:0x01fe, B:139:0x0206, B:141:0x020c, B:144:0x0213, B:143:0x0210, B:148:0x021c, B:168:0x0271, B:152:0x0225, B:154:0x022f, B:156:0x0242, B:159:0x0255, B:162:0x0261, B:181:0x02a0, B:186:0x02b8), top: B:205:0x01ea }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02b8 A[Catch: all -> 0x02c4, TRY_ENTER, TryCatch #4 {all -> 0x02c4, blocks: (B:180:0x0282, B:163:0x0269, B:132:0x01ea, B:134:0x01f2, B:136:0x01fe, B:139:0x0206, B:141:0x020c, B:144:0x0213, B:143:0x0210, B:148:0x021c, B:168:0x0271, B:152:0x0225, B:154:0x022f, B:156:0x0242, B:159:0x0255, B:162:0x0261, B:181:0x02a0, B:186:0x02b8), top: B:205:0x01ea }] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0269 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.CharSequence LJ(android.content.Context r35, java.lang.CharSequence r36, int r37, com.bytedance.dux.utils.ReplaceStrategy r38, android.widget.TextView r39) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 718
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1743150vLy.LJ(android.content.Context, java.lang.CharSequence, int, com.bytedance.dux.utils.ReplaceStrategy, android.widget.TextView):java.lang.CharSequence");
    }
}
