package com.bytedance.android.livesdk.interactivity.api.monitor;

import X.C1590600rNv;
import X.C944890aaS;
import X.InterfaceC1590630rNy;
import android.util.Log;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityTraceMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes27.dex */
public final class PublicScreenTraceMonitor implements InterfaceC1590630rNy {
    public static final PublicScreenTraceMonitor LIZ = new PublicScreenTraceMonitor();
    public static final C1590600rNv LIZIZ = new SettingKey<C1590600rNv>() { // from class: X.0rNw
        {
            new C1590600rNv();
            new C1590600rNv();
        }
    }.getValue();
    public static final Map<String, String> LIZJ = new LinkedHashMap();
    public static final SimpleDateFormat LIZLLL = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.CHINA);
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(257));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(258));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AdjustStep {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AdjustStep[] $VALUES;
        public static final AdjustStep CALCUATE;
        public static final AdjustStep DROP;
        public static final AdjustStep INTERCEPT;
        public static final AdjustStep REQUEST;
        public static final AdjustStep RESULT;
        public final String step;

        public static EnumEntries<AdjustStep> getEntries() {
            return $ENTRIES;
        }

        public final String getStep() {
            return this.step;
        }

        public static AdjustStep[] values() {
            return (AdjustStep[]) $VALUES.clone();
        }

        static {
            AdjustStep adjustStep = new AdjustStep("REQUEST", 0, "request");
            REQUEST = adjustStep;
            AdjustStep adjustStep2 = new AdjustStep("INTERCEPT", 1, "intercept");
            INTERCEPT = adjustStep2;
            AdjustStep adjustStep3 = new AdjustStep("CALCUATE", 2, "caculate");
            CALCUATE = adjustStep3;
            AdjustStep adjustStep4 = new AdjustStep("DROP", 3, "drop");
            DROP = adjustStep4;
            AdjustStep adjustStep5 = new AdjustStep("RESULT", 4, "result");
            RESULT = adjustStep5;
            AdjustStep[] adjustStepArr = {adjustStep, adjustStep2, adjustStep3, adjustStep4, adjustStep5};
            $VALUES = adjustStepArr;
            $ENTRIES = EnumEntriesKt.enumEntries(adjustStepArr);
        }

        public static AdjustStep valueOf(String str) {
            return (AdjustStep) Enum.valueOf(AdjustStep.class, str);
        }

        public AdjustStep(String str, int i, String str2) {
            this.step = str2;
        }
    }

    public static Queue LIZIZ() {
        return (Queue) LJ.getValue();
    }

    public static Queue LIZJ() {
        return (Queue) LJFF.getValue();
    }

    @Override // X.InterfaceC1590630rNy
    public final void LIZ() {
        if (LIZIZ.LJI && !LIZIZ().isEmpty()) {
            try {
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(LIZIZ(), null, null, null, 0, null, null, 63, null);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("info", strJoinToString$default);
                C944890aaS c944890aaS = new C944890aaS(0L, null, 0, linkedHashMap, 7);
                LIZIZ().clear();
                ALogger.i("ttlive_public_screen_adjust_layout", c944890aaS.toString());
                c944890aaS.LIZIZ(InteractivityTraceMonitor.Event.PublicScreenAdjustLayout);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.api.mon.PublicScreenTraceMonitor", "reportPSWidthHeightAdjustTraceEvent", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("ttlive_public_screen_adjust_layout_error", e);
            }
        }
        if (LIZIZ.LJIIIIZZ && !LIZJ().isEmpty()) {
            try {
                String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(LIZJ(), null, null, null, 0, null, null, 63, null);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("maskRecord", strJoinToString$default2);
                C944890aaS c944890aaS2 = new C944890aaS(0L, null, 0, linkedHashMap2, 7);
                LIZJ().clear();
                ALogger.i("ttlive_public_screen_mask_event_record", c944890aaS2.toString());
                c944890aaS2.LIZIZ(InteractivityTraceMonitor.Event.PublicScreenMaskEvent);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.int.api.mon.PublicScreenTraceMonitor", "reportGiftMaskEvent", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("ttlive_public_screen_record_mask_event", e2);
            }
        }
    }

    public static void LJI(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!LIZIZ.LIZLLL) {
            return;
        }
        new C944890aaS(0L, reason, 0, null, 13).LIZIZ(InteractivityTraceMonitor.Event.PublicScreenContextEmpty);
    }

    public static void LIZLLL(String str) {
        if (!LIZIZ.LJFF) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("errorMsg", str);
        new C944890aaS(0L, null, -1, linkedHashMap, 6).LIZIZ(InteractivityTraceMonitor.Event.PublicScreenAudioPlayEvent);
    }

    @JvmStatic
    public static final void LJIIIZ(long j, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!LIZIZ.LIZ) {
            return;
        }
        LIZJ.put(key, LIZLLL.format(Long.valueOf(j)));
    }

    public static void LJIIIIZZ(String type, String str, Throwable th) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (!LIZIZ.LIZJ) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("type", type);
        if (str != null) {
            linkedHashMap.put("msg", str);
        }
        if (th != null) {
            String stackTraceString = Log.getStackTraceString(th);
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
            linkedHashMap.put("error", stackTraceString);
        }
        new C944890aaS(0L, null, 0, linkedHashMap, 7).LIZIZ(InteractivityTraceMonitor.Event.RichContentEngineError);
    }

    public static void LJ(long j, long j2, String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (!LIZIZ.LIZ) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) LIZJ).entrySet()) {
            sb.append((String) entry.getValue());
            sb.append(Constants.COLON_SEPARATOR);
            sb.append((String) entry.getKey());
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            arrayList.add(string);
            StringsKt.clear(sb);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("timeStep", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        linkedHashMap.put("totalCnt", String.valueOf(j2));
        C944890aaS c944890aaS = new C944890aaS(j, status, 0, linkedHashMap, 1);
        ALogger.i("ttlive_public_screen_first_message_show_delay", c944890aaS.toString());
        c944890aaS.LIZIZ(InteractivityTraceMonitor.Event.FirstMessageShowDelay);
        ((LinkedHashMap) LIZJ).clear();
    }

    @JvmStatic
    public static final void LJII(String layer, String str, String str2, boolean z) {
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(layer, "layer");
        if (!LIZIZ.LJ) {
            return;
        }
        if (z) {
            str3 = "Visiable";
        } else {
            str3 = "InVisiable";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("layer", layer);
        if (str != null) {
            linkedHashMap.put(MiPushCommandMessage.KEY_REASON, str);
        }
        if (z) {
            str4 = "yes";
        } else {
            str4 = "no";
        }
        linkedHashMap.put("visibility", str4);
        if (str2 != null) {
            linkedHashMap.put(MiPushMessage.KEY_EXTRA, str2);
        }
        C944890aaS c944890aaS = new C944890aaS(0L, str3, 0, linkedHashMap, 5);
        c944890aaS.LIZ(InteractivityMonitor.Event.PublicScreenVisibilityChange);
        c944890aaS.LIZIZ(InteractivityTraceMonitor.Event.PublicScreenVisibilityChange);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0rTw] */
    @JvmStatic
    public static final void LJFF(final String str, Boolean bool, Boolean bool2, AdjustStep status, final String str2) {
        final String str3;
        Intrinsics.checkNotNullParameter(status, "status");
        C1590600rNv c1590600rNv = LIZIZ;
        if (!c1590600rNv.LJI) {
            return;
        }
        Boolean bool3 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool2, bool3) && Intrinsics.areEqual(bool, bool3)) {
            str3 = "AdjustBoth";
        } else if (Intrinsics.areEqual(bool2, bool3)) {
            str3 = "AdjustHeight";
        } else if (Intrinsics.areEqual(bool, bool3)) {
            str3 = "AdjustWidth";
        } else {
            str3 = "empty";
        }
        final String str4 = LIZLLL.format(Long.valueOf(System.currentTimeMillis()));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        final String step = status.getStep();
        ?? r4 = new Object(str4, step, str, str3, str2) { // from class: X.0rTw
            public final String LIZ;
            public final String LIZIZ;
            public final String LIZJ;
            public final String LIZLLL;
            public final String LJ;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C1594330rTw)) {
                    return false;
                }
                C1594330rTw c1594330rTw = (C1594330rTw) obj;
                return Intrinsics.areEqual(this.LIZ, c1594330rTw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1594330rTw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1594330rTw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1594330rTw.LIZLLL) && Intrinsics.areEqual(this.LJ, c1594330rTw.LJ);
            }

            public final int hashCode() {
                int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
                String str5 = this.LIZJ;
                int iHashCode2 = (((iHashCode + (str5 == null ? 0 : str5.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
                String str6 = this.LJ;
                return iHashCode2 + (str6 != null ? str6.hashCode() : 0);
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("timeStamp:");
                sb.append(this.LIZ);
                sb.append(",step:");
                sb.append(this.LIZIZ);
                sb.append(",source:");
                sb.append(this.LIZJ);
                sb.append(",type:");
                sb.append(this.LIZLLL);
                sb.append(",info:");
                sb.append(this.LJ);
                sb.append('\n');
                return StringBuilderCache.release(sb);
            }

            {
                Intrinsics.checkNotNullParameter(str4, "timestamp");
                Intrinsics.checkNotNullParameter(step, "step");
                Intrinsics.checkNotNullParameter(str3, "adjustType");
                this.LIZ = str4;
                this.LIZIZ = step;
                this.LIZJ = str;
                this.LIZLLL = str3;
                this.LJ = str2;
            }
        };
        if (LIZIZ().size() >= c1590600rNv.LJII) {
            LIZIZ().poll();
        }
        LIZIZ().offer(r4.toString());
    }
}
