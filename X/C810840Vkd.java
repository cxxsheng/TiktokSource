package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.utils.RelationLog;

/* renamed from: X.0Vkd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C810840Vkd {
    public static final void LIZIZ(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type=");
        sb.append(i);
        sb.append(", msg: ");
        sb.append(str);
        RelationLog.i("logRecUserListExit", StringBuilderCache.release(sb));
    }

    public static final int LIZ(JsonObject jsonObject, String str, int i) {
        try {
            JsonElement jsonElement = jsonObject.get(str);
            if (jsonElement != null) {
                i = jsonElement.getAsInt();
                return i;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rec7.co.mo.rec151", "gint3saf1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return i;
    }
}
