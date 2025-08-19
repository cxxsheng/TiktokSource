package X;

import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.0JSI, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JSI {
    @JvmStatic
    public static Integer LIZ(String str) {
        boolean z;
        Object objCreateFailure;
        Object obj = null;
        if (str == null) {
            return null;
        }
        Regex regex = new Regex("^rgb\\(( *\\d{1,3} *,){2} *\\d{1,3} *\\)");
        Regex regex2 = new Regex("^rgba\\(( *\\d{1,3} *,){3} *[01](\\.\\d+)? *\\)");
        if (!regex.matches(str) && !regex2.matches(str)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            try {
                objCreateFailure = Integer.valueOf(UIUtils.parseColor(str));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.mod.pl.newplayer.mas.customtag.SearchCustomLabel2$Companion", "web2android", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            return (Integer) obj;
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder("#");
        if (length != 7 || str.charAt(0) != '#') {
            if (length == 9 && str.charAt(0) == '#') {
                String strSubstring = str.substring(7, 9);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb.append(strSubstring);
                String strSubstring2 = str.substring(1, 7);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                sb.append(strSubstring2);
                str = sb.toString();
            } else if ((length == 4 || length == 5) && str.charAt(0) == '#') {
                if (length == 5) {
                    sb.append(str.charAt(4));
                    sb.append(str.charAt(4));
                }
                sb.append(str.charAt(1));
                sb.append(str.charAt(1));
                sb.append(str.charAt(2));
                sb.append(str.charAt(2));
                sb.append(str.charAt(3));
                sb.append(str.charAt(3));
                str = sb.toString();
            } else {
                str = null;
            }
        }
        if (str == null) {
            return null;
        }
        return Integer.valueOf(C888870YnC.LIZJ(str));
    }
}
