package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01zx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C559401zx {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(Object obj) {
        try {
            String json = GsonUtil.toJson(obj);
            Intrinsics.checkNotNull(json);
            return json;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.com.ut.JsonUtil", "tj", "java/lang/Throwable", ProfileManager.VERSION);
            return "";
        }
    }

    public static Object LIZ(Class clazz, String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        try {
            return GsonUtil.getGson().fromJson(json, clazz);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.com.ut.JsonUtil", "fromJson$aweme_dsp_common_release", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
