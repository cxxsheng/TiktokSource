package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.user.engagement.common.service.SettingsServiceImpl;
import com.bytedance.user.engagement.common.utils.GsonUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hyh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C462840Hyh {
    public static final C462840Hyh LIZ = new C462840Hyh();

    public final boolean LIZ() {
        try {
            SettingsServiceImpl settingsServiceImpl = SettingsServiceImpl.LIZ;
            int i = ((C0HCT) SettingsServiceImpl.LIZIZ.getValue()).getInt("widget_store_init_flag", 0);
            C463080Hz5.LIZ("WidgetStoreServiceImpl", Intrinsics.stringPlus("[isInitStatus]initFlag:", Integer.valueOf(i)));
            if (i != 0) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.us.eng1.w.se.im.WidgetStoreServiceImpl", "isInitStatus", "java/lang/Throwable", ProfileManager.VERSION);
            C463080Hz5.LIZJ("WidgetStoreServiceImpl", "[isInitStatus]error ", th);
            return false;
        }
    }

    public final C463180HzF LIZJ(int i) {
        C463080Hz5.LIZ("WidgetStoreServiceImpl", Intrinsics.stringPlus("[queryWidgetInfo]id:", Integer.valueOf(i)));
        try {
            SettingsServiceImpl settingsServiceImpl = SettingsServiceImpl.LIZ;
            String string = ((C0HCT) SettingsServiceImpl.LIZIZ.getValue()).getString(Intrinsics.stringPlus("engagement_widget_", Integer.valueOf(i)), null);
            if (TextUtils.isEmpty(string)) {
                C463080Hz5.LJ("WidgetStoreServiceImpl", "[queryWidgetInfo]storageInfo is null for " + i + ",return null");
                return null;
            }
            return (C463180HzF) GsonUtils.LIZ(C463180HzF.class, string);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.us.eng1.w.se.im.WidgetStoreServiceImpl", "queryWidgetInfo", "java/lang/Throwable", ProfileManager.VERSION);
            C463080Hz5.LIZJ("WidgetStoreServiceImpl", "[queryWidgetInfo]error ", th);
            return null;
        }
    }

    public final void LIZIZ(int i, String widgetName, String str) {
        Intrinsics.checkNotNullParameter(widgetName, "widgetName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onWidgetAdd]id:");
        sb.append(i);
        sb.append(", widgetName:");
        sb.append(widgetName);
        sb.append(" showFrom:");
        sb.append((Object) str);
        C463080Hz5.LIZ("WidgetStoreServiceImpl", StringBuilderCache.release(sb));
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C463180HzF c463180HzF = new C463180HzF(widgetName, str, jCurrentTimeMillis, jCurrentTimeMillis);
            String strStringPlus = Intrinsics.stringPlus("engagement_widget_", Integer.valueOf(i));
            String strLIZIZ = GsonUtils.LIZIZ(c463180HzF);
            Intrinsics.checkNotNull(strLIZIZ);
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "toJson(widgetStoreInfo)!!");
            C0HCR c0hcr = (C0HCR) ((C0HCT) SettingsServiceImpl.LIZIZ.getValue()).edit();
            c0hcr.putString(strStringPlus, strLIZIZ);
            c0hcr.apply();
            C463080Hz5.LIZ("WidgetStoreServiceImpl", Intrinsics.stringPlus("[onWidgetAdd]finished add :", Integer.valueOf(i)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.us.eng1.w.se.im.WidgetStoreServiceImpl", "onWidgetAdd", "java/lang/Throwable", ProfileManager.VERSION);
            C463080Hz5.LIZJ("WidgetStoreServiceImpl", "[onWidgetAdd]error ", th);
        }
    }
}
