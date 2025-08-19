package Y;

import X.C1EWD;
import X.C917630ZsU;
import X.C936970aNg;
import X.C937820aP3;
import X.C941030aUE;
import android.util.Log;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.TTLiveSettingUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.extendbusiness.LiveAvatarEnterHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.functions.Consumer;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes16.dex */
public class AConsumerS184S0000000_22 implements Consumer {
    public final int $t;

    public static final void accept$0(AConsumerS184S0000000_22 aConsumerS184S0000000_22, Object obj) {
        TTLiveSettingUtil.lambda$updateSettingsV2FromFrontier$4((Boolean) obj);
    }

    public static final void accept$1(AConsumerS184S0000000_22 aConsumerS184S0000000_22, Object obj) {
        TTLiveSettingUtil.lambda$updateSettingsV2FromFrontier$5((Throwable) obj);
    }

    public static final void accept$2(AConsumerS184S0000000_22 aConsumerS184S0000000_22, Object obj) {
        TTLiveSettingUtil.lambda$updateSettingsV2$2((Throwable) obj);
    }

    public static final void accept$3(AConsumerS184S0000000_22 aConsumerS184S0000000_22, Object obj) {
        TTLiveSettingUtil.lambda$requestLite$6((C941030aUE) obj);
    }

    public static final void accept$4(AConsumerS184S0000000_22 aConsumerS184S0000000_22, Object obj) {
        TTLiveSettingUtil.lambda$requestLite$7((Throwable) obj);
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws JSONException {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
            case 4:
                accept$4(this, obj);
                break;
            case 5:
                accept$5(this, obj);
                break;
            case 6:
                RxUtil.LIZ;
                break;
            case 7:
                LiveAvatarEnterHelper.LIZ;
                break;
            case 8:
                accept$8(this, obj);
                break;
            case 9:
                accept$9(this, obj);
                break;
            case 10:
                accept$10(this, obj);
                break;
            case 11:
                accept$11(this, obj);
                break;
            case 12:
                accept$12(this, obj);
                break;
            case 13:
                accept$13(this, obj);
                break;
            case 14:
                accept$14(this, obj);
                break;
            case 15:
                accept$15(this, obj);
                break;
        }
    }

    public AConsumerS184S0000000_22(int i) {
        this.$t = i;
    }

    public static final void accept$11(AConsumerS184S0000000_22 aConsumerS184S0000000_22, Object obj) {
        C1EWD.LIZJ(6, "fetchDouLiveCouponToast", ((Throwable) obj).toString());
    }

    public static final void accept$13(AConsumerS184S0000000_22 aConsumerS184S0000000_22, Object obj) {
        ALogger.e("EnterRoomInfo", "getEnterInfo failed: ", (Throwable) obj);
    }

    public static final void accept$14(AConsumerS184S0000000_22 aConsumerS184S0000000_22, Object obj) {
        ALogger.e("EnterRoomInfo", "[preEnterRoom] getEnterInfo with callback failed: ", (Throwable) obj);
    }

    public static final void accept$10(AConsumerS184S0000000_22 aConsumerS184S0000000_22, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResult:");
        sb.append(Log.getStackTraceString((Throwable) obj));
        CrashlyticsWrapper.log("LiveStateManager", StringBuilderCache.release(sb));
    }

    public static final void accept$15(AConsumerS184S0000000_22 aConsumerS184S0000000_22, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("failure: ");
        sb.append(((Throwable) obj).toString());
        ALogger.d("enter_preload", StringBuilderCache.release(sb));
    }

