package X;

import com.GlobalProxyLancet;
import com.bef.effectsdk.BuildConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.services.IFoundationAVService;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TtN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C765300TtN implements InterfaceC765320TtP {
    public final List<String> LIZ = new ArrayList();

    public final void LIZIZ() {
        ((ArrayList) this.LIZ).add("hdrnet");
        ((ArrayList) this.LIZ).add("HdrColorCard");
    }

    @Override // X.InterfaceC765320TtP
    public final void LIZ(final IFoundationAVService.IFetchResourcesListener iFetchResourcesListener) {
        if (((ArrayList) this.LIZ).isEmpty()) {
            return;
        }
        AVServiceImpl.LIZIZ().fetchResourcesNeededByRequirements((String[]) ((ArrayList) this.LIZ).toArray(new String[0]), new IFoundationAVService.IFetchResourcesListener() { // from class: X.0TtM
            @Override // com.ss.android.ugc.aweme.services.IFoundationAVService.IFetchResourcesListener
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                IFoundationAVService.IFetchResourcesListener iFetchResourcesListener2 = iFetchResourcesListener;
                if (iFetchResourcesListener2 != null) {
                    iFetchResourcesListener2.onFailed(e);
                }
            }

            @Override // com.ss.android.ugc.aweme.services.IFoundationAVService.IFetchResourcesListener
            public final void onSuccess(String[] requirements) {
                Intrinsics.checkNotNullParameter(requirements, "requirements");
                IFoundationAVService.IFetchResourcesListener iFetchResourcesListener2 = iFetchResourcesListener;
                if (iFetchResourcesListener2 != null) {
                    iFetchResourcesListener2.onSuccess(requirements);
                }
            }
        });
        C1DWT c1dwt = C1DWT.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloading lens hdr model and night hdr model, effectsdk version: ");
        sb.append(BuildConfig.VERSION_NAME);
        C1G59.LIZLLL(c1dwt, "lens_hdr", StringBuilderCache.release(sb));
        DownloadableModelSupport.getInstance().fetchResourcesWithModelNames(0, new String[]{"lens_hdr", "lens_hdrnight"}, new FetchResourcesListener() { // from class: X.0TtO
            @Override // com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener
            public final void onSuccess() {
                C1G59.LIZLLL(C1DWT.LIZIZ, "lens_hdr", "download success");
            }

            @Override // com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener
            public final void onFailed(Exception exc) {
                C1DWT c1dwt2 = C1DWT.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("download failed: ");
                sb2.append(exc);
                C1G59.LIZLLL(c1dwt2, "lens_hdr", StringBuilderCache.release(sb2));
                if (exc != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(exc);
                }
            }
        });
    }
}
