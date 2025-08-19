package X;

import android.text.TextUtils;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonParseException;

/* renamed from: X.02Tx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C637402Tx {
    public static String LIZIZ(Object obj) {
        if (obj == null) {
            return "";
        }
        try {
            return GsonHelper.get().toJson(obj);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev.im.ut.JsonUtil", "tjsonstr", "java/lang/Throwable", ProfileManager.VERSION);
            throw new JsonParseException(th);
        }
    }

    public static <T> T LIZ(String str, Class<T> cls) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return (T) GsonHelper.get().fromJson(str, (Class) cls);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev.im.ut.JsonUtil", "parseObject", "java/lang/Throwable", ProfileManager.VERSION);
            throw new JsonParseException(th);
        }
    }
}
