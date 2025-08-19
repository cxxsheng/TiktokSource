package X;

import android.app.Application;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.widget.template.AppWidgetKey;
import com.bytedance.widget.template.AppWidgetUtils;
import com.bytedance.widget.template.BaseAppWidgetAction;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I39, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C0I39 extends AppWidgetProvider {
    public AsyncContext _async_context;

    public abstract BaseAppWidgetAction LIZIZ();

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public final void LIZ(Context context, Intent intent) {
        Object obj;
        Object obj2;
        Application application;
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        Intrinsics.checkNotNullParameter(context, "context");
        if (C0I37.LIZ == null) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
            } else {
                application = null;
            }
            C0I37.LIZ = application;
            C463110Hz8.LJ(context);
        }
        if (intent == null) {
            obj2 = null;
        } else {
            try {
                if (C0I28.LIZ()) {
                    NetworkClient.getDefault();
                }
                C0I38.LIZ("BaseAppWidgetProvider", Intrinsics.stringPlus("receive broadcast, action is ", intent.getAction()));
                AppWidgetUtils.LIZIZ().getClass();
                AppWidgetKey appWidgetKeyLIZIZ = C0I3A.LIZIZ(this);
                if (appWidgetKeyLIZIZ == null) {
                    C0I38.LIZ("BaseAppWidgetProvider", Intrinsics.stringPlus("can not find widget key, action is ", intent.getAction()));
                    obj2 = intent;
                } else {
                    LIZIZ().LIZLLL(context, appWidgetKeyLIZIZ, intent);
                    obj2 = intent;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.w.tem.bas231", "com_bytedance_widget_template_BaseAppWidgetProvider__onReceive$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
        }
        Result.m1866constructorimpl(obj2);
        obj = obj2;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
        if (thM1869exceptionOrNullimpl != null) {
            C0I38.LIZ("BaseAppWidgetProvider", Intrinsics.stringPlus("receive broadcast, Error is ", thM1869exceptionOrNullimpl.getMessage()));
        }
    }
}
