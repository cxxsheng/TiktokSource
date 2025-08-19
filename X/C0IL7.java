package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.ttvideoengine.EngineGlobalConfig;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.configcenter.ConfigItem;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.vivo.push.BuildConfig;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0IL7, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IL7 implements InterfaceC468900IKf {
    public static final Map<Integer, Object> LJ;
    public final boolean LIZIZ;
    public final Map<Integer, ConfigItem> LIZJ;
    public final C469250ILo LIZLLL = new C469250ILo();

    @Override // X.InterfaceC468900IKf
    public final Map<Integer, ConfigItem> LIZIZ() {
        return this.LIZJ;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0e19  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0e19 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01f8  */
    @Override // X.InterfaceC468900IKf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.ttvideoengine.configcenter.ConfigItem setIntOption(int r13, int r14) {
        /*
            Method dump skipped, instructions count: 4910
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0IL7.setIntOption(int, int):com.ss.ttvideoengine.configcenter.ConfigItem");
    }

    @Override // X.InterfaceC468900IKf
    public final void reset() {
        this.LIZJ.clear();
    }

    static {
        HashMap map = new HashMap();
        LJ = map;
        map.put(963, 1);
        map.put(5, 3);
        map.put(11, 30);
        map.put(12, 5000000);
        map.put(612, 1);
        map.put(85, -1);
        map.put(28, 30);
        map.put(100, 1);
        map.put(Integer.valueOf(BalanceExecutionNormalLow.ID), Integer.valueOf(EngineGlobalConfig.getInstance().LIZ ? 1 : 0));
        map.put(110, -1);
        map.put(310, -1);
        map.put(675, -1);
        map.put(956, -1);
        map.put(1406, -1);
        map.put(183, 1);
        map.put(184, 1);
        map.put(201, Integer.valueOf(LivePhotoEditExperiments.DEFAULT));
        map.put(202, 5000);
        map.put(851, 10);
        map.put(852, 300);
        map.put(853, 3);
        map.put(862, 10);
        map.put(863, 300);
        map.put(864, 3);
        map.put(950, Integer.valueOf(LivePhotoEditExperiments.DEFAULT));
        map.put(207, 2);
        map.put(208, 1);
        map.put(215, 1);
        map.put(414, 3);
        map.put(37, 1);
        map.put(417, 1);
        map.put(498, 1);
        map.put(422, 1048576);
        map.put(423, 409600);
        map.put(474, 5000);
        map.put(475, 10000);
        map.put(424, 2);
        map.put(427, 1);
        map.put(430, -1);
        map.put(476, 2);
        map.put(Integer.valueOf(LivePhotoEditExperiments.DEFAULT), Integer.valueOf(LivePhotoEditExperiments.DEFAULT));
        map.put(Integer.valueOf(BuildConfig.VERSION_CODE), 1);
        map.put(574, 4);
        map.put(506, 2);
        Resolution resolution = Resolution.Undefine;
        map.put(502, Integer.valueOf(resolution.getIndex()));
        map.put(544, Integer.valueOf(resolution.getIndex()));
        Resolution resolution2 = Resolution.SuperHigh;
        map.put(536, Integer.valueOf(resolution2.getIndex()));
        map.put(537, Integer.valueOf(resolution2.getIndex()));
        map.put(334, -1);
        map.put(335, -1);
        map.put(341, -1);
        map.put(342, -1);
        map.put(487, -1);
        map.put(489, 2);
        map.put(491, 1000);
        map.put(492, 1);
        map.put(495, 1);
        map.put(496, 1);
        map.put(568, -1);
        map.put(517, -3);
        map.put(607, 5000000);
        map.put(610, 1);
        map.put(657, 300);
        map.put(558, 1);
        map.put(670, 1);
        map.put(255, 3);
        map.put(700, -1);
        map.put(572, 1);
        map.put(721, 1);
        map.put(578, 1);
        map.put(742, 1);
        map.put(801, -1);
        map.put(803, -1);
        map.put(744, -1);
        map.put(1219, 60);
        map.put(325, Float.valueOf(0.25f));
        map.put(326, Float.valueOf(-18.0f));
        map.put(327, Float.valueOf(8.0f));
        map.put(328, Float.valueOf(0.007f));
        map.put(348, Float.valueOf(200.0f));
        map.put(349, Float.valueOf(3.0f));
        map.put(359, Float.valueOf(50.0f));
        map.put(526, Float.valueOf(0.9f));
        map.put(527, Float.valueOf(9.0f));
        map.put(528, Float.valueOf(2.0f));
        map.put(529, Float.valueOf(1.0f));
        map.put(531, "");
        map.put(355, "");
        map.put(532, "");
        map.put(546, "");
        map.put(547, "");
        map.put(1000, "h264");
        map.put(4024, 4);
        map.put(571, 1);
    }

    @Override // X.InterfaceC468900IKf
    public final boolean LIZJ(int i) {
        return this.LIZJ.containsKey(Integer.valueOf(i));
    }

    @Override // X.InterfaceC468900IKf
    public final void remove(int i) {
        this.LIZJ.remove(Integer.valueOf(i));
    }

    public final Object LIZLLL(int i) {
        try {
            if (this.LIZJ.containsKey(Integer.valueOf(i))) {
                return this.LIZJ.get(Integer.valueOf(i)).LIZIZ;
            }
            return ((HashMap) LJ).get(Integer.valueOf(i));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.con24.eng5", "gconitvaordef", "java/lang/Exception", ProfileManager.VERSION);
            TTVideoEngineLog.e("EngineConfig", e.getMessage());
            return null;
        }
    }

    @Override // X.InterfaceC468900IKf
    public final String getStringOption(int i) {
        Object objLIZLLL = LIZLLL(i);
        if (objLIZLLL == null) {
            return "";
        }
        try {
            return (String) objLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.con24.eng5", "gstropt2", "java/lang/Exception", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.e("EngineConfig", "key: " + i + ", " + e.getMessage());
                return null;
            }
            return null;
        }
    }

    @Override // X.InterfaceC468900IKf
    public final float getFloatOption(int i) {
        Object objLIZLLL = LIZLLL(i);
        float fFloatValue = 0.0f;
        if (objLIZLLL == null) {
            return 0.0f;
        }
        try {
            fFloatValue = ((Float) objLIZLLL).floatValue();
            return fFloatValue;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.con24.eng5", "gflopt2", "java/lang/Exception", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.e("EngineConfig", "key: " + i + ", " + e.getMessage());
            }
            return fFloatValue;
        }
    }

    @Override // X.InterfaceC468900IKf
    public final int getIntOption(int i) {
        Object objLIZLLL = LIZLLL(i);
        int iIntValue = 0;
        if (objLIZLLL == null) {
            return 0;
        }
        try {
            iIntValue = ((Integer) objLIZLLL).intValue();
            return iIntValue;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.con24.eng5", "gint3opt2", "java/lang/Exception", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.e("EngineConfig", "key: " + i + ", " + e.getMessage());
            }
            return iIntValue;
        }
    }

    @Override // X.InterfaceC468900IKf
    public final long getLongOption(int i) {
        Object objLIZLLL = LIZLLL(i);
        long jLongValue = 0;
        if (objLIZLLL == null) {
            return 0L;
        }
        try {
            jLongValue = ((Long) objLIZLLL).longValue();
            return jLongValue;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.con24.eng5", "glonopt2", "java/lang/Exception", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.e("EngineConfig", "key: " + i + ", " + e.getMessage());
            }
            return jLongValue;
        }
    }

    public C0IL7(boolean z, Map<Integer, ConfigItem> map) {
        this.LIZIZ = z;
        this.LIZJ = map;
    }

    @Override // X.InterfaceC468900IKf
    public final ConfigItem setLongOption(int i, long j) {
        C0ILT c0ilt = null;
        if (this.LIZIZ && j == getLongOption(i)) {
            TTVideoEngineLog.i("EngineConfig", "option value not changed");
            return null;
        }
        this.LIZLLL.getClass();
        if (C469250ILo.LIZ(i)) {
            c0ilt = new C0ILT(i, 2, Long.valueOf(j));
        } else {
            if (i != 709) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unknown option key: ");
                sb.append(i);
                sb.append(", value: ");
                sb.append(j);
                TTVideoEngineLog.w("ConfigItemFactory", StringBuilderCache.release(sb));
            } else {
                c0ilt = new C0ILT(668, 2, Long.valueOf(j));
            }
            if (c0ilt != null) {
            }
            return c0ilt;
        }
        this.LIZJ.put(Integer.valueOf(i), c0ilt);
        return c0ilt;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008d A[FALL_THROUGH] */
    @Override // X.InterfaceC468900IKf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.ttvideoengine.configcenter.ConfigItem setStringOption(int r5, java.lang.String r6) {
        /*
            r4 = this;
            boolean r0 = r4.LIZIZ
            r2 = 0
            if (r0 == 0) goto L17
            java.lang.String r0 = r4.getStringOption(r5)
            boolean r0 = java.util.Objects.equals(r6, r0)
            if (r0 == 0) goto L17
            java.lang.String r1 = "EngineConfig"
            java.lang.String r0 = "option value not changed"
            com.ss.ttvideoengine.utils.TTVideoEngineLog.i(r1, r0)
            return r2
        L17:
            X.0ILo r0 = r4.LIZLLL
            r0.getClass()
            boolean r0 = X.C469250ILo.LIZ(r5)
            r3 = 4
            if (r0 == 0) goto L32
            X.0ILT r2 = new X.0ILT
            r2.<init>(r5, r3, r6)
        L28:
            java.util.Map<java.lang.Integer, com.ss.ttvideoengine.configcenter.ConfigItem> r1 = r4.LIZJ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            r1.put(r0, r2)
        L31:
            return r2
        L32:
            r0 = 355(0x163, float:4.97E-43)
            r1 = -1
            if (r5 == r0) goto L93
            r0 = 531(0x213, float:7.44E-43)
            if (r5 == r0) goto L8d
            r0 = 662(0x296, float:9.28E-43)
            if (r5 == r0) goto L85
            r0 = 1000(0x3e8, float:1.401E-42)
            if (r5 == r0) goto L8d
            r0 = 360(0x168, float:5.04E-43)
            if (r5 == r0) goto L7d
            r0 = 361(0x169, float:5.06E-43)
            if (r5 == r0) goto L75
            switch(r5) {
                case 538: goto L8d;
                case 539: goto L8d;
                case 540: goto L8d;
                default: goto L4e;
            }
        L4e:
            switch(r5) {
                case 545: goto L8d;
                case 546: goto L8d;
                case 547: goto L8d;
                default: goto L51;
            }
        L51:
            switch(r5) {
                case 1410: goto L8d;
                case 1411: goto L8d;
                case 1412: goto L8d;
                default: goto L54;
            }
        L54:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "unknown option key: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = ", value: "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "ConfigItemFactory"
            com.ss.ttvideoengine.utils.TTVideoEngineLog.w(r0, r1)
        L72:
            if (r2 == 0) goto L31
            goto L28
        L75:
            X.0ILT r2 = new X.0ILT
            r0 = 1162(0x48a, float:1.628E-42)
            r2.<init>(r0, r3, r1, r6)
            goto L72
        L7d:
            X.0ILT r2 = new X.0ILT
            r0 = 1161(0x489, float:1.627E-42)
            r2.<init>(r0, r3, r1, r6)
            goto L72
        L85:
            X.0ILT r2 = new X.0ILT
            r0 = 202(0xca, float:2.83E-43)
            r2.<init>(r0, r3, r1, r6)
            goto L72
        L8d:
            X.0ILb r2 = new X.0ILb
            r2.<init>(r5, r3, r6)
            goto L72
        L93:
            X.0ILT r2 = new X.0ILT
            r0 = 1158(0x486, float:1.623E-42)
            r2.<init>(r0, r3, r1, r6)
            goto L72
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0IL7.setStringOption(int, java.lang.String):com.ss.ttvideoengine.configcenter.ConfigItem");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00df  */
    @Override // X.InterfaceC468900IKf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.ttvideoengine.configcenter.ConfigItem LIZ(float r6, int r7) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0IL7.LIZ(float, int):com.ss.ttvideoengine.configcenter.ConfigItem");
    }
}
