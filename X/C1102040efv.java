package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0efv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1102040efv {
    public C1103140ehh LIZ;
    public final InterfaceC1102640egt LIZIZ;
    public final InterfaceC1107040enz LIZJ;

    public C1102040efv() {
        C1039703vE c1039703vE = C1039703vE.LIZ;
        c1039703vE.getClass();
        ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
        Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        this.LIZIZ = (InterfaceC1102640egt) (obj instanceof InterfaceC1102640egt ? obj : null);
        c1039703vE.getClass();
        Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class));
        if (obj2 == null) {
            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("inject not found: ");
            sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class).getQualifiedName());
            campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb2));
        }
        this.LIZJ = (InterfaceC1107040enz) (obj2 instanceof InterfaceC1107040enz ? obj2 : null);
    }
}
