package X;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.logger.CommentLoggerBuilder;
import com.ss.android.ugc.aweme.comment.logger.LoggerLevel;
import com.ss.android.ugc.aweme.comment.settings.CommentLoggerEngineSetting;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Deprecated;
import kotlin.jvm.JvmStatic;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated(message = "不再使用，请使用 CommentLogger")
/* renamed from: X.0dOp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1053000dOp {
    public static final C1053000dOp LIZ = new C1053000dOp();

    @JvmStatic
    public static final void LJ(String str) {
        LIZ.getClass();
        LIZLLL(3, str);
    }

    @JvmStatic
    public static final void LJFF(String str) {
        LIZ.getClass();
        LIZLLL(6, str);
    }

    @JvmStatic
    public static final void LJI(String str) {
        LIZ.getClass();
        LIZLLL(4, str);
    }

    @JvmStatic
    public static final void LJII(String str) {
        LIZ.getClass();
        LIZLLL(4, str);
    }

    @JvmStatic
    public static final String LIZJ(Activity activity) {
        if (activity != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("activity is ");
            sb.append(activity);
            sb.append(' ');
            sb.append(activity.hashCode());
            sb.append(" isFinishing ");
            sb.append(activity.isFinishing());
            sb.append(" isDestroyed ");
            sb.append(activity.isDestroyed());
            String strRelease = StringBuilderCache.release(sb);
            if (strRelease != null) {
                return strRelease;
            }
        }
        return "activityInfo is null";
    }

    @JvmStatic
    public static final JSONObject LIZIZ(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            jSONObject.put("enter_from", str);
        }
        if (str2 != null) {
            jSONObject.put("group_id", str2);
        }
        return jSONObject;
    }

    @JvmStatic
    public static final String LIZ(Fragment fragment, String str) {
        int iHashCode;
        if (fragment != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fragment is ");
            sb.append(fragment);
            sb.append(' ');
            sb.append(str);
            sb.append(" isAdded ");
            sb.append(fragment.isAdded());
            sb.append(" isDetached ");
            sb.append(fragment.isDetached());
            sb.append(" host ");
            sb.append(fragment.getActivity());
            sb.append(' ');
            FragmentActivity activity = fragment.getActivity();
            if (activity != null) {
                iHashCode = activity.hashCode();
            } else {
                iHashCode = 0;
            }
            sb.append(iHashCode);
            sb.append(' ');
            String strRelease = StringBuilderCache.release(sb);
            if (strRelease != null) {
                return strRelease;
            }
        }
        return "fragment is null";
    }

    public static void LIZLLL(int i, String str) {
        CommentLoggerBuilder commentLoggerBuilderLIZIZ;
        if (str == null) {
            return;
        }
        CommentLoggerEngineSetting.LIZ.getClass();
        if (((Number) CommentLoggerEngineSetting.LIZIZ.getValue()).intValue() == 1) {
            if (i != 3 && i != 4) {
                if (i != 5) {
                    if (i == 6) {
                        commentLoggerBuilderLIZIZ = C1053070dOw.LIZ(str);
                    } else {
                        return;
                    }
                } else {
                    commentLoggerBuilderLIZIZ = new CommentLoggerBuilder(str, LoggerLevel.WARN);
                    commentLoggerBuilderLIZIZ.LIZLLL();
                    return;
                }
            } else {
                commentLoggerBuilderLIZIZ = C1053070dOw.LIZIZ(str);
            }
            if (commentLoggerBuilderLIZIZ == null) {
                return;
            }
            commentLoggerBuilderLIZIZ.LIZLLL();
            return;
        }
        CrashlyticsWrapper.log(i, "commentlog", str);
    }
}
