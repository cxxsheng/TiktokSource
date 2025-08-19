package com.bytedance.android.gamecp.base.gamedetail;

import X.C19664911q0;
import X.C19670711qw;
import X.InterfaceC19618611iX;
import X.InterfaceC19666511qG;
import X.InterfaceC673990QPa;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.IHostMonitorService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS262S0300000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public abstract class GameDetailComponent<P extends InterfaceC673990QPa> {
    public final String LIZ;
    public PureWidget<P> LIZIZ;
    public C19664911q0 LIZJ;
    public JSONObject LIZLLL;
    public P LJ;
    public boolean LJFF;
    public InterfaceC19618611iX LJI;
    public InterfaceC19618611iX LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;

    public abstract PureWidget<P> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<P>, Unit> function1);

    public abstract InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject);

    public void LJFF(PureWidget<P> pureWidget, JSONObject jSONObject) {
    }

    public GameDetailComponent(String componentClass) {
        Intrinsics.checkNotNullParameter(componentClass, "componentClass");
        this.LIZ = componentClass;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final PureWidget<P> LIZIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<P>, Unit> function1) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        PureWidget<P> pureWidget = this.LIZIZ;
        this.LIZJ = c19664911q0;
        PureWidget<P> pureWidgetLIZ = LIZ(c19664911q0, sVEAdapter, fragmentManager, new ALambdaS262S0300000_39(function1, this, pureWidget, 0));
        this.LIZIZ = pureWidgetLIZ;
        this.LJIIIZ = System.currentTimeMillis() - jCurrentTimeMillis;
        if (pureWidgetLIZ instanceof InterfaceC19666511qG) {
            C19670711qw c19670711qwNg = ((InterfaceC19666511qG) pureWidgetLIZ).ng();
            c19670711qwNg.LIZ = this.LJIIIIZZ;
            c19670711qwNg.LIZIZ = this.LJIIIZ;
        }
        return pureWidgetLIZ;
    }

    public final P LJ(JSONObject jSONObject, InterfaceC19618611iX interfaceC19618611iX, InterfaceC19618611iX interfaceC19618611iX2, boolean z, int i) throws JSONException {
        PureWidget<P> pureWidget;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LJI = interfaceC19618611iX;
        this.LJII = interfaceC19618611iX2;
        this.LIZLLL = jSONObject;
        P p = null;
        try {
            P p2 = (P) LIZLLL(z, i, jSONObject);
            if (p2 != null) {
                this.LJ = p2;
                if (jSONObject != null && (pureWidget = this.LIZIZ) != null && !this.LJFF) {
                    this.LJFF = true;
                    LJFF(pureWidget, jSONObject);
                }
                p = p2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.ba.gam2.gam159", "pad", "java/lang/Exception", ProfileManager.VERSION);
            HostProxy.getHostService().getLogService().logV3("dygame_tech_type_detail_widget_error", MapsKt__MapsKt.hashMapOf(TuplesKt.to("widget", getClass().getSimpleName()), TuplesKt.to("step", "getProps"), TuplesKt.to("error_msg", e.getMessage())));
            IHostMonitorService hostMonitorService = HostProxy.getHostService().getHostMonitorService();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("widget", jSONObject2.getClass().getSimpleName());
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("step", "getProps");
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("error_msg", String.valueOf(e.getMessage()));
            hostMonitorService.monitorEvent("dygame_tech_type_detail_widget_error", jSONObject2, jSONObject3, jSONObject4);
        }
        this.LJIIIIZZ = System.currentTimeMillis() - jCurrentTimeMillis;
        return p;
    }
}
