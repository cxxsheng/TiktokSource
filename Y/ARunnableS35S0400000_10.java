package Y;

import X.C0I38;
import X.C0I3F;
import X.C0I3R;
import X.C0I3V;
import X.C441100HBh;
import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.widget.template.AppWidgetKey;
import com.bytedance.widget.template.AppWidgetUtils;
import com.bytedance.widget.template.BaseAppWidgetAction;
import com.bytedance.widget.template.WidgetProcessSPHelper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class ARunnableS35S0400000_10 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS35S0400000_10 aRunnableS35S0400000_10) {
        Context context = (Context) aRunnableS35S0400000_10.l0;
        int[] widgetIds = (int[]) aRunnableS35S0400000_10.l1;
        BaseAppWidgetAction this$0 = (BaseAppWidgetAction) aRunnableS35S0400000_10.l2;
        AppWidgetKey key = (AppWidgetKey) aRunnableS35S0400000_10.l3;
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(widgetIds, "$widgetIds");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(key, "$key");
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        int length = widgetIds.length;
        int i = 0;
        while (i < length) {
            int i2 = widgetIds[i];
            i++;
            RemoteViews remoteViewsLIZIZ = this$0.LIZIZ(context, key, i2);
            if (remoteViewsLIZIZ != null) {
                appWidgetManager.updateAppWidget(i2, remoteViewsLIZIZ);
            }
        }
    }

    public static final void run$2(ARunnableS35S0400000_10 aRunnableS35S0400000_10) throws JSONException {
        int[] intArray;
        Bundle appWidgetOptions;
        AppWidgetKey key = (AppWidgetKey) aRunnableS35S0400000_10.l0;
        Bundle bundle = (Bundle) aRunnableS35S0400000_10.l1;
        Context context = (Context) aRunnableS35S0400000_10.l2;
        BaseAppWidgetAction this$0 = (BaseAppWidgetAction) aRunnableS35S0400000_10.l3;
        Intrinsics.checkNotNullParameter(key, "$key");
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String strStringPlus = Intrinsics.stringPlus(key.getValue(), WidgetProcessSPHelper.State.SYSTEM_GUIDE_STRATEGY.getValue());
        String str = "auto_add";
        if (WidgetProcessSPHelper.LIZ().LJ(strStringPlus, "auto_add").equals(WidgetProcessSPHelper.State.APP_WIDGET_DETAIL.getValue())) {
            str = "auth_pop";
        }
        if (bundle != null && (intArray = bundle.getIntArray("appWidgetIds")) != null) {
            int length = intArray.length;
            int i = 0;
            while (i < length) {
                int i2 = intArray[i];
                i++;
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
                Unit unit = null;
                if (appWidgetManager != null && (appWidgetOptions = appWidgetManager.getAppWidgetOptions(i2)) != null) {
                    String string = appWidgetOptions.getString("addWidgetType");
                    if (string == null || string.length() == 0) {
                        C0I38.LIZ("AppWidgetProvider", Intrinsics.stringPlus("updateAppWidgetOptions: ", appWidgetOptions));
                        appWidgetOptions.putString("addWidgetType", str);
                        try {
                            AppWidgetManager appWidgetManager2 = AppWidgetManager.getInstance(context);
                            if (appWidgetManager2 != null) {
                                appWidgetManager2.updateAppWidgetOptions(i2, appWidgetOptions);
                                unit = Unit.INSTANCE;
                            }
                            Result.m1866constructorimpl(unit);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.w.tem.BaseAppWidgetAction", "recodeMiuiWidgetAddInfo$lambda-12", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                        C0I3F.LIZ((C0I3F) AppWidgetUtils.LIZJ.getValue(), context, key);
                    }
                    String strLJ = WidgetProcessSPHelper.LIZ().LJ(String.valueOf(i2), "");
                    if (strLJ == null || strLJ.length() == 0) {
                        C441100HBh c441100HBhLIZ = WidgetProcessSPHelper.LIZ().LIZ();
                        c441100HBhLIZ.LIZIZ.put(String.valueOf(i2), str);
                        c441100HBhLIZ.LIZ();
                        C0I3V c0i3vLIZ = this$0.LIZ();
                        if (c0i3vLIZ != null) {
                            c0i3vLIZ.LJ(context, str);
                        }
                        C0I3R.LIZ.LJII(key, str, new Bundle());
                        WidgetProcessSPHelper.LIZ().LIZ().LIZLLL(strStringPlus);
                    }
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0159 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void run$0(Y.ARunnableS35S0400000_10 r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ARunnableS35S0400000_10.run$0(Y.ARunnableS35S0400000_10):void");
    }

    public ARunnableS35S0400000_10(Context context, Bundle bundle, AppWidgetKey appWidgetKey, BaseAppWidgetAction baseAppWidgetAction, int i) {
        this.$t = i;
        if (i != 0) {
            this.l0 = appWidgetKey;
            this.l1 = bundle;
            this.l2 = context;
            this.l3 = baseAppWidgetAction;
            return;
        }
        this.l0 = context;
        this.l1 = appWidgetKey;
        this.l2 = bundle;
        this.l3 = baseAppWidgetAction;
    }

    public ARunnableS35S0400000_10(Context context, int[] iArr, BaseAppWidgetAction baseAppWidgetAction, AppWidgetKey appWidgetKey, Bundle bundle, int i) {
        this.$t = i;
        this.l0 = context;
        this.l1 = iArr;
        this.l2 = baseAppWidgetAction;
        this.l3 = appWidgetKey;
    }
}
