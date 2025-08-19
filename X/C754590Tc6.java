package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Tc6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C754590Tc6 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[VideoQualityCheckUtils:isMultiVideo] resolution: ");
        sb.append(str);
        StringBuilderCache.release(sb);
        C756600TfL.LIZIZ();
        if (str == null) {
            return false;
        }
        return StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP, false, 2, (Object) null);
    }

    public static C754700TcH LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[VideoQualityCheckUtils:convertResolution] resolution: ");
        sb.append(str);
        StringBuilderCache.release(sb);
        C756600TfL.LIZIZ();
        if (str == null) {
            return null;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"*"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() != 2) {
            return null;
        }
        try {
            return new C754700TcH(Integer.parseInt((String) listSplit$default.get(0)), Integer.parseInt((String) listSplit$default.get(1)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.pu.vid171", "con1res10", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static boolean LIZJ(C754700TcH requiredSize, C754700TcH realSize) {
        Intrinsics.checkNotNullParameter(requiredSize, "requiredSize");
        Intrinsics.checkNotNullParameter(realSize, "realSize");
        int iMax = Math.max(requiredSize.LIZIZ, requiredSize.LIZ);
        int iMin = Math.min(requiredSize.LIZIZ, requiredSize.LIZ);
        int iMax2 = Math.max(realSize.LIZIZ, realSize.LIZ);
        int iMin2 = Math.min(realSize.LIZIZ, realSize.LIZ);
        if (Math.abs(iMax - iMax2) > 10 || Math.abs(iMin - iMin2) > 10) {
            return true;
        }
        return false;
    }
}
