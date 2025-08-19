package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.user.engagement.UserEngagement$updateSettings$2;
import com.bytedance.user.engagement.service.HwSearchService;
import com.bytedance.user.engagement.service.SysSuggestionService;
import com.bytedance.user.engagement.service.WidgetService;
import com.bytedance.user.engagement.service.p016default.DefaultHwSearchServiceImpl;
import com.bytedance.user.engagement.service.p016default.DefaultSysSuggestionServiceImpl;
import com.bytedance.user.engagement.service.p016default.DefaultWidgetService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;

/* renamed from: X.0HzH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463200HzH {
    public static HwSearchService LIZIZ;
    public static WidgetService LIZJ;
    public static SysSuggestionService LIZLLL;
    public static final C463200HzH LIZ = new C463200HzH();
    public static final AtomicBoolean LJ = new AtomicBoolean(false);

    public static WidgetService LIZJ() {
        if (LIZJ == null) {
            try {
                Object obj = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.user.engagement.widget.WidgetServiceImpl").getDeclaredField("INSTANCE").get(null);
                if (obj != null) {
                    LIZJ = (WidgetService) obj;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.user.engagement.service.WidgetService");
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.us.eng1.UserEngagement", "getWidgetService", "java/lang/Throwable", ProfileManager.VERSION);
                C463080Hz5.LIZJ("UserEngagement", "Error when getXiaoyiService ", th);
            }
        }
        if (LIZJ == null) {
            C463080Hz5.LJ("UserEngagement", "use default XiaoyiService");
            LIZJ = DefaultWidgetService.INSTANCE;
        }
        WidgetService widgetService = LIZJ;
        if (widgetService != null) {
            return widgetService;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.user.engagement.service.WidgetService");
    }

    public final synchronized SysSuggestionService LIZIZ() {
        SysSuggestionService sysSuggestionService;
        if (LIZLLL == null) {
            try {
                Object obj = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.user.engagement.sys.suggestion.SysSuggestionServiceImpl").getDeclaredField("INSTANCE").get(null);
                if (obj != null) {
                    LIZLLL = (SysSuggestionService) obj;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.user.engagement.service.SysSuggestionService");
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.us.eng1.UserEngagement", "getSysSuggestionService", "java/lang/Throwable", ProfileManager.VERSION);
                C463080Hz5.LIZJ("UserEngagement", "Error when getSysSuggestionService ", th);
            }
        }
        if (LIZLLL == null) {
            C463080Hz5.LJ("UserEngagement", "use default SysSuggestionService");
            LIZLLL = DefaultSysSuggestionServiceImpl.INSTANCE;
        }
        sysSuggestionService = LIZLLL;
        if (sysSuggestionService == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.user.engagement.service.SysSuggestionService");
        }
        return sysSuggestionService;
    }

    public final void LIZLLL(C463210HzI configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        C463080Hz5.LIZ("UserEngagement", "on UserEngagement init");
        C463110Hz8.LIZIZ = configuration;
        C463110Hz8.LJII = new C455940HnZ(configuration.LJI);
        new C463190HzG(configuration.LJFF);
        C463080Hz5.LIZ = configuration.LIZJ;
        C463080Hz5.LIZIZ = configuration.LIZLLL;
        LIZ(this).init();
        LIZIZ().init();
        LJ.set(true);
    }

    public static HwSearchService LIZ(C463200HzH c463200HzH) {
        HwSearchService hwSearchService;
        synchronized (c463200HzH) {
            if (LIZIZ == null) {
                try {
                    Object obj = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.user.engagement.hw.search.donate.HwSearchServiceImpl").getDeclaredField("INSTANCE").get(null);
                    if (obj != null) {
                        LIZIZ = (HwSearchService) obj;
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.user.engagement.service.HwSearchService");
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.us.eng1.UserEngagement", "getHwSearchService", "java/lang/Throwable", ProfileManager.VERSION);
                    C463080Hz5.LIZJ("UserEngagement", "Error when getXiaoyiService ", th);
                }
            }
            if (LIZIZ == null) {
                C463080Hz5.LJ("UserEngagement", "use default HwSearchService");
                LIZIZ = DefaultHwSearchServiceImpl.INSTANCE;
            }
            hwSearchService = LIZIZ;
            if (hwSearchService == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.user.engagement.service.HwSearchService");
            }
        }
        return hwSearchService;
    }

    public static void LJ(Context context, JSONObject settings) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(settings, "settings");
        C463110Hz8.LJ(context);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new UserEngagement$updateSettings$2(settings, null), 2, null);
    }
}
