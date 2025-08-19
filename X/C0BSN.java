package X;

import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BSN, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BSN {
    public static InterfaceC668390Q3m LIZ;
    public static String LIZIZ = "link_setting_click";

    public static void LIZIZ(final int i, final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            iInteractService.composeMultiLinkDisposableCall(Observable.fromCallable(new Callable() { // from class: X.0BSM
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C0BSN.LIZ(i, context);
                    return Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) AFLambdaS356S0000000_4.get$arr$(60), 107), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(69), 107)));
        }
    }

    public static void LIZ(int i, Context context) {
        C1486630ogE c1486630ogEV6;
        InterfaceC314510CEk interfaceC314510CEkDynamicService;
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZ != null) {
            ALogger.i("MultiLinkSettingPanelReuseManager", "genSettingPanelContainerCard reuse");
            return;
        }
        C0BSO c0bso = C0BSO.LIZ;
        C07Y1 c07y1 = new C07Y1(c0bso.getValue().LJI);
        c07y1.LIZIZ("url", c0bso.getValue().LJFF);
        C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (i >= 0) {
            linkedHashMap.put("position", String.valueOf(i));
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            c07y1LIZLLL.LIZIZ((String) entry.getKey(), (String) entry.getValue());
        }
        Uri uriLIZJ = c07y1.LIZJ();
        long jCurrentTimeMillis = System.currentTimeMillis();
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) != null) {
            c1486630ogEV6 = interfaceC314510CEkDynamicService.v6(context, uriLIZJ, new CommonLifecycle() { // from class: X.0BSP
                @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                public final void onLoadSuccess(View view) {
                    super.onLoadSuccess(view);
                }
            }, System.currentTimeMillis(), null);
        } else {
            c1486630ogEV6 = null;
        }
        LIZ = c1486630ogEV6;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("genSettingPanelContainerCard cost=");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        ALogger.i("MultiLinkSettingPanelReuseManager", StringBuilderCache.release(sb));
    }
}
