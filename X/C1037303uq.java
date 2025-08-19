package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.03uq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1037303uq {
    public static volatile long LIZ = Long.MAX_VALUE;
    public static volatile boolean LIZIZ;

    public static boolean LIZ() {
        C1107670ep0 c1107670ep0;
        C1039703vE.LIZ.getClass();
        ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
        Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        String strLJIIJJI = null;
        if (!(obj instanceof InterfaceC1106530enA)) {
            obj = null;
        }
        InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
        if (interfaceC1106530enA != null && !interfaceC1106530enA.isLogin()) {
            Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1039403vB.class));
            if (obj2 == null) {
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("inject not found: ");
                sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1039403vB.class).getQualifiedName());
                campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb2));
            }
            if (!(obj2 instanceof InterfaceC1039403vB)) {
                obj2 = null;
            }
            InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj2;
            if (interfaceC1103330ei0 != null && (c1107670ep0 = (C1107670ep0) interfaceC1103330ei0.getValue()) != null) {
                strLJIIJJI = c1107670ep0.LJIIJJI();
            }
        }
        CampaignLogger.INSTANCE.i("CoinTaskHelper", "isHasTaskPendantInUnLogin: taskId = " + strLJIIJJI);
        if (Intrinsics.areEqual(strLJIIJJI, "unlogin_lost_user_read") || Intrinsics.areEqual(strLJIIJJI, "f_plan_unlogin_first_meet_pendant_show")) {
            return true;
        }
        return false;
    }
}
