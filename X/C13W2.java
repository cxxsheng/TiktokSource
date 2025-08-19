package X;

import Y.ACallableS33S1200000_40;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.player.sdk.util.LimitSizeLinkedHashMap;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.config.BusinessType;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SelectBitrateRecord;
import com.ss.android.ugc.playerkit.simapicommon.model.SimAudioBitrate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13W2, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13W2 {
    public static final LimitSizeLinkedHashMap<String, Long> LIZ = new LimitSizeLinkedHashMap<>(20);
    public static final LimitSizeLinkedHashMap<String, Integer> LIZIZ = new LimitSizeLinkedHashMap<>(20);
    public static final LimitSizeLinkedHashMap<String, Integer> LIZJ = new LimitSizeLinkedHashMap<>(20);
    public static final LimitSizeLinkedHashMap<String, Boolean> LIZLLL = new LimitSizeLinkedHashMap<>(20);
    public static final LimitSizeLinkedHashMap<String, Integer> LJ = new LimitSizeLinkedHashMap<>(20);

    public static boolean LJIIL() {
        return PlayerSettingCenter.INSTANCE.getShouldUsePlaySessionIdV2();
    }

    public static String LJI(String str) {
        return SessionManager.LJJIIZ.LJIIJJI(str);
    }

    public static BusinessType LIZ(InterfaceC1689710txm interfaceC1689710txm) {
        if (interfaceC1689710txm == null) {
            return BusinessType.DEFAULT;
        }
        return interfaceC1689710txm.businessType();
    }

    public static String LJ(ISimPlayer.IVideoInfoProvider iVideoInfoProvider) {
        if (iVideoInfoProvider != null) {
            return iVideoInfoProvider.getPlayerType().toString();
        }
        return "TT";
    }

    public static int LIZIZ(SimVideoUrlModel simVideoUrlModel) {
        if (simVideoUrlModel == null) {
            return 0;
        }
        if (simVideoUrlModel.hasDashBitrateAndSelectAsMp4() && simVideoUrlModel.getHitDashAudioBitrate() != null) {
            return simVideoUrlModel.getHitDashAudioBitrate().getBitRate();
        }
        if (simVideoUrlModel.getAudioBitrate() == null || simVideoUrlModel.getAudioBitrate().size() < 1) {
            return 0;
        }
        return simVideoUrlModel.getAudioBitrate().get(0).getBitRate();
    }

    public static int LIZLLL(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        SessionManager sessionManager = SessionManager.LJJIIZ;
        synchronized (sessionManager) {
            if (!TextUtils.isEmpty(str)) {
                SimBitRate simBitRate = sessionManager.LJIJI.get(str);
                if (simBitRate != null) {
                    return simBitRate.getQualityType();
                }
            }
            return -1;
        }
    }

    public static String LJFF(String str) {
        List<SelectBitrateRecord> list;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        SessionManager sessionManager = SessionManager.LJJIIZ;
        synchronized (sessionManager) {
            if (!TextUtils.isEmpty(str)) {
                list = sessionManager.LJIJ.get(str);
            } else {
                list = null;
            }
        }
        sessionManager.LJJIJL(str);
        if (list != null && !list.isEmpty()) {
            return GsonProtectorUtils.toJson(new Gson(), list);
        }
        return "";
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
    
        if (r0 != null) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LJIIIIZZ(com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel r4) {
        /*
            r3 = 0
            if (r4 != 0) goto L4
            return r3
        L4:
            boolean r0 = r4.hasDashBitrateAndSelectAsMp4()
            if (r0 == 0) goto L33
            com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate r0 = r4.getHitDashVideoBitrate()
        Le:
            if (r0 != 0) goto L2e
            java.util.List r0 = r4.getRawBitRate()
            if (r0 == 0) goto L38
            java.util.ArrayList r2 = new java.util.ArrayList
            java.util.List r0 = r4.getRawBitRate()
            r2.<init>(r0)
            int r1 = r2.size()
            r0 = 1
            if (r1 < r0) goto L38
            java.lang.Object r0 = r2.get(r3)
            X.13NO r0 = (X.C13NO) r0
            if (r0 == 0) goto L38
        L2e:
            int r0 = r0.getBitRate()
            return r0
        L33:
            X.13NO r0 = r4.getHitBitrate()
            goto Le
        L38:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13W2.LJIIIIZZ(com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel):int");
    }

    public static SimVideoUrlModel LJII(ISimPlayer.IVideoInfoProvider iVideoInfoProvider, String str) {
        if (iVideoInfoProvider == null) {
            return null;
        }
        return iVideoInfoProvider.LJJIFFI(str);
    }

    public static int LIZJ(ISimPlayer.IVideoInfoProvider iVideoInfoProvider, String str) {
        Integer numValueOf;
        SimVideoUrlModel simVideoUrlModelLJII = LJII(iVideoInfoProvider, str);
        if (simVideoUrlModelLJII == null) {
            return -1;
        }
        SimAudioBitrate hitDashAudioBitrate = simVideoUrlModelLJII.getHitDashAudioBitrate();
        if (hitDashAudioBitrate == null || (numValueOf = Integer.valueOf(hitDashAudioBitrate.getQualityType())) == null) {
            numValueOf = -1;
        }
        return numValueOf.intValue();
    }

    public static int LJIIIZ(ISimPlayer.IVideoInfoProvider iVideoInfoProvider, String str) {
        Integer numValueOf;
        Integer numValueOf2;
        SimVideoUrlModel simVideoUrlModelLJII = LJII(iVideoInfoProvider, str);
        Integer num = -1;
        if (simVideoUrlModelLJII == null) {
            return -1;
        }
        if (simVideoUrlModelLJII.hasDashBitrateAndSelectAsMp4()) {
            SimBitRate hitDashVideoBitrate = simVideoUrlModelLJII.getHitDashVideoBitrate();
            if (hitDashVideoBitrate != null && (numValueOf2 = Integer.valueOf(hitDashVideoBitrate.getQualityType())) != null) {
                num = numValueOf2;
            }
            return num.intValue();
        }
        if (!TextUtils.isEmpty(SessionManager.LJJIIZ.LJII(str))) {
            IPlayer.VideoInfo videoInfoLJIIIIZZ = iVideoInfoProvider.LJIIIIZZ(str);
            if (videoInfoLJIIIIZZ == null) {
                return -1;
            }
            return videoInfoLJIIIIZZ.LJII;
        }
        C13NO hitBitrate = simVideoUrlModelLJII.getHitBitrate();
        if (hitBitrate != null && (numValueOf = Integer.valueOf(hitBitrate.getQualityType())) != null) {
            num = numValueOf;
        }
        return num.intValue();
    }

    public static void LJIIJJI(final InterfaceC1689710txm interfaceC1689710txm, final C13Z9 c13z9, final ISimPlayer.IVideoInfoProvider iVideoInfoProvider, final MediaError mediaError, final String str, final PlayerEvent playerEvent, final HashMap<String, Object> map) {
        boolean z;
        final Long l = LIZ.get(str);
        final BusinessType businessTypeLIZ = LIZ(interfaceC1689710txm);
        final SimVideoUrlModel simVideoUrlModelLJII = LJII(iVideoInfoProvider, str);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        LimitSizeLinkedHashMap<String, Integer> limitSizeLinkedHashMap = LJ;
        Integer num = limitSizeLinkedHashMap.get(str);
        if (num != null) {
            if (num.intValue() >= 2 && num.intValue() != 3) {
                limitSizeLinkedHashMap.put(str, 4);
            } else if (num.intValue() == 1) {
                limitSizeLinkedHashMap.put(str, 3);
            }
        }
        Callable<C20074413Zr> callable = new Callable() { // from class: X.13ZP
            /* JADX WARN: Removed duplicated region for block: B:19:0x00c0  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x00ca  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x00d5 A[ADDED_TO_REGION] */
            /* JADX WARN: Removed duplicated region for block: B:29:0x00e2  */
            /* JADX WARN: Removed duplicated region for block: B:32:0x00f0  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x00fe  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x011e  */
            /* JADX WARN: Removed duplicated region for block: B:42:0x012c  */
            /* JADX WARN: Removed duplicated region for block: B:45:0x014d  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x0161 A[LOOP:0: B:48:0x015b->B:50:0x0161, LOOP_END] */
            /* JADX WARN: Removed duplicated region for block: B:52:0x0172  */
            /* JADX WARN: Removed duplicated region for block: B:53:0x0183  */
            /* JADX WARN: Removed duplicated region for block: B:54:0x0187  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x018a  */
            /* JADX WARN: Removed duplicated region for block: B:56:0x018d  */
            /* JADX WARN: Removed duplicated region for block: B:61:0x019e  */
            /* JADX WARN: Removed duplicated region for block: B:63:0x01a4  */
            /* JADX WARN: Removed duplicated region for block: B:70:0x01dc  */
            /* JADX WARN: Removed duplicated region for block: B:73:0x01e5  */
            /* JADX WARN: Removed duplicated region for block: B:75:0x01eb  */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object call() {
                /*
                    Method dump skipped, instructions count: 496
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C13ZP.call():java.lang.Object");
            }
        };
        ACallableS33S1200000_40 aCallableS33S1200000_40 = new ACallableS33S1200000_40(iVideoInfoProvider, str, businessTypeLIZ, interfaceC1689710txm, 5);
        if (interfaceC1689710txm != null && interfaceC1689710txm.LJIJJ()) {
            z = true;
        } else {
            z = false;
        }
        C13UG.LIZ().reportPlayFailed(str, callable, map, aCallableS33S1200000_40, z);
    }

    public static void LJIIJ(final InterfaceC1689710txm interfaceC1689710txm, final C13Z9 c13z9, final ISimPlayer.IVideoInfoProvider iVideoInfoProvider, final String str, boolean z, final PlayerEvent playerEvent, final boolean z2, final HashMap<String, Object> map) {
        final Long l = LIZ.get(str);
        final BusinessType businessTypeLIZ = LIZ(interfaceC1689710txm);
        final SimVideoUrlModel simVideoUrlModelLJII = LJII(iVideoInfoProvider, str);
        LimitSizeLinkedHashMap<String, Integer> limitSizeLinkedHashMap = LJ;
        Integer num = limitSizeLinkedHashMap.get(str);
        if (num != null && z2) {
            if (z) {
                if (num.intValue() >= 2 && num.intValue() != 3) {
                    limitSizeLinkedHashMap.put(str, 5);
                }
            } else if (num.intValue() == 5) {
                limitSizeLinkedHashMap.put(str, 2);
            }
        }
        C13UG.LIZ().reportVideoBuffering(str, z2, z, new Callable() { // from class: X.13Zh
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r12v0 */
            /* JADX WARN: Type inference failed for: r12v1, types: [int] */
            /* JADX WARN: Type inference failed for: r12v4 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ?? IsCache;
                int iLJIL;
                String strRelease;
                C13Z9 c13z92 = c13z9;
                SimVideoUrlModel simVideoUrlModel = simVideoUrlModelLJII;
                boolean z3 = z2;
                ISimPlayer.IVideoInfoProvider iVideoInfoProvider2 = iVideoInfoProvider;
                BusinessType type = businessTypeLIZ;
                String str2 = str;
                Long l2 = l;
                PlayerEvent playerEvent2 = playerEvent;
                InterfaceC1689710txm interfaceC1689710txm2 = interfaceC1689710txm;
                HashMap map2 = map;
                int iLIZLLL = 0;
                if (c13z92 != null) {
                    IsCache = c13z92.isCache(simVideoUrlModel);
                } else {
                    IsCache = 0;
                }
                C20089713cK c20089713cK = new C20089713cK();
                c20089713cK.LIZ.LJII = z3;
                int i = -1;
                if (iVideoInfoProvider2 != null) {
                    iLJIL = iVideoInfoProvider2.LJIL();
                } else {
                    iLJIL = -1;
                }
                C20074313Zq c20074313Zq = c20089713cK.LIZ;
                c20074313Zq.LJI = iLJIL;
                c20074313Zq.LIZ = IsCache;
                Intrinsics.checkNotNullParameter(type, "type");
                c20089713cK.LIZ.getClass();
                c20089713cK.LIZ.LIZIZ = iVideoInfoProvider2.LJJIIJ(str2);
                c20089713cK.LIZ.LJIIIZ = C13W2.LJ(iVideoInfoProvider2);
                c20089713cK.LIZ.LIZJ = iVideoInfoProvider2.getCurrentPosition(str2);
                if (c13z92 != null) {
                    iLIZLLL = c13z92.LIZLLL();
                }
                c20089713cK.LIZ.LJ = iLIZLLL;
                if (C13W2.LJIIL()) {
                    strRelease = C13W2.LJI(str2);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(l2);
                    sb.append("");
                    strRelease = StringBuilderCache.release(sb);
                }
                C20074313Zq c20074313Zq2 = c20089713cK.LIZ;
                c20074313Zq2.LJIIIIZZ = strRelease;
                if (BusinessType.T_FEED == type) {
                    if (playerEvent2 != null) {
                        i = playerEvent2.LJIIIZ;
                    }
                    c20074313Zq2.LIZ(Integer.valueOf(i), "url_type");
                }
                if (interfaceC1689710txm2 != null) {
                    c20074313Zq2.LIZ(interfaceC1689710txm2.LJJIJIIJI(), "play_type");
                    c20074313Zq2.LIZIZ(interfaceC1689710txm2.onReportVideoBuffering(str2, z3));
                }
                c20074313Zq2.LIZIZ(map2);
                Map map3 = (Map) iVideoInfoProvider2.LJJIJIIJIL(str2, C13QV.e);
                if (map3 != null && !map3.isEmpty()) {
                    for (String str3 : map3.keySet()) {
                        c20074313Zq2.LIZ(map3.get(str3), str3);
                    }
                }
                if (PlayerSettingCenter.isJingXuanEnableManualSelect() || PlayerSettingCenter.isManualSelectReportSwitch()) {
                    c20074313Zq2.LIZ(Integer.valueOf(ManualResolution.toEventInt(SessionManager.LJJIIZ.LJJIIJZLJL)), "clarity_now");
                }
                return c20074313Zq2;
            }
        });
    }
}