    public static final void accept$8(AConsumerS184S0000000_22 aConsumerS184S0000000_22, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            C917630ZsU c917630ZsU = C917630ZsU.LIZ;
            if (!C917630ZsU.LIZLLL) {
                EventBusWrapper.unregister(c917630ZsU);
                C917630ZsU.LIZLLL = true;
                C917630ZsU.LIZ(C917630ZsU.LIZJ, false, true);
            }
        }
    }

    public static final void accept$9(AConsumerS184S0000000_22 aConsumerS184S0000000_22, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResult:");
        sb.append(Log.getStackTraceString((Throwable) obj));
        CrashlyticsWrapper.log("LiveStateManager", StringBuilderCache.release(sb));
    }

    public static final void accept$5(AConsumerS184S0000000_22 aConsumerS184S0000000_22, Object obj) {
        Throwable th = (Throwable) obj;
        C936970aNg.LIZ("update_annie_failed", th);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update数据");
        sb.append(th.getCause());
        C937820aP3.LIZ(1, "incr", "clod", 0L, 0, 0, StringBuilderCache.release(sb));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:8|(2:10|(8:12|(1:49)|18|39|19|(5:21|(4:24|(3:42|26|45)(1:44)|43|22)|41|27|(3:31|(2:34|32)|46))|37|38)(1:16))(1:15)|(1:50)|18|39|19|(0)|37|38) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00bc, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00bd, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.b.a.li.dia1.dia12", "dia", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.bytedance.android.live.core.log.ALogger.e("DiagnoseDiagnoseEngine", r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0043 A[Catch: Exception -> 0x00bc, TryCatch #0 {Exception -> 0x00bc, blocks: (B:19:0x0039, B:21:0x0043, B:22:0x0059, B:24:0x005f, B:26:0x0071, B:27:0x0077, B:29:0x007f, B:31:0x0085, B:32:0x008d, B:34:0x0093), top: B:39:0x0039 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void accept$12(Y.AConsumerS184S0000000_22 r10, java.lang.Object r11) throws org.json.JSONException {
        /*
            boolean r0 = X.C935310aL0.LIZ
            if (r0 != 0) goto L20
            com.bytedance.android.livesdk.diagnose.DiagnoseEngine r6 = com.bytedance.android.livesdk.diagnose.DiagnoseEngine.LIZLLL()
            java.lang.String r11 = "diagnose_level"
            java.lang.String r10 = "diagnose_type"
            boolean r0 = r6.LJFF
            if (r0 != 0) goto L20
            X.0aLk r0 = r6.LJI
            r9 = 1
            r5 = 0
            if (r0 == 0) goto L20
            int r1 = r0.LIZ
            if (r1 == r9) goto L21
            r0 = 2
            if (r1 == r0) goto L28
            r0 = 3
            if (r1 == r0) goto L32
        L20:
            return
        L21:
            X.0aL1 r0 = X.C935320aL1.LIZIZ()
            boolean r0 = r0.b
            goto L30
        L28:
            X.0aL1 r0 = X.C935320aL1.LIZIZ()
            boolean r0 = r0.b
            r0 = r0 ^ 1
        L30:
            if (r0 == 0) goto L20
        L32:
            r6.LJFF = r9
            com.bytedance.android.livesdk.diagnose.DiagnoseResult r3 = new com.bytedance.android.livesdk.diagnose.DiagnoseResult
            r3.<init>()
            X.0aLk r0 = r6.LJI     // Catch: java.lang.Exception -> Lbc
            int r0 = r0.LIZLLL     // Catch: java.lang.Exception -> Lbc
            boolean r0 = r6.LIZIZ(r0)     // Catch: java.lang.Exception -> Lbc
            if (r0 == 0) goto Lcd
            org.json.JSONObject r1 = r3.monitorInfo     // Catch: java.lang.Exception -> Lbc
            org.json.JSONArray r0 = new org.json.JSONArray     // Catch: java.lang.Exception -> Lbc
            r0.<init>()     // Catch: java.lang.Exception -> Lbc
            r1.put(r10, r0)     // Catch: java.lang.Exception -> Lbc
            java.util.Map<java.lang.Integer, X.0aLr> r0 = r6.LJ     // Catch: java.lang.Exception -> Lbc
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0     // Catch: java.lang.Exception -> Lbc
            java.util.Set r0 = r0.keySet()     // Catch: java.lang.Exception -> Lbc
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Exception -> Lbc
        L59:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Exception -> Lbc
            if (r0 == 0) goto L77
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Exception -> Lbc
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> Lbc
            java.util.Map<java.lang.Integer, X.0aLr> r0 = r6.LJ     // Catch: java.lang.Exception -> Lbc
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0     // Catch: java.lang.Exception -> Lbc
            java.lang.Object r1 = r0.get(r1)     // Catch: java.lang.Exception -> Lbc
            X.0aLr r1 = (X.InterfaceC935840aLr) r1     // Catch: java.lang.Exception -> Lbc
            if (r1 == 0) goto L59
            com.bytedance.android.livesdk.diagnose.DiagnoseEngine r0 = com.bytedance.android.livesdk.diagnose.DiagnoseEngine.LJII     // Catch: java.lang.Exception -> Lbc
            r1.LIZ(r0, r3)     // Catch: java.lang.Exception -> Lbc
            goto L59
        L77:
            org.json.JSONObject r0 = r3.monitorInfo     // Catch: java.lang.Exception -> Lbc
            org.json.JSONArray r8 = r0.optJSONArray(r10)     // Catch: java.lang.Exception -> Lbc
            if (r8 == 0) goto Lcd
            int r0 = r8.length()     // Catch: java.lang.Exception -> Lbc
            if (r0 <= 0) goto Lcd
            r6.LIZJ(r3)     // Catch: java.lang.Exception -> Lbc
            java.util.Map r7 = r6.LIZ(r3)     // Catch: java.lang.Exception -> Lbc
            r4 = 0
        L8d:
            int r0 = r8.length()     // Catch: java.lang.Exception -> Lbc
            if (r4 >= r0) goto Lcd
            java.lang.Object r2 = r8.get(r4)     // Catch: java.lang.Exception -> Lbc
            org.json.JSONObject r2 = (org.json.JSONObject) r2     // Catch: java.lang.Exception -> Lbc
            java.lang.String r0 = r2.optString(r10)     // Catch: java.lang.Exception -> Lbc
            r1 = r7
            java.util.HashMap r1 = (java.util.HashMap) r1     // Catch: java.lang.Exception -> Lbc
            r1.put(r10, r0)     // Catch: java.lang.Exception -> Lbc
            java.lang.String r0 = r2.optString(r11)     // Catch: java.lang.Exception -> Lbc
            r1.put(r11, r0)     // Catch: java.lang.Exception -> Lbc
            com.bytedance.android.livesdk.log.ILiveLogger r3 = X.C2359291HGy.LIZLLL()     // Catch: java.lang.Exception -> Lbc
            java.lang.String r2 = "livesdk_performance_diagnose_base"
            java.lang.Object[] r1 = new java.lang.Object[r9]     // Catch: java.lang.Exception -> Lbc
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.Room> r0 = com.bytedance.android.livesdkapi.depend.model.live.Room.class
            r1[r5] = r0     // Catch: java.lang.Exception -> Lbc
            r3.sendLog(r2, r7, r1)     // Catch: java.lang.Exception -> Lbc
            int r4 = r4 + 1
            goto L8d
        Lbc:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.li.dia1.dia12"
            java.lang.String r0 = "dia"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r0 = "DiagnoseDiagnoseEngine"
            com.bytedance.android.live.core.log.ALogger.e(r0, r4)
        Lcd:
            r6.LJFF = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AConsumerS184S0000000_22.accept$12(Y.AConsumerS184S0000000_22, java.lang.Object):void");
    }
}
