package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.security.settings.SFWEnable;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.sfw.SFWManager;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import java.io.File;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS153S1200000_25;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0iBx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1237220iBx implements InterfaceC1237230iBy {
    public static final C1237220iBx LIZ = new C1237220iBx();
    public static boolean LIZIZ;

    public final void LIZLLL(Map map) {
        if (!LIZIZ || !SFWEnable.LIZ()) {
            return;
        }
        LIZ("sec", "app_jump", null, new ALambdaS832S0100000_1(map, 70));
    }

    @Override // X.InterfaceC1237230iBy
    public final void init(Context context) {
        File file;
        long jLongValue;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!SFWEnable.LIZ()) {
            return;
        }
        C1233800i6R c1233800i6R = SFWManager.LIZ;
        C1532150pre c1532150pre = C1532150pre.LJ;
        String strLIZ = c1532150pre.LIZ();
        String channelPath = GeckoUtils.getChannelPath("offlineX", strLIZ, "sfw_strategies");
        if (channelPath != null) {
            file = new File(channelPath, "sfw_strategies.json");
        } else {
            file = null;
        }
        Long latestChannelVersion = GeckoUtils.getLatestChannelVersion("offlineX", strLIZ, "sfw_strategies");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init with gecko version: ");
        sb.append(latestChannelVersion);
        C1235250i8m.LIZIZ("SFWEntry", StringBuilderCache.release(sb));
        Long latestChannelVersion2 = GeckoUtils.getLatestChannelVersion("offlineX", c1532150pre.LIZ(), "sfw_strategies");
        if (latestChannelVersion2 != null) {
            jLongValue = latestChannelVersion2.longValue();
        } else {
            jLongValue = -1;
        }
        SFWManager.LJ(context, new C1233800i6R(file, jLongValue));
        LIZIZ = true;
    }

    public final void LIZJ(String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (!LIZIZ || !SFWEnable.LIZ()) {
            return;
        }
        try {
            SFWManager.LIZIZ(eventName, jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.sec.sf.sfw", "calofl", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LIZIZ(Uri uri, String state, BulletContext bulletContext) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (!LIZIZ || !SFWEnable.LIZ()) {
            return;
        }
        LIZ("container", "bullet_state", state, new ALambdaS153S1200000_25(uri, state, bulletContext, 0));
    }

    public static void LIZ(String str, String str2, String str3, Function0 function0) {
        Object objCreateFailure;
        try {
            C1233800i6R c1233800i6R = SFWManager.LIZ;
            try {
                objCreateFailure = (Map) function0.invoke();
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.sec.sf.sfw", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Map mapEmptyMap = (Map) objCreateFailure;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            SFWManager.LIZ(str, str2, str3, mapEmptyMap);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.sec.sf.sfw", "cal", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
