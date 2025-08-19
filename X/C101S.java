package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.excitingvideo.utils.GsonUtil;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* renamed from: X.101S, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C101S {
    @JvmStatic
    public static List LIZ(String str) {
        if (str == null) {
            return null;
        }
        try {
            return (List) GsonUtil.INSTANCE.getGson().fromJson(str, new TypeToken<List<C02I3>>() { // from class: X.101R
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.mo.OpenUrlInfo$Companion", "fromOpenUrlsJson", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
