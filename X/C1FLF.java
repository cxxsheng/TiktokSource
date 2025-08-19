package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.bytedance.ug.sdk.luckydog.api.stage.ActivityStageBean;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTopicTabConfig;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTopicTabInfo;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.tab.util.GsonUtil;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import java.lang.reflect.Type;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FLF, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FLF {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final C1FLO LIZIZ(String entryId) {
        boolean z;
        Object objCreateFailure;
        Triple triple;
        Pair<Integer, String> pairLIZLLL;
        Intrinsics.checkNotNullParameter(entryId, "entryId");
        CopyOnWriteArrayList<InterfaceC2248871CtO> copyOnWriteArrayList = C154V.LIZ;
        String defaultData = LuckyDogSDK.getDefaultData(entryId);
        if (defaultData != null && defaultData.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            triple = new Triple(4, "data is null or empty", null);
        } else {
            try {
                GsonUtil gsonUtil = GsonUtil.LIZ;
                Type type = new TypeToken<ActivityTopicTabInfo>() { // from class: X.1FLS
                }.getType();
                gsonUtil.getClass();
                objCreateFailure = (ActivityTopicTabInfo) GsonUtil.LIZ(defaultData, type);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.act11.con1.rea11.act36", "gedefd", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            String str = "";
            if (thM1869exceptionOrNullimpl != null) {
                C1BTG c1btg = C1BTG.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append('[');
                sb.append("RealTimeDataManager");
                sb.append("] getDefaultData: ");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                c1btg.LIZ("ActivityTab", StringBuilderCache.release(sb));
                String message = thM1869exceptionOrNullimpl.getMessage();
                if (message != null) {
                    str = message;
                }
                triple = new Triple(5, str, null);
            } else if (!Result.m1872isFailureimpl(objCreateFailure) && objCreateFailure != null) {
                triple = new Triple(0, "", objCreateFailure);
            } else {
                triple = new Triple(-1, "unknown, parse result is null", null);
            }
        }
        int iIntValue = ((Number) triple.getFirst()).intValue();
        String str2 = (String) triple.getSecond();
        ActivityTopicTabInfo activityTopicTabInfo = (ActivityTopicTabInfo) triple.getThird();
        if (activityTopicTabInfo != null) {
            C1BTG c1btg2 = C1BTG.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('[');
            sb2.append("RealTimeDataManager");
            sb2.append("]getDefaultData, has defaultData.");
            String strRelease = StringBuilderCache.release(sb2);
            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                c1btg2.getClass();
                PLog.LJFF("ActivityTab", strRelease);
            }
            if (!Intrinsics.areEqual(entryId, activityTopicTabInfo.getEntryId())) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("entry_id is error, entryId=");
                sb3.append(activityTopicTabInfo.getEntryId());
                sb3.append(", realEntryId=");
                sb3.append(entryId);
                pairLIZLLL = TuplesKt.to(1, StringBuilderCache.release(sb3));
            } else {
                pairLIZLLL = C2309381FKz.LIZLLL(activityTopicTabInfo);
            }
            if (pairLIZLLL.getFirst().intValue() != 0) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append('[');
                sb4.append("RealTimeDataManager");
                sb4.append("]getDefaultData, verify failed: ");
                sb4.append(pairLIZLLL.getSecond());
                c1btg2.LIZLLL("ActivityTab", StringBuilderCache.release(sb4));
                return new C1FLO(2, pairLIZLLL.getFirst().intValue(), null);
            }
            return new C1FLO(0, 0, activityTopicTabInfo);
        }
        if (iIntValue != 0) {
            C1BTG c1btg3 = C1BTG.LIZIZ;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append('[');
            sb5.append("RealTimeDataManager");
            sb5.append("]getDefaultData, failed=");
            sb5.append(str2);
            String strRelease2 = StringBuilderCache.release(sb5);
            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                c1btg3.getClass();
                PLog.LJFF("ActivityTab", strRelease2);
            }
            return new C1FLO(1, iIntValue, null);
        }
        C1BTG c1btg4 = C1BTG.LIZIZ;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append('[');
        sb6.append("RealTimeDataManager");
        sb6.append("]getDefaultData, failed: unknown");
        c1btg4.LIZLLL("ActivityTab", StringBuilderCache.release(sb6));
        return new C1FLO(1, -1, null);
    }

    public static C1FLP LIZ(String entryId, ActivityStageBean stage) {
        boolean z;
        Object objCreateFailure;
        Triple triple;
        Intrinsics.checkNotNullParameter(entryId, "entryId");
        Intrinsics.checkNotNullParameter(stage, "stage");
        String str = stage.LJFF;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str2 = "";
        if (z) {
            triple = new Triple(4, "", null);
        } else {
            try {
                GsonUtil gsonUtil = GsonUtil.LIZ;
                Type type = new TypeToken<ActivityTopicTabConfig>() { // from class: X.1FLT
                }.getType();
                gsonUtil.getClass();
                objCreateFailure = (ActivityTopicTabConfig) GsonUtil.LIZ(str, type);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.act11.con1.rea11.act36", "gcha2i", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1BTG c1btg = C1BTG.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append('[');
                sb.append("RealTimeDataManager");
                sb.append("] getChannelInfo: ");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                c1btg.LIZ("ActivityTab", StringBuilderCache.release(sb));
                String message = thM1869exceptionOrNullimpl.getMessage();
                if (message != null) {
                    str2 = message;
                }
                triple = new Triple(5, str2, null);
            } else if (!Result.m1872isFailureimpl(objCreateFailure) && objCreateFailure != null) {
                triple = new Triple(0, "", objCreateFailure);
            } else {
                triple = new Triple(-1, "unknown, parse result is null", null);
            }
        }
        int iIntValue = ((Number) triple.getFirst()).intValue();
        ActivityTopicTabConfig activityTopicTabConfig = (ActivityTopicTabConfig) triple.getThird();
        if (activityTopicTabConfig == null) {
            return new C1FLP(1, iIntValue, null);
        }
        Pair<Integer, String> pairLIZJ = C2309381FKz.LIZJ(activityTopicTabConfig);
        if (pairLIZJ.getFirst().intValue() > 0) {
            return new C1FLP(2, pairLIZJ.getFirst().intValue(), null);
        }
        return new C1FLP(0, 0, new C1FLI(entryId, stage.LIZIZ, stage.LIZJ, stage.LJIIIIZZ, activityTopicTabConfig));
    }
}
