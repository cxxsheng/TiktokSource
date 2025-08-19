package X;

import Y.AObjectS144S0100000_4;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0efy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1102070efy extends AbstractC1103300ehx<String> implements C0UKP {
    public C1102070efy() {
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(C0UKO.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(C0UKO.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) (obj instanceof C0UKO ? obj : null);
        if (interfaceC1103330ei0 != null) {
            interfaceC1103330ei0.LJIIL(ProcessLifecycleOwner.Companion.get(), new AObjectS144S0100000_4(this, 270));
        }
    }
}
