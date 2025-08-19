package X;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import android.widget.RemoteViews;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.template.BaseAppWidgetAction;
import com.example.ug.explore.api.widget.utils.AppWidgetMappingsUtil;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentSkipListSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I3t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C464620I3t {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJFF(int[] appWidgetIds, RemoteViews views) {
        Intrinsics.checkNotNullParameter(appWidgetIds, "appWidgetIds");
        Intrinsics.checkNotNullParameter(views, "views");
        for (int i : appWidgetIds) {
            LJ(i, views, null);
        }
    }

    public static void LIZLLL(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        AppWidgetUtils.LIZ.getClass();
        AppWidgetUtils.LIZIZ().getClass();
        SparseArray sparseArrayLJI = InstallStatusUtil.LJI();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = sparseArrayLJI.size();
        for (int i = 0; i < size; i++) {
            Object objValueAt = sparseArrayLJI.valueAt(i);
            Intrinsics.checkNotNullExpressionValue(objValueAt, "valueAt(...)");
            linkedHashSet.add(objValueAt);
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            AppWidgetKey appWidgetKeyLIZIZ = C1117860f5R.LIZIZ((String) it.next());
            if (appWidgetKeyLIZIZ != null) {
                LIZJ(context, bundle, appWidgetKeyLIZIZ);
            }
        }
    }

    public static void LIZ(Context context, Bundle bundle, AppWidgetKey key) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        LIZIZ(context, key, bundle, null);
    }

    public static void LIZJ(Context context, Bundle bundle, AppWidgetKey appWidgetKey) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (appWidgetKey == null) {
            CrashlyticsWrapper.log(4, "AppWidgetHelper", "widget key is null, return");
            return;
        }
        AppWidgetUtils.LIZ.getClass();
        AppWidgetUtils.LIZIZ().getClass();
        int[] iArrLJ = InstallStatusUtil.LJ(context, appWidgetKey);
        if (iArrLJ.length == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("widget ");
            sb.append(appWidgetKey.getValue());
            sb.append(" is not installed, return.");
            CrashlyticsWrapper.log(4, "AppWidgetHelper", StringBuilderCache.release(sb));
            return;
        }
        AppWidgetUtils.LIZLLL().getClass();
        BaseAppWidgetAction baseAppWidgetActionLIZ = AppWidgetMappingsUtil.LIZ(appWidgetKey);
        if (baseAppWidgetActionLIZ != null) {
            baseAppWidgetActionLIZ.LJJII(context, appWidgetKey, iArrLJ, bundle);
        }
        C464670I3y.LIZJ(appWidgetKey, iArrLJ);
    }

    public static void LJ(int i, RemoteViews views, AppWidgetKey appWidgetKey) {
        AppWidgetKey appWidgetKeyLIZIZ;
        Intrinsics.checkNotNullParameter(views, "views");
        try {
            ConcurrentSkipListSet<Integer> concurrentSkipListSet = C454440Hl9.LIZ;
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            AppWidgetManager.getInstance(appContextManager.getApplicationContext()).updateAppWidget(i, C454440Hl9.LIZ(i, appContextManager.getApplicationContext(), views));
            if (appWidgetKey != null) {
                appWidgetKeyLIZIZ = appWidgetKey;
            } else {
                AppWidgetUtils.LIZ.getClass();
                AppWidgetUtils.LIZIZ().getClass();
                String str = (String) InstallStatusUtil.LJI().get(i, "");
                if (str == null || (appWidgetKeyLIZIZ = C1117860f5R.LIZIZ(str)) == null) {
                    appWidgetKeyLIZIZ = null;
                }
            }
            C464670I3y.LIZIZ(appWidgetKeyLIZIZ, i, "success");
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateAppWidgetUI failed, appWidgetId is ");
            sb.append(i);
            sb.append(", error is ");
            sb.append(e.getMessage());
            CrashlyticsWrapper.log(6, "AppWidgetHelper", StringBuilderCache.release(sb));
            if (appWidgetKey == null) {
                AppWidgetUtils.LIZ.getClass();
                AppWidgetUtils.LIZIZ().getClass();
                String str2 = (String) InstallStatusUtil.LJI().get(i, "");
                if (str2 == null || (appWidgetKey = C1117860f5R.LIZIZ(str2)) == null) {
                    appWidgetKey = null;
                }
            }
            String message = e.getMessage();
            if (message == null) {
                message = "failed";
            }
            C464670I3y.LIZIZ(appWidgetKey, i, message);
        }
    }

    public static void LIZIZ(Context context, AppWidgetKey key, Bundle bundle, InterfaceC464650I3w interfaceC464650I3w) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        AppWidgetUtils.LIZ.getClass();
        AppWidgetUtils.LIZLLL().getClass();
        BaseAppWidgetAction baseAppWidgetActionLIZ = AppWidgetMappingsUtil.LIZ(key);
        if (baseAppWidgetActionLIZ == null) {
            if (interfaceC464650I3w != null) {
                interfaceC464650I3w.onFailed();
                return;
            }
            return;
        }
        if (bundle != null && (string = bundle.getString("addType")) != null) {
            BaseAppWidgetAction.Companion.getClass();
            BaseAppWidgetAction.b = string;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request pin widget, key is ");
        sb.append(key.getValue());
        sb.append('.');
        CrashlyticsWrapper.log(4, "AppWidgetHelper", StringBuilderCache.release(sb));
        List<AbstractC464630I3u> strategyList = baseAppWidgetActionLIZ.LJIL(key, bundle);
        Intrinsics.checkNotNullParameter(strategyList, "strategyList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : strategyList) {
            if (((AbstractC464630I3u) obj).LIZ()) {
                arrayList.add(obj);
            }
        }
        if (strategyList.isEmpty()) {
            if (interfaceC464650I3w != null) {
                interfaceC464650I3w.onFailed();
            }
            CrashlyticsWrapper.log(4, "AppWidgetGuideManager", "strategy list is empty, return.");
        } else {
            if (interfaceC464650I3w != null) {
                interfaceC464650I3w.onSuccess();
            }
            C464640I3v.LIZ(context, 0, arrayList, bundle);
            if (interfaceC464650I3w == null) {
                return;
            }
            interfaceC464650I3w.onDismiss();
        }
    }
}
