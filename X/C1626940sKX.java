package X;

import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ShortTouchArea;
import com.bytedance.android.live.core.activity.ActivityHybridMonitor$ContainerType;
import com.bytedance.android.live.core.activity.ActivityMonitor;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0sKX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1626940sKX implements InterfaceC1627130sKq {
    public final /* synthetic */ C1626930sKW LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ long LIZJ;

    @Override // X.InterfaceC1627130sKq
    public final void LIZ() {
    }

    @Override // X.InterfaceC1627130sKq
    public final void onLoadSuccess() throws JSONException {
        String string;
        InterfaceC1162204Zt<Map<String, String>> interfaceC1162204ZtK5;
        C1626930sKW c1626930sKW = this.LIZ;
        ShortTouchArea info = c1626930sKW.j;
        Intrinsics.checkNotNullParameter(info, "info");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "init");
        jSONObject.put("data", c1626930sKW.LJJJIL(info));
        InterfaceC1614920s19 interfaceC1614920s19 = c1626930sKW.l;
        if (interfaceC1614920s19 != null) {
            interfaceC1614920s19.sendJsEvent("H5_shortTouchMessage", jSONObject);
        }
        c1626930sKW.LJJIL("init short touch info", jSONObject);
        C1614130rzs c1614130rzs = this.LIZ.p;
        if (c1614130rzs != null) {
            c1614130rzs.LIZJ("onLoadSuccess", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("url", this.LIZIZ)));
        }
        int code = ActivityMonitor.ActivityStatusCode.SUCCESS.getCode();
        C1626930sKW c1626930sKW2 = this.LIZ;
        ActivityHybridMonitor$ContainerType activityHybridMonitor$ContainerType = ActivityHybridMonitor$ContainerType.WEB;
        int i = c1626930sKW2.g;
        String strValueOf = String.valueOf(c1626930sKW2.u);
        String str = this.LIZIZ;
        InterfaceC1613830rzO interfaceC1613830rzOLIZLLL = C1689206ch.LIZLLL(this.LIZ.getDataContext());
        if (interfaceC1613830rzOLIZLLL != null && (interfaceC1162204ZtK5 = interfaceC1613830rzOLIZLLL.k5()) != null) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, String> entry : interfaceC1162204ZtK5.getValue().entrySet()) {
                StringsKt.append(sb, entry.getKey(), entry.getValue());
            }
            string = sb.toString();
        } else {
            string = null;
        }
        C944770aaG.LIZIZ(code, "onLoadSuccess", activityHybridMonitor$ContainerType, ProfileManager.VERSION, i, strValueOf, str, string, System.currentTimeMillis() - this.LIZJ);
    }

    @Override // X.InterfaceC1627130sKq
    public final void LIZIZ(InterfaceC1614920s19 component) {
        String str;
        View viewLIZ;
        Intrinsics.checkNotNullParameter(component, "component");
        InterfaceC1614920s19 interfaceC1614920s19 = this.LIZ.l;
        View viewLIZLLL = null;
        if (interfaceC1614920s19 != null && (viewLIZ = interfaceC1614920s19.LIZ()) != null) {
            C05WW c05ww = this.LIZ.n;
            if (c05ww != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c05ww, viewLIZ);
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewLIZ, null);
        }
        InterfaceC1614920s19 interfaceC1614920s192 = this.LIZ.l;
        if (interfaceC1614920s192 != null) {
            interfaceC1614920s192.release();
        }
        this.LIZ.l = component;
        View viewLIZ2 = component.LIZ();
        if (viewLIZ2 != null) {
            final C1626930sKW c1626930sKW = this.LIZ;
            final String str2 = this.LIZIZ;
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewLIZ2, new View.OnTouchListener() { // from class: X.0sKV
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) throws JSONException {
                    String type;
                    String str3;
                    Map<String, String> map;
                    C266370APg c266370APg;
                    if (motionEvent.getAction() == 0) {
                        C1614130rzs c1614130rzs = c1626930sKW.p;
                        if (c1614130rzs != null) {
                            c1614130rzs.LIZJ("clicked hybrid view", null);
                        }
                        ShortTouchArea shortTouchArea = c1626930sKW.j;
                        if (shortTouchArea != null && (c266370APg = shortTouchArea.LJFF) != null) {
                            int i = shortTouchArea.LIZ;
                            if (c266370APg.LJIIIZ == 2) {
                                ((ArrayList) C1094890eUO.LIZIZ).add(Integer.valueOf(i));
                            }
                        }
                        c1626930sKW.performClick();
                        int code = ActivityMonitor.ActivityStatusCode.SUCCESS.getCode();
                        C1626930sKW c1626930sKW2 = c1626930sKW;
                        ActivityHybridMonitor$ContainerType activityHybridMonitor$ContainerType = ActivityHybridMonitor$ContainerType.WEB;
                        Integer numValueOf = Integer.valueOf(c1626930sKW2.g);
                        String strValueOf = String.valueOf(c1626930sKW.u);
                        String str4 = str2;
                        if (ActivityMonitor.enableSLReport()) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("url", str4);
                            jSONObject.put("room_id", strValueOf);
                            jSONObject.put("biz_id", numValueOf);
                            jSONObject.put("msg", "performClick");
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("status_code", code);
                            if (activityHybridMonitor$ContainerType != null) {
                                type = activityHybridMonitor$ContainerType.getType();
                            } else {
                                type = null;
                            }
                            jSONObject2.put("category_1", type);
                            ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
                            if (filter == null || (map = filter.getMap()) == null || (str3 = map.get("enter_from_merge")) == null) {
                                str3 = "";
                            }
                            if (C459601jr.LIZ(str3)) {
                                jSONObject2.put("enter_from_merge", str3);
                            }
                            ActivityMonitor.report("ttlive_activity_short_touch_container_click", jSONObject2, null, jSONObject);
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
            });
            if (C05WU.LIZ.getValue().booleanValue() && !new SSettingKey<List<? extends String>>() { // from class: X.01jF
                {
                    new ArrayList();
                    new ArrayList();
                }
            }.getValue().contains(String.valueOf(c1626930sKW.g))) {
                C266370APg c266370APg = c1626930sKW.j.LJFF;
                if (c266370APg == null || (str = c266370APg.LJIIL) == null) {
                    str = "短触";
                }
                InterfaceC1614920s19 interfaceC1614920s193 = c1626930sKW.l;
                if (interfaceC1614920s193 != null) {
                    viewLIZLLL = interfaceC1614920s193.LIZLLL();
                }
                LiveAccessibilityHelper.LIZIZ(viewLIZLLL, str, true);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ2, new FrameLayout.LayoutParams(-1, -1));
            C05WW c05ww2 = c1626930sKW.n;
            if (c05ww2 != null) {
                c05ww2.addView(viewLIZ2, 0);
            }
        }
        this.LIZ.getClass();
        this.LIZ.LJJIZ();
    }

    public C1626940sKX(C1626930sKW c1626930sKW, String str, long j) {
        this.LIZ = c1626930sKW;
        this.LIZIZ = str;
        this.LIZJ = j;
    }
}
