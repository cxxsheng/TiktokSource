package X;

import com.bytedance.android.gamecp.download.utils.LamberHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.11bS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19574711bS {
    public static int LIZ(int i, int i2, int i3) {
        if (i >= 1) {
            if (i2 <= 1) {
                return (int) ((Math.log(i) / Math.log(i3)) * 50);
            }
            double dLog = i;
            int i4 = 0;
            do {
                dLog = (Math.log(dLog) / Math.log(i3)) * 50;
                i4++;
            } while (i4 < i2);
            return (int) dLog;
        }
        return i;
    }

    public static int LIZJ(int i, int i2, int i3, int i4) {
        if (i2 <= 1) {
            return (int) (Math.sqrt(i * i4) * i3);
        }
        double d = i;
        int i5 = 0;
        while (true) {
            double dSqrt = Math.sqrt(d * i4);
            while (true) {
                d = dSqrt * i3;
                i5++;
                if (i5 < i2) {
                    if (i5 != 0) {
                        dSqrt = Math.sqrt(d);
                    }
                } else {
                    return (int) d;
                }
            }
        }
    }

    public static int LIZIZ(int i, int i2, int i3, int i4, int i5, int i6) {
        double dPow;
        double d;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        C1303280juV.LIZ.monitorException(false, true, null, "下发的伪装策略无效，没有命中任何策略");
                        return i2;
                    }
                    if (i2 > 0) {
                        if (i2 <= 50) {
                            if (i4 != 1) {
                                if (i4 != 2) {
                                    C1303280juV.LIZ.monitorException(false, true, null, "分段函数的上半段未指定伪装策略");
                                } else {
                                    return LIZ(i2, i6, 50);
                                }
                            } else {
                                return LIZJ(i2, 3, 5, 128);
                            }
                        } else if (i2 < 100) {
                            if (i5 != 1) {
                                if (i5 != 2) {
                                    if (i5 != 3) {
                                        C1303280juV.LIZ.monitorException(false, true, null, "分段函数的下半段未指定伪装策略");
                                        return i2;
                                    }
                                    dPow = Math.pow(i2 - 50, 5.0d);
                                    d = 1.6E-7d;
                                } else {
                                    dPow = Math.pow(i2 - 50, 4.0d);
                                    d = 8.0E-6d;
                                }
                            } else {
                                dPow = Math.pow(i2 - 50, 3.0d);
                                d = 4.0E-4d;
                            }
                            return (int) ((dPow * d) + 50.0d);
                        }
                    }
                    return i2;
                }
                double d2 = i2;
                double d3 = d2 * 0.15d;
                try {
                    i2 = (int) ((LamberHelper.LIZ(d3 * Math.exp(7.5d - d3)) / 0.15d) + d2);
                    return i2;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.DownloadProgressOptHelper", "getLambertOptResult", "java/lang/Exception", ProfileManager.VERSION);
                    C1303280juV.LIZ.monitorException(true, true, e, "calculate lambert error");
                    return i2;
                }
            }
            return LIZ(i2, i3, 10);
        }
        return LIZJ(i2, i3, 10, 1);
    }
}
