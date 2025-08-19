package X;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.android.ug.expore.widget.TaskPageAppWidgetAction;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.example.ug.explore.api.keva.AppWidgetKevaHelper;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0I3l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC464540I3l {
    public static boolean LIZ;

    public void LIZ(Context context, Bundle bundle, int[] widgetIds) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
    }

    public void LIZIZ(Context context, Bundle bundle, int[] widgetIds) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
    }

    public abstract AppWidgetKey LIZJ();

    public long LIZLLL() {
        return -1L;
    }

    public void LJFF(Context context, Bundle bundle, int[] widgetIds) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void LJ(final Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive broadcast, the action is ");
        sb.append(intent.getAction());
        sb.append('.');
        CrashlyticsWrapper.log(4, "AppWidgetProvider", StringBuilderCache.release(sb));
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        switch (action.hashCode()) {
            case 452171151:
                if (action.equals("android.appwidget.action.APPWIDGET_DELETED")) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("one of the widget ");
                    sb2.append(LIZJ().getValue());
                    sb2.append(" is deleted.");
                    CrashlyticsWrapper.log(4, "AppWidgetProvider", StringBuilderCache.release(sb2));
                    Bundle extras = intent.getExtras();
                    if (extras != null) {
                        int iIntValue = Integer.valueOf(extras.getInt("appWidgetId")).intValue();
                        Map<AppWidgetKey, TaskPageAppWidgetAction> map = C0I43.LIZ;
                        LIZ(context, intent.getExtras(), C0I43.LIZ(context, LIZJ()));
                        String string = AppWidgetKevaHelper.LIZ().getString(String.valueOf(iIntValue), "default");
                        AppWidgetKey appWidgetKeyLIZJ = LIZJ();
                        Intrinsics.checkNotNull(string);
                        C0I3S.LIZ.LJIILL(appWidgetKeyLIZJ, string, new Bundle());
                        AppWidgetKevaHelper.LIZ().erase(String.valueOf(iIntValue));
                        break;
                    }
                }
                break;
            case 583631782:
                if (action.equals("android.appwidget.action.APPWIDGET_DISABLED")) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("the widget ");
                    sb3.append(LIZJ().getValue());
                    sb3.append(" is disabled.");
                    CrashlyticsWrapper.log(4, "AppWidgetProvider", StringBuilderCache.release(sb3));
                    C464550I3m.LIZIZ(context, LIZJ());
                    break;
                }
                break;
            case 618504890:
                if (action.equals("com.ss.android.ugc.aweme.widget.APPWIDGET_INSTALLED")) {
                    LIZ = true;
                    break;
                }
                break;
            case 1587081399:
                if (action.equals("android.appwidget.action.APPWIDGET_ENABLED")) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("the widget ");
                    sb4.append(LIZJ().getValue());
                    sb4.append(" is enabled.");
                    CrashlyticsWrapper.log(4, "AppWidgetProvider", StringBuilderCache.release(sb4));
                    C464550I3m.LIZ(context, LIZJ());
                    Map<AppWidgetKey, TaskPageAppWidgetAction> map2 = C0I43.LIZ;
                    LIZIZ(context, intent.getExtras(), C0I43.LIZ(context, LIZJ()));
                    break;
                }
                break;
            case 1619576947:
                if (action.equals("android.appwidget.action.APPWIDGET_UPDATE")) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("the widget ");
                    sb5.append(LIZJ().getValue());
                    sb5.append(" is updated.");
                    CrashlyticsWrapper.log(4, "AppWidgetProvider", StringBuilderCache.release(sb5));
                    Map<AppWidgetKey, TaskPageAppWidgetAction> map3 = C0I43.LIZ;
                    LJFF(context, intent.getExtras(), C0I43.LIZ(context, LIZJ()));
                    final Bundle extras2 = intent.getExtras();
                    TransmitHandler transmitHandler = new TransmitHandler();
                    QmiHandler.setName2(transmitHandler, "BaseWidgetAction_recordAddInfo");
                    transmitHandler.postDelayed(new Runnable() { // from class: X.0I3k
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            String str;
                            int[] intArray;
                            Bundle appWidgetOptions;
                            if (AbstractC464540I3l.LIZ) {
                                str = "auth_pop";
                            } else {
                                str = "auto_add";
                            }
                            String strLIZ = C0I3S.LIZ(this.a.LIZJ(), AbstractC464540I3l.LIZ, str);
                            Bundle bundle = extras2;
                            if (bundle != null && (intArray = bundle.getIntArray("appWidgetIds")) != null) {
                                Context context2 = context;
                                AbstractC464540I3l abstractC464540I3l = this.a;
                                for (int i : intArray) {
                                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context2);
                                    if (appWidgetManager != null && (appWidgetOptions = appWidgetManager.getAppWidgetOptions(i)) != null) {
                                        C0I3S c0i3s = C0I3S.LIZ;
                                        C0I3S.LJII(abstractC464540I3l.LIZJ());
                                        String string2 = appWidgetOptions.getString("addWidgetType");
                                        if (string2 != null && string2.length() != 0) {
                                            AppWidgetUtils.LIZ.getClass();
                                            AppWidgetUtils.LIZIZ().getClass();
                                            c0i3s.LJFF("refresh", InstallStatusUtil.LJII());
                                        } else {
                                            appWidgetOptions.putString("addWidgetType", str);
                                            AppWidgetManager appWidgetManager2 = AppWidgetManager.getInstance(context2);
                                            if (appWidgetManager2 != null) {
                                                appWidgetManager2.updateAppWidgetOptions(i, appWidgetOptions);
                                            }
                                            AppWidgetKevaHelper.LIZ().storeString(String.valueOf(i), str);
                                            AbstractC464540I3l.LIZ = false;
                                            c0i3s.LJIJI(abstractC464540I3l.LIZJ(), strLIZ, new Bundle());
                                            C464550I3m.LIZ(context2, abstractC464540I3l.LIZJ());
                                        }
                                    }
                                }
                            }
                        }
                    }, 200L);
                    break;
                }
                break;
        }
    }
}
