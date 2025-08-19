package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.live.settings.LiveSDKSettingResponse;
import kotlin.Lazy;

/* renamed from: X.0jhD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1295040jhD {
    public static volatile C1295040jhD LIZ;

    public final boolean LIZIZ(LiveSDKSettingResponse liveSDKSettingResponse) {
        JsonObject jsonObject;
        if (liveSDKSettingResponse != null && liveSDKSettingResponse.status_code == 0 && (jsonObject = liveSDKSettingResponse.a) != null) {
            C14OE.LIZIZ(AppContextManager.INSTANCE.getApplicationContext(), jsonObject);
            return true;
        }
        return false;
    }

    public final <T> T LIZ(String str, T t2) {
        Lazy lazy = ServiceCache.LIZ;
        if (ServiceCache.LIZIZ(InterfaceC925600a5L.class) != null) {
            return (T) ((InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class)).getLiveSettingValue(str, t2);
        }
        return t2;
    }
}
