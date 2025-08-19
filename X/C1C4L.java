package X;

import android.content.Context;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.minigame.merge.miniapp.net.cookie.MiniAppCookieJar;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1C4L, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C4L {
    @JvmStatic
    public static MiniAppCookieJar LIZIZ(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        String appId = appContext.getAppInfo().getAppId();
        if (appId == null) {
            return null;
        }
        return LIZ(appContext.getApplicationContext(), appId);
    }

    @JvmStatic
    public static MiniAppCookieJar LIZ(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        ConcurrentHashMap<String, MiniAppCookieJar> concurrentHashMap = MiniAppCookieJar.LIZIZ;
        MiniAppCookieJar miniAppCookieJar = concurrentHashMap.get(appId);
        if (miniAppCookieJar != null) {
            return miniAppCookieJar;
        }
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        MiniAppCookieJar miniAppCookieJar2 = new MiniAppCookieJar(applicationContext, appId);
        MiniAppCookieJar miniAppCookieJarPutIfAbsent = concurrentHashMap.putIfAbsent(appId, miniAppCookieJar2);
        if (miniAppCookieJarPutIfAbsent != null) {
            return miniAppCookieJarPutIfAbsent;
        }
        return miniAppCookieJar2;
    }
}
