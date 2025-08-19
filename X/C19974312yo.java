package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.impl.user_intent.IntentServiceConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12yo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19974312yo extends C19968312xq {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f4027m = 0;
    public IntentServiceConfig l;

    public C19974312yo() {
        super("smart_global_intent_predict");
    }

    @Override // X.C19968312xq
    public final SmartSceneConfig LJIJI() {
        if (!C19974412yp.LIZIZ) {
            C19974412yp.LIZ = (IntentServiceConfig) ABManager.getInstance().getValueSafely(true, "smart_global_intent_predict", 31744, IntentServiceConfig.class, null);
            C19974412yp.LIZIZ = true;
        }
        IntentServiceConfig intentServiceConfig = C19974412yp.LIZ;
        if (intentServiceConfig == null) {
            return null;
        }
        this.l = intentServiceConfig;
        return intentServiceConfig;
    }

    @Override // X.C19968312xq, com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIJJI(long j, final SmartInputData smartInputData, final SmartService.Callback callback) {
        final long jCurrentTimeMillis;
        if (smartInputData != null && !LJIJ(smartInputData)) {
            if (C20011013Bh.LIZ) {
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                jCurrentTimeMillis = 0;
            }
            SmartService smartService = this.g;
            if (smartService != null) {
                smartService.LJIIJJI(j, smartInputData, new SmartService.Callback() { // from class: X.12yn
                    @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                    public final void onSmartResult(SmartOutputData smartOutputData) {
                        this.LIZ.LJIILJJIL(smartInputData, smartOutputData);
                        SmartService.Callback callback2 = callback;
                        if (callback2 != null) {
                            callback2.onSmartResult(smartOutputData);
                        }
                        C19974312yo c19974312yo = this.LIZ;
                        SmartInputData extInputs = smartInputData;
                        c19974312yo.getClass();
                        Intrinsics.checkNotNullParameter(extInputs, "extInputs");
                        c19974312yo.LJIIIIZZ(smartOutputData);
                        if (C20011013Bh.LIZ) {
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            this.LIZ.getClass();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("runAsyncDelay dynamic end cost:");
                            sb.append(jCurrentTimeMillis2);
                            sb.append(" result:");
                            sb.append(smartOutputData);
                            sb.append(" extInputs:");
                            sb.append(C199875132g.LJIIJ(smartInputData));
                            StringBuilderCache.release(sb);
                        }
                        IntentServiceConfig intentServiceConfig = this.LIZ.l;
                        if (intentServiceConfig != null && intentServiceConfig.getPutResultToFeatureCenter()) {
                            this.LIZ.getClass();
                        }
                    }
                });
                return;
            }
            return;
        }
        if (callback != null) {
            callback.onSmartResult(null);
        }
    }
}
