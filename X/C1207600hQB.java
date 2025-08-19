package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hQB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1207600hQB {
    public static Object LIZIZ(String str, Class cls) {
        return LIZ(C898070Z4w.LIZ, str, cls);
    }

    public static Object LIZJ(String str, Class classOfT) throws Exception {
        Gson gsonInstance = C898070Z4w.LIZ;
        Intrinsics.checkNotNullParameter(classOfT, "classOfT");
        Intrinsics.checkNotNullParameter(gsonInstance, "gsonInstance");
        try {
            return gsonInstance.fromJson(str, classOfT);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.ut.JsonUtilsKt", "safeParseJsonWithThrow", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy = SearchTool.LIZ;
            SearchTool.LJIIL("SearchCommonCustomCrash", e);
            Lazy lazy2 = SearchTool.LIZ;
            if (!SearchTool.LJIIJJI()) {
                return null;
            }
            throw e;
        }
    }

    public static final Object LIZ(Gson gsonInstance, String str, Class classOfT) {
        Intrinsics.checkNotNullParameter(classOfT, "classOfT");
        Intrinsics.checkNotNullParameter(gsonInstance, "gsonInstance");
        try {
            return gsonInstance.fromJson(str, classOfT);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.ut.JsonUtilsKt", "safeParseJson", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy = SearchTool.LIZ;
            SearchTool.LIZLLL(e);
            Lazy lazy2 = SearchTool.LIZ;
            SearchTool.LJIIL("SearchCommonCustomCrash", e);
            return null;
        }
    }
}
