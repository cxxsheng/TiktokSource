package X;

import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogSettingsManager;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTopicTabConfig;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTopicTabInfo;
import com.ss.android.ugc.aweme.activitytab.data.ExtraInfo;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FL1, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FL1 {
    public static final /* synthetic */ int LIZ = 0;

    public static long LIZ() {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        LuckyDogSettingsManager.LIZ(appContextManager.getApplicationContext());
        long currentTimeStamp = TimeManager.inst().getCurrentTimeStamp();
        if (currentTimeStamp <= 0) {
            LuckyDogSettingsManager.LIZ(appContextManager.getApplicationContext());
            currentTimeStamp = TimeManager.inst().getCurrentTimeStamp();
        }
        return currentTimeStamp / 1000;
    }

    public static Pair LIZIZ(ActivityTopicTabInfo activityTopicTabInfo) {
        Long lValueOf;
        boolean z = true;
        if (activityTopicTabInfo != null && activityTopicTabInfo.getDdlTime() != 0) {
            long jLIZ = LIZ();
            if (activityTopicTabInfo == null || activityTopicTabInfo.getDdlTime() <= 0 || jLIZ < activityTopicTabInfo.getDdlTime()) {
                z = false;
            }
            C1BTG c1btg = C1BTG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isEnd = ");
            sb.append(z);
            sb.append(", ddlTime = ");
            if (activityTopicTabInfo != null) {
                lValueOf = Long.valueOf(activityTopicTabInfo.getDdlTime());
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            sb.append(", server time = ");
            sb.append(jLIZ);
            c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb));
            return new Pair(Boolean.valueOf(z), Long.valueOf(jLIZ));
        }
        return TuplesKt.to(Boolean.FALSE, 0L);
    }

    public static void LIZJ(String tabId, ActivityTopicTabConfig currentConfig) {
        String activitySchema;
        Fragment fragmentKe1;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(currentConfig, "currentConfig");
        ExtraInfo extraInfo = currentConfig.getExtraInfo();
        if (extraInfo != null && (activitySchema = extraInfo.getActivitySchema()) != null) {
            C1BTG c1btg = C1BTG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[ActivityTabConfigHelper]updateSchema: ");
            sb.append(activitySchema);
            c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb));
            if (activitySchema.length() == 0) {
                return;
            }
            C2208691BPs.LIZ.getClass();
            int iLIZIZ = C2208691BPs.LIZIZ(tabId);
            EzHomePage ezHomePage = EzHomePage.INSTANCE;
            IMFPageAbility iMFPageAbility = ezHomePage.getIMFPageAbility();
            ActivityResultCaller activityResultCallerCq0 = null;
            if (iMFPageAbility != null) {
                fragmentKe1 = iMFPageAbility.Ke1(iLIZIZ);
            } else {
                fragmentKe1 = null;
            }
            if (fragmentKe1 instanceof InterfaceC2309411FLc) {
                ((InterfaceC2309411FLc) fragmentKe1).k1(activitySchema);
            }
            if (fragmentKe1 == null) {
                IMFPageAbility iMFPageAbility2 = ezHomePage.getIMFPageAbility();
                int iCI0 = -1;
                if (iMFPageAbility2 != null) {
                    iCI0 = iMFPageAbility2.cI0(iLIZIZ, -1);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[ActivityTabConfigHelper]do updateSchema ");
                sb2.append(iCI0);
                c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb2));
                if (iCI0 >= 0) {
                    IMFPageAbility iMFPageAbility3 = ezHomePage.getIMFPageAbility();
                    if (iMFPageAbility3 != null) {
                        activityResultCallerCq0 = iMFPageAbility3.cq0(iCI0);
                    }
                    if (activityResultCallerCq0 instanceof InterfaceC2309411FLc) {
                        ((InterfaceC2309411FLc) activityResultCallerCq0).k1(activitySchema);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003a A[PHI: r0
      0x003a: PHI (r0v7 X.07pS) = (r0v6 X.07pS), (r0v46 X.07pS) binds: [B:8:0x0024, B:10:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Triple LIZLLL(com.ss.android.ugc.aweme.activitytab.data.ActivityTopicTabInfo r15, java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1FL1.LIZLLL(com.ss.android.ugc.aweme.activitytab.data.ActivityTopicTabInfo, java.lang.String):kotlin.Triple");
    }
}
