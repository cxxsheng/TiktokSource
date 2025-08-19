package X;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.example.ug.explore.api.keva.AppWidgetKevaHelper;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.AwemeAppWidgetProvider;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0I3e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C464470I3e extends AppWidgetProvider {
    public static boolean LIZIZ;
    public final AppWidgetKey LIZ;
    public AsyncContext _async_context;

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public C464470I3e(AwemeAppWidgetProvider mOrigin) {
        Intrinsics.checkNotNullParameter(mOrigin, "mOrigin");
        this.LIZ = mOrigin.LIZ();
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onDisabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the widget ");
        sb.append(this.LIZ.getValue());
        sb.append(" is disabled.");
        CrashlyticsWrapper.log(4, "AppWidgetProvider", StringBuilderCache.release(sb));
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the widget ");
        sb.append(this.LIZ.getValue());
        sb.append(" is enabled.");
        CrashlyticsWrapper.log(4, "AppWidgetProvider", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.content.Context r3, android.content.Intent r4) {
        /*
            r2 = this;
            com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet.dealWithVolumeChangedActionReceive(r4)
            com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet.dealWithLocationEnableChanged(r4)
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            boolean r0 = r0.isAppBackground()
            if (r0 != 0) goto L6a
            if (r4 == 0) goto L66
            java.util.List<java.lang.String> r1 = com.ss.android.ugc.aweme.lancet.JatoBoostLancet.ignoreActionList
            java.lang.String r0 = r4.getAction()
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L27
            java.lang.String r0 = "onBroadcastReceiverReceive"
            boolean r0 = com.ss.android.ugc.aweme.lancet.JatoBoostLancet.isEnable(r0)
            if (r0 == 0) goto L27
            com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper.onReceiverReceive()
        L27:
            java.lang.String r1 = r4.getAction()
            java.lang.String r0 = "com.ss.android.ugc.aweme.search.widget.APPWIDGET_INSTALLED"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L63
            java.lang.String r1 = r4.getAction()
            java.lang.String r0 = "com.ss.android.ugc.aweme.search.widget.APPWIDGET_PERMISSION_INSTALLED"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L63
            java.lang.String r1 = r4.getAction()
            java.lang.String r0 = "com.ss.android.ugc.aweme.widget.APPWIDGET_INSTALLED"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L63
            java.lang.String r1 = r4.getAction()
            java.lang.String r0 = "com.bytedance.android.ug.expore.widget.APPWIDGET_INSTALLED"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L63
            java.lang.String r1 = r4.getAction()
            java.lang.String r0 = "action_create_closefriends_appwidget"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L66
        L63:
            r0 = 1
            X.C464470I3e.LIZIZ = r0
        L66:
            super.onReceive(r3, r4)
            return
        L6a:
            if (r4 == 0) goto L66
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C464470I3e.LIZ(android.content.Context, android.content.Intent):void");
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onDeleted(Context context, int[] iArr) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onDeleted(context, iArr);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("one of the widget ");
        sb.append(this.LIZ.getValue());
        sb.append(" is deleted.");
        CrashlyticsWrapper.log(4, "AppWidgetProvider", StringBuilderCache.release(sb));
        if (iArr != null) {
            for (int i : iArr) {
                String string = AppWidgetKevaHelper.LIZ().getString(String.valueOf(i), "default");
                AppWidgetKey appWidgetKey = this.LIZ;
                Intrinsics.checkNotNull(string);
                C0I3S.LIZ.LJIILL(appWidgetKey, string, new Bundle());
                AppWidgetKevaHelper.LIZ().erase(String.valueOf(i));
            }
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onUpdate(final Context context, AppWidgetManager appWidgetManager, final int[] iArr) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the widget ");
        sb.append(this.LIZ.getValue());
        sb.append(" is updated.");
        CrashlyticsWrapper.log(4, "AppWidgetProvider", StringBuilderCache.release(sb));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DefaultCompanionProvider_recordAddInfo");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0I3d
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String str;
                Bundle appWidgetOptions;
                if (C464470I3e.LIZIZ) {
                    str = "auth_pop";
                } else {
                    str = "auto_add";
                }
                String strLIZ = C0I3S.LIZ(this.a.LIZ, C464470I3e.LIZIZ, str);
                int[] iArr2 = iArr;
                if (iArr2 != null) {
                    Context context2 = context;
                    C464470I3e c464470I3e = this.a;
                    for (int i : iArr2) {
                        AppWidgetManager appWidgetManager2 = AppWidgetManager.getInstance(context2);
                        if (appWidgetManager2 != null && (appWidgetOptions = appWidgetManager2.getAppWidgetOptions(i)) != null) {
                            String string = appWidgetOptions.getString("addWidgetTypeCommon");
                            if (string == null || string.length() == 0) {
                                appWidgetOptions.putString("addWidgetTypeCommon", str);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("updateAppWidgetOptions() called with: options = ");
                                sb2.append(appWidgetOptions);
                                ALog.i("AppWidgetProvider", StringBuilderCache.release(sb2));
                                AppWidgetManager appWidgetManager3 = AppWidgetManager.getInstance(context2);
                                if (appWidgetManager3 != null) {
                                    appWidgetManager3.updateAppWidgetOptions(i, appWidgetOptions);
                                }
                                C464470I3e.LIZIZ = false;
                            }
                            String string2 = AppWidgetKevaHelper.LIZ().getString(String.valueOf(i), "");
                            if (string2 == null || string2.length() == 0) {
                                AppWidgetKevaHelper.LIZ().storeString(String.valueOf(i), str);
                                C0I3S.LIZ.LJIJI(c464470I3e.LIZ, strLIZ, new Bundle());
                            }
                        }
                    }
                }
            }
        }, 200L);
    }
}
