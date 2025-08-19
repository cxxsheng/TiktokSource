package X;

import android.net.Uri;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.02Pt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C626602Pt {
    public static final String LIZ(String link, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            link = C626502Ps.LIZLLL(link, params);
            return link;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.t.add4", "aecsceidparfolin", "java/lang/Exception", ProfileManager.VERSION);
            return link;
        }
    }

    public static final String LIZJ(String ecomSceneId, String str) {
        Intrinsics.checkNotNullParameter(ecomSceneId, "ecomSceneId");
        if (str == null) {
            return ecomSceneId;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) ecomSceneId, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            String str2 = (String) obj;
            if (str2.length() > 0 && !Intrinsics.areEqual(str2, str)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.plus((Collection<? extends String>) CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList), str), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    public static final String LIZIZ(String url, String ecomSceneId) {
        Map<String, String> mapEmptyMap;
        String jSONString;
        boolean z;
        Iterator<String> itKeys;
        String string;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(ecomSceneId, "ecomSceneId");
        try {
            Uri uri = Uri.parse(url);
            Intrinsics.checkNotNull(uri);
            mapEmptyMap = C626502Ps.LJI(uri);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.t.add4", "glinp", "java/lang/Exception", ProfileManager.VERSION);
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        String str = mapEmptyMap.get("entrance_info");
        if (str instanceof String) {
            jSONString = str;
        } else {
            jSONString = null;
        }
        Map params = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ecom_scene_id", ecomSceneId));
        Intrinsics.checkNotNullParameter(params, "params");
        if (jSONString == null) {
            jSONString = ECHybridGsonUtilKt.toJSONString(params);
        } else {
            if (jSONString.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                jSONString = ECHybridGsonUtilKt.toJSONString(params);
            } else {
                try {
                    JSONObject jSONObjectOrNull = ECHybridGsonUtilKt.toJSONObjectOrNull(jSONString);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (jSONObjectOrNull != null && (itKeys = jSONObjectOrNull.keys()) != null) {
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            Object objOpt = jSONObjectOrNull.opt(next);
                            if (objOpt != null) {
                                string = objOpt.toString();
                            } else {
                                string = null;
                            }
                            if (string != null && next != null) {
                                linkedHashMap.put(next, string);
                            }
                        }
                    }
                    linkedHashMap.putAll(params);
                    jSONString = ECHybridGsonUtilKt.toJSONString(linkedHashMap);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.sh.ma.ho.t.add4", "mod3p", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        return LIZ(url, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("entrance_info", jSONString)));
    }
}
