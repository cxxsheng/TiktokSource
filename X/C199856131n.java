package X;

import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.impl.power_strategy.SmartPowerStrategyConfig;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.131n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199856131n extends SmartService implements InterfaceC19936012sd {
    public static final /* synthetic */ int s = 0;
    public boolean e;
    public SmartPowerStrategyConfig f;
    public SmartService g;
    public int h;
    public long i;
    public long j;
    public SmartOutputData k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f4040m;
    public final RunnableC199859131q n;
    public final ConcurrentHashSet<String> o;
    public final ConcurrentHashSet<String> p;
    public boolean q;
    public boolean r;

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        return this.k;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        SmartService smartService = this.g;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.131q] */
    public C199856131n() {
        super("smart_power_strategy_service");
        this.l = -1;
        this.n = new Runnable() { // from class: X.131q
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C199856131n c199856131n = this.a;
                if (c199856131n.l == 1) {
                    c199856131n.LJIILJJIL();
                    this.a.l = 0;
                }
            }
        };
        this.o = new ConcurrentHashSet<>();
        this.p = new ConcurrentHashSet<>();
    }

    public final void LJIILJJIL() {
        ConcurrentHashMap<String, C199858131p> coldStartSceneConfig;
        C199855131m.LIZ.getClass();
        SmartPowerStrategyConfig smartPowerStrategyConfigLIZ = C199855131m.LIZ();
        if (smartPowerStrategyConfigLIZ != null && (coldStartSceneConfig = smartPowerStrategyConfigLIZ.getColdStartSceneConfig()) != null && !coldStartSceneConfig.isEmpty()) {
            SmartOutputData smartOutputData = new SmartOutputData(0);
            smartOutputData.LIZLLL = new LinkedHashMap();
            for (Map.Entry<String, C199858131p> entry : coldStartSceneConfig.entrySet()) {
                String key = entry.getKey();
                entry.getValue();
                Map<String, Object> map = smartOutputData.LIZLLL;
                if (map != null) {
                    map.put(key, Float.valueOf(1.0f));
                }
            }
            LJIIIIZZ(smartOutputData);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("closeColdStartPowerDowngrade, closeDowngradeResult:");
            sb.append(smartOutputData);
            StringBuilderCache.release(sb);
        }
    }

    public final void LJIILL() {
        ConcurrentHashMap<String, C199858131p> specialSceneConfig;
        C199858131p c199858131p;
        SmartOutputData smartOutputData = new SmartOutputData((Object) null);
        smartOutputData.LJ = 0;
        Iterator<String> it = this.o.iterator();
        while (it.hasNext()) {
            String next = it.next();
            Map<String, Object> mapLIZJ = smartOutputData.LIZJ();
            Intrinsics.checkNotNull(next);
            mapLIZJ.put(next, Double.valueOf(1.0d));
            SmartPowerStrategyConfig smartPowerStrategyConfig = this.f;
            if (smartPowerStrategyConfig != null && (specialSceneConfig = smartPowerStrategyConfig.getSpecialSceneConfig()) != null && (c199858131p = specialSceneConfig.get(next)) != null) {
                c199858131p.LJII = false;
            }
        }
        LJIIIIZZ(smartOutputData);
        this.o.clear();
    }

    public final void LJIILLIIL() {
        ConcurrentHashMap<String, C199858131p> specialSceneConfig;
        ConcurrentHashSet<String> configScene;
        this.f4040m = 0;
        SmartPowerStrategyConfig smartPowerStrategyConfig = this.f;
        if (smartPowerStrategyConfig != null && (configScene = smartPowerStrategyConfig.getConfigScene()) != null) {
            Iterator<String> it = configScene.iterator();
            while (it.hasNext()) {
                this.p.add(it.next());
            }
        }
        SmartPowerStrategyConfig smartPowerStrategyConfig2 = this.f;
        if (smartPowerStrategyConfig2 != null && (specialSceneConfig = smartPowerStrategyConfig2.getSpecialSceneConfig()) != null) {
            for (Map.Entry<String, C199858131p> entry : specialSceneConfig.entrySet()) {
                entry.getKey();
                C199858131p value = entry.getValue();
                value.LJFF = 0;
                value.LJI = false;
                value.LJIIIIZZ = 1.0f;
            }
        }
    }

    public final void LJIIZILJ(long j, SmartInputData smartInputData) {
        ConcurrentHashMap<String, C199858131p> coldStartSceneConfig;
        Map<String, Object> mapImportantMap = smartInputData.importantMap();
        if (mapImportantMap != null) {
            mapImportantMap.put("config_scene", this.p);
            mapImportantMap.put("run_count", Integer.valueOf(this.f4040m));
            SmartPowerStrategyConfig smartPowerStrategyConfig = this.f;
            if (smartPowerStrategyConfig != null) {
                coldStartSceneConfig = smartPowerStrategyConfig.getColdStartSceneConfig();
            } else {
                coldStartSceneConfig = null;
            }
            mapImportantMap.put("cold_start_scene", coldStartSceneConfig);
        }
        SmartService smartService = this.g;
        if (smartService != null) {
            smartService.LJIIJJI(j, smartInputData, new SmartService.Callback() { // from class: X.131o
                @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                public final void onSmartResult(SmartOutputData smartOutputData) {
                    final C199856131n c199856131n;
                    SmartPowerStrategyConfig smartPowerStrategyConfig2;
                    ConcurrentHashMap<String, C199858131p> specialSceneConfig;
                    Number number;
                    if (smartOutputData != null && smartOutputData.success() && smartOutputData != null) {
                        Map<String, Object> map = smartOutputData.LIZLLL;
                        if (map != null && (smartPowerStrategyConfig2 = (c199856131n = this.LIZ).f) != null && (specialSceneConfig = smartPowerStrategyConfig2.getSpecialSceneConfig()) != null) {
                            for (Map.Entry<String, C199858131p> entry : specialSceneConfig.entrySet()) {
                                Intrinsics.checkNotNullExpressionValue(entry, "next(...)");
                                Map.Entry<String, C199858131p> entry2 = entry;
                                String key = entry2.getKey();
                                Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
                                C199858131p value = entry2.getValue();
                                Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
                                C199858131p c199858131p = value;
                                float fFloatValue = 1.0f;
                                if (c199858131p.LJI) {
                                    if (c199856131n.r && Intrinsics.areEqual(key, "pause_music_cover")) {
                                        c199858131p.LJIIIIZZ = 1.0f;
                                        c199856131n.r = false;
                                    }
                                    Map<String, Object> map2 = smartOutputData.LIZLLL;
                                    if (map2 != null) {
                                        map2.put(key, Float.valueOf(c199858131p.LJIIIIZZ));
                                    }
                                } else {
                                    int i = c199858131p.LJFF;
                                    if (i > 0) {
                                        if (i < c199858131p.LIZJ()) {
                                            c199858131p.LJFF++;
                                            Map<String, Object> map3 = smartOutputData.LIZLLL;
                                            if (map3 != null) {
                                                map3.put(key, Float.valueOf(c199858131p.LJIIIIZZ));
                                            }
                                        } else {
                                            c199858131p.LJFF = 0;
                                            c199858131p.LJIIIIZZ = 1.0f;
                                            c199856131n.p.add(key);
                                        }
                                    }
                                    if (!c199858131p.LJII) {
                                        Object obj = map.get(key);
                                        if ((obj instanceof Number) && (number = (Number) obj) != null) {
                                            fFloatValue = number.floatValue();
                                        }
                                        if (fFloatValue <= c199858131p.LIZIZ()) {
                                            if (c199858131p.LIZ() == 3) {
                                                if (!c199858131p.LJII) {
                                                    c199858131p.LJII = true;
                                                    c199856131n.o.add(key);
                                                    C20010613Bd.LIZJ(c199858131p.LIZJ(), new Runnable() { // from class: X.131r
                                                        public CallbackRunnable _d_p;

                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            c199856131n.LJIILL();
                                                        }
                                                    });
                                                }
                                            } else {
                                                c199856131n.p.remove(key);
                                                c199858131p.LJIIIIZZ = fFloatValue;
                                                int iLIZ = c199858131p.LIZ();
                                                if (iLIZ != 1) {
                                                    if (iLIZ == 2) {
                                                        c199858131p.LJFF++;
                                                    }
                                                } else {
                                                    c199858131p.LJI = true;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        C199856131n c199856131n2 = this.LIZ;
                        c199856131n2.k = smartOutputData;
                        c199856131n2.LJIIIIZZ(smartOutputData);
                        this.LIZ.f4040m++;
                    }
                }
            });
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String event, C19948512ue c19948512ue) {
        ConcurrentHashSet<String> configScene;
        SmartPowerStrategyConfig smartPowerStrategyConfig;
        List<String> triggerTab;
        SmartPowerStrategyConfig smartPowerStrategyConfig2;
        Intrinsics.checkNotNullParameter(event, "event");
        String strLJIIIZ = null;
        switch (event.hashCode()) {
            case -1704536429:
                if (event.equals("play_first_frame") && (smartPowerStrategyConfig = this.f) != null && (triggerTab = smartPowerStrategyConfig.getTriggerTab()) != null) {
                    if (c19948512ue != null) {
                        strLJIIIZ = c19948512ue.LJIIIZ("enterType");
                    }
                    if (CollectionsKt___CollectionsKt.contains(triggerTab, strLJIIIZ) && c19948512ue != null && enable() && (smartPowerStrategyConfig2 = this.f) != null) {
                        if (smartPowerStrategyConfig2.getSkipN() > 0 && this.h < smartPowerStrategyConfig2.getSkipN()) {
                            this.h++;
                            break;
                        } else {
                            if (smartPowerStrategyConfig2.runTimeGap > 0) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                if (jCurrentTimeMillis - this.i >= smartPowerStrategyConfig2.runTimeGap) {
                                    this.i = jCurrentTimeMillis;
                                }
                            }
                            if (this.l == 1) {
                                LJIILJJIL();
                                this.l = 0;
                            }
                            if (this.q) {
                                this.q = false;
                                LJIILLIIL();
                            }
                            LJIIZILJ(this.j, C199875132g.LJFF(C19947612uV.LIZ(c19948512ue), c19948512ue.LJIIIZ("enterType")));
                            break;
                        }
                    }
                }
                break;
            case -1214099266:
                if (event.equals("play_personal_homepage_video") && c19948512ue != null && !this.q) {
                    this.q = true;
                    C199855131m.LIZ.getClass();
                    SmartPowerStrategyConfig smartPowerStrategyConfigLIZ = C199855131m.LIZ();
                    if (smartPowerStrategyConfigLIZ != null && (configScene = smartPowerStrategyConfigLIZ.getConfigScene()) != null && !configScene.isEmpty()) {
                        SmartOutputData smartOutputData = new SmartOutputData(0);
                        smartOutputData.LIZLLL = new LinkedHashMap();
                        Iterator<String> it = configScene.iterator();
                        while (it.hasNext()) {
                            String next = it.next();
                            Map<String, Object> map = smartOutputData.LIZLLL;
                            if (map != null) {
                                Intrinsics.checkNotNull(next);
                                map.put(next, Float.valueOf(1.0f));
                            }
                        }
                        LJIIIIZZ(smartOutputData);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("closePowerDowngrade, closeDowngradeResult:");
                        sb.append(smartOutputData);
                        StringBuilderCache.release(sb);
                        break;
                    }
                }
                break;
            case 1032536588:
                if (event.equals("app_background")) {
                    if (AppMonitor.INSTANCE.isAppBackground()) {
                        if (!this.o.isEmpty()) {
                            LJIILL();
                            break;
                        }
                    } else {
                        this.q = false;
                        this.r = false;
                        LJIILLIIL();
                        break;
                    }
                }
                break;
            case 1438590386:
                if (event.equals("enter_music_detail") && c19948512ue != null) {
                    this.r = true;
                    break;
                }
                break;
        }
    }
}
