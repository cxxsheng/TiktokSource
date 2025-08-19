package X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLVideoDynamicInsertConfig;
import com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.insert.CancelReason;
import com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.insert.InsertType;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* renamed from: X.1B5V, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B5V {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static C1688640tw3 LIZJ;
    public static C1690890tzg LIZLLL;
    public static C2202911B3m LJ;
    public static int LJFF;
    public static final List<Aweme> LJI = new ArrayList();
    public static C1B52 LJII;
    public static List<InterfaceC2203341B5d> LJIIIIZZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    public static boolean LIZIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    public static void LIZ(CancelReason cancelReason) {
        String str;
        Job job;
        String str2;
        Intrinsics.checkNotNullParameter(cancelReason, "cancelReason");
        C1690890tzg c1690890tzg = LIZLLL;
        if (c1690890tzg != null && c1690890tzg.LIZJ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("forceInsert cancel by ");
            sb.append(cancelReason);
            C21331418Td.LIZIZ(StringBuilderCache.release(sb));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C1690890tzg c1690890tzg2 = LIZLLL;
            String str3 = "";
            if (c1690890tzg2 == null || (str = c1690890tzg2.LIZIZ) == null) {
                str = "";
            }
            linkedHashMap.put("enter_from", str);
            linkedHashMap.put("result", "cancel");
            C1690890tzg c1690890tzg3 = LIZLLL;
            if (c1690890tzg3 != null && (str2 = c1690890tzg3.LIZ) != null) {
                str3 = str2;
            }
            linkedHashMap.put(MiPushCommandMessage.KEY_REASON, str3);
            linkedHashMap.put("cancel_reason", cancelReason.getValue());
            linkedHashMap.put("count", String.valueOf(LJFF));
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_mediumvideo_preload_insert", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.insert.MLVideoDynamicInsertHelper", "com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.insert.MLVideoDynamicInsertHelper", "mobInsertCancel", "(Ljava/util/Map;)V", "0");
            C1690890tzg c1690890tzg4 = LIZLLL;
            if (c1690890tzg4 != null && (job = c1690890tzg4.LIZJ) != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            C1690890tzg c1690890tzg5 = LIZLLL;
            if (c1690890tzg5 != null) {
                c1690890tzg5.LIZJ = null;
            }
            C1B52 c1b52 = LJII;
            if (c1b52 != null) {
                c1b52.Ej0(new C2203331B5c(InsertType.INNER_ACTION_INSERT), false);
            }
            LIZJ = null;
            LJ = null;
            LIZLLL = null;
        }
    }

    public static boolean LIZJ(Aweme aweme) {
        int iLIZ;
        boolean zBooleanValue;
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        if (LIZIZ() && (((iLIZ = PageLayoutSetting.LIZLLL().LIZ()) == 0 || iLIZ == 3 || iLIZ == 4) && MLVideoDynamicInsertConfig.LIZ().LIZIZ())) {
            int iLIZJ = MLVideoDynamicInsertConfig.LIZ().LIZJ();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jLIZ = C07NI.LIZ;
            if (jLIZ == 0) {
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                try {
                    PackageManager packageManager = applicationContext.getPackageManager();
                    if (packageManager != null && (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, applicationContext.getPackageName(), 0)) != null) {
                        jLIZ = C07NI.LIZ(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo);
                    } else {
                        jLIZ = 0;
                    }
                    C07NI.LIZ = jLIZ;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.ut.dev30", "firins2ti", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    jLIZ = 0;
                }
            }
            if (jCurrentTimeMillis - jLIZ <= TimeUnit.DAYS.toMillis(iLIZJ)) {
                if (aweme == null) {
                    return false;
                }
                ArrayList arrayList = (ArrayList) LJI;
                if (!arrayList.contains(aweme)) {
                    arrayList.add(aweme);
                }
                Boolean boolValueOf = Boolean.valueOf(C1BCM.LJIILJJIL(aweme));
                if (boolValueOf == null || !Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    Boolean bool = (Boolean) aweme.getOtherParam("ALREADY_FORK_DATA");
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    Boolean boolValueOf2 = Boolean.valueOf(zBooleanValue);
                    if ((boolValueOf2 == null || !Intrinsics.areEqual(boolValueOf2, Boolean.TRUE)) && LJFF < MLVideoDynamicInsertConfig.LIZ().LJFF() && arrayList.size() <= MLVideoDynamicInsertConfig.LIZ().LIZLLL()) {
                        C21331418Td.LIZIZ("insert meet condition");
                        return true;
                    }
                }
                C21331418Td.LIZIZ("insert not meet limit condition");
                return false;
            }
        }
        C21331418Td.LIZIZ("insert not meet condition");
        return false;
    }

    public static void LIZLLL(FragmentActivity activity, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        List<InterfaceC2203341B5d> list = LJIIIIZZ;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                ((InterfaceC2203341B5d) it.next()).LIZIZ(activity);
            }
        }
    }

    public static void LJ(FragmentActivity activity, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        List<InterfaceC2203341B5d> list = LJIIIIZZ;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                ((InterfaceC2203341B5d) it.next()).LIZ(activity, str);
            }
        }
    }
}
