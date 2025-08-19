package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.news.common.settings.api.annotation.ITypeConverter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0W9q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C822870W9q implements ITypeConverter<C822880W9r> {
    @Override // com.bytedance.news.common.settings.api.annotation.ITypeConverter
    public final String from(C822880W9r c822880W9r) {
        return String.valueOf(c822880W9r);
    }

    @Override // com.bytedance.news.common.settings.api.annotation.ITypeConverter
    public final /* bridge */ /* synthetic */ C822880W9r to(String str) {
        return LIZ(str);
    }

    public static C822880W9r LIZ(String str) {
        if (str != null && str.length() != 0) {
            try {
                return new C822880W9r(new JSONObject(str));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.int1.pre4.con23.pre142", "t", "org/json/JSONException", ProfileManager.VERSION);
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PredefineConfigConverter error:");
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                sb.append(message);
                hybridLogger.e("XPredefine", StringBuilderCache.release(sb), null, null);
                return null;
            }
        }
        return null;
    }
}
