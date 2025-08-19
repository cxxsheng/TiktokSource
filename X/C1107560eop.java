package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0eop, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1107560eop {
    public static void LIZ(C1107600eot c1107600eot) {
        String strLJI;
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1107740ep7.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1107740ep7.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        String strLJIJ = null;
        if (!(obj instanceof InterfaceC1107740ep7)) {
            obj = null;
        }
        InterfaceC1107870epK interfaceC1107870epK = (InterfaceC1107870epK) obj;
        if (interfaceC1107870epK != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            if (c1107600eot != null) {
                strLJI = c1107600eot.LJI();
            } else {
                strLJI = null;
            }
            sb2.append(strLJI);
            if (c1107600eot != null) {
                strLJIJ = c1107600eot.LJIJ();
            }
            sb2.append(strLJIJ);
            interfaceC1107870epK.LIZIZ(StringBuilderCache.release(sb2));
        }
    }
}
