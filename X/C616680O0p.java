package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.commerce.service.models.BottomThemeConfig;
import com.ss.android.ugc.aweme.commerce.service.models.IconConfig;
import com.ss.android.ugc.aweme.commerce.service.models.MallTabIconConfig;
import com.ss.android.ugc.aweme.commerce.service.models.ThemeConfig;
import com.ss.android.ugc.aweme.commerce.service.models.TransConfig;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O0p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C616680O0p {
    public static final MallTabIconConfig LIZ = C1027220cjF.LIZIZ().getMallTabIconConfig();

    public static long LIZLLL() {
        long j = 1000;
        long serverTime = SpecActUtilImpl.LIZIZ().getServerTime() * j;
        if (serverTime <= 0) {
            TimeManager.INSTANCE.LIZ(AppContextManager.INSTANCE.getApplicationContext());
            return SpecActUtilImpl.LIZIZ().getServerTime() * j;
        }
        return serverTime;
    }

    public static IconConfig LIZ() {
        List<IconConfig> bottomIconConfig;
        MallTabIconConfig mallTabIconConfig = LIZ;
        if (mallTabIconConfig != null && (bottomIconConfig = mallTabIconConfig.getBottomIconConfig()) != null) {
            for (IconConfig iconConfig : bottomIconConfig) {
                try {
                    if (iconConfig.getStartTime() != null && iconConfig.getEndTime() != null && !iconConfig.isExpired()) {
                        Long startTime = iconConfig.getStartTime();
                        Intrinsics.checkNotNull(startTime);
                        long jLongValue = startTime.longValue();
                        Long endTime = iconConfig.getEndTime();
                        Intrinsics.checkNotNull(endTime);
                        if (jLongValue < endTime.longValue()) {
                            long jLIZLLL = LIZLLL();
                            Long startTime2 = iconConfig.getStartTime();
                            Intrinsics.checkNotNull(startTime2);
                            if (jLIZLLL >= startTime2.longValue()) {
                                Long startTime3 = iconConfig.getStartTime();
                                Intrinsics.checkNotNull(startTime3);
                                if (startTime3.longValue() <= jLIZLLL) {
                                    Long endTime2 = iconConfig.getEndTime();
                                    Intrinsics.checkNotNull(endTime2);
                                    if (jLIZLLL < endTime2.longValue()) {
                                        return iconConfig;
                                    }
                                }
                                iconConfig.setExpired(true);
                            } else {
                                return iconConfig;
                            }
                        } else {
                            continue;
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.ho.uti.mal4", "gboticcon", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere("MallIconUtils getBottomIconConfig exception: " + e.getMessage() + ", bottomIconConfig" + mallTabIconConfig.getBottomIconConfig());
                }
            }
            return null;
        }
        return null;
    }

    public static BottomThemeConfig LIZIZ() {
        List<BottomThemeConfig> bottomBarConfig;
        MallTabIconConfig mallTabIconConfig = LIZ;
        if (mallTabIconConfig != null && (bottomBarConfig = mallTabIconConfig.getBottomBarConfig()) != null) {
            for (BottomThemeConfig bottomThemeConfig : bottomBarConfig) {
                try {
                    if (bottomThemeConfig.getStartTime() != null && bottomThemeConfig.getEndTime() != null && !bottomThemeConfig.isExpired()) {
                        Long startTime = bottomThemeConfig.getStartTime();
                        Intrinsics.checkNotNull(startTime);
                        long jLongValue = startTime.longValue();
                        Long endTime = bottomThemeConfig.getEndTime();
                        Intrinsics.checkNotNull(endTime);
                        if (jLongValue < endTime.longValue()) {
                            long jLIZLLL = LIZLLL();
                            Long startTime2 = bottomThemeConfig.getStartTime();
                            Intrinsics.checkNotNull(startTime2);
                            if (jLIZLLL >= startTime2.longValue()) {
                                Long startTime3 = bottomThemeConfig.getStartTime();
                                Intrinsics.checkNotNull(startTime3);
                                if (startTime3.longValue() <= jLIZLLL) {
                                    Long endTime2 = bottomThemeConfig.getEndTime();
                                    Intrinsics.checkNotNull(endTime2);
                                    if (jLIZLLL < endTime2.longValue()) {
                                        return bottomThemeConfig;
                                    }
                                }
                                bottomThemeConfig.setExpired(true);
                            } else {
                                return bottomThemeConfig;
                            }
                        } else {
                            continue;
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.ho.uti.mal4", "gbotthecon", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere("MallIconUtils getBottomThemeConfig exception: " + e.getMessage() + ", bottomBarConfig" + mallTabIconConfig.getBottomBarConfig());
                }
            }
            return null;
        }
        return null;
    }

    public static IconConfig LIZJ() {
        List<IconConfig> iconConfig;
        MallTabIconConfig mallTabIconConfig = LIZ;
        if (mallTabIconConfig != null && (iconConfig = mallTabIconConfig.getIconConfig()) != null) {
            for (IconConfig iconConfig2 : iconConfig) {
                try {
                    if (iconConfig2.getStartTime() != null && iconConfig2.getEndTime() != null && !iconConfig2.isExpired()) {
                        Long startTime = iconConfig2.getStartTime();
                        Intrinsics.checkNotNull(startTime);
                        long jLongValue = startTime.longValue();
                        Long endTime = iconConfig2.getEndTime();
                        Intrinsics.checkNotNull(endTime);
                        if (jLongValue < endTime.longValue()) {
                            long jLIZLLL = LIZLLL();
                            Long startTime2 = iconConfig2.getStartTime();
                            Intrinsics.checkNotNull(startTime2);
                            if (jLIZLLL >= startTime2.longValue()) {
                                Long startTime3 = iconConfig2.getStartTime();
                                Intrinsics.checkNotNull(startTime3);
                                if (startTime3.longValue() <= jLIZLLL) {
                                    Long endTime2 = iconConfig2.getEndTime();
                                    Intrinsics.checkNotNull(endTime2);
                                    if (jLIZLLL < endTime2.longValue()) {
                                        return iconConfig2;
                                    }
                                }
                                iconConfig2.setExpired(true);
                            } else {
                                return iconConfig2;
                            }
                        } else {
                            continue;
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.ho.uti.mal4", "giccon", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere("MallIconUtils getIconConfig exception: " + e.getMessage() + ", iconConfig" + mallTabIconConfig.getIconConfig());
                }
            }
            return null;
        }
        return null;
    }

    public static ThemeConfig LJ() {
        List<ThemeConfig> themeConfig;
        MallTabIconConfig mallTabIconConfig = LIZ;
        if (mallTabIconConfig != null && (themeConfig = mallTabIconConfig.getThemeConfig()) != null) {
            for (ThemeConfig themeConfig2 : themeConfig) {
                try {
                    if (themeConfig2.getStartTime() != null && themeConfig2.getEndTime() != null && !themeConfig2.isExpired()) {
                        Long startTime = themeConfig2.getStartTime();
                        Intrinsics.checkNotNull(startTime);
                        long jLongValue = startTime.longValue();
                        Long endTime = themeConfig2.getEndTime();
                        Intrinsics.checkNotNull(endTime);
                        if (jLongValue < endTime.longValue()) {
                            long jLIZLLL = LIZLLL();
                            Long startTime2 = themeConfig2.getStartTime();
                            Intrinsics.checkNotNull(startTime2);
                            if (jLIZLLL >= startTime2.longValue()) {
                                Long startTime3 = themeConfig2.getStartTime();
                                Intrinsics.checkNotNull(startTime3);
                                if (startTime3.longValue() <= jLIZLLL) {
                                    Long endTime2 = themeConfig2.getEndTime();
                                    Intrinsics.checkNotNull(endTime2);
                                    if (jLIZLLL < endTime2.longValue()) {
                                        return themeConfig2;
                                    }
                                }
                                themeConfig2.setExpired(true);
                            } else {
                                return themeConfig2;
                            }
                        } else {
                            continue;
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.ho.uti.mal4", "gthecon", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere("MallIconUtils getThemeConfig exception: " + e.getMessage() + ", themeConfig" + mallTabIconConfig.getThemeConfig());
                }
            }
            return null;
        }
        return null;
    }

    public static TransConfig LJFF() {
        List<TransConfig> transConfig;
        MallTabIconConfig mallTabIconConfig = LIZ;
        if (mallTabIconConfig != null && (transConfig = mallTabIconConfig.getTransConfig()) != null) {
            for (TransConfig transConfig2 : transConfig) {
                try {
                    if (transConfig2.getStartTime() != null && transConfig2.getEndTime() != null && !transConfig2.isExpired()) {
                        Long startTime = transConfig2.getStartTime();
                        Intrinsics.checkNotNull(startTime);
                        long jLongValue = startTime.longValue();
                        Long endTime = transConfig2.getEndTime();
                        Intrinsics.checkNotNull(endTime);
                        if (jLongValue < endTime.longValue()) {
                            long jLIZLLL = LIZLLL();
                            Long startTime2 = transConfig2.getStartTime();
                            Intrinsics.checkNotNull(startTime2);
                            startTime2.longValue();
                            Long startTime3 = transConfig2.getStartTime();
                            Intrinsics.checkNotNull(startTime3);
                            if (startTime3.longValue() <= jLIZLLL) {
                                Long endTime2 = transConfig2.getEndTime();
                                Intrinsics.checkNotNull(endTime2);
                                if (jLIZLLL < endTime2.longValue()) {
                                    return transConfig2;
                                }
                            }
                            Long endTime3 = transConfig2.getEndTime();
                            Intrinsics.checkNotNull(endTime3);
                            if (endTime3.longValue() <= jLIZLLL) {
                                transConfig2.setExpired(true);
                            }
                        } else {
                            continue;
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.ho.uti.mal4", "gtra5con", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere("MallIconUtils getTransConfig exception: " + e.getMessage() + ", transConfig" + transConfig);
                }
            }
            return null;
        }
        return null;
    }
}
