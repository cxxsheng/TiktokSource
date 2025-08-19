package X;

import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.teen.api.ITeenHomepageService;
import com.ss.android.ugc.aweme.teen.api.quality.TeenQualityServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0iiY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1257430iiY implements Runnable {
    public static final RunnableC1257430iiY b = new RunnableC1257430iiY();
    public CallbackRunnable _d_p;
    public boolean a;

    @Override // java.lang.Runnable
    public final void run() {
        ITeenHomepageService iTeenHomepageService;
        if (this.a) {
            return;
        }
        synchronized (this) {
            if (!this.a) {
                if (TeenQualityServiceProxy.INSTANCE.LIZ() && (iTeenHomepageService = (ITeenHomepageService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ITeenHomepageService.class))) != null) {
                    iTeenHomepageService.addNitaView();
                }
                MainServiceImpl.createIMainServicebyMonsterPlugin(false).addNitaView(null, 0, 1);
                this.a = true;
            }
        }
    }
}
