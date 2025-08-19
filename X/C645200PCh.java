package X;

import com.bef.effectsdk.EffectABConfig;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.effect.IVideoEffectProcessor;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0PCh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C645200PCh implements InterfaceC645240PCl {
    public static final C645200PCh LIZ = new C645200PCh();
    public static List<C645230PCk> LIZIZ = CollectionsKt__CollectionsKt.emptyList();
    public static Map<String, ? extends Object> LIZJ = MapsKt__MapsKt.emptyMap();
    public static JSONObject LIZLLL;

    public final JSONObject LIZ() {
        if (LIZIZ.isEmpty()) {
            LJ();
        }
        if (LIZJ.isEmpty()) {
            LIZLLL();
        }
        if (LIZLLL == null) {
            LIZIZ();
        }
        return LIZLLL;
    }

    public final void LIZJ() {
        ALogger.i("LiveEffectAbHelper", "begin build data");
        LJ();
        LIZLLL();
        TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.0PCi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C645200PCh.LIZ.getClass();
                C645200PCh.LIZIZ();
            }
        });
        ALogger.i("LiveEffectAbHelper", "end build data");
    }

    public final void LJFF() {
        ALogger.i("LiveEffectAbHelper", "begin build data");
        LJ();
        LIZLLL();
        LIZIZ();
        ALogger.i("LiveEffectAbHelper", "end build data");
    }

    public static void LIZLLL() {
        Object obj;
        ALogger.i("LiveEffectAbHelper", "begin build data from config setting");
        try {
            JSONObject jSONObject = new JSONObject(C645220PCj.LIZ.getValue());
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObject.opt(next);
                if (objOpt != null) {
                    map.put(next, objOpt);
                }
            }
            Result.m1866constructorimpl(map);
            obj = map;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.ef.ut.liv130", "pre2abstrfconset", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = null;
        }
        Map<String, ? extends Object> mapEmptyMap = (HashMap) obj2;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        LIZJ = mapEmptyMap;
        ALogger.i("LiveEffectAbHelper", "end build data from config setting");
    }

    public static void LJ() {
        Object obj;
        String strOptString;
        ALogger.i("LiveEffectAbHelper", "begin build data from live core");
        try {
            JSONArray jSONArray = new JSONArray(EffectABConfig.requestABInfoWithLicense("live"));
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("key")) != null) {
                    jSONObjectOptJSONObject.optInt("dataType", -1);
                    String strOptString2 = jSONObjectOptJSONObject.optString(MiPushMessage.KEY_DESC, "");
                    Intrinsics.checkNotNull(strOptString2);
                    arrayList.add(new C645230PCk(strOptString, strOptString2));
                }
            }
            Result.m1866constructorimpl(arrayList);
            obj = arrayList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.ef.ut.liv130", "pre2abstrflivcor", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = null;
        }
        List<C645230PCk> listEmptyList = (ArrayList) obj2;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        LIZIZ = listEmptyList;
        ALogger.i("LiveEffectAbHelper", "end build data from live core");
    }

    public static void LIZIZ() {
        Object obj;
        Object obj2;
        try {
            JSONObject jSONObject = new JSONObject();
            int size = LIZIZ.size();
            for (int i = 0; i < size; i++) {
                String str = LIZIZ.get(i).LIZ;
                if (LIZJ.containsKey(str) && (obj2 = LIZJ.get(str)) != null) {
                    ALogger.i("LiveEffectAbHelper", "put via setting, " + str + ": " + obj2);
                    jSONObject.put(str, obj2);
                }
            }
            Result.m1866constructorimpl(jSONObject);
            obj = jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.ef.ut.liv130", "loefabset", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
        if (thM1869exceptionOrNullimpl != null) {
            ALogger.e("LiveEffectAbHelper", "load effect ab from config failed: " + thM1869exceptionOrNullimpl);
        }
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj3 = obj;
        if (zM1872isFailureimpl) {
            obj3 = null;
        }
        JSONObject jSONObject2 = (JSONObject) obj3;
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        LIZLLL = jSONObject2;
        ALogger.i("LiveEffectAbHelper", "effectAbJson: " + LIZLLL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0PCf] */
    public final void LJI(InterfaceC639450Ovs liveStream) {
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        ?? r2 = new IVideoEffectProcessor.IEffectInfoChangeListener() { // from class: X.0PCf
            @Override // com.ss.avframework.effect.IVideoEffectProcessor.IEffectInfoChangeListener
            public final void onLicenseInfoChange(String str, int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("license: ");
                sb.append(str);
                sb.append(", result: ");
                sb.append(i);
                ALogger.i("LiveEffectAbHelper", StringBuilderCache.release(sb));
            }

            @Override // com.ss.avframework.effect.IVideoEffectProcessor.IEffectInfoChangeListener
            public final void onEffectInfoChange(String str, String str2, int i, int i2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("key: ");
                sb.append(str);
                sb.append(", value: ");
                sb.append(str2);
                sb.append(", dataType: ");
                sb.append(i);
                sb.append(", result: ");
                sb.append(i2);
                ALogger.i("LiveEffectAbHelper", StringBuilderCache.release(sb));
            }
        };
        ALogger.i("LiveEffectAbHelper", "begin set ab data to effect");
        if (LIZLLL == null) {
            LIZIZ();
        }
        liveStream.LJIL(LIZLLL, r2);
        ALogger.i("LiveEffectAbHelper", "end set ab data to effect");
    }
}
