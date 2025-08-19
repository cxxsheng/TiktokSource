package X;

import O.O;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.template.BaseAppWidgetAction;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I3g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC464490I3g extends AppWidgetProvider {
    public AsyncContext _async_context;

    public BaseAppWidgetAction LIZIZ() {
        return null;
    }

    public abstract AppWidgetKey LIZJ();

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onDisabled(Context context) {
        super.onDisabled(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZIZ());
        sb.append(" onDisabled");
        CrashlyticsWrapper.log(3, "BaseAppWidgetProvider", StringBuilderCache.release(sb));
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onEnabled(Context context) {
        super.onEnabled(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZIZ());
        sb.append(" onEnabled");
        CrashlyticsWrapper.log(3, "BaseAppWidgetProvider", StringBuilderCache.release(sb));
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onDeleted(Context context, int[] iArr) {
        super.onDeleted(context, iArr);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZIZ());
        sb.append(" onDeleted, appWidgetIds: ");
        sb.append(iArr);
        CrashlyticsWrapper.log(3, "BaseAppWidgetProvider", StringBuilderCache.release(sb));
    }

    public final void LIZ(Context context, Intent intent) {
        Object objCreateFailure;
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        Intrinsics.checkNotNullParameter(context, "context");
        if (intent != null) {
            try {
                CrashlyticsWrapper.log(4, "BaseAppWidgetProvider", O.C("receive broadcast, action is ", intent.getAction()));
                BaseAppWidgetAction baseAppWidgetActionLIZIZ = LIZIZ();
                if (baseAppWidgetActionLIZIZ != null) {
                    baseAppWidgetActionLIZIZ.LJJIFFI(context, LIZJ(), intent);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mar.im.app3.pro4.bas231", "com_ss_android_ugc_aweme_marketing_impl_appwidget_provider_BaseAppWidgetProvider__onReceive$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
        }
        super.onReceive(context, intent);
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            CrashlyticsWrapper.log(4, "BaseAppWidgetProvider", O.C("receive broadcast, Error is ", thM1869exceptionOrNullimpl.getMessage()));
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        super.onUpdate(context, appWidgetManager, iArr);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZIZ());
        sb.append(" onUpdate, appWidgetIds: ");
        sb.append(iArr);
        CrashlyticsWrapper.log(3, "BaseAppWidgetProvider", StringBuilderCache.release(sb));
        if (appWidgetManager != null && iArr != null && iArr.length != 0) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LIZIZ());
        sb2.append(" appWidgetManager or appWidgetIds is nullOrEmpty, cancel update");
        CrashlyticsWrapper.log(5, "BaseAppWidgetProvider", StringBuilderCache.release(sb2));
    }
}
