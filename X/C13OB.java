package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.simkit.api.IDimensionBitrateFilterConfig;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.MetaInfo;
import com.ss.android.ugc.playerkit.session.Session;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimAudioBitrate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.13OB, reason: invalid class name */
/* loaded from: classes36.dex */
public class C13OB implements InterfaceC20040213Mn {
    public static int LIZJ = -1;
    public static Integer LIZLLL;
    public static final ConcurrentHashMap<String, Float> LJ = new ConcurrentHashMap<>(50);
    public static final ConcurrentLinkedQueue<String> LJFF = new ConcurrentLinkedQueue<>();
    public static final Map<String, SimAudioBitrate> LJI = Collections.synchronizedMap(new WeakHashMap());
    public final C13OW LIZ = new Object() { // from class: X.13OW
    };
    public final C13N3 LIZIZ;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.13OW] */
    public C13OB() {
        IDimensionBitrateFilterConfig dimensionBitrateFilterConfig = C01VX.LIZ().getConfig().getDimensionBitrateFilterConfig();
        if (dimensionBitrateFilterConfig != null && dimensionBitrateFilterConfig.enable()) {
            this.LIZIZ = new C13N3();
        }
    }

    public static float LJIIIZ(SimVideoUrlModel simVideoUrlModel) {
        if (simVideoUrlModel != null && !TextUtils.isEmpty(simVideoUrlModel.getMeta())) {
            try {
                String strOptString = MetaInfo.from(simVideoUrlModel.getMeta()).getJson().optString("qprf", "1.0");
                if (!TextUtils.isEmpty(strOptString)) {
                    return Float.parseFloat(strOptString);
                }
                return 1.0f;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim2.im.bit.ori", "pavibit1fac1", "java/lang/Exception", ProfileManager.VERSION);
                return 1.0f;
            }
        }
        return 1.0f;
    }

    public static boolean LJII(C13NO c13no, C13NO c13no2) {
        if (c13no == c13no2) {
            return true;
        }
        if (c13no != null && c13no2 != null) {
            return TextUtils.equals(c13no.getUrlKey(), c13no2.getUrlKey());
        }
        return false;
    }

    public static boolean LIZ(SimBitRate simBitRate, int i) {
        if (simBitRate.getHdrType() == 1 || simBitRate.getHdrType() == 2 || simBitRate.getFps() > 30 || i >= 1080) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C13OG LJI(com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel r36, X.C13OM r37, boolean r38) {
        /*
            Method dump skipped, instructions count: 800
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13OB.LJI(com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel, X.13OM, boolean):X.13OG");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020 A[EDGE_INSN: B:71:0x0020->B:10:0x0020 BREAK  A[LOOP:0: B:6:0x000c->B:72:?], PHI: r6
      0x0020: PHI (r6v2 com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate) = 
      (r6v0 com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate)
      (r6v4 com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate)
     binds: [B:30:0x0082, B:71:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIIZZ(com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel r7, X.C13O1 r8, java.util.List r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13OB.LJIIIIZZ(com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel, X.13O1, java.util.List, boolean):void");
    }

    public static void LJIIJ(C13OG c13og, SimVideoUrlModel simVideoUrlModel, C13OM c13om, boolean z) {
        SimBitRate simBitRate;
        String str;
        if (simVideoUrlModel != null) {
            boolean z2 = false;
            int i = 1;
            if (simVideoUrlModel.getDashBitRate() != null && !simVideoUrlModel.getDashBitRate().isEmpty()) {
                if (!z) {
                    if (c13og.LIZ == null && simVideoUrlModel.getDashBitRate() != null) {
                        Iterator it = new ArrayList(simVideoUrlModel.getDashBitRate()).iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            SimBitRate simBitRate2 = (SimBitRate) it.next();
                            if (simBitRate2.getSimVideoExtra() != null && TextUtils.equals(simBitRate2.getSimVideoExtra().getVideoFileId(), c13og.LJI)) {
                                c13og.LIZ = simBitRate2;
                                break;
                            }
                        }
                    }
                    if (c13og.LIZIZ == null && simVideoUrlModel.getAudioBitrate() != null) {
                        Iterator it2 = new ArrayList(simVideoUrlModel.getAudioBitrate()).iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            SimAudioBitrate simAudioBitrate = (SimAudioBitrate) it2.next();
                            if (simAudioBitrate.getAudioMeta() != null && TextUtils.equals(simAudioBitrate.getAudioMeta().LJIILJJIL, c13og.LJII)) {
                                c13og.LIZIZ = simAudioBitrate;
                                break;
                            }
                        }
                    }
                } else if (c13og.LIZIZ == null) {
                    c13og.LIZIZ = C20050513Qm.LIZIZ(c13om, c13og.LIZ, simVideoUrlModel);
                } else {
                    z2 = true;
                }
                SimAudioBitrate simAudioBitrate2 = c13og.LIZIZ;
                if (simAudioBitrate2 != null) {
                    simVideoUrlModel.setHitDashAudioBitrate(simAudioBitrate2);
                    SessionManager sessionManager = SessionManager.LJJIIZ;
                    Session sessionLIZJ = sessionManager.LIZJ(simVideoUrlModel.getUri());
                    if (sessionLIZJ != null) {
                        sessionLIZJ.sourceId = simVideoUrlModel.getSourceId();
                        int bitRate = simAudioBitrate2.getBitRate();
                        sessionLIZJ.audioBitrate = bitRate;
                        if (bitRate <= 0) {
                            sessionLIZJ.audioBitrate = (int) (((simAudioBitrate2.getSize() * 8.0d) / simVideoUrlModel.getDuration()) * 1000.0d);
                        }
                    }
                    if (simVideoUrlModel.getSourceId() != null) {
                        String sourceId = simVideoUrlModel.getSourceId();
                        synchronized (sessionManager) {
                            if (!TextUtils.isEmpty(sourceId)) {
                                sessionManager.LJFF.put(sourceId, simAudioBitrate2);
                            }
                        }
                    }
                }
                if (z && c13og.LIZJ <= 0 && (simBitRate = c13og.LIZ) != null && simBitRate.getSimVideoExtra() != null) {
                    if (z2) {
                        String videoFileId = c13og.LIZ.getSimVideoExtra().getVideoFileId();
                        if (c13og.LIZIZ.getAudioMeta() != null) {
                            str = c13og.LIZIZ.getAudioMeta().LJIILJJIL;
                        } else {
                            str = null;
                        }
                        C13ON c13onLJ = c13om.LJ(videoFileId, str);
                        c13og.LIZJ = c13onLJ.LIZLLL;
                        c13og.LIZLLL = c13onLJ.LJ;
                        c13og.LJI = c13onLJ.LJFF;
                        c13og.LJII = c13onLJ.LJI;
                        c13og.LJIIIIZZ = Integer.valueOf(c13onLJ.LJII);
                        for (C13ON c13on : c13om.LIZLLL(simVideoUrlModel)) {
                            if (TextUtils.equals(c13on.LJFF, c13og.LIZ.getSimVideoExtra().getVideoFileId())) {
                                Boolean boolValueOf = Boolean.valueOf(TextUtils.equals(c13og.LJII, c13on.LJI));
                                SessionManager sessionManager2 = SessionManager.LJJIIZ;
                                String sourceId2 = simVideoUrlModel.getSourceId();
                                if (boolValueOf.booleanValue()) {
                                    i = 2;
                                }
                                sessionManager2.LJJIIZ(Integer.valueOf(i), sourceId2);
                                return;
                            }
                        }
                        return;
                    }
                    for (C13ON c13on2 : c13om.LIZLLL(simVideoUrlModel)) {
                        if (TextUtils.equals(c13on2.LJFF, c13og.LIZ.getSimVideoExtra().getVideoFileId())) {
                            c13og.LIZJ = c13on2.LIZLLL;
                            c13og.LIZLLL = c13on2.LJ;
                            c13og.LJI = c13on2.LJFF;
                            c13og.LJII = c13on2.LJI;
                            c13og.LJIIIIZZ = Integer.valueOf(c13on2.LJII);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0062, code lost:
    
        if (r8 == false) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long LJ(com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager r4, com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel r5, com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate r6, X.C13OM r7, boolean r8) {
        /*
            if (r5 != 0) goto L5
            r0 = -1
            return r0
        L5:
            com.ss.android.ugc.playerkit.cache.ICacheManager r1 = X.C20044713Og.LIZ()
            com.ss.android.ugc.playerkit.cache.ICacheManager$CacheMode r0 = com.ss.android.ugc.playerkit.cache.ICacheManager.CacheMode.FirstMemoryThenDisk
            X.13QJ r4 = r1.LIZLLL(r5, r0)
            if (r6 == 0) goto L60
            if (r8 == 0) goto L51
            com.ss.android.ugc.playerkit.simapicommon.model.SimUrlModel r0 = r6.getPlayAddr()
            if (r0 == 0) goto L60
            com.ss.android.ugc.playerkit.simapicommon.model.SimUrlModel r0 = r6.getPlayAddr()
            java.lang.String r0 = r0.getFileHash()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L60
            com.ss.android.ugc.playerkit.simapicommon.model.SimUrlModel r0 = r6.getPlayAddr()
            java.lang.String r0 = r0.getFileHash()
        L2f:
            com.ss.android.ugc.playerkit.simapicommon.model.SimAudioBitrate r3 = X.C20050513Qm.LIZIZ(r7, r6, r5)
            X.13QJ r0 = r4.LJ(r0)
            long r1 = r0.LIZIZ()
            if (r3 == 0) goto L50
            X.13RI r0 = r3.getAudioMeta()
            if (r0 == 0) goto L50
            X.13RI r0 = r3.getAudioMeta()
            java.lang.String r0 = r0.LJIILL
            X.13QJ r0 = r4.LJ(r0)
            r0.LIZIZ()
        L50:
            return r1
        L51:
            java.lang.String r0 = r6.getUrlKey()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L60
            java.lang.String r0 = r6.getUrlKey()
            goto L64
        L60:
            java.lang.String r0 = ""
            if (r8 != 0) goto L2f
        L64:
            X.13QJ r0 = r4.LJ(r0)
            long r0 = r0.LIZIZ()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13OB.LJ(com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager, com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel, com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate, X.13OM, boolean):long");
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x062b  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0637  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x063f  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x064d  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x065b  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0660  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x069e  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x06fa  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0717  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x03ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:390:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:391:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C13O1 LJFF(int r25, X.C13OM r26, com.ss.android.ugc.aweme.player.sdk.model.ManualResolution r27, final com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel r28, boolean r29, boolean r30) {
        /*
            Method dump skipped, instructions count: 1846
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13OB.LJFF(int, X.13OM, com.ss.android.ugc.aweme.player.sdk.model.ManualResolution, com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel, boolean, boolean):X.13O1");
    }

    public static Map LIZLLL(SimVideoUrlModel simVideoUrlModel, double d, InterfaceC20043313Ns interfaceC20043313Ns, int i, List list, C13OM c13om, boolean z) {
        PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
        int bitrateCurveAdjustMode = playerSettingCenter.getBitrateCurveAdjustMode();
        float fLJIIIZ = LJIIIZ(simVideoUrlModel);
        SessionManager sessionManager = SessionManager.LJJIIZ;
        String sourceId = simVideoUrlModel.getSourceId();
        sessionManager.getClass();
        if (!TextUtils.isEmpty(sourceId)) {
            sessionManager.LJJ.put(sourceId, Float.valueOf(fLJIIIZ));
        }
        C1757350vis c1757350vis = new C1757350vis();
        ((HashMap) c1757350vis.LIZ).put("internet_speed", Integer.valueOf((int) d));
        if (bitrateCurveAdjustMode == 1) {
            ((HashMap) c1757350vis.LIZ).put("bitrate_adjust_factor_speed", Float.valueOf(fLJIIIZ));
        } else if (bitrateCurveAdjustMode == 2) {
            ((HashMap) c1757350vis.LIZ).put("bitrate_adjust_factor_calc", Float.valueOf(fLJIIIZ));
        }
        HashMap map = (HashMap) c1757350vis.LIZ;
        map.put("source_id", simVideoUrlModel.getSourceId());
        map.put("bitrate_quality_config", Integer.valueOf(C13OX.LIZ));
        if (interfaceC20043313Ns != null) {
            map.put("KEY_AUTO_BITRATE_SET", interfaceC20043313Ns);
        } else {
            map.remove("KEY_AUTO_BITRATE_SET");
        }
        if (playerSettingCenter.getEnableNativeSelectSDK()) {
            map.put("select_type", Integer.valueOf(i));
            map.put("sim_bitrate_list", list);
            map.put("sim_video_url_model", simVideoUrlModel);
            map.put("dash_video_model", c13om);
            map.put("enable_sr_check", Integer.valueOf(z ? 1 : 0));
        }
        if (PlayerSettingCenter.isSimplifyFirstVideoSelect().booleanValue() && simVideoUrlModel.isColdBoot()) {
            map.put("KEY_DISABLE_DYNAMIC", Boolean.TRUE);
        }
        return map;
    }

    public static SimBitRate LIZJ(C13NO c13no, SimBitRate[] simBitRateArr, SimVideoUrlModel simVideoUrlModel, C13OM c13om, boolean z, int i, StringBuilder sb) {
        IVideoPreloadManager iVideoPreloadManagerLIZ;
        boolean z2;
        int dashBitrateCompareMode;
        long jLJIJI;
        boolean z3;
        if (simBitRateArr == null || simVideoUrlModel == null || (iVideoPreloadManagerLIZ = C13U1.LIZ()) == null) {
            return null;
        }
        if (sb != null) {
            z2 = true;
            sb.append("(");
            for (SimBitRate simBitRate : simBitRateArr) {
                sb.append(simBitRate.getGearName());
                sb.append("_");
                sb.append(simBitRate.getBitRate());
                sb.append("_");
                sb.append(LJ(iVideoPreloadManagerLIZ, simVideoUrlModel, simBitRate, c13om, z));
                sb.append("_");
                sb.append(simBitRate.getSize());
                sb.append("_");
            }
            sb.append(")");
        } else {
            z2 = false;
        }
        long jLJ = 0;
        SimAudioBitrate simAudioBitrateLIZIZ = null;
        for (SimBitRate simBitRate2 : simBitRateArr) {
            if (LJII(simBitRate2, c13no)) {
                jLJ = LJ(iVideoPreloadManagerLIZ, simVideoUrlModel, simBitRate2, c13om, z);
                simAudioBitrateLIZIZ = C20050513Qm.LIZIZ(c13om, simBitRate2, simVideoUrlModel);
            }
        }
        double bitrateSwitchThreshold = C01VX.LIZ().getConfig().getCommonConfig().getBitrateSwitchThreshold();
        if (z) {
            dashBitrateCompareMode = PlayerSettingCenter.getDashBitrateCompareMode();
            if (dashBitrateCompareMode == 2 && PlayerSettingCenter.getDashBitrateSwitchThreshold() > 0) {
                bitrateSwitchThreshold = PlayerSettingCenter.getDashBitrateSwitchThreshold();
            }
        } else {
            dashBitrateCompareMode = 0;
        }
        SimBitRate simBitRate3 = null;
        for (SimBitRate simBitRate4 : simBitRateArr) {
            if (!LJII(simBitRate4, c13no)) {
                long jLJ2 = LJ(iVideoPreloadManagerLIZ, simVideoUrlModel, simBitRate4, c13om, z);
                if (!z) {
                    jLJIJI = iVideoPreloadManagerLIZ.LJIJI(simBitRate4, false);
                } else {
                    SimAudioBitrate simAudioBitrateLIZIZ2 = C20050513Qm.LIZIZ(c13om, simBitRate4, simVideoUrlModel);
                    jLJIJI = iVideoPreloadManagerLIZ.LJIJI(simBitRate4, true);
                    if (simAudioBitrateLIZIZ2 != null && simAudioBitrateLIZIZ2.getAudioMeta() != null) {
                        jLJIJI += iVideoPreloadManagerLIZ.LJJIZ(simAudioBitrateLIZIZ2.getAudioMeta().LJIILL);
                    }
                    SimAudioBitrate simAudioBitrateLIZIZ3 = C20050513Qm.LIZIZ(c13om, simBitRate4, simVideoUrlModel);
                    if (simAudioBitrateLIZIZ == simAudioBitrateLIZIZ3 && simAudioBitrateLIZIZ3 != null && simAudioBitrateLIZIZ3.getAudioMeta() != null) {
                        jLJ2 -= iVideoPreloadManagerLIZ.LJJIJIIJI(simAudioBitrateLIZIZ3.getAudioMeta().LJIILL);
                        jLJIJI -= iVideoPreloadManagerLIZ.LJJIZ(simAudioBitrateLIZIZ3.getAudioMeta().LJIILL);
                    }
                }
                if (jLJ2 <= 0) {
                    continue;
                } else if (dashBitrateCompareMode != 0 && dashBitrateCompareMode != 2) {
                    if (dashBitrateCompareMode == 1 && jLJ2 > jLJ) {
                        if (z2) {
                            sb.append("3speed ");
                            sb.append(i);
                            sb.append(" ");
                        }
                        jLJ = jLJ2;
                        simBitRate3 = simBitRate4;
                    }
                } else {
                    double d = jLJIJI - jLJ2;
                    if (i > 0 && jLJIJI > 0 && simVideoUrlModel.getDuration() > 0.0d && d / i <= ((jLJ2 * bitrateSwitchThreshold) / jLJIJI) * (simVideoUrlModel.getDuration() / 1000.0d)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (simBitRate4.getBitRate() > c13no.getBitRate()) {
                        if (jLJ2 >= jLJIJI || z3) {
                            if (z2) {
                                sb.append(" 1speed ");
                                sb.append(i);
                                sb.append(" ");
                            }
                            return simBitRate4;
                        }
                    } else if (z3) {
                        if (z2) {
                            sb.append("2speed ");
                            sb.append(i);
                            sb.append(" ");
                            return simBitRate4;
                        }
                        return simBitRate4;
                    }
                }
            }
        }
        return simBitRate3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00e1, code lost:
    
        if (r5 == null) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x045b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.13OL] */
    /* JADX WARN: Type inference failed for: r0v190, types: [X.13OL] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C13O1 LIZIZ(com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel r35, java.util.List<com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate> r36, X.C13OM r37, X.C13OK r38, final int r39, boolean r40, boolean r41) {
        /*
            Method dump skipped, instructions count: 1374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13OB.LIZIZ(com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel, java.util.List, X.13OM, X.13OK, int, boolean, boolean):X.13O1");
    }
}
