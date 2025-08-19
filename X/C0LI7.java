package X;

import Y.AComparatorS66S0000000_12;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0LI7, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LI7 {

    @SerializedName("open_time_points")
    public ArrayList<C0LIA> LIZ = new ArrayList<>();

    @SerializedName("open_mob_params")
    public JSONObject LIZIZ = new JSONObject();

    public final String LJII() {
        try {
            return GsonUtil.toJson(this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ope47.extradata.OpenExtraData", "tj", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public final void LIZ(String str) throws JSONException {
        LIZIZ(new C0LIA(str, System.currentTimeMillis()), null);
    }

    public static C0LI7 LIZLLL(String str) {
        try {
            return (C0LI7) GsonUtil.fromJson(str, C0LI7.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ope47.extradata.OpenExtraData", "formJson", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final boolean LIZJ(String str) {
        try {
            JSONObject jSONObject = this.LIZIZ;
            if (jSONObject == null) {
                return false;
            }
            if (!jSONObject.has(str)) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ope47.extradata.OpenExtraData", "containMobParam", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public final void LJFF(int i) throws JSONException {
        try {
            this.LIZIZ.put("error_code", i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ope47.extradata.OpenExtraData", "putMobIntParam", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJ(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            try {
                JSONObject jSONObject2 = this.LIZIZ;
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                    this.LIZIZ = jSONObject2;
                }
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject2.put(next, jSONObject.opt(next));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ope47.extradata.OpenExtraData", "mergeMobParam", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void LJI(String str, String str2) throws JSONException {
        try {
            this.LIZIZ.put(str, str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ope47.extradata.OpenExtraData", "putMobStringParam", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZIZ(C0LIA c0lia, JSONObject jSONObject) throws JSONException {
        EventJsonBuilder eventJsonBuilderNewBuilder;
        Iterator<String> itKeys;
        Object objOpt;
        synchronized (this) {
            this.LIZ.add(c0lia);
        }
        String strLIZ = c0lia.LIZ();
        ArrayList<C0LI8> arrayList = C0LI6.LIZ;
        if (strLIZ != null) {
            if (!C0LI5.LIZ().LIZJ().contains(strLIZ)) {
                C535900KtF.LIZ("OpenExtraUtils", "point=" + strLIZ + ", not in mobStages");
                return;
            }
            JSONObject jSONObject2 = this.LIZIZ;
            if (jSONObject2 != null) {
                eventJsonBuilderNewBuilder = EventJsonBuilder.fromJSONObject(jSONObject2);
                Intrinsics.checkNotNullExpressionValue(eventJsonBuilderNewBuilder, "fromJSONObject(...)");
            } else {
                eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                Intrinsics.checkNotNullExpressionValue(eventJsonBuilderNewBuilder, "newBuilder(...)");
            }
            HashMap map = new HashMap();
            if (this.LIZ != null) {
                ArrayList arrayList2 = new ArrayList(this.LIZ);
                Collections.sort(arrayList2, new AComparatorS66S0000000_12(29));
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = new StringBuilder();
                Iterator it = arrayList2.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    C0LIA c0lia2 = (C0LIA) next;
                    sb.append(c0lia2.LIZ());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb2.append(c0lia2.LIZIZ());
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    if (!map.containsKey(c0lia2.LIZ())) {
                        map.put(c0lia2.LIZ(), c0lia2);
                    }
                }
                if (sb.length() > 0) {
                    sb.delete(sb.length() - 1, sb.length());
                    sb2.delete(sb2.length() - 1, sb2.length());
                }
                eventJsonBuilderNewBuilder.addValuePair("stages", sb.toString());
                eventJsonBuilderNewBuilder.addValuePair("stages_timestamp", sb2.toString());
                ArrayList<C0LI9> arrayListLIZIZ = C0LI5.LIZ().LIZIZ();
                if (arrayListLIZIZ != null) {
                    Iterator<C0LI9> it2 = arrayListLIZIZ.iterator();
                    while (it2.hasNext()) {
                        C0LI9 next2 = it2.next();
                        if (next2 != null && next2.LIZJ() != null && next2.LIZ() != null && next2.LIZIZ() != null) {
                            C0LIA c0lia3 = (C0LIA) map.get(next2.LIZJ());
                            C0LIA c0lia4 = (C0LIA) map.get(next2.LIZ());
                            if (c0lia3 != null && c0lia4 != null) {
                                eventJsonBuilderNewBuilder.addValuePair(next2.LIZIZ(), Long.valueOf(c0lia4.LIZIZ() - c0lia3.LIZIZ()));
                            }
                        }
                    }
                }
                Iterator<C0LI8> it3 = C0LI6.LIZ.iterator();
                while (it3.hasNext()) {
                    C0LI8 next3 = it3.next();
                    C0LIA c0lia5 = (C0LIA) map.get(next3.LIZIZ);
                    C0LIA c0lia6 = (C0LIA) map.get(next3.LIZJ);
                    if (c0lia5 != null && c0lia6 != null) {
                        eventJsonBuilderNewBuilder.addValuePair(next3.LIZ, Long.valueOf(c0lia6.LIZIZ() - c0lia5.LIZIZ()));
                    }
                }
            }
            eventJsonBuilderNewBuilder.addValuePair("current_stage", strLIZ);
            if (jSONObject != null && jSONObject.length() > 0) {
                Iterator<String> itKeys2 = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                while (itKeys2.hasNext()) {
                    String next4 = itKeys2.next();
                    try {
                        eventJsonBuilderNewBuilder.getHasMap().put(next4, jSONObject.opt(next4));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ope47.extradata.OpenExtraUtils", "mobTimePoint", "java/lang/Exception", ProfileManager.VERSION);
                        C535900KtF.LIZJ("OpenExtraUtils", "mobTimePoint key=" + next4 + ", value=" + jSONObject.opt(next4), null);
                    }
                }
            }
            C535900KtF.LIZ("OpenExtraUtils", "point=".concat(strLIZ));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dysdk_call_timeline", eventJsonBuilderNewBuilder.build(), "com.ss.android.ugc.aweme.openplatform.opensdk.extradata.OpenExtraUtils", "com.ss.android.ugc.aweme.openplatform.opensdk.extradata.OpenExtraUtils", "mobTimePoint", "(Lcom/ss/android/ugc/aweme/openplatform/opensdk/extradata/OpenExtraData;Ljava/lang/String;Lorg/json/JSONObject;)V", ProfileManager.VERSION);
            if (!Intrinsics.areEqual(strLIZ, "douyin_call_sdk") || this.LIZIZ == null) {
                return;
            }
            List<String> listMutableListOf = C0LI6.LIZIZ;
            if (listMutableListOf == null) {
                listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("action_id", "api_name", "open_from", "current_stage", "client_key", "error_code", "error_msg", "call_host_name", "open_share_from", "auth_type");
                List<String> listLIZ = C0LI5.LIZ().LIZ();
                if (listLIZ != null) {
                    listMutableListOf.addAll(listLIZ);
                }
                C0LI6.LIZIZ = listMutableListOf;
            }
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObject4 = this.LIZIZ;
            if (jSONObject4 != null && (itKeys = jSONObject4.keys()) != null) {
                while (itKeys.hasNext()) {
                    String next5 = itKeys.next();
                    if (listMutableListOf.contains(next5)) {
                        try {
                            JSONObject jSONObject5 = this.LIZIZ;
                            if (jSONObject5 != null) {
                                objOpt = jSONObject5.opt(next5);
                            } else {
                                objOpt = null;
                            }
                            jSONObject3.put(next5, objOpt);
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.o.ope47.extradata.OpenExtraUtils", "filterMobParams", "java/lang/Exception", ProfileManager.VERSION);
                            C535900KtF.LIZJ("OpenExtraUtils", "filterMobParams", e2);
                        }
                    }
                }
            }
            this.LIZIZ = jSONObject3;
        }
    }
}
