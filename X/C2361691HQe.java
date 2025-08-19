package X;

import O.O;
import android.os.SystemClock;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.motion.MotionConfig;
import com.bytedance.ies.motion.MotionSensitivity;
import com.bytedance.ies.motion.UTurnParam;
import com.bytedance.ies.motion.gesture.ShakeGestureConfig;
import com.bytedance.ies.motion.gesture.ShakeGestureReasonHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.1HQe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2361691HQe implements C1HR0 {
    public int LIZ;
    public long LIZIZ;
    public long LIZJ;
    public boolean LIZLLL;
    public C2361831HQs LJ;
    public final ShakeGestureReasonHelper LJFF;
    public boolean LJI;
    public ShakeGestureConfig LJII;

    @Override // X.C1HR0
    public final void onClear() {
        this.LIZIZ = 0L;
        this.LIZJ = 0L;
    }

    public C2361691HQe(MotionSensitivity sensitivity) {
        Intrinsics.checkNotNullParameter(sensitivity, "sensitivity");
        this.LJII = new ShakeGestureConfig();
        this.LIZ = 3;
        this.LJFF = new ShakeGestureReasonHelper();
    }

    public final void LIZ(C2361831HQs targetDetector) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(targetDetector, "targetDetector");
        MotionConfig motionConfig = targetDetector.LIZ;
        UTurnParam uTurnParam = motionConfig.getSensitivityParam().getUTurnParam();
        if (uTurnParam != null) {
            this.LIZ = uTurnParam.getUTurnThreshold();
        }
        this.LIZLLL = motionConfig.isCheckUTurn();
        String jsonConfig = motionConfig.getJsonConfig();
        if (jsonConfig != null && (!StringsKt__StringsKt.isBlank(jsonConfig))) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(jsonConfig).optJSONObject("shake_gesture");
                if (jSONObjectOptJSONObject != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)) != null && !StringsKt__StringsKt.isBlank(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
                    Object objFromJson = GsonProtectorUtils.fromJson(new Gson(), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, (Class<Object>) ShakeGestureConfig.class);
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "Gson().fromJson<ShakeGes…estureConfig::class.java)");
                    this.LJII = (ShakeGestureConfig) objFromJson;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.motion.ges.ShakeGesture", "onBindDetector", "java/lang/Exception", ProfileManager.VERSION);
                C2361801HQp.LIZ(O.C("shake gesture bindDynamicConfig error, ", Log.getStackTraceString(e)), 4);
            }
        }
        this.LJ = targetDetector;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c4  */
    @Override // X.C1HR0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onEvent(X.C2361721HQh r10) {
        /*
            Method dump skipped, instructions count: 219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2361691HQe.onEvent(X.1HQh):void");
    }

    public final void LIZIZ(String reason) {
        MotionConfig motionConfig;
        long j;
        Object key;
        String identity;
        ShakeGestureReasonHelper shakeGestureReasonHelper = this.LJFF;
        C2361831HQs c2361831HQs = this.LJ;
        Object next = null;
        if (c2361831HQs != null) {
            motionConfig = c2361831HQs.LIZ;
        } else {
            motionConfig = null;
        }
        shakeGestureReasonHelper.getClass();
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (((Boolean) shakeGestureReasonHelper.LJ.getValue()).booleanValue()) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C1HR3 c1hr3 = (C1HR3) CollectionsKt___CollectionsKt.firstOrNull((List) shakeGestureReasonHelper.LIZ);
            if (c1hr3 != null) {
                j = c1hr3.LIZIZ;
            } else {
                j = 0;
            }
            if (j != 0 && jElapsedRealtime - j > ((Number) shakeGestureReasonHelper.LIZJ.getValue()).longValue()) {
                C2361801HQp c2361801HQp = C2361801HQp.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onGestureTrigger over duration range, trigger_count:");
                sb.append(shakeGestureReasonHelper.LIZ.size());
                String strRelease = StringBuilderCache.release(sb);
                c2361801HQp.getClass();
                C2361801HQp.LIZ(strRelease, 2);
                if (shakeGestureReasonHelper.LIZ.size() >= ((Number) shakeGestureReasonHelper.LIZLLL.getValue()).intValue()) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Iterator<C1HR3> it = shakeGestureReasonHelper.LIZ.iterator();
                    while (it.hasNext()) {
                        C1HR3 next2 = it.next();
                        Object obj = linkedHashMap.get(next2.LIZ);
                        if (obj == null) {
                            obj = 0;
                        }
                        linkedHashMap.put(next2.LIZ, Integer.valueOf(((Number) obj).intValue() + 1));
                    }
                    Iterator it2 = linkedHashMap.entrySet().iterator();
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (it2.hasNext()) {
                            int iIntValue = ((Number) ((Map.Entry) next).getValue()).intValue();
                            do {
                                Object next3 = it2.next();
                                int iIntValue2 = ((Number) ((Map.Entry) next3).getValue()).intValue();
                                if (iIntValue < iIntValue2) {
                                    next = next3;
                                    iIntValue = iIntValue2;
                                }
                            } while (it2.hasNext());
                        }
                    }
                    Map.Entry entry = (Map.Entry) next;
                    if (entry == null || (key = entry.getKey()) == null) {
                        key = "other";
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put(MiPushCommandMessage.KEY_REASON, key);
                    linkedHashMap2.put(PushMessageHelper.ERROR_TYPE, "too_much");
                    if (motionConfig == null || (identity = motionConfig.getIdentity()) == null) {
                        identity = "";
                    }
                    linkedHashMap2.put("identity", identity);
                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                        linkedHashMap2.put("count_" + ((String) entry2.getKey()), String.valueOf(((Number) entry2.getValue()).intValue()));
                    }
                    C2361851HQu.LIZLLL.getClass();
                    C2361851HQu.LIZIZ.LIZIZ("event_shake_error", linkedHashMap2);
                    C2361801HQp c2361801HQp2 = C2361801HQp.LIZIZ;
                    String str = "onGestureTrigger report too much, " + C01ZF.LIZ(linkedHashMap2);
                    c2361801HQp2.getClass();
                    C2361801HQp.LIZ(str, 2);
                }
                shakeGestureReasonHelper.LIZ.clear();
                return;
            }
            shakeGestureReasonHelper.LIZ.add(new C1HR3(reason, jElapsedRealtime));
            C2361801HQp c2361801HQp3 = C2361801HQp.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onGestureTrigger in duration range, trigger_count:");
            sb2.append(shakeGestureReasonHelper.LIZ.size());
            String strRelease2 = StringBuilderCache.release(sb2);
            c2361801HQp3.getClass();
            C2361801HQp.LIZ(strRelease2, 2);
        }
    }
}
