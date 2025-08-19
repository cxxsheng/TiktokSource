package X;

import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.01tX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C519601tX {
    public static final void LIZ(String str, String str2, String str3, List list) {
        if (StringUtilsKt.isNonNullOrEmpty(str) && str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
            try {
                String strOptString = new JSONObject(str).optString(str2);
                if (StringUtilsKt.isNonNullOrEmpty(strOptString) && !Intrinsics.areEqual(strOptString, "null")) {
                    ((ArrayList) list).add(str3);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.un.par.gui7", "atyifvaljstr", "java/lang/Exception", ProfileManager.VERSION);
                Log.d("GuideTypeParser", "Parse Json Fail");
            }
        }
    }
}
