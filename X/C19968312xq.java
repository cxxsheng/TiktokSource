package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.ab.SmartDynamicServiceSettings;
import com.ss.android.ugc.aweme.ml.infra.BlockTimeConfigItem;
import com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12xq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C19968312xq extends SmartService implements InterfaceC19961812wn {
    public boolean e;
    public SmartSceneConfig f;
    public SmartService g;
    public C131T h;
    public boolean i;
    public long j;
    public int k;

    public void LJIILL(SmartInputData extInputs) {
        Intrinsics.checkNotNullParameter(extInputs, "extInputs");
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIIZ() {
        SmartService smartService = this.g;
        if (smartService != null) {
            smartService.LJIIIZ();
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean LJI() {
        SmartService smartService = this.g;
        if (smartService != null) {
            return smartService.LJI();
        }
        return false;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public SmartOutputData LJII() {
        SmartService smartService;
        if (this.i || (smartService = this.g) == null) {
            return null;
        }
        return smartService.LJII();
    }

    public SmartSceneConfig LJIJI() {
        return SmartDynamicServiceSettings.INSTANCE.getSmartServiceSceneConfig(this.c);
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        LJIILLIIL();
        SmartService smartService = this.g;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    public final void LJIILLIIL() {
        if (this.e) {
            return;
        }
        this.e = true;
        SmartSceneConfig smartSceneConfigLJIJI = LJIJI();
        if (smartSceneConfigLJIJI == null) {
            return;
        }
        this.f = smartSceneConfigLJIJI;
        String scene = smartSceneConfigLJIJI.getScene();
        if (scene == null) {
            scene = this.c;
        }
        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
        if (smartServiceLIZIZ == null) {
            return;
        }
        this.g = smartServiceLIZIZ;
        smartServiceLIZIZ.LJFF(smartSceneConfigLJIJI.toSmartServiceConfig(scene));
        if (enable()) {
            LJIIZILJ(smartSceneConfigLJIJI, scene);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19968312xq(String name) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ml#");
        sb.append(name);
        StringBuilderCache.release(sb);
    }

    public boolean LJIJ(SmartInputData extInputs) {
        SmartSceneConfig smartSceneConfig;
        int i;
        Intrinsics.checkNotNullParameter(extInputs, "extInputs");
        if (!enable() || (smartSceneConfig = this.f) == null) {
            return true;
        }
        int i2 = smartSceneConfig.skipCount;
        if (i2 > 0 && (i = this.k) < i2) {
            this.k = i + 1;
            return true;
        }
        PortraitFilterConfig filters = smartSceneConfig.getFilters();
        if (filters != null) {
            PortraitFilterConfig.Companion.getClass();
            if (!C1760140vnN.LIZ(filters)) {
                this.i = true;
                return true;
            }
            this.i = false;
        }
        if (smartSceneConfig.runTimeGap > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.j < smartSceneConfig.runTimeGap) {
                return true;
            }
            this.j = jCurrentTimeMillis;
        }
        Float fLIZJ = C19975512z0.LIZJ(smartSceneConfig);
        if (fLIZJ != null && fLIZJ.floatValue() > 1.0f) {
            return true;
        }
        return false;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public SmartOutputData runSync(final SmartInputData smartInputData) {
        long jCurrentTimeMillis;
        final SmartOutputData smartOutputDataRunSync = null;
        if (smartInputData != null && !LJIJ(smartInputData)) {
            boolean z = C20011013Bh.LIZ;
            if (z) {
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                jCurrentTimeMillis = 0;
            }
            LJIILL(smartInputData);
            SmartService smartService = this.g;
            if (smartService != null) {
                smartOutputDataRunSync = smartService.runSync(smartInputData);
            }
            LJIILJJIL(smartInputData, smartOutputDataRunSync);
            C20011913Bq.LIZIZ(128L, new Runnable() { // from class: X.12uO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C19968312xq c19968312xq = this.a;
                    SmartInputData extInputs = smartInputData;
                    SmartOutputData smartOutputData = smartOutputDataRunSync;
                    c19968312xq.getClass();
                    Intrinsics.checkNotNullParameter(extInputs, "extInputs");
                    c19968312xq.LJIIIIZZ(smartOutputData);
                }
            });
            if (z) {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("runSync dynamic end cost:");
                sb.append(jCurrentTimeMillis2);
                sb.append(" result:");
                sb.append(smartOutputDataRunSync);
                sb.append(" extInputs:");
                sb.append(C199875132g.LJIIJ(smartInputData));
                StringBuilderCache.release(sb);
            }
        }
        return smartOutputDataRunSync;
    }

    @Override // X.InterfaceC19961812wn
    public boolean LIZ(C131V monitorData, C19948512ue realExtData) {
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(realExtData, "realExtData");
        C19956312vu.LIZIZ(monitorData, realExtData, null);
        return false;
    }

    public void LJIIZILJ(SmartSceneConfig sceneConfig, String serviceName) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(sceneConfig, "sceneConfig");
        C131T c131tLIZ = C19951012v3.LIZ(serviceName);
        if (c131tLIZ != null) {
            this.h = c131tLIZ;
            c131tLIZ.LJIIIIZZ(sceneConfig, this);
        }
    }

    public void LJIILJJIL(SmartInputData extInputs, SmartOutputData smartOutputData) {
        BlockTimeConfigItem blockTimeConfigItemLIZLLL;
        float fFloatValue;
        Float threshold;
        Number number;
        Intrinsics.checkNotNullParameter(extInputs, "extInputs");
        SmartSceneConfig smartSceneConfig = this.f;
        if (smartSceneConfig != null && smartOutputData != null && smartOutputData.success()) {
            List<BlockTimeConfigItem> blockTimeList = smartSceneConfig.getBlockTimeList();
            ConcurrentHashMap<String, Object> concurrentHashMapLIZLLL = null;
            if (blockTimeList == null || (blockTimeConfigItemLIZLLL = C19975512z0.LIZLLL(blockTimeList)) == null) {
                blockTimeConfigItemLIZLLL = null;
            }
            Object extData = smartOutputData.getExtData("threshold");
            if ((extData instanceof Number) && (number = (Number) extData) != null) {
                fFloatValue = number.floatValue();
            } else if (blockTimeConfigItemLIZLLL != null && (threshold = blockTimeConfigItemLIZLLL.getThreshold()) != null) {
                fFloatValue = threshold.floatValue();
            } else {
                fFloatValue = smartSceneConfig.threshold;
            }
            C131T c131t = this.h;
            if (c131t != null) {
                concurrentHashMapLIZLLL = c131t.LIZLLL();
            }
            smartOutputData.LIZLLL(Float.valueOf(fFloatValue), "threshold");
            if (concurrentHashMapLIZLLL != null) {
                concurrentHashMapLIZLLL.put("threshold", Float.valueOf(fFloatValue));
            }
            if (blockTimeConfigItemLIZLLL != null) {
                JSONObject jSONObjectExtConfigJson = blockTimeConfigItemLIZLLL.extConfigJson();
                if (jSONObjectExtConfigJson != null) {
                    smartOutputData.LIZLLL(jSONObjectExtConfigJson, "extConfig");
                    if (concurrentHashMapLIZLLL != null) {
                        concurrentHashMapLIZLLL.put("extConfig", jSONObjectExtConfigJson);
                    }
                }
                String label = blockTimeConfigItemLIZLLL.getLabel();
                if (label != null) {
                    smartOutputData.LIZLLL(label, "block_label");
                    if (concurrentHashMapLIZLLL != null) {
                        concurrentHashMapLIZLLL.put("block_label", label);
                    }
                }
            }
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public void LJIIJJI(long j, final SmartInputData smartInputData, final SmartService.Callback callback) {
        final long jCurrentTimeMillis;
        if (smartInputData != null && !LJIJ(smartInputData)) {
            if (C20011013Bh.LIZ) {
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                jCurrentTimeMillis = 0;
            }
            LJIILL(smartInputData);
            SmartService smartService = this.g;
            if (smartService != null) {
                smartService.LJIIJJI(j, smartInputData, new SmartService.Callback() { // from class: X.12xo
                    @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                    public final void onSmartResult(SmartOutputData smartOutputData) {
                        this.LIZ.LJIILJJIL(smartInputData, smartOutputData);
                        SmartService.Callback callback2 = callback;
                        if (callback2 != null) {
                            callback2.onSmartResult(smartOutputData);
                        }
                        C19968312xq c19968312xq = this.LIZ;
                        SmartInputData extInputs = smartInputData;
                        c19968312xq.getClass();
                        Intrinsics.checkNotNullParameter(extInputs, "extInputs");
                        c19968312xq.LJIIIIZZ(smartOutputData);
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
