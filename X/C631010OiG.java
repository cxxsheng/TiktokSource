package X;

import Y.AObjectS153S0100000_15;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.core.LiveCore;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OiG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C631010OiG {
    public final WeakReference<InterfaceC639450Ovs> LIZ;
    public final int LIZIZ;
    public int LIZJ;
    public final Map<String, String> LIZLLL;
    public final Map<String, String> LJ;
    public final Map<String, String> LJFF;
    public C628050OdU LJI;
    public final double LJII;
    public final AObjectS153S0100000_15 LJIIIIZZ;
    public final AObjectS153S0100000_15 LJIIIZ;
    public final AObjectS153S0100000_15 LJIIJ;
    public final AObjectS153S0100000_15 LJIIJJI;
    public final AObjectS153S0100000_15 LJIIL;
    public C628040OdT LJIILIIL;

    public static boolean LIZ() {
        InterfaceC912590ZkM featureManager;
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            Boolean bool = Boolean.FALSE;
            if (((Boolean) featureManager.getFeature("is_strategy_support_scene", bool)).booleanValue() && !((Boolean) featureManager.getFeature("is_cache_sdkParams_changed", bool)).booleanValue()) {
                return true;
            }
        }
        ALogger.i("BroadcastStrategyHelper", "Current scene is not support strategy change");
        return false;
    }

    public final void LIZIZ() {
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if (iStrategyService != null) {
            LiveData factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "broadcast_push_fps", Integer.valueOf(this.LIZJ), false, false, 12, null);
            if (factor$default != null) {
                factor$default.removeObserver(this.LJIIIIZZ);
            }
            LiveData factor$default2 = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "broadcast_push_bitrate", this.LJ, false, false, 12, null);
            if (factor$default2 != null) {
                factor$default2.removeObserver(this.LJIIJ);
            }
            LiveData factor$default3 = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "broadcast_update_fps_scale", Double.valueOf(this.LJII), false, false, 12, null);
            if (factor$default3 != null) {
                factor$default3.removeObserver(this.LJIIIZ);
            }
            LiveData factor$default4 = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "broadcast_update_bitrate_scale", Double.valueOf(this.LJII), false, false, 12, null);
            if (factor$default4 != null) {
                factor$default4.removeObserver(this.LJIIJJI);
            }
            LiveData factor$default5 = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "broadcast_bitrate_degrade_ratio", this.LJFF, false, false, 12, null);
            if (factor$default5 != null) {
                factor$default5.removeObserver(this.LJIIL);
            }
            this.LJI = null;
            this.LJIILIIL = null;
        }
        InterfaceC639450Ovs interfaceC639450Ovs = this.LIZ.get();
        if (interfaceC639450Ovs != null) {
            interfaceC639450Ovs.g0(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.0OiH] */
    public final void LJ() {
        LiveCore liveCore;
        LiveCore.Builder builder;
        int iIntValue;
        Map<String, String> map;
        double dDoubleValue;
        double dDoubleValue2;
        Double d;
        Double d2;
        Integer num;
        LiveCore liveCore2;
        IFeatureService iFeatureService;
        InterfaceC912590ZkM featureManager;
        InterfaceC912590ZkM featureManager2;
        InterfaceC639450Ovs interfaceC639450Ovs = this.LIZ.get();
        if (interfaceC639450Ovs != null && (liveCore = interfaceC639450Ovs.getLiveCore()) != null && (builder = liveCore.getBuilder()) != null) {
            IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
            if (iStrategyService != null) {
                IFeatureService iFeatureService2 = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                if (iFeatureService2 != null && (featureManager2 = iFeatureService2.getFeatureManager()) != null) {
                    featureManager2.LJIILL("is_strategy_support_scene", Boolean.TRUE, FeatureType.MONITOR);
                }
                InterfaceC639450Ovs interfaceC639450Ovs2 = this.LIZ.get();
                if (interfaceC639450Ovs2 != null && (liveCore2 = interfaceC639450Ovs2.getLiveCore()) != null && (iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class)) != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
                    AnchorVideoResolutionManager.LIZ.getClass();
                    String str = AnchorVideoResolutionManager.LJII;
                    FeatureType featureType = FeatureType.MONITOR;
                    featureManager.LJIILL("anchor_push_resolution", str, featureType);
                    featureManager.LJIILL("anchor_push_fps", Integer.valueOf(liveCore2.getBuilder().getVideoFps()), featureType);
                    featureManager.LJIILL("anchor_push_max_bitrate", Integer.valueOf(liveCore2.getBuilder().getVideoMaxBitrate()), featureType);
                    featureManager.LJIILL("anchor_push_min_bitrate", Integer.valueOf(liveCore2.getBuilder().getVideoMinBitrate()), featureType);
                    featureManager.LJIILL("anchor_push_default_bitrate", Integer.valueOf(liveCore2.getBuilder().getVideoBitrate()), featureType);
                }
                LiveData factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "broadcast_push_fps_start", Integer.valueOf(this.LIZIZ), false, false, 12, null);
                if (factor$default != null && (num = (Integer) factor$default.getValue()) != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = this.LIZIZ;
                }
                LiveData factor$default2 = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "broadcast_push_bitrate_start", this.LIZLLL, false, false, 12, null);
                if (factor$default2 == null || (map = (Map) factor$default2.getValue()) == null) {
                    map = this.LIZLLL;
                }
                LJI(iIntValue, true);
                LJFF(map, true);
                LiveData factor$default3 = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "pre_broadcast_fps_scale", Double.valueOf(this.LJII), false, false, 12, null);
                if (factor$default3 != null && (d2 = (Double) factor$default3.getValue()) != null) {
                    dDoubleValue = d2.doubleValue();
                } else {
                    dDoubleValue = this.LJII;
                }
                LiveData factor$default4 = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "pre_broadcast_bitrate_scale", Double.valueOf(this.LJII), false, false, 12, null);
                if (factor$default4 != null && (d = (Double) factor$default4.getValue()) != null) {
                    dDoubleValue2 = d.doubleValue();
                } else {
                    dDoubleValue2 = this.LJII;
                }
                LIZLLL(dDoubleValue, true);
                LIZJ(dDoubleValue2, true);
                this.LIZJ = builder.getVideoFps();
                this.LJ.put("default_bitrate", String.valueOf(builder.getVideoBitrate()));
                this.LJ.put("max_bitrate", String.valueOf(builder.getVideoMaxBitrate()));
                this.LJ.put("min_bitrate", String.valueOf(builder.getVideoMinBitrate()));
                LiveData factor$default5 = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "broadcast_push_fps_update", Integer.valueOf(this.LIZIZ), false, false, 12, null);
                if (factor$default5 != null) {
                    factor$default5.observeForever(this.LJIIIIZZ);
                }
                LiveData factor$default6 = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "broadcast_push_bitrate_update", this.LIZLLL, false, false, 12, null);
                if (factor$default6 != null) {
                    factor$default6.observeForever(this.LJIIJ);
                }
                LiveData factor$default7 = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "broadcast_update_fps_scale", Double.valueOf(this.LJII), false, false, 12, null);
                if (factor$default7 != null) {
                    factor$default7.observeForever(this.LJIIIZ);
                }
                LiveData factor$default8 = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "broadcast_update_bitrate_scale", Double.valueOf(this.LJII), false, false, 12, null);
                if (factor$default8 != null) {
                    factor$default8.observeForever(this.LJIIJJI);
                }
                LiveData factor$default9 = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "broadcast_bitrate_degrade_ratio", this.LJFF, false, false, 12, null);
                if (factor$default9 != null) {
                    factor$default9.observeForever(this.LJIIL);
                }
            }
            InterfaceC639450Ovs interfaceC639450Ovs3 = this.LIZ.get();
            if (interfaceC639450Ovs3 != 0) {
                interfaceC639450Ovs3.g0(new InterfaceC630920Oi7() { // from class: X.0OiH
                    @Override // X.InterfaceC630920Oi7
                    public final void onReset() {
                        IStrategyService iStrategyService2;
                        int iIntValue2;
                        double dDoubleValue3;
                        Map<String, String> map2;
                        double dDoubleValue4;
                        Double d3;
                        Double d4;
                        Integer num2;
                        this.LIZ.getClass();
                        if (C631010OiG.LIZ() && (iStrategyService2 = (IStrategyService) ServiceManager.getService(IStrategyService.class)) != null) {
                            C631010OiG c631010OiG = this.LIZ;
                            LiveData factor$default10 = IStrategyService.DefaultImpls.getFactor$default(iStrategyService2, "broadcast_push_fps_update", Integer.valueOf(c631010OiG.LIZIZ), false, false, 12, null);
                            if (factor$default10 != null && (num2 = (Integer) factor$default10.getValue()) != null) {
                                iIntValue2 = num2.intValue();
                            } else {
                                iIntValue2 = c631010OiG.LIZIZ;
                            }
                            LiveData factor$default11 = IStrategyService.DefaultImpls.getFactor$default(iStrategyService2, "broadcast_update_fps_scale", Double.valueOf(c631010OiG.LJII), false, false, 12, null);
                            if (factor$default11 != null && (d4 = (Double) factor$default11.getValue()) != null) {
                                dDoubleValue3 = d4.doubleValue();
                            } else {
                                dDoubleValue3 = c631010OiG.LJII;
                            }
                            if (iIntValue2 != c631010OiG.LIZIZ) {
                                c631010OiG.LJI(iIntValue2, false);
                            } else if (dDoubleValue3 == c631010OiG.LJII) {
                                c631010OiG.LJI(c631010OiG.LIZJ, true);
                            } else {
                                c631010OiG.LIZLLL(dDoubleValue3, false);
                            }
                            LiveData factor$default12 = IStrategyService.DefaultImpls.getFactor$default(iStrategyService2, "broadcast_push_bitrate_update", c631010OiG.LIZLLL, false, false, 12, null);
                            if (factor$default12 == null || (map2 = (Map) factor$default12.getValue()) == null) {
                                map2 = c631010OiG.LIZLLL;
                            }
                            LiveData factor$default13 = IStrategyService.DefaultImpls.getFactor$default(iStrategyService2, "broadcast_update_bitrate_scale", Double.valueOf(c631010OiG.LJII), false, false, 12, null);
                            if (factor$default13 != null && (d3 = (Double) factor$default13.getValue()) != null) {
                                dDoubleValue4 = d3.doubleValue();
                            } else {
                                dDoubleValue4 = c631010OiG.LJII;
                            }
                            if (!Intrinsics.areEqual(map2, c631010OiG.LIZLLL)) {
                                c631010OiG.LJFF(map2, false);
                            } else if (dDoubleValue4 == c631010OiG.LJII) {
                                c631010OiG.LJFF(c631010OiG.LJ, true);
                            } else {
                                c631010OiG.LIZJ(dDoubleValue4, false);
                            }
                        }
                    }
                });
            }
        }
    }

    public C631010OiG(WeakReference<InterfaceC639450Ovs> liveStream) {
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        this.LIZ = liveStream;
        this.LIZIZ = -999;
        this.LIZJ = -1;
        this.LIZLLL = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("default_bitrate", GeckoXAdapter.INVALID_BUCKET_ID), TuplesKt.to("min_bitrate", GeckoXAdapter.INVALID_BUCKET_ID), TuplesKt.to("max_bitrate", GeckoXAdapter.INVALID_BUCKET_ID));
        this.LJ = new LinkedHashMap();
        this.LJFF = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("mark", ProfileManager.VERSION));
        this.LJII = -999.0d;
        this.LJIIIIZZ = new AObjectS153S0100000_15(this, 5);
        this.LJIIIZ = new AObjectS153S0100000_15(this, 4);
        this.LJIIJ = new AObjectS153S0100000_15(this, 3);
        this.LJIIJJI = new AObjectS153S0100000_15(this, 2);
        this.LJIIL = new AObjectS153S0100000_15(this, 1);
    }

    public final void LIZLLL(double d, boolean z) {
        boolean z2;
        InterfaceC639450Ovs interfaceC639450Ovs;
        LiveCore liveCore;
        LiveCore.Builder builder;
        int videoFps;
        if (d == this.LJII) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("No Fps Scale Strategy,StartScene:");
            sb.append(z);
            ALogger.i("BroadcastStrategyHelper", StringBuilderCache.release(sb));
            return;
        }
        if (LIZ() && (interfaceC639450Ovs = this.LIZ.get()) != null && (liveCore = interfaceC639450Ovs.getLiveCore()) != null && (builder = liveCore.getBuilder()) != null) {
            if (z && d <= 0.0d) {
                return;
            }
            if (d > 0.0d) {
                if (z) {
                    videoFps = builder.getVideoFps();
                } else {
                    videoFps = this.LIZJ;
                }
                int i = (int) (videoFps * d);
                if (i != builder.getVideoFps()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Fps changed, before:");
                    sb2.append(builder.getVideoFps());
                    sb2.append(",after:");
                    sb2.append(i);
                    sb2.append(",StartScene:");
                    sb2.append(z);
                    ALogger.i("BroadcastStrategyHelper", StringBuilderCache.release(sb2));
                    interfaceC639450Ovs.a0(i, "anchor_fps_strategy_config");
                    return;
                }
                return;
            }
            int i2 = this.LIZJ;
            if (i2 <= 0 || i2 == builder.getVideoFps()) {
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Fps changed, before:");
            sb3.append(builder.getVideoFps());
            sb3.append(",after:");
            sb3.append(this.LIZJ);
            sb3.append(",StartScene:");
            sb3.append(z);
            ALogger.i("BroadcastStrategyHelper", StringBuilderCache.release(sb3));
            interfaceC639450Ovs.a0(this.LIZJ, "anchor_fps_strategy_config");
        }
    }

    public final void LJI(int i, boolean z) {
        InterfaceC639450Ovs interfaceC639450Ovs;
        LiveCore liveCore;
        LiveCore.Builder builder;
        if (i == this.LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("No Fps Strategy,StartScene:");
            sb.append(z);
            ALogger.i("BroadcastStrategyHelper", StringBuilderCache.release(sb));
            return;
        }
        if (LIZ() && (interfaceC639450Ovs = this.LIZ.get()) != null && (liveCore = interfaceC639450Ovs.getLiveCore()) != null && (builder = liveCore.getBuilder()) != null) {
            if (z && i <= 0) {
                return;
            }
            if (i > 0) {
                if (i != builder.getVideoFps()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Fps changed, before:");
                    sb2.append(builder.getVideoFps());
                    sb2.append(",after:");
                    sb2.append(i);
                    sb2.append(",StartScene:");
                    sb2.append(z);
                    ALogger.i("BroadcastStrategyHelper", StringBuilderCache.release(sb2));
                    interfaceC639450Ovs.a0(i, "anchor_fps_strategy_config");
                    return;
                }
                return;
            }
            int i2 = this.LIZJ;
            if (i2 <= 0 || i2 == builder.getVideoFps()) {
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Fps changed, before:");
            sb3.append(builder.getVideoFps());
            sb3.append(",after:");
            sb3.append(this.LIZJ);
            sb3.append(",StartScene:");
            sb3.append(z);
            ALogger.i("BroadcastStrategyHelper", StringBuilderCache.release(sb3));
            interfaceC639450Ovs.a0(this.LIZJ, "anchor_fps_strategy_config");
        }
    }

    public final void LIZJ(double d, boolean z) {
        boolean z2;
        InterfaceC639450Ovs interfaceC639450Ovs;
        LiveCore liveCore;
        LiveCore.Builder builder;
        int videoBitrate;
        int videoBitrate2;
        int videoMaxBitrate;
        int videoMaxBitrate2;
        int videoMinBitrate;
        if (d == this.LJII) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("No Bitrate Scale Strategy,StartScene:");
            sb.append(z);
            ALogger.i("BroadcastStrategyHelper", StringBuilderCache.release(sb));
            return;
        }
        if (LIZ() && (interfaceC639450Ovs = this.LIZ.get()) != null && (liveCore = interfaceC639450Ovs.getLiveCore()) != null && (builder = liveCore.getBuilder()) != null) {
            int videoBitrate3 = builder.getVideoBitrate();
            int videoMinBitrate2 = builder.getVideoMinBitrate();
            int videoMaxBitrate3 = builder.getVideoMaxBitrate();
            if (z && d <= 0.0d) {
                return;
            }
            if (d > 0.0d) {
                if (z) {
                    videoBitrate2 = (int) (builder.getVideoBitrate() * d);
                    videoMaxBitrate2 = (int) (builder.getVideoMaxBitrate() * d);
                    videoMinBitrate = builder.getVideoMinBitrate();
                } else {
                    String str = (String) ((LinkedHashMap) this.LJ).get("default_bitrate");
                    if (str != null) {
                        videoBitrate = Integer.parseInt(str);
                    } else {
                        videoBitrate = builder.getVideoBitrate();
                    }
                    videoBitrate2 = (int) (videoBitrate * d);
                    String str2 = (String) ((LinkedHashMap) this.LJ).get("max_bitrate");
                    if (str2 != null) {
                        videoMaxBitrate = Integer.parseInt(str2);
                    } else {
                        videoMaxBitrate = builder.getVideoMaxBitrate();
                    }
                    videoMaxBitrate2 = (int) (videoMaxBitrate * d);
                    String str3 = (String) ((LinkedHashMap) this.LJ).get("min_bitrate");
                    if (str3 != null) {
                        videoMinBitrate = Integer.parseInt(str3);
                    } else {
                        videoMinBitrate = builder.getVideoMinBitrate();
                    }
                }
                int i = (int) (videoMinBitrate * d);
                if (videoBitrate2 != builder.getVideoBitrate() || i != builder.getVideoMinBitrate() || videoMaxBitrate2 != builder.getVideoMaxBitrate()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Bitrate change,before:");
                    sb2.append(builder.getVideoMinBitrate());
                    sb2.append(',');
                    sb2.append(builder.getVideoBitrate());
                    sb2.append(',');
                    sb2.append(builder.getVideoMaxBitrate());
                    sb2.append(",after:");
                    sb2.append(i);
                    sb2.append(',');
                    sb2.append(videoBitrate2);
                    sb2.append(',');
                    sb2.append(videoMaxBitrate2);
                    sb2.append(",StartScene:");
                    sb2.append(z);
                    ALogger.i("BroadcastStrategyHelper", StringBuilderCache.release(sb2));
                    interfaceC639450Ovs.m(videoBitrate2, i, videoMaxBitrate2);
                    return;
                }
                return;
            }
            if (!this.LJ.isEmpty()) {
                String str4 = (String) ((LinkedHashMap) this.LJ).get("default_bitrate");
                if (str4 != null) {
                    videoBitrate3 = Integer.parseInt(str4);
                } else {
                    videoBitrate3 = builder.getVideoBitrate();
                }
                String str5 = (String) ((LinkedHashMap) this.LJ).get("max_bitrate");
                if (str5 != null) {
                    videoMaxBitrate3 = Integer.parseInt(str5);
                } else {
                    videoMaxBitrate3 = builder.getVideoMaxBitrate();
                }
                String str6 = (String) ((LinkedHashMap) this.LJ).get("min_bitrate");
                if (str6 != null) {
                    videoMinBitrate2 = Integer.parseInt(str6);
                } else {
                    videoMinBitrate2 = builder.getVideoMinBitrate();
                }
            }
            if (videoBitrate3 == builder.getVideoBitrate() && videoMinBitrate2 == builder.getVideoMinBitrate() && videoMaxBitrate3 == builder.getVideoMaxBitrate()) {
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Bitrate change,before:");
            sb3.append(builder.getVideoMinBitrate());
            sb3.append(',');
            sb3.append(builder.getVideoBitrate());
            sb3.append(',');
            sb3.append(builder.getVideoMaxBitrate());
            sb3.append(",after:");
            sb3.append(videoMinBitrate2);
            sb3.append(',');
            sb3.append(videoBitrate3);
            sb3.append(',');
            sb3.append(videoMaxBitrate3);
            sb3.append(",StartScene:");
            sb3.append(z);
            ALogger.i("BroadcastStrategyHelper", StringBuilderCache.release(sb3));
            interfaceC639450Ovs.m(videoBitrate3, videoMinBitrate2, videoMaxBitrate3);
        }
    }

    public final void LJFF(Map<String, String> map, boolean z) {
        InterfaceC639450Ovs interfaceC639450Ovs;
        LiveCore liveCore;
        LiveCore.Builder builder;
        int videoBitrate;
        int videoMaxBitrate;
        int videoMinBitrate;
        if (Intrinsics.areEqual(map, this.LIZLLL)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("No Bitrate Strategy,StartScene:");
            sb.append(z);
            ALogger.i("BroadcastStrategyHelper", StringBuilderCache.release(sb));
            return;
        }
        if (LIZ() && (interfaceC639450Ovs = this.LIZ.get()) != null && (liveCore = interfaceC639450Ovs.getLiveCore()) != null && (builder = liveCore.getBuilder()) != null) {
            int videoBitrate2 = builder.getVideoBitrate();
            int videoMinBitrate2 = builder.getVideoMinBitrate();
            int videoMaxBitrate2 = builder.getVideoMaxBitrate();
            if (z && map.isEmpty()) {
                return;
            }
            if (!map.isEmpty()) {
                String str = map.get("default_bitrate");
                if (str != null) {
                    videoBitrate = Integer.parseInt(str);
                } else {
                    videoBitrate = builder.getVideoBitrate();
                }
                String str2 = map.get("max_bitrate");
                if (str2 != null) {
                    videoMaxBitrate = Integer.parseInt(str2);
                } else {
                    videoMaxBitrate = builder.getVideoMaxBitrate();
                }
                String str3 = map.get("min_bitrate");
                if (str3 != null) {
                    videoMinBitrate = Integer.parseInt(str3);
                } else {
                    videoMinBitrate = builder.getVideoMinBitrate();
                }
                if (videoBitrate != builder.getVideoBitrate() || videoMinBitrate != builder.getVideoMinBitrate() || videoMaxBitrate != builder.getVideoMaxBitrate()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Bitrate change,before:");
                    sb2.append(builder.getVideoMinBitrate());
                    sb2.append(',');
                    sb2.append(builder.getVideoBitrate());
                    sb2.append(',');
                    sb2.append(builder.getVideoMaxBitrate());
                    sb2.append(",after:");
                    sb2.append(videoMinBitrate);
                    sb2.append(',');
                    sb2.append(videoBitrate);
                    sb2.append(',');
                    sb2.append(videoMaxBitrate);
                    sb2.append(",StartScene:");
                    sb2.append(z);
                    ALogger.i("BroadcastStrategyHelper", StringBuilderCache.release(sb2));
                    interfaceC639450Ovs.m(videoBitrate, videoMinBitrate, videoMaxBitrate);
                    return;
                }
                return;
            }
            if (!this.LJ.isEmpty()) {
                String str4 = (String) ((LinkedHashMap) this.LJ).get("default_bitrate");
                if (str4 != null) {
                    videoBitrate2 = Integer.parseInt(str4);
                } else {
                    videoBitrate2 = builder.getVideoBitrate();
                }
                String str5 = (String) ((LinkedHashMap) this.LJ).get("max_bitrate");
                if (str5 != null) {
                    videoMaxBitrate2 = Integer.parseInt(str5);
                } else {
                    videoMaxBitrate2 = builder.getVideoMaxBitrate();
                }
                String str6 = (String) ((LinkedHashMap) this.LJ).get("min_bitrate");
                if (str6 != null) {
                    videoMinBitrate2 = Integer.parseInt(str6);
                } else {
                    videoMinBitrate2 = builder.getVideoMinBitrate();
                }
            }
            if (videoBitrate2 == builder.getVideoBitrate() && videoMinBitrate2 == builder.getVideoMinBitrate() && videoMaxBitrate2 == builder.getVideoMaxBitrate()) {
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Bitrate change,before:");
            sb3.append(builder.getVideoMinBitrate());
            sb3.append(',');
            sb3.append(builder.getVideoBitrate());
            sb3.append(',');
            sb3.append(builder.getVideoMaxBitrate());
            sb3.append(",after:");
            sb3.append(videoMinBitrate2);
            sb3.append(',');
            sb3.append(videoBitrate2);
            sb3.append(',');
            sb3.append(videoMaxBitrate2);
            sb3.append(",StartScene:");
            sb3.append(z);
            ALogger.i("BroadcastStrategyHelper", StringBuilderCache.release(sb3));
            interfaceC639450Ovs.m(videoBitrate2, videoMinBitrate2, videoMaxBitrate2);
        }
    }
}
