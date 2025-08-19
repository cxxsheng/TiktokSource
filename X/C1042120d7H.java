package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.log.ReportTool;
import com.ss.android.ugc.aweme.log.ReportType;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.0d7H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1042120d7H {
    public static final Set<Integer> LIZ = SetsKt__SetsKt.setOf((Object[]) new Integer[]{0, 4, 12, 29, 30, 31, 32, 33, 34, 51, 52, 53, 54, 55, 56, 58, 59, 61, 66, 67, 105, 107, 109, 110, 118, Integer.valueOf(NitaOptAB.OPEN_ALL), 128});

    public static int LIZJ(Comment comment) {
        List<TextExtraStruct> textExtra;
        int i = 0;
        if (comment != null && (textExtra = comment.getTextExtra()) != null && (!(textExtra instanceof Collection) || !textExtra.isEmpty())) {
            Iterator<T> it = textExtra.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((TextExtraStruct) it.next()).getType() == 18 && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i;
    }

    public static int LIZIZ(String timeString, String errorMsg) throws NumberFormatException {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(timeString, "timeString");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        List<String> listSplit = new Regex("[:：]").split(timeString, 0);
        try {
            int size = listSplit.size();
            if (size != 2) {
                if (size != 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("TimeCommentSpan: getTime false, timeString=");
                    sb.append(timeString);
                    sb.append(", times=");
                    sb.append(listSplit);
                    C1053000dOp.LJ(StringBuilderCache.release(sb));
                    return -1;
                }
                i = (Integer.parseInt(listSplit.get(0)) * 3600) + (Integer.parseInt(listSplit.get(1)) * 60);
                i2 = Integer.parseInt(listSplit.get(2));
            } else {
                i = Integer.parseInt(listSplit.get(0)) * 60;
                i2 = Integer.parseInt(listSplit.get(1));
            }
            return i + i2;
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.uti.tim12", "gtiinsec2", "java/lang/NumberFormatException", ProfileManager.VERSION);
            C1046610dEW c1046610dEW = new C1046610dEW("TimeCommentSpan: parse time error", null);
            c1046610dEW.LIZ.put("timeString", timeString);
            c1046610dEW.LIZ.put("errorMsg", errorMsg);
            c1046610dEW.LIZJ(ReportTool.CUSTOM_EXCEPTION);
            C1064290dh2 c1064290dh2 = C1064340dh7.LIZIZ;
            ReportType reportType = ReportType.NORMAL;
            c1064290dh2.getClass();
            C1064290dh2.LIZLLL("commentlogtime_span_check_string_error", c1046610dEW, reportType);
            return 0;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com4.uti.tim12", "gtiinsec2", "java/lang/Exception", ProfileManager.VERSION);
            C1046610dEW c1046610dEW2 = new C1046610dEW("TimeCommentSpan: unknown error", null);
            c1046610dEW2.LIZ.put("timeString", timeString);
            c1046610dEW2.LIZ.put("errorMsg", errorMsg);
            c1046610dEW2.LIZJ(ReportTool.CUSTOM_EXCEPTION);
            C1064290dh2 c1064290dh22 = C1064340dh7.LIZIZ;
            ReportType reportType2 = ReportType.NORMAL;
            c1064290dh22.getClass();
            C1064290dh2.LIZLLL("commentlogtime_span_check_string_error", c1046610dEW2, reportType2);
            return 0;
        }
    }

    public static boolean LIZ(Integer num, String timeString, String errorMsg) {
        Intrinsics.checkNotNullParameter(timeString, "timeString");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        int iLIZIZ = LIZIZ(timeString, errorMsg) * 1000;
        if (num != null && iLIZIZ > 0 && iLIZIZ < num.intValue()) {
            return true;
        }
        return false;
    }
}
