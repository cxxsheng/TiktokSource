package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.025S, reason: invalid class name */
/* loaded from: classes.dex */
public final class C025S {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3;
        Pair pair;
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkExpressionValueIsNotNull(itKeys, "data.keys()");
        int i = 0;
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            i++;
            if (jSONObject2.has(key)) {
                Object objOpt = jSONObject2.opt(key);
                if ((objOpt instanceof String) && Intrinsics.areEqual(objOpt, "NULL")) {
                    Intrinsics.checkExpressionValueIsNotNull(key, "key");
                    arrayList.add(key);
                } else if (objOpt instanceof JSONObject) {
                    Object objOpt2 = jSONObject.opt(key);
                    if ((objOpt2 instanceof JSONObject) && LIZ((JSONObject) objOpt2, (JSONObject) objOpt)) {
                        Intrinsics.checkExpressionValueIsNotNull(key, "key");
                        arrayList.add(key);
                    }
                    if (objOpt2 instanceof String) {
                        String str = (String) objOpt2;
                        try {
                            jSONObject3 = new JSONObject(str);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.bt.im.ev.EventOfflineHandler", "tryTransToObject", "java/lang/Exception", ProfileManager.VERSION);
                            jSONObject3 = null;
                        }
                        if (jSONObject3 != null) {
                            pair = new Pair(0, jSONObject3);
                        } else {
                            try {
                                pair = new Pair(1, new JSONObject(URLDecoder.decode(str, "UTF-8")));
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.a.bt.im.ev.EventOfflineHandler", "tryTransToObject", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                        if (LIZ((JSONObject) pair.getSecond(), (JSONObject) objOpt)) {
                            Intrinsics.checkExpressionValueIsNotNull(key, "key");
                            arrayList.add(key);
                        } else {
                            int iIntValue = ((Number) pair.getFirst()).intValue();
                            if (iIntValue == 0) {
                                Intrinsics.checkExpressionValueIsNotNull(key, "key");
                                linkedHashMap.put(key, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) pair.getSecond()));
                            } else if (iIntValue == 1) {
                                try {
                                    String strEncode = URLEncoder.encode(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) pair.getSecond()), "UTF-8");
                                    if (strEncode != null) {
                                        Intrinsics.checkExpressionValueIsNotNull(key, "key");
                                        linkedHashMap.put(key, strEncode);
                                    }
                                } catch (Exception e3) {
                                    CatcherTrace.reportThrowable(e3, "c.b.a.bt.im.ev.EventOfflineHandler", "innerOffline", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }
                    }
                }
            }
        }
        if (i == arrayList.size()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            jSONObject.remove((String) it.next());
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str2 = (String) entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                jSONObject.put(str2, value);
            }
        }
        return false;
    }
}
