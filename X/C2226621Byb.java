package X;

import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.lynx.OneBullet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.guide.RevisitGuideService;
import com.tt.miniapp.lynx.BulletLocation;
import com.tt.miniapp.lynx.EventSubscriber;
import com.tt.miniapp.lynx.IBulletLifecycleListener;
import com.tt.miniapp.trust.BulletEventHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Byb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2226621Byb implements JsEventSubscriber {
    public final /* synthetic */ C2226501ByP a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ C2226541ByT c;
    public final /* synthetic */ BulletLocation d;
    public final /* synthetic */ IBulletLifecycleListener e;
    public final /* synthetic */ BdpAppContext f;

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        String strOptString;
        String string;
        Map<String, ? extends Object> map;
        String strOptString2;
        Long lValueOf;
        Long lValueOf2;
        XReadableArray xReadableArrayOptArray;
        String strOptString3;
        long jOptInt;
        boolean z;
        String string2;
        Map<String, Object> map2;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        String eventName = jsEvent.getEventName();
        if (Intrinsics.areEqual(eventName, "ma_publish_to_tma_event")) {
            BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(this.a.LIZIZ);
            if (appContextByAppId != null) {
                JSONObject jSONObject = new JSONObject();
                XReadableMap params = jsEvent.getParams();
                if (params != null && (map2 = params.toMap()) != null) {
                    for (Map.Entry<String, Object> entry : map2.entrySet()) {
                        JsonUtils.Companion.safePutObj(jSONObject, entry.getKey(), entry.getValue());
                    }
                }
                C1794020wg1.LIZ(appContextByAppId, jsEvent.getEventName(), jSONObject);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(eventName, "ma_publish_to_client_event")) {
            XReadableMap params2 = jsEvent.getParams();
            if (params2 == null || (strOptString = XCollectionsKt.optString(params2, "containerId", "")) == null) {
                strOptString = "";
            }
            if (Intrinsics.areEqual(strOptString, this.a.LIZ)) {
                if (params2 == null || (string = params2.getString("eventName")) == null) {
                    string = "";
                }
                boolean z2 = true;
                boolean z3 = false;
                if (Intrinsics.areEqual(string, "pageReady")) {
                    if (C2226341By9.LIZJ(strOptString) != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    String str = "0";
                    if (z) {
                        AtomicBoolean atomicBoolean = this.b;
                        if (atomicBoolean != null && atomicBoolean.compareAndSet(true, false)) {
                            if (params2 != null && (string2 = params2.getString("code")) != null) {
                                str = string2;
                            }
                            if (Intrinsics.areEqual(ProfileManager.VERSION, str)) {
                                boolean z4 = OneBullet.LIZ;
                                C2226501ByP c2226501ByP = this.a;
                                C2226541ByT c2226541ByT = this.c;
                                Intrinsics.checkNotNull(c2226541ByT);
                                BulletLocation bulletLocation = this.d;
                                Intrinsics.checkNotNull(bulletLocation);
                                OneBullet.LJFF(c2226501ByP, c2226541ByT, bulletLocation, this.e);
                            } else {
                                IBulletLifecycleListener iBulletLifecycleListener = this.e;
                                if (iBulletLifecycleListener != null) {
                                    iBulletLifecycleListener.onClose(this.a.LIZ);
                                }
                            }
                        } else {
                            z2 = false;
                        }
                        z3 = z2;
                    }
                    BulletEventHelper bulletEventHelper = BulletEventHelper.INSTANCE;
                    BdpAppContext bdpAppContext = this.f;
                    C2226501ByP c2226501ByP2 = this.a;
                    String str2 = c2226501ByP2.LIZ;
                    String str3 = c2226501ByP2.LJFF;
                    BulletEventHelper.OPERATIONTYPE operationtype = BulletEventHelper.OPERATIONTYPE.OPEN;
                    BulletEventHelper.STAGE stage = BulletEventHelper.STAGE.PAGEREADY;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("containerId:");
                    sb.append(strOptString);
                    sb.append(",hasContainer:");
                    sb.append(z);
                    sb.append(",canReceive:");
                    sb.append(z3);
                    sb.append(",code:");
                    sb.append(str);
                    bulletEventHelper.mpDynamicContainerStage(bdpAppContext, str2, str3, operationtype, stage, StringBuilderCache.release(sb));
                    return;
                }
                if (Intrinsics.areEqual(string, "guideWindowClose")) {
                    RevisitGuideService revisitGuideService = (RevisitGuideService) this.f.getService(RevisitGuideService.class);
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
                            XReadableMap map3 = xReadableArrayOptArray.getMap(i);
                            if (map3 == null || (strOptString3 = XCollectionsKt.optString(map3, "item", "")) == null) {
                                strOptString3 = "";
                            }
                            if (map3 != null) {
                                jOptInt = XCollectionsKt.optInt(map3, "status", 0);
                            } else {
                                jOptInt = 0;
                            }
                            arrayList.add(new C2226701Byj(strOptString3, jOptInt));
                        }
                        c2227361Bzn.LJIIIZ = arrayList;
                    }
                    revisitGuideService.uploadUseInfoAfterWindowClose(true, strOptString, c2227361Bzn);
                    return;
                }
                if (OneBullet.LIZIZ().keySet().contains(string)) {
                    CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) OneBullet.LIZIZ().get(string);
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
                            eventSubscriber.onReceiveEvent(string, map);
                        }
                        return;
                    }
                    return;
                }
                if (DebugUtil.DEBUG) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("event:");
                    sb2.append(string);
                    sb2.append(", param:");
                    sb2.append(params2);
                    sb2.append(", not implement");
                    BdpLogger.d("OneBullet", StringBuilderCache.release(sb2));
                }
            }
        }
    }

    public C2226621Byb(C2226501ByP c2226501ByP, C2226541ByT c2226541ByT, BdpAppContext bdpAppContext, BulletLocation bulletLocation, IBulletLifecycleListener iBulletLifecycleListener, AtomicBoolean atomicBoolean) {
        this.a = c2226501ByP;
        this.b = atomicBoolean;
        this.c = c2226541ByT;
        this.d = bulletLocation;
        this.e = iBulletLifecycleListener;
        this.f = bdpAppContext;
    }
}
