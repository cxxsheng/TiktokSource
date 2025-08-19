package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.widget.template.AppWidgetKey;
import com.bytedance.widget.template.BaseAppWidgetAction;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I3A, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I3A {
    public static final C0I3A LIZ = new C0I3A();
    public static final Map<String, String> LIZIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strName = AppWidgetKey.DESKTOP_ICON_SHOPPING.name();
        String name = C0I3B.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "ShoppingIconWidgetProvider::class.java.name");
        linkedHashMap.put(strName, name);
        LIZIZ = linkedHashMap;
    }

    public static BaseAppWidgetAction LIZ(AppWidgetKey key) {
        Object objNewInstance;
        C0I39 c0i39;
        Intrinsics.checkNotNullParameter(key, "key");
        Class clsLIZJ = LIZJ(key);
        if (clsLIZJ == null) {
            objNewInstance = null;
        } else {
            objNewInstance = clsLIZJ.newInstance();
        }
        if (!(objNewInstance instanceof C0I39) || (c0i39 = (C0I39) objNewInstance) == null) {
            return null;
        }
        return c0i39.LIZIZ();
    }

    public static AppWidgetKey LIZIZ(C0I39 provider) {
        Object next;
        Object key;
        Intrinsics.checkNotNullParameter(provider, "provider");
        String name = provider.getClass().getName();
        Iterator it = ((LinkedHashMap) LIZIZ).entrySet().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((Map.Entry) next).getValue(), name)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry == null || (key = entry.getKey()) == null) {
            return null;
        }
        AppWidgetKey.Companion.getClass();
        AppWidgetKey appWidgetKey = AppWidgetKey.DESKTOP_ICON_SHOPPING;
        if (!Intrinsics.areEqual(key, appWidgetKey.name())) {
            return null;
        }
        return appWidgetKey;
    }

    public static Class LIZJ(AppWidgetKey key) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(key, "key");
        String str = (String) ((LinkedHashMap) LIZIZ).get(key.name());
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = null;
        try {
            key.getValue();
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.w.tem.AppWidgetMappingsUtil", "getProviderClassByKey", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            key.getValue();
            thM1869exceptionOrNullimpl.getMessage();
        }
        return clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
    }
}
