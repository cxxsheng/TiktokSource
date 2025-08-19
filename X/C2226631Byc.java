package X;

import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.lynx.OneBullet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.guide.RevisitGuideService;
import com.tt.miniapp.lynx.EventSubscriber;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Byc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2226631Byc implements JsEventSubscriber {
    public final C2226501ByP a;
    public final InterfaceC2226661Byf b;
    public final String c;

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) throws JSONException {
        String string;
        String string2;
        Map<String, ? extends Object> map;
        RevisitGuideService revisitGuideService;
        String strOptString;
        String strOptString2;
        Long lValueOf;
        Long lValueOf2;
        XReadableArray xReadableArrayOptArray;
        String strOptString3;
        long jOptInt;
        Map<String, Object> map2;
        Map<String, Object> map3;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        String eventName = jsEvent.getEventName();
        if (Intrinsics.areEqual(eventName, "ma_publish_to_tma_event")) {
            InterfaceC2226661Byf interfaceC2226661Byf = this.b;
            if (interfaceC2226661Byf != null) {
                jsEvent.getParams();
                interfaceC2226661Byf.LIZIZ();
            }
            BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(this.a.LIZIZ);
            if (appContextByAppId != null) {
                JSONObject jSONObject = new JSONObject();
                XReadableMap params = jsEvent.getParams();
                if (params != null && (map3 = params.toMap()) != null) {
                    for (Map.Entry<String, Object> entry : map3.entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                }
                C1794020wg1.LIZ(appContextByAppId, jsEvent.getEventName(), jSONObject);
            }
        } else if (Intrinsics.areEqual(eventName, "ma_publish_to_client_event")) {
            InterfaceC2226661Byf interfaceC2226661Byf2 = this.b;
            if (interfaceC2226661Byf2 != null) {
                interfaceC2226661Byf2.LIZ(jsEvent.getParams());
            }
            XReadableMap params2 = jsEvent.getParams();
            if (params2 == null || (string = params2.getString("containerId")) == null) {
                string = "";
            }
            if (Intrinsics.areEqual(string, this.a.LIZ)) {
                if (params2 == null || (string2 = params2.getString("eventName")) == null) {
                    string2 = "";
                }
                if (Intrinsics.areEqual(string2, "guideWindowClose")) {
                    BdpAppContext appContextByAppId2 = AppContextManager.getAppContextByAppId(this.a.LIZIZ);
                    if (appContextByAppId2 != null && (revisitGuideService = (RevisitGuideService) appContextByAppId2.getService(RevisitGuideService.class)) != null) {
                        if (params2 != null) {
                            strOptString = XCollectionsKt.optString(params2, "containerId", "");
                        } else {
                            strOptString = null;
                        }
                        C2227361Bzn c2227361Bzn = new C2227361Bzn();
                        if (params2 != null) {
                            strOptString2 = XCollectionsKt.optString(params2, "click_position", "");
                        } else {
                            strOptString2 = null;
                        }
                        c2227361Bzn.LJFF = strOptString2;
                        if (params2 != null) {
                            lValueOf = Long.valueOf(XCollectionsKt.optInt(params2, "click_action", 0));
                        } else {
                            lValueOf = null;
                        }
                        c2227361Bzn.LIZLLL = lValueOf;
                        if (params2 != null) {
                            lValueOf2 = Long.valueOf(XCollectionsKt.optInt(params2, "show_duration", 0));
                        } else {
                            lValueOf2 = null;
                        }
                        c2227361Bzn.LJIIJ = lValueOf2;
                        if (params2 != null && (xReadableArrayOptArray = XCollectionsKt.optArray(params2, "check_status", null)) != null) {
                            ArrayList arrayList = new ArrayList();
                            int size = xReadableArrayOptArray.size();
                            for (int i = 0; i < size; i++) {
                                XReadableMap map4 = xReadableArrayOptArray.getMap(i);
                                if (map4 == null || (strOptString3 = XCollectionsKt.optString(map4, "item", "")) == null) {
                                    strOptString3 = "";
                                }
                                if (map4 != null) {
                                    jOptInt = XCollectionsKt.optInt(map4, "status", 0);
                                } else {
                                    jOptInt = 0;
                                }
                                arrayList.add(new C2226701Byj(strOptString3, jOptInt));
                            }
                            c2227361Bzn.LJIIIZ = arrayList;
                        }
                        revisitGuideService.uploadUseInfoAfterWindowClose(true, strOptString, c2227361Bzn);
                    }
                } else if (OneBullet.LIZIZ().keySet().contains(string2)) {
                    CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) OneBullet.LIZIZ().get(string2);
                    if (copyOnWriteArrayList != null) {
                        Iterator it = copyOnWriteArrayList.iterator();
                        while (it.hasNext()) {
                            EventSubscriber eventSubscriber = (EventSubscriber) it.next();
                            XReadableMap params3 = jsEvent.getParams();
                            if (params3 != null) {
                                map = params3.toMap();
                            } else {
                                map = null;
                            }
                            eventSubscriber.onReceiveEvent(string2, map);
                        }
                    }
                } else if (DebugUtil.DEBUG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("event:");
                    sb.append(string2);
                    sb.append(", param:");
                    sb.append(params2);
                    sb.append(", not implement");
                    BdpLogger.d("OneBullet", StringBuilderCache.release(sb));
                }
            }
        }
        String str = this.c;
        Object[] objArr = new Object[1];
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onReceiveJsEvent container_id=");
        sb2.append(this.a.LIZ);
        sb2.append(" eventName=");
        sb2.append(jsEvent.getEventName());
        sb2.append(" param=");
        XReadableMap params4 = jsEvent.getParams();
        if (params4 != null) {
            map2 = params4.toMap();
        } else {
            map2 = null;
        }
        sb2.append(map2);
        objArr[0] = StringBuilderCache.release(sb2);
        BdpLogger.i(str, objArr);
    }

    public C2226631Byc(C2226501ByP bdpBulletContext, InterfaceC2226661Byf interfaceC2226661Byf) {
        Intrinsics.checkNotNullParameter(bdpBulletContext, "bdpBulletContext");
        this.a = bdpBulletContext;
        this.b = interfaceC2226661Byf;
        this.c = "OneBullet_EVENT_Subscriber";
    }
}
