package com.bytedance.android.live.platformplayer.effect;

import X.C0ZU5;
import X.C645220PCj;
import X.C907310Zbq;
import X.C935280aKx;
import X.C935350aL4;
import com.bef.effectsdk.EffectABConfig;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.platformplayer.effect.LivePlayerEffectHelper;
import com.bytedance.android.livesdk.utils.EnterOptimizeUtil;
import com.bytedance.android.livesdkapi.roomplayer.PlayerEffectLogLevel;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectCallback;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectInitConfigBuilder;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectMessageListener;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectResourceFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LivePlayerEffectHelper implements IPlayerEffectHelper {
    public String LJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(93));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(194));
    public List<C907310Zbq> LIZJ = CollectionsKt__CollectionsKt.emptyList();
    public Map<String, ? extends Object> LIZLLL = MapsKt__MapsKt.emptyMap();
    public final Object LJFF = new Object();

    @Override // com.bytedance.android.live.platformplayer.effect.IPlayerEffectHelper
    public final String getAbInfo() {
        if (this.LJ == null) {
            LIZ();
        }
        String str = this.LJ;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.android.live.platformplayer.effect.IPlayerEffectHelper
    public final void release() {
        if (!C0ZU5.LIZ.getValue().booleanValue()) {
            this.LJ = null;
        }
    }

    public final void LIZIZ() {
        Object obj;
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
            CatcherTrace.reportThrowable(th, "c.b.a.l.pla7.ef.liv189", "pre2abstrfconset", "java/lang/Throwable", ProfileManager.VERSION);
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
        this.LIZLLL = mapEmptyMap;
    }

    public final void LIZJ() {
        Object obj;
        String strOptString;
        try {
            JSONArray jSONArray = new JSONArray(EffectABConfig.requestABInfoWithLicense("live"));
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("key")) != null) {
                    int iOptInt = jSONObjectOptJSONObject.optInt("dataType", -1);
                    String strOptString2 = jSONObjectOptJSONObject.optString(MiPushMessage.KEY_DESC, "");
                    Intrinsics.checkNotNull(strOptString2);
                    arrayList.add(new C907310Zbq(strOptString, iOptInt, strOptString2));
                }
            }
            Result.m1866constructorimpl(arrayList);
            obj = arrayList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.pla7.ef.liv189", "pre2abstrflivcor", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = null;
        }
        List<C907310Zbq> listEmptyList = (ArrayList) obj2;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        this.LIZJ = listEmptyList;
    }

    @Override // com.bytedance.android.live.platformplayer.effect.IPlayerEffectHelper
    public final void prepare() {
        ALogger.i("LivePlayerEffectAbHelper", "begin build data");
        if (C0ZU5.LIZ.getValue().booleanValue()) {
            if (this.LJ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("hit cache: ");
                sb.append(this.LJ);
                sb.append(", return");
                ALogger.i("LivePlayerEffectAbHelper", StringBuilderCache.release(sb));
                return;
            }
            Runnable runnable = new Runnable() { // from class: X.0Zbp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LivePlayerEffectHelper livePlayerEffectHelper = this.a;
                    if (livePlayerEffectHelper.LJ == null) {
                        return;
                    }
                    synchronized (livePlayerEffectHelper.LJFF) {
                        if (livePlayerEffectHelper.LJ == null) {
                            return;
                        }
                        livePlayerEffectHelper.LIZJ();
                        livePlayerEffectHelper.LIZIZ();
                        livePlayerEffectHelper.LIZ();
                    }
                }
            };
            if (ThreadUtils.LIZIZ()) {
                TTExecutors.getNormalExecutor().submit(runnable);
            } else {
                runnable.run();
            }
            ALogger.i("LivePlayerEffectAbHelper", "end build data");
            return;
        }
        if (!EnterOptimizeUtil.LIZIZ()) {
            ALogger.d("EnterOptimizeUtil", "live player effect prepare on main thread");
            LIZJ();
            LIZIZ();
        }
        Runnable runnable2 = new Runnable() { // from class: X.0Zbo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (EnterOptimizeUtil.LIZIZ()) {
                    ALogger.d("EnterOptimizeUtil", "live player effect prepare on sub thread");
                    this.a.LIZJ();
                    this.a.LIZIZ();
                }
                this.a.LIZ();
            }
        };
        C935280aKx c935280aKx = C935280aKx.LIZ;
        C935350aL4.LIZ("LivePlayerEffectHelper", runnable2, new ALambdaS837S0100000_6(runnable2, 165));
        ALogger.i("LivePlayerEffectAbHelper", "end build data");
    }

    public final void LIZ() {
        Object obj;
        Object obj2;
        try {
            JSONArray jSONArray = new JSONArray();
            int size = this.LIZJ.size();
            for (int i = 0; i < size; i++) {
                C907310Zbq c907310Zbq = this.LIZJ.get(i);
                String str = c907310Zbq.LIZ;
                if (this.LIZLLL.containsKey(str) && (obj2 = this.LIZLLL.get(str)) != null) {
                    ALogger.i("LivePlayerEffectAbHelper", "put via setting, " + str + ": " + obj2);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("key", str);
                    jSONObject.put("data_type", c907310Zbq.LIZIZ);
                    jSONObject.put("value", obj2);
                    jSONArray.put(jSONObject);
                }
            }
            Result.m1866constructorimpl(jSONArray);
            obj = jSONArray;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.pla7.ef.liv189", "loefabsetwar", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
        if (thM1869exceptionOrNullimpl != null) {
            ALogger.e("LivePlayerEffectAbHelper", "load effect ab from config failed: " + thM1869exceptionOrNullimpl);
        }
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj3 = obj;
        if (zM1872isFailureimpl) {
            obj3 = null;
        }
        JSONArray jSONArray2 = (JSONArray) obj3;
        if (jSONArray2 != null && jSONArray2.length() > 0) {
            this.LJ = jSONArray2.toString();
        }
    }

    @Override // com.bytedance.android.live.platformplayer.effect.IPlayerEffectHelper
    public final VideoEffectInitConfigBuilder obtainBuilder(String license, boolean z, String deviceName, String logKey, PlayerEffectLogLevel logLevel, VideoEffectMessageListener videoEffectMessageListener, VideoEffectCallback videoEffectCallback, VideoEffectResourceFinder videoEffectResourceFinder) {
        Intrinsics.checkNotNullParameter(license, "license");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        Intrinsics.checkNotNullParameter(logKey, "logKey");
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        Object value = this.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        VideoEffectInitConfigBuilder videoEffectInitConfigBuilder = new VideoEffectInitConfigBuilder((String) value, (String) this.LIZIZ.getValue(), getAbInfo());
        videoEffectInitConfigBuilder.license(license);
        videoEffectInitConfigBuilder.useGL30(z);
        videoEffectInitConfigBuilder.deviceName(deviceName);
        videoEffectInitConfigBuilder.logKey(logKey);
        videoEffectInitConfigBuilder.logLevel(logLevel);
        videoEffectInitConfigBuilder.callBack(videoEffectCallback);
        videoEffectInitConfigBuilder.messageListener(videoEffectMessageListener);
        videoEffectInitConfigBuilder.videoEffectResourceFinder(videoEffectResourceFinder);
        return videoEffectInitConfigBuilder;
    }
}
