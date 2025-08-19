package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01YA, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01YA {
    public static final String LIZ(String str) {
        String str2;
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.pre1.aw.awe73", "gsplawid", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) Constants.COLON_SEPARATOR, false, 2, (Object) null)) {
            str2 = (String) StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null).get(0);
        } else {
            str2 = str;
        }
        IMLog.i(O.C("getSplitAwemeId origin id ", str, ",splitAid ", str2));
        return str2;
    }
}
