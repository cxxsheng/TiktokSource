package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0FqE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C406630FqE {
    public static final String LIZ(int i, String animationJson, String str) {
        Intrinsics.checkNotNullParameter(animationJson, "animationJson");
        if (TextUtils.isEmpty(str)) {
            return animationJson;
        }
        try {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONArray(str).optJSONObject(i));
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.ut.sha97", "ganij", "java/lang/Exception", ProfileManager.VERSION);
            return animationJson;
        }
    }
}
