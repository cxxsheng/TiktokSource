package X;

import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.03ud, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1036003ud {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str) {
        boolean z;
        boolean zBooleanValue;
        String strLJFF;
        C1107600eot value;
        Boolean boolLIZ;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryJumpToTaskPage failed, extra=");
            sb.append(str);
            ALog.w("ActivateUtils", StringBuilderCache.release(sb));
            return;
        }
        try {
            C1036103ue c1036103ue = (C1036103ue) GsonUtil.fromJson(str, C1036103ue.class);
            if (c1036103ue != null && (boolLIZ = c1036103ue.LIZ()) != null) {
                zBooleanValue = boolLIZ.booleanValue();
            } else {
                zBooleanValue = false;
            }
            C1039703vE.LIZ.getClass();
            ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
            Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UKK.class));
            if (obj == null) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("inject not found: ");
                sb2.append(Reflection.getOrCreateKotlinClass(C0UKK.class).getQualifiedName());
                campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb2));
            }
            Object obj2 = null;
            if (!(obj instanceof C0UKK)) {
                obj = null;
            }
            C0UKK c0ukk = (C0UKK) obj;
            if (c0ukk != null && (value = c0ukk.getValue()) != null) {
                strLJFF = value.LJFF();
            } else {
                strLJFF = null;
            }
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity == null) {
                currentActivity = ActivityStack.getTopActivity();
            }
            if (zBooleanValue && strLJFF != null && strLJFF.length() != 0 && currentActivity != null) {
                Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1039503vC.class));
                if (obj3 == null) {
                    CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("inject not found: ");
                    sb3.append(Reflection.getOrCreateKotlinClass(InterfaceC1039503vC.class).getQualifiedName());
                    campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb3));
                }
                if (obj3 instanceof InterfaceC1039503vC) {
                    obj2 = obj3;
                }
                InterfaceC1039503vC interfaceC1039503vC = (InterfaceC1039503vC) obj2;
                if (interfaceC1039503vC != null) {
                    interfaceC1039503vC.LIZ(currentActivity, strLJFF, "coin_pendant_view", null, null);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.ali1.act26.act77", "trjuttapag", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("tryJumpToTaskPage: parse extra err, ");
            sb4.append(th);
            ALog.e("ActivateUtils", StringBuilderCache.release(sb4));
        }
    }
}
