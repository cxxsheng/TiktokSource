package X;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.ies.web.jsbridge2.PermissionGroup;
import com.bytedance.ies.web.jsbridge2.TimeLineEvent;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.crossplatform.CrossPlatformServiceImpl;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pYb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1520340pYb {
    public static final long LIZ = System.currentTimeMillis();

    /* JADX WARN: Type inference failed for: r13v0, types: [X.0pYa] */
    public static List<String> LIZ(List<String> list, boolean z) throws JSONException {
        HashSet hashSet;
        long jCurrentTimeMillis;
        String strC;
        HashSet hashSet2 = new HashSet();
        List<String> jsbSafeHost = LocalTest.get().getJsbSafeHost();
        if (jsbSafeHost != null) {
            hashSet2.addAll(jsbSafeHost);
        }
        boolean booleanValue = SettingsManager.getInstance().getBooleanValue("jsb_ignore_gecko_safe_host", true);
        if (!z || !booleanValue) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            String[] strArr = new String[1];
            do {
                ?? r13 = new InterfaceC1520390pYg() { // from class: X.0pYa
                    public final String LIZ() {
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("jsbridge2-permission", 1).getString("com.bytedance.ies.web.jsbridge2.PermissionConfigRepository.permission_config_response", "");
                    }

                    @Override // X.InterfaceC1520390pYg
                    public final void write(String str, String str2) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("jsbridge2-permission", 1).storeString(str, str2);
                    }
                };
                String geckoAccessKey = CrossPlatformServiceImpl.LIZIZ().getGeckoAccessKey();
                C1520300pYX c1520300pYX = JsBridge2.LJI;
                hashSet = null;
                List<TimeLineEvent> list2 = null;
                hashSet = null;
                if (list != null && !list.isEmpty()) {
                    HashSet hashSet3 = new HashSet();
                    C1520290pYW c1520290pYW = JsBridge2.LJII;
                    if (c1520290pYW.LIZ() != null) {
                        c1520290pYW.LIZ();
                        Iterator<String> it = list.iterator();
                        while (it.hasNext()) {
                            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) c1520290pYW.LIZ().LIZJ(it.next(), list2).LIZ;
                            if (!concurrentHashMap.isEmpty()) {
                                for (Map.Entry entry : concurrentHashMap.entrySet()) {
                                    Iterator it2 = ((List) entry.getValue()).iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            break;
                                        }
                                        if (((C1520210pYO) it2.next()).LIZIZ != PermissionGroup.PUBLIC) {
                                            hashSet3.add(entry.getKey());
                                            list2 = null;
                                            break;
                                        }
                                        list2 = null;
                                    }
                                }
                            }
                        }
                    }
                    if (hashSet3.isEmpty() && !TextUtils.isEmpty(geckoAccessKey)) {
                        try {
                            String strLIZ = r13.LIZ();
                            if (strLIZ != null && !strLIZ.isEmpty()) {
                                JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(JSONObjectProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONObject(new JSONObject(strLIZ), "data"), "packages"), geckoAccessKey);
                                for (String str : list) {
                                    for (int i = 0; i < jSONArray.length(); i++) {
                                        JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                                        String string = JSONObjectProtectorUtils.getString(jSONObject, "channel");
                                        if ("host".equals(str)) {
                                            strC = "_jsb_auth";
                                        } else {
                                            new StringBuilder();
                                            strC = O.C("_jsb_auth.", str);
                                        }
                                        if (string.equals(strC)) {
                                            Iterator<String> itKeys = JSONObjectProtectorUtils.getJSONObject(jSONObject, MiPushMessage.KEY_CONTENT).keys();
                                            while (itKeys.hasNext()) {
                                                hashSet3.add(itKeys.next());
                                            }
                                        }
                                    }
                                }
                            }
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.web.jsb2.JsBridge2", "getSafeHostSet", "org/json/JSONException", ProfileManager.VERSION);
                        }
                    }
                    hashSet = hashSet3;
                }
                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                if (!hashSet.isEmpty() || System.currentTimeMillis() - LIZ > PageSessionHandleDelay.DEFAULT) {
                    break;
                }
            } while (jCurrentTimeMillis < 2000);
            if (hashSet.isEmpty()) {
                try {
                    int size = hashSet.size();
                    String string2 = hashSet.toString();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("size", size);
                    jSONObject2.put(MiPushMessage.KEY_CONTENT, string2);
                    if (!TextUtils.isEmpty(strArr[0])) {
                        jSONObject2.put("response", strArr);
                    }
                    MonitorUtils.monitorCommonLog("jsb_config_log", jSONObject2);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.web.jsc1", "rmo", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else {
                hashSet2.addAll(hashSet);
            }
        }
        return new ArrayList(hashSet2);
    }
}
