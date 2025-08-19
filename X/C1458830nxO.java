package X;

import com.bytedance.android.live.broadcast.api.monitor.game.FloatWindowTrace;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.log.FloatWindowDebugLog;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.setting.FloatWindowSetting;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewGravity;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewSize;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.window.FloatWindow;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nxO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1458830nxO {
    public static final int LIZ = C1621630sBy.LIZJ(10.0f);
    public static final int LIZIZ;
    public static final int LIZJ;
    public static final int LIZLLL;
    public static final int LJ;
    public static final int LJFF;
    public static int LJI;
    public static boolean LJII;
    public static int LJIIIIZZ;
    public static int LJIIIZ;
    public static int LJIIJ;
    public static int LJIIJJI;
    public static int LJIIL;
    public static final C1458720nxD LJIILIIL;
    public static boolean LJIILJJIL;
    public static final String LJIILL;

    public static int LJFF() {
        int iMax;
        int i;
        int screenWidth = UIUtils.getScreenWidth(C1621630sBy.LJI());
        int screenHeight = UIUtils.getScreenHeight(C1621630sBy.LJI());
        if (screenWidth > screenHeight) {
            iMax = Math.min(screenWidth, screenHeight);
            i = LIZIZ;
        } else {
            iMax = Math.max(screenWidth, screenHeight);
            i = LIZJ;
        }
        return iMax - i;
    }

    public static int LJIIIZ() {
        if (UIUtils.getScreenWidth(C1621630sBy.LJI()) > UIUtils.getScreenHeight(C1621630sBy.LJI())) {
            return LIZ;
        }
        int statusBarHeight = UIUtils.getStatusBarHeight(C1621630sBy.LJI());
        int i = LIZJ;
        if (statusBarHeight < i) {
            return -(i - statusBarHeight);
        }
        return statusBarHeight;
    }

    static {
        int iLIZJ = C1621630sBy.LIZJ(10.0f);
        LIZIZ = iLIZJ;
        LIZJ = C1621630sBy.LIZJ(44.0f);
        LIZLLL = C1621630sBy.LIZJ(10.0f);
        LJ = C1621630sBy.LIZJ(16.0f);
        LJFF = C1621630sBy.LIZJ(5.0f);
        LJIIL = 1;
        LJIILIIL = new C1458720nxD(C1621630sBy.LIZJ(44.0f), iLIZJ * 2);
        LJIILL = "NewFloatTouchTag";
    }

    public static int LIZIZ(ViewGravity viewGravity) {
        Intrinsics.checkNotNullParameter(viewGravity, "viewGravity");
        int i = C1458400nwh.LIZ[viewGravity.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return LJIIJ;
            }
            throw new NoWhenBranchMatchedException();
        }
        return LJIIIIZZ;
    }

    public static int LIZJ(ViewGravity viewGravity) {
        int i = C1458400nwh.LIZ[viewGravity.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return LJIIJJI;
            }
            throw new NoWhenBranchMatchedException();
        }
        return LJIIIZ;
    }

    public static int LJ(ViewGravity viewGravity) {
        int iMax;
        int i;
        Intrinsics.checkNotNullParameter(viewGravity, "viewGravity");
        int screenWidth = UIUtils.getScreenWidth(C1621630sBy.LJI());
        int screenHeight = UIUtils.getScreenHeight(C1621630sBy.LJI());
        if (screenWidth > screenHeight) {
            if (viewGravity == ViewGravity.LEFT) {
                iMax = Math.max(screenWidth, screenHeight) + LIZJ(viewGravity);
                i = LIZIZ;
            } else if (viewGravity == ViewGravity.RIGHT) {
                iMax = Math.max(screenWidth, screenHeight) + LIZIZ(viewGravity);
                i = LIZIZ;
            }
            return iMax - i;
        }
        return Math.min(screenWidth, screenHeight) - LIZLLL;
    }

    public static int LJII(ViewGravity viewGravity) {
        int iMax;
        int iLIZIZ;
        Intrinsics.checkNotNullParameter(viewGravity, "viewGravity");
        int screenWidth = UIUtils.getScreenWidth(C1621630sBy.LJI());
        int screenHeight = UIUtils.getScreenHeight(C1621630sBy.LJI());
        if (screenWidth > screenHeight) {
            if (viewGravity == ViewGravity.LEFT) {
                iMax = Math.max(screenWidth, screenHeight);
                iLIZIZ = LIZJ(viewGravity);
            } else if (viewGravity == ViewGravity.RIGHT) {
                iMax = Math.max(screenWidth, screenHeight);
                iLIZIZ = LIZIZ(viewGravity);
            }
            return iMax + iLIZIZ;
        }
        return Math.min(screenWidth, screenHeight);
    }

    public static int LJIIIIZZ(ViewGravity viewGravity) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(viewGravity, "viewGravity");
        if (UIUtils.getScreenWidth(C1621630sBy.LJI()) > UIUtils.getScreenHeight(C1621630sBy.LJI())) {
            if (viewGravity == ViewGravity.LEFT) {
                i = -LIZIZ(viewGravity);
                i2 = LIZIZ;
            } else if (viewGravity == ViewGravity.RIGHT) {
                i = -LIZJ(viewGravity);
                i2 = LIZIZ;
            }
            return i + i2;
        }
        return LIZLLL;
    }

    public static int LJIIJJI(ViewGravity viewGravity) {
        Intrinsics.checkNotNullParameter(viewGravity, "viewGravity");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getMinScreenX:");
        sb.append(LJIIJ(viewGravity));
        FloatWindowDebugLog.LIZIZ("WindowSafeBorder", StringBuilderCache.release(sb));
        return LJIIJ(viewGravity) - LJ;
    }

    public static int LJI(AbstractC1456370ntQ abstractC1456370ntQ) {
        int iLJFF;
        float fLIZ;
        if (Intrinsics.areEqual(abstractC1456370ntQ, C1456410ntU.LIZ)) {
            iLJFF = LJFF();
            fLIZ = ViewSize.LJFF.LIZ();
        } else if (Intrinsics.areEqual(abstractC1456370ntQ, C1456390ntS.LIZ)) {
            iLJFF = LJFF();
            fLIZ = ViewSize.LJII.LIZ();
        } else if (Intrinsics.areEqual(abstractC1456370ntQ, C1456380ntR.LIZ)) {
            iLJFF = LJFF();
            ViewSize viewSize = ViewSize.LJ;
            fLIZ = C1458690nxA.LIZ().LIZ();
        } else {
            return LJFF();
        }
        return iLJFF - ((int) fLIZ);
    }

    public static int LJIIJ(ViewGravity viewGravity) {
        boolean z;
        int iLIZJ;
        Intrinsics.checkNotNullParameter(viewGravity, "viewGravity");
        if (UIUtils.getScreenWidth(C1621630sBy.LJI()) > UIUtils.getScreenHeight(C1621630sBy.LJI())) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (viewGravity == ViewGravity.LEFT) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("横屏,左坐标系 getMinScreenX:");
                sb.append(viewGravity);
                sb.append(' ');
                sb.append(-LIZIZ(viewGravity));
                FloatWindowDebugLog.LIZIZ("WindowSafeBorder", StringBuilderCache.release(sb));
                iLIZJ = LIZIZ(viewGravity);
            } else if (viewGravity == ViewGravity.RIGHT) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("横屏,右坐标系 getMinScreenX:");
                sb2.append(viewGravity);
                sb2.append(' ');
                sb2.append(-LIZJ(viewGravity));
                FloatWindowDebugLog.LIZIZ("WindowSafeBorder", StringBuilderCache.release(sb2));
                iLIZJ = LIZJ(viewGravity);
            }
            return -iLIZJ;
        }
        return 0;
    }

    public static void LJIIL(String tag, ViewGravity viewGravity) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(viewGravity, "viewGravity");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(' ');
        sb.append(viewGravity);
        sb.append(" getMinBorderX:");
        sb.append(LJIIIIZZ(viewGravity));
        sb.append(" getMaxBorderX:");
        sb.append(LJ(viewGravity));
        sb.append(" getMinBorderY:");
        sb.append(LJIIIZ());
        sb.append(" getMaxBorderY:");
        sb.append(LJFF());
        sb.append(" getMinScreenX:");
        sb.append(LJIIJ(viewGravity));
        sb.append(" getMaxScreenX:");
        sb.append(LJII(viewGravity));
        sb.append(" getSnapX:");
        sb.append(LJIIJJI(viewGravity));
        FloatWindowDebugLog.LIZIZ("WindowSafeBorder", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(tag);
        sb2.append(' ');
        sb2.append(viewGravity);
        sb2.append(" getMinBorderX:");
        sb2.append(LJIIIIZZ(viewGravity));
        sb2.append(" getMaxBorderX:");
        sb2.append(LJ(viewGravity));
        sb2.append(" getMinBorderY:");
        sb2.append(LJIIIZ());
        sb2.append(" getMaxBorderY:");
        sb2.append(LJFF());
        sb2.append(" getMinScreenX:");
        sb2.append(LJIIJ(viewGravity));
        sb2.append(" getMaxScreenX:");
        sb2.append(LJII(viewGravity));
        sb2.append(" getSnapX:");
        sb2.append(LJIIJJI(viewGravity));
        FloatWindowTrace.LJII(0, "game_float_window_window_safe_border", StringBuilderCache.release(sb2));
    }

    @JvmStatic
    public static final void LJIILIIL(int i, ViewGravity viewGravity) {
        Intrinsics.checkNotNullParameter(viewGravity, "viewGravity");
        int i2 = C1458400nwh.LIZ[viewGravity.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                int i3 = LJIIL;
                if (i3 != 0 && i3 != 2) {
                    if (i == 0) {
                        LJIIJ = 0;
                        LJIIJJI = LJI;
                    } else if (i > 0) {
                        LJIIJ = LJI;
                        LJIIJJI = 0;
                    } else {
                        LJIIJ = 0;
                        LJIIJJI = 0;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setFixPivot ");
                    sb.append(viewGravity);
                    sb.append(" pivot:");
                    sb.append(i);
                    sb.append(" safeInsetLeft:");
                    sb.append(LJIIJ);
                    sb.append(" ,safeInsetRight :");
                    sb.append(LJIIJJI);
                    FloatWindowDebugLog.LIZIZ("WindowSafeBorder", StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("setFixPivot ");
                    sb2.append(viewGravity);
                    sb2.append(" pivot:");
                    sb2.append(i);
                    sb2.append(" safeInsetLeft:");
                    sb2.append(LJIIJ);
                    sb2.append(" ,safeInsetRight :");
                    sb2.append(LJIIJJI);
                    FloatWindowTrace.LJII(0, "game_float_window_window_safe_border", StringBuilderCache.release(sb2));
                    return;
                }
                LJIIJ = 0;
                LJIIJJI = 0;
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        int i4 = LJIIL;
        if (i4 != 0 && i4 != 2) {
            if (i == 0 && i4 == 1) {
                LJII = true;
            } else {
                LJII = false;
                if (i != 0) {
                    if (i > 0) {
                        LJIIIIZZ = LJI;
                        LJIIIZ = 0;
                    } else {
                        LJIIIIZZ = 0;
                        LJIIIZ = 0;
                    }
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("setFixPivot ");
                sb3.append(viewGravity);
                sb3.append(" pivot:");
                sb3.append(i);
                sb3.append(" safeInsetLeft:");
                sb3.append(LJIIIIZZ);
                sb3.append(" ,safeInsetRight :");
                sb3.append(LJIIIZ);
                sb3.append(",landscapeNeedMarginSafeInset:");
                sb3.append(LJII);
                sb3.append(",fixBorder:");
                sb3.append(LJIILJJIL);
                FloatWindowDebugLog.LIZIZ("WindowSafeBorder", StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("setFixPivot ");
                sb4.append(viewGravity);
                sb4.append(" pivot:");
                sb4.append(i);
                sb4.append(" safeInsetLeft:");
                sb4.append(LJIIIIZZ);
                sb4.append(" ,safeInsetRight :");
                sb4.append(LJIIIZ);
                sb4.append(",landscapeNeedMarginSafeInset:");
                sb4.append(LJII);
                sb4.append(",fixBorder:");
                sb4.append(LJIILJJIL);
                FloatWindowTrace.LJII(0, "game_float_window_window_safe_border", StringBuilderCache.release(sb4));
                return;
            }
            LJIIIIZZ = 0;
            LJIIIZ = LJI;
            StringBuilder sb32 = StringBuilderCache.get();
            sb32.append("setFixPivot ");
            sb32.append(viewGravity);
            sb32.append(" pivot:");
            sb32.append(i);
            sb32.append(" safeInsetLeft:");
            sb32.append(LJIIIIZZ);
            sb32.append(" ,safeInsetRight :");
            sb32.append(LJIIIZ);
            sb32.append(",landscapeNeedMarginSafeInset:");
            sb32.append(LJII);
            sb32.append(",fixBorder:");
            sb32.append(LJIILJJIL);
            FloatWindowDebugLog.LIZIZ("WindowSafeBorder", StringBuilderCache.release(sb32));
            StringBuilder sb42 = StringBuilderCache.get();
            sb42.append("setFixPivot ");
            sb42.append(viewGravity);
            sb42.append(" pivot:");
            sb42.append(i);
            sb42.append(" safeInsetLeft:");
            sb42.append(LJIIIIZZ);
            sb42.append(" ,safeInsetRight :");
            sb42.append(LJIIIZ);
            sb42.append(",landscapeNeedMarginSafeInset:");
            sb42.append(LJII);
            sb42.append(",fixBorder:");
            sb42.append(LJIILJJIL);
            FloatWindowTrace.LJII(0, "game_float_window_window_safe_border", StringBuilderCache.release(sb42));
            return;
        }
        LJIIIIZZ = 0;
        LJIIIZ = 0;
        LJII = false;
    }

    public static int LIZLLL(AbstractC1456370ntQ abstractC1456370ntQ, ViewGravity viewGravity, InterfaceC1458670nx8[] interfaceC1458670nx8Arr) {
        int iLJ;
        float fLIZIZ;
        if (Intrinsics.areEqual(abstractC1456370ntQ, C1456410ntU.LIZ)) {
            iLJ = LJ(viewGravity);
            fLIZIZ = ViewSize.LJFF.LIZIZ();
        } else {
            if (Intrinsics.areEqual(abstractC1456370ntQ, C1456390ntS.LIZ)) {
                float fLIZIZ2 = ViewSize.LJII.LIZIZ();
                for (InterfaceC1458670nx8 interfaceC1458670nx8 : interfaceC1458670nx8Arr) {
                    if (interfaceC1458670nx8 instanceof C1458890nxU) {
                        Float fValueOf = Float.valueOf(((FloatWindow) interfaceC1458670nx8).LIZJ());
                        if (fValueOf.floatValue() > 0.0f) {
                            fLIZIZ2 = fValueOf.floatValue();
                        }
                    } else if (interfaceC1458670nx8 instanceof C1458880nxT) {
                        Float fValueOf2 = Float.valueOf(((FloatWindow) interfaceC1458670nx8).LIZJ());
                        if (fValueOf2.floatValue() > 0.0f) {
                            fLIZIZ2 = fValueOf2.floatValue();
                        }
                    }
                }
                return LJ(viewGravity) - ((int) fLIZIZ2);
            }
            if (Intrinsics.areEqual(abstractC1456370ntQ, C1456380ntR.LIZ)) {
                iLJ = LJ(viewGravity);
                ViewSize viewSize = ViewSize.LJ;
                fLIZIZ = C1458690nxA.LIZ().LIZIZ();
            } else {
                return LJ(viewGravity);
            }
        }
        return iLJ - ((int) fLIZIZ);
    }

    public static C1458720nxD LIZ(AbstractC1456370ntQ state, int i, int i2, InterfaceC1458670nx8... view) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(view, "view");
        if (i2 < LJIIIZ()) {
            i2 = LJIIIZ();
        } else if (i2 > LJI(state)) {
            i2 = LJI(state);
        }
        if (FloatWindowSetting.LJI()) {
            ViewGravity viewGravity = ViewGravity.LEFT;
            if (i > LIZLLL(state, viewGravity, view)) {
                i = LIZLLL(state, viewGravity, view);
            }
        }
        return new C1458720nxD(i, i2);
    }
}
