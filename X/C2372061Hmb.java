package X;

import android.content.Context;
import android.os.Build;
import android.ss.com.vboost.CapabilityType;
import android.ss.com.vboost.CoreCluster;
import android.ss.com.vboost.FrequencyLevel;
import android.ss.com.vboost.g.b;
import android.ss.com.vboost.i.g;
import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.samsung.sdk.sperf.CustomParams;
import com.samsung.sdk.sperf.PerformanceManager;
import com.samsung.sdk.sperf.SPerf;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.1Hmb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2372061Hmb extends C2372121Hmh implements InterfaceC2372141Hmj {
    public final PerformanceManager LIZJ;
    public C2371541Hll LIZLLL;

    @Override // X.InterfaceC2372141Hmj
    public final Object LIZIZ(C2372091Hme c2372091Hme) {
        int iStart;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("restore ability ");
        sb.append(c2372091Hme.LIZ.toString());
        StringBuilderCache.release(sb);
        C2371831HmE.LIZ("l");
        if (this.LIZJ == null) {
            return null;
        }
        int i = C2405421IzJ.LIZ[c2372091Hme.LIZ.ordinal()];
        if (i != 10) {
            switch (i) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    iStart = this.LIZJ.stop();
                    break;
                default:
                    return 0;
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("reset tid:");
            sb2.append(c2372091Hme.LJII);
            sb2.append(" core bind");
            StringBuilderCache.release(sb2);
            C2371831HmE.LIZ("l");
            CustomParams customParams = new CustomParams();
            customParams.add(8, 0, 99999999);
            iStart = this.LIZJ.start(customParams);
        }
        return Integer.valueOf(iStart);
    }

    public final int LIZJ(int i) {
        if (i < 0 || i > 2) {
            C2371831HmE.LIZIZ("l");
            return -1;
        }
        PerformanceManager performanceManager = this.LIZJ;
        if (performanceManager == null) {
            return -1;
        }
        return performanceManager.start(i != 0 ? i != 1 ? 256 : 128 : 64, 6000);
    }

    public final boolean LIZLLL(CapabilityType capabilityType) {
        C2371541Hll c2371541Hll = this.LIZLLL;
        return c2371541Hll != null && c2371541Hll.LIZ().contains(capabilityType);
    }

    public C2372061Hmb(Context context) {
        if (Build.VERSION.SDK_INT >= 29 && SPerf.initialize(context)) {
            PerformanceManager performanceManager = PerformanceManager.getInstance();
            this.LIZJ = performanceManager;
            if (performanceManager != null) {
                HashSet hashSet = new HashSet();
                hashSet.add(CapabilityType.PRESET_SCENE);
                hashSet.add(CapabilityType.CPU_FREQ_MIN);
                hashSet.add(CapabilityType.CPU_FREQ_MAX);
                hashSet.add(CapabilityType.CPU_CORE_MIN);
                hashSet.add(CapabilityType.CPU_CORE_MAX);
                hashSet.add(CapabilityType.GPU_FREQ_MIN);
                hashSet.add(CapabilityType.GPU_FREQ_MAX);
                hashSet.add(CapabilityType.BUS_FREQ_MIN);
                hashSet.add(CapabilityType.BUS_FREQ_MAX);
                hashSet.add(CapabilityType.TASK_PRIORITY);
                hashSet.add(CapabilityType.CPU_AFFINITY);
                hashSet.add(CapabilityType.IDLE_STATE);
                C2372121Hmh.LIZ.addAll(hashSet);
                C2371541Hll c2371541Hll = new C2371541Hll();
                this.LIZLLL = c2371541Hll;
                c2371541Hll.LJ(hashSet);
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    CapabilityType capabilityType = (CapabilityType) it.next();
                    switch (C2405421IzJ.LIZ[capabilityType.ordinal()]) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            C2371551Hlm c2371551Hlm = new C2371551Hlm(true, 5, 1000);
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(c2371551Hlm);
                            this.LIZLLL.LIZIZ(capabilityType, arrayList);
                            break;
                        case 7:
                        case 8:
                        case 11:
                        case 12:
                            break;
                        case 9:
                            this.LIZLLL.LIZJ(new C2371561Hln(0, 5));
                            break;
                        case 10:
                            C2371541Hll c2371541Hll2 = this.LIZLLL;
                            b bVar = b.BIND_CLUSTER;
                            c2371541Hll2.getClass();
                            String string = Integer.toString(bVar.ordinal());
                            c2371541Hll2.LIZ.remove("cpu_core_limit_by");
                            c2371541Hll2.LIZ.put("cpu_core_limit_by", string);
                            break;
                        default:
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("SsCapabilityProvider not support this capability ");
                            sb.append(capabilityType);
                            StringBuilderCache.release(sb);
                            C2371831HmE.LIZIZ("l");
                            break;
                    }
                }
                HashMap map = new HashMap();
                FrequencyLevel frequencyLevel = FrequencyLevel.LEVEL_9;
                g gVar = g.PLATFORM;
                map.put(frequencyLevel, new C2372101Hmf(0, UserPublishActiveness.INVALID_VALUE, gVar, frequencyLevel));
                FrequencyLevel frequencyLevel2 = FrequencyLevel.LEVEL_8;
                map.put(frequencyLevel2, new C2372101Hmf(0, UserPublishActiveness.INVALID_VALUE, gVar, frequencyLevel2));
                FrequencyLevel frequencyLevel3 = FrequencyLevel.LEVEL_7;
                g gVar2 = g.VENDOR;
                map.put(frequencyLevel3, new C2372101Hmf(3, 1000, gVar2, frequencyLevel2));
                FrequencyLevel frequencyLevel4 = FrequencyLevel.LEVEL_6;
                map.put(frequencyLevel4, new C2372101Hmf(3, 1000, gVar2, frequencyLevel2));
                FrequencyLevel frequencyLevel5 = FrequencyLevel.LEVEL_5;
                map.put(frequencyLevel5, new C2372101Hmf(2, 1000, gVar2, frequencyLevel5));
                FrequencyLevel frequencyLevel6 = FrequencyLevel.LEVEL_4;
                map.put(frequencyLevel6, new C2372101Hmf(2, 1000, gVar2, frequencyLevel6));
                FrequencyLevel frequencyLevel7 = FrequencyLevel.LEVEL_3;
                map.put(frequencyLevel7, new C2372101Hmf(1, 1000, gVar2, frequencyLevel7));
                FrequencyLevel frequencyLevel8 = FrequencyLevel.LEVEL_2;
                map.put(frequencyLevel8, new C2372101Hmf(1, 1000, gVar2, frequencyLevel8));
                FrequencyLevel frequencyLevel9 = FrequencyLevel.LEVEL_1;
                map.put(frequencyLevel9, new C2372101Hmf(0, 1000, gVar2, frequencyLevel9));
                FrequencyLevel frequencyLevel10 = FrequencyLevel.LEVEL_0;
                map.put(frequencyLevel10, new C2372101Hmf(0, 1000, gVar2, frequencyLevel10));
                C1785260wRt c1785260wRt = C1785270wRu.LIZ;
                c1785260wRt.LIZIZ(gVar2, CapabilityType.CPU_FREQ_MIN, map);
                c1785260wRt.LIZIZ(gVar2, CapabilityType.CPU_FREQ_MAX, map);
                HashMap map2 = new HashMap();
                map2.put(frequencyLevel, new C2372101Hmf(0, UserPublishActiveness.INVALID_VALUE, gVar, frequencyLevel));
                map2.put(frequencyLevel2, new C2372101Hmf(0, UserPublishActiveness.INVALID_VALUE, gVar, frequencyLevel2));
                map2.put(frequencyLevel3, new C2372101Hmf(3, 1000, gVar2, frequencyLevel2));
                map2.put(frequencyLevel4, new C2372101Hmf(3, 1000, gVar2, frequencyLevel2));
                map2.put(frequencyLevel5, new C2372101Hmf(2, 1000, gVar2, frequencyLevel5));
                map2.put(frequencyLevel6, new C2372101Hmf(2, 1000, gVar2, frequencyLevel6));
                map2.put(frequencyLevel7, new C2372101Hmf(1, 1000, gVar2, frequencyLevel7));
                map2.put(frequencyLevel8, new C2372101Hmf(1, 1000, gVar2, frequencyLevel8));
                map2.put(frequencyLevel9, new C2372101Hmf(0, 1000, gVar2, frequencyLevel9));
                map2.put(frequencyLevel10, new C2372101Hmf(0, 1000, gVar2, frequencyLevel10));
                c1785260wRt.LIZIZ(gVar2, CapabilityType.GPU_FREQ_MIN, map2);
                c1785260wRt.LIZIZ(gVar2, CapabilityType.GPU_FREQ_MAX, map2);
                HashMap map3 = new HashMap();
                map3.put(frequencyLevel, new C2372101Hmf(3, 1000, gVar2, frequencyLevel));
                map3.put(frequencyLevel2, new C2372101Hmf(3, 1000, gVar2, frequencyLevel2));
                map3.put(frequencyLevel3, new C2372101Hmf(2, 1000, gVar2, frequencyLevel3));
                map3.put(frequencyLevel4, new C2372101Hmf(2, 1000, gVar2, frequencyLevel4));
                map3.put(frequencyLevel5, new C2372101Hmf(2, 1000, gVar2, frequencyLevel5));
                map3.put(frequencyLevel6, new C2372101Hmf(1, 1000, gVar2, frequencyLevel6));
                map3.put(frequencyLevel7, new C2372101Hmf(1, 1000, gVar2, frequencyLevel7));
                map3.put(frequencyLevel8, new C2372101Hmf(1, 1000, gVar2, frequencyLevel8));
                map3.put(frequencyLevel9, new C2372101Hmf(0, 1000, gVar2, frequencyLevel9));
                map3.put(frequencyLevel10, new C2372101Hmf(0, 1000, gVar2, frequencyLevel10));
                c1785260wRt.LIZIZ(gVar2, CapabilityType.BUS_FREQ_MIN, map3);
                c1785260wRt.LIZIZ(gVar2, CapabilityType.BUS_FREQ_MAX, map3);
                HashMap map4 = new HashMap();
                map4.put(frequencyLevel, new C2372101Hmf(4, 99999999, gVar2, frequencyLevel));
                map4.put(frequencyLevel2, new C2372101Hmf(4, 99999999, gVar2, frequencyLevel2));
                map4.put(frequencyLevel3, new C2372101Hmf(3, 99999999, gVar2, frequencyLevel3));
                map4.put(frequencyLevel4, new C2372101Hmf(3, 99999999, gVar2, frequencyLevel4));
                map4.put(frequencyLevel5, new C2372101Hmf(2, 99999999, gVar2, frequencyLevel5));
                map4.put(frequencyLevel6, new C2372101Hmf(2, 99999999, gVar2, frequencyLevel6));
                map4.put(frequencyLevel7, new C2372101Hmf(1, 99999999, gVar2, frequencyLevel7));
                map4.put(frequencyLevel8, new C2372101Hmf(1, 99999999, gVar2, frequencyLevel8));
                map4.put(frequencyLevel9, new C2372101Hmf(0, 99999999, gVar2, frequencyLevel9));
                map4.put(frequencyLevel10, new C2372101Hmf(0, 99999999, gVar2, frequencyLevel10));
                c1785260wRt.LIZIZ(gVar2, CapabilityType.TASK_PRIORITY, map4);
                C2372121Hmh.LIZIZ = true;
                C2371831HmE.LIZJ("l");
            }
        }
    }

    @Override // X.InterfaceC2372141Hmj
    public final Object LIZ(C2372091Hme c2372091Hme) {
        if (this.LIZJ == null) {
            return null;
        }
        switch (C2405421IzJ.LIZ[c2372091Hme.LIZ.ordinal()]) {
            case 1:
                CustomParams customParams = new CustomParams();
                customParams.add(1, c2372091Hme.LIZJ, (int) c2372091Hme.LJFF);
                return Integer.valueOf(this.LIZJ.start(customParams));
            case 2:
                CustomParams customParams2 = new CustomParams();
                customParams2.add(3, c2372091Hme.LIZJ, (int) c2372091Hme.LJFF);
                return Integer.valueOf(this.LIZJ.start(customParams2));
            case 3:
                CustomParams customParams3 = new CustomParams();
                customParams3.add(5, c2372091Hme.LIZJ, (int) c2372091Hme.LJFF);
                return Integer.valueOf(this.LIZJ.start(customParams3));
            case 4:
                CustomParams customParams4 = new CustomParams();
                customParams4.add(0, c2372091Hme.LIZJ, (int) c2372091Hme.LJFF);
                return Integer.valueOf(this.LIZJ.start(customParams4));
            case 5:
                CustomParams customParams5 = new CustomParams();
                customParams5.add(2, c2372091Hme.LIZJ, (int) c2372091Hme.LJFF);
                return Integer.valueOf(this.LIZJ.start(customParams5));
            case 6:
                CustomParams customParams6 = new CustomParams();
                customParams6.add(4, c2372091Hme.LIZJ, (int) c2372091Hme.LJFF);
                return Integer.valueOf(this.LIZJ.start(customParams6));
            case 7:
                CustomParams customParams7 = new CustomParams();
                customParams7.add(7, c2372091Hme.LIZJ, (int) c2372091Hme.LJFF);
                return Integer.valueOf(this.LIZJ.start(customParams7));
            case 8:
                CustomParams customParams8 = new CustomParams();
                customParams8.add(6, c2372091Hme.LIZJ, (int) c2372091Hme.LJFF);
                return Integer.valueOf(this.LIZJ.start(customParams8));
            case 9:
                if (c2372091Hme.LIZJ > 5) {
                    c2372091Hme.LIZJ = 5;
                }
                if (c2372091Hme.LIZJ < 0) {
                    c2372091Hme.LIZJ = 0;
                }
                CustomParams customParams9 = new CustomParams();
                customParams9.add(9, c2372091Hme.LIZJ, 99999999);
                return Integer.valueOf(this.LIZJ.start(customParams9));
            case 10:
                CoreCluster coreCluster = c2372091Hme.LJI;
                if (coreCluster != CoreCluster.GOLD && coreCluster != CoreCluster.SUPER) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("bind tid:");
                    sb.append(c2372091Hme.LJII);
                    sb.append(" to little core");
                    StringBuilderCache.release(sb);
                    C2371831HmE.LIZ("l");
                    CustomParams customParams10 = new CustomParams();
                    customParams10.add(8, 2, 99999999);
                    return Integer.valueOf(this.LIZJ.start(customParams10));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("bind tid:");
                sb2.append(c2372091Hme.LJII);
                sb2.append(" to big core");
                StringBuilderCache.release(sb2);
                C2371831HmE.LIZ("l");
                CustomParams customParams11 = new CustomParams();
                customParams11.add(8, 1, 99999999);
                return Integer.valueOf(this.LIZJ.start(customParams11));
            case 11:
                C2372151Hmk c2372151Hmk = c2372091Hme.LIZLLL;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("SamSung provider process scene ");
                sb3.append(c2372151Hmk.LIZ.getDesc());
                StringBuilderCache.release(sb3);
                C2371831HmE.LIZJ("l");
                switch (C2405421IzJ.LIZIZ[c2372151Hmk.LIZ.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                    case 16:
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case MotionEventCompat.AXIS_GAS /* 22 */:
                    case MotionEventCompat.AXIS_BRAKE /* 23 */:
                    case 24:
                    case MotionEventCompat.AXIS_TILT /* 25 */:
                    case 26:
                    case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                    case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                    case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                    case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                    case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                    case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                    case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                    case 40:
                    case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                    case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                    case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                    case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                    case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                    case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                    case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                    case 48:
                    case 49:
                    case 50:
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                        LIZJ(0);
                        LIZJ(1);
                        LIZJ(2);
                        break;
                    default:
                        C2371831HmE.LJ("l");
                        break;
                }
                return 1;
            case 12:
                CustomParams customParams12 = new CustomParams();
                customParams12.add(10, c2372091Hme.LIZJ, (int) c2372091Hme.LJFF);
                return Integer.valueOf(this.LIZJ.start(customParams12));
            default:
                C2371831HmE.LJ("l");
                return 0;
        }
    }
}
