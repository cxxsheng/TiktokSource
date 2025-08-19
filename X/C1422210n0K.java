package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.annie.bridge.method.DownloadFileMethod;
import com.bytedance.android.annie.bridge.method.SaveDataURLMethod;
import com.bytedance.android.annie.bridge.method.StorageMethods;
import com.bytedance.android.annie.bridge.method.permission.OpenPermissionSettingsMethod;
import com.bytedance.android.annie.bridge.method.permission.RequestPermissionMethod;
import com.bytedance.android.annie.container.fragment.IInnerHybridFragment;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0n0K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1422210n0K {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final Map<String, IJavaMethod> LIZ(JSBridgeManager manager, IHybridComponent mHybridComponent) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(mHybridComponent, "mHybridComponent");
        final WeakReference weakReference = new WeakReference(manager.getActivity());
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("openLive", new IJavaMethod(weakReference) { // from class: X.0VxA
            public final WeakReference<Context> a;

            {
                this.a = weakReference;
            }

            @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
            public final void call(JsMsg jsMsg, JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2;
                jSONObject.put("code", 0);
                String strOptString = jsMsg.params.optString("type");
                if (TextUtils.isEmpty(strOptString)) {
                    jSONObject.put("code", 0);
                    return;
                }
                if (jsMsg.params.has("args")) {
                    jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jsMsg.params, "args");
                } else {
                    jSONObject2 = null;
                }
                if ("scheme".equals(strOptString)) {
                    if (jSONObject2 == null) {
                        jSONObject.put("code", 0);
                        return;
                    }
                    String string = JSONObjectProtectorUtils.getString(jSONObject2, "url");
                    Context context = this.a.get();
                    if (context == null) {
                        return;
                    }
                    C839040Wp1.LIZ.LJLJL(context, Uri.parse(string), null, null);
                }
            }
        }));
    }

    @JvmStatic
    public static final Map<String, BaseStatelessMethod<?, ?>> LIZJ(JSBridgeManager jsBridgeManager, IHybridComponent component) {
        Intrinsics.checkNotNullParameter(jsBridgeManager, "jsBridgeManager");
        Intrinsics.checkNotNullParameter(component, "component");
        return MapsKt__MapsKt.mapOf(TuplesKt.to("closeAndOpen", new C1421160myd(jsBridgeManager.getActivity())), TuplesKt.to("sendLogV3", new C937960aPH()), TuplesKt.to("toast", new C1422710n18()), TuplesKt.to("reportAppLog", new C937960aPH()));
    }

    @JvmStatic
    public static final Map<String, BaseStatefulMethod.Provider> LIZIZ(final JSBridgeManager jsBridgeManager, final IHybridComponent component) {
        Intrinsics.checkNotNullParameter(jsBridgeManager, "jsBridgeManager");
        Intrinsics.checkNotNullParameter(component, "component");
        Map<String, BaseStatefulMethod.Provider> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("getContainerID", new BaseStatefulMethod.Provider() { // from class: X.0myl
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1421230myk(component);
            }
        }), TuplesKt.to("canIUse", new BaseStatefulMethod.Provider() { // from class: X.0n0P
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1430100nD3(jsBridgeManager);
            }
        }), TuplesKt.to("fetch", new BaseStatefulMethod.Provider() { // from class: X.0n0c
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1429520nC7();
            }
        }), TuplesKt.to("appInfo", new BaseStatefulMethod.Provider() { // from class: X.0n0d
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1483750oba();
            }
        }), TuplesKt.to("connectSocket", new BaseStatefulMethod.Provider() { // from class: X.0n0Q
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1422410n0e(component);
            }
        }), TuplesKt.to("closeSocket", new BaseStatefulMethod.Provider() { // from class: X.0n0E
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1422140n0D(component);
            }
        }), TuplesKt.to("sendSocketData", new BaseStatefulMethod.Provider() { // from class: X.0n0I
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1422170n0G(component);
            }
        }), TuplesKt.to("open", new BaseStatefulMethod.Provider() { // from class: X.0n0R
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1557090qVs(component);
            }
        }), TuplesKt.to("request", new BaseStatefulMethod.Provider() { // from class: X.0n0S
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1429840nCd();
            }
        }), TuplesKt.to("vibrate", new BaseStatefulMethod.Provider() { // from class: X.07NE
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C07NC();
            }
        }), TuplesKt.to("getAppInfo", new BaseStatefulMethod.Provider() { // from class: X.0n0T
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1483730obY();
            }
        }), TuplesKt.to("setStorageItem", new BaseStatefulMethod.Provider() { // from class: X.0PKl
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new StorageMethods.SetStorageItemMethod();
            }
        }), TuplesKt.to("getStorageItem", new BaseStatefulMethod.Provider() { // from class: X.0PKi
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new StorageMethods.GetStorageItemMethod();
            }
        }), TuplesKt.to("removeStorageItem", new BaseStatefulMethod.Provider() { // from class: X.0PKg
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new StorageMethods.RemoveStorageItemMethod();
            }
        }), TuplesKt.to("showToast", new BaseStatefulMethod.Provider() { // from class: X.0n0W
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1422650n12();
            }
        }), TuplesKt.to("downloadFile", new BaseStatefulMethod.Provider() { // from class: X.0n0L
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new DownloadFileMethod(component);
            }
        }), TuplesKt.to("saveDataURL", new BaseStatefulMethod.Provider() { // from class: X.0n0M
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new SaveDataURLMethod(component);
            }
        }), TuplesKt.to("preloadResource", new BaseStatefulMethod.Provider() { // from class: X.0n0Z
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1534380pvF();
            }
        }), TuplesKt.to("getCurrentTime", new BaseStatefulMethod.Provider() { // from class: X.0PFy
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C646130PFw();
            }
        }), TuplesKt.to("getDeviceStats", new BaseStatefulMethod.Provider() { // from class: X.0mnF
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1414090mnE();
            }
        }), TuplesKt.to("saveTemplate", new BaseStatefulMethod.Provider() { // from class: X.0n0N
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1E6C(component);
            }
        }), TuplesKt.to("prerender", new BaseStatefulMethod.Provider() { // from class: X.0myw
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1421340myv();
            }
        }), TuplesKt.to("pia.rendering.execute", new BaseStatefulMethod.Provider() { // from class: X.0myL
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1420960myJ();
            }
        }), TuplesKt.to("startSpeechRecognition", new BaseStatefulMethod.Provider() { // from class: X.0n0O
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1E4U(jsBridgeManager);
            }
        }), TuplesKt.to("stopSpeechRecognition", new BaseStatefulMethod.Provider() { // from class: X.0n0A
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1422090n08();
            }
        }), TuplesKt.to("openPermissionSettings", new BaseStatefulMethod.Provider() { // from class: X.0n0b
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new OpenPermissionSettingsMethod();
            }
        }));
        if (!component.isPopup()) {
            mapMutableMapOf.put("close", new BaseStatefulMethod.Provider() { // from class: X.0mya
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1421110myY(new WeakReference(jsBridgeManager.getActivity()));
                }
            });
        }
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("checkPermission", new BaseStatefulMethod.Provider() { // from class: X.0n0Y
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1518600pVn();
            }
        }), TuplesKt.to("requestPermission", new BaseStatefulMethod.Provider() { // from class: X.0n0k
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new RequestPermissionMethod((IInnerHybridFragment) null);
            }
        }), TuplesKt.to("createCalendarEvent", new BaseStatefulMethod.Provider() { // from class: X.0n0j
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C21305618Jf((IInnerHybridFragment) null);
            }
        }), TuplesKt.to("deleteCalendarEvent", new BaseStatefulMethod.Provider() { // from class: X.0n0l
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C21306118Jk((IInnerHybridFragment) null);
            }
        }), TuplesKt.to("readCalendarEvent", new BaseStatefulMethod.Provider() { // from class: X.0n0m
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C21305718Jg((IInnerHybridFragment) null);
            }
        }), TuplesKt.to("makePhoneCall", new BaseStatefulMethod.Provider() { // from class: X.0n0a
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1422840n1L();
            }
        }), TuplesKt.to("scanCode", new BaseStatefulMethod.Provider() { // from class: X.0mzu
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1421930mzs();
            }
        }), TuplesKt.to("reportALog", new BaseStatefulMethod.Provider() { // from class: X.0mzR
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1431090nEe();
            }
        }), TuplesKt.to("getUserInfo", new BaseStatefulMethod.Provider() { // from class: X.0mzn
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1421860mzl();
            }
        }), TuplesKt.to("login", new BaseStatefulMethod.Provider() { // from class: X.0mzh
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1421840mzj(new WeakReference(jsBridgeManager.getActivity()), null);
            }
        }), TuplesKt.to("logout", new BaseStatefulMethod.Provider() { // from class: X.0mzq
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1421890mzo((WeakReference<Activity>) new WeakReference(jsBridgeManager.getActivity()));
            }
        }), TuplesKt.to("showModal", new BaseStatefulMethod.Provider() { // from class: X.0n0U
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1422580n0v();
            }
        }), TuplesKt.to("chooseMedia", new BaseStatefulMethod.Provider() { // from class: X.0n07
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1422060n05();
            }
        }), TuplesKt.to("uploadFile", new BaseStatefulMethod.Provider() { // from class: X.0n0V
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1457380nv3();
            }
        }), TuplesKt.to("chooseAndUpload", new BaseStatefulMethod.Provider() { // from class: X.0n00
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1421990mzy();
            }
        }), TuplesKt.to("getSettings", new BaseStatefulMethod.Provider() { // from class: X.0n0X
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1422890n1Q();
            }
        }));
        if (Intrinsics.areEqual(component.getBizKey(), "webcast")) {
            return mapMutableMapOf;
        }
        return MapsKt__MapsKt.plus(mapMutableMapOf, mapMapOf);
    }
}
