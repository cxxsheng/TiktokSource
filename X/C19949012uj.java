package X;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.ml.feature.producer.volume.VolumeFeatureProducerConfig;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.Set;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12uj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19949012uj extends C19948612uf {
    public static final C19949012uj b = new C19949012uj();
    public static boolean c;

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (!c) {
            if (!C19949212ul.LIZIZ) {
                C19949212ul.LIZ = (VolumeFeatureProducerConfig) ABManager.getInstance().getValueSafely(true, "volume_feature_producer_experiment", 31744, VolumeFeatureProducerConfig.class, null);
                C19949212ul.LIZIZ = true;
            }
            VolumeFeatureProducerConfig volumeFeatureProducerConfig = C19949212ul.LIZ;
            if (volumeFeatureProducerConfig != null && volumeFeatureProducerConfig.getEnable()) {
                C19949312um.LIZIZ.getClass();
                C19949312um.LIZJ = true;
                C595102Dq.LIZ().LJIIJ(new InterfaceC594602Dl() { // from class: X.12uk
                    public static final Set<String> b = SetsKt__SetsJVMKt.setOf("active_adjust_volume");

                    @Override // X.InterfaceC594602Dl
                    public final Set<String> LIZ() {
                        return b;
                    }

                    @Override // X.InterfaceC594602Dl
                    public final void LIZIZ(String event, C19948512ue params) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        Intrinsics.checkNotNullParameter(params, "params");
                        C19949312um c19949312um = C19949312um.LIZIZ;
                        c19949312um.getClass();
                        if (C19949312um.LIZJ && b.contains(event)) {
                            float fLJ = params.LJ("from_volume_pct");
                            float fLJ2 = params.LJ("to_volume_pct");
                            c19949312um.LJI("volume_before_change", Float.valueOf(fLJ), false);
                            c19949312um.LJI("volume_after_change", Float.valueOf(fLJ2), false);
                            c19949312um.LJI("adjust_timestamp", Long.valueOf(System.currentTimeMillis()), false);
                            if (fLJ > fLJ2) {
                                c19949312um.LIZ("volume_turn_down_cnt", 1, false);
                            } else {
                                if (fLJ >= fLJ2) {
                                    return;
                                }
                                c19949312um.LIZ("volume_turn_up_cnt", 1, false);
                            }
                        }
                    }
                });
            }
            c = true;
        }
    }

    @Override // X.C19948612uf
    public final Object LJFF(String feature, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        return C19948712ug.LJIIJ(C19949312um.LIZIZ, feature, Float.valueOf(0.0f));
    }
}
