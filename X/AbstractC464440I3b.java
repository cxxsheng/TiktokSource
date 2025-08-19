package X;

import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import com.bytedance.common.network.DefaultNetWorkClient;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.common.utility.NetworkClientUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil;
import com.example.ug.explore.api.widget.template.BaseAppWidgetAction;
import com.example.ug.explore.api.widget.utils.AppWidgetMappingsUtil;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.google.common.base.Enums;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I3b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC464440I3b extends AppWidgetProvider {
    public AsyncContext _async_context;

    public abstract BaseAppWidgetAction LIZIZ();

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public AppWidgetKey LIZJ() {
        Object next;
        String str;
        AppWidgetUtils.LIZ.getClass();
        AppWidgetUtils.LIZLLL().getClass();
        Intrinsics.checkNotNullParameter(this, "provider");
        String name = getClass().getName();
        Iterator it = ((Map) AppWidgetMappingsUtil.LIZIZ.getValue()).entrySet().iterator();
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
        if (entry == null || (str = (String) entry.getKey()) == null) {
            return null;
        }
        return (AppWidgetKey) Enums.getIfPresent(AppWidgetKey.class, str).get();
    }

    public final void LIZ(Context context, Intent intent) {
        Object obj;
        Object obj2;
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        Intrinsics.checkNotNullParameter(context, "context");
        if (intent == null) {
            obj2 = null;
        } else {
            try {
                if (WidgetProcessUtil.INSTANCE.isWidgetProcess() && NetworkClientUtils.hasNotSetNetworkClient()) {
                    C0HAY.LIZ(ApplicationHolder.getApplication());
                    NetworkClient.setDefault(new DefaultNetWorkClient());
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("receive broadcast, action is ");
                sb.append(intent.getAction());
                C464610I3s.LIZ(4, "BaseAppWidgetProvider", StringBuilderCache.release(sb));
                AppWidgetKey appWidgetKeyLIZJ = LIZJ();
                if (appWidgetKeyLIZJ == null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("can not find widget key, action is ");
                    sb2.append(intent.getAction());
                    C464610I3s.LIZ(6, "BaseAppWidgetProvider", StringBuilderCache.release(sb2));
                    obj2 = intent;
                } else {
                    LIZIZ().LJJIFFI(context, appWidgetKeyLIZJ, intent);
                    obj2 = intent;
                }
            } catch (Throwable th) {
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
        }
        Result.m1866constructorimpl(obj2);
        obj = obj2;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("receive broadcast, Error is ");
            sb3.append(thM1869exceptionOrNullimpl.getMessage());
            C464610I3s.LIZ(4, "BaseAppWidgetProvider", StringBuilderCache.release(sb3));
        }
    }
}
