package X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.PublicScreenSpeedConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0rR1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1592520rR1 {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZIZ() {
        if (FoldScreenUtils.LJ()) {
            if (OrientationUtils.LJIIL()) {
                return C1621630sBy.LJIL();
            }
            return C1621630sBy.LJJI();
        }
        if (PadConfigUtils.LIZJ()) {
            return Math.min(C1621630sBy.LJJI(), C1621630sBy.LJIL());
        }
        return C1621630sBy.LJJI();
    }

    @JvmStatic
    public static final float LJIIIIZZ() {
        Resources resources;
        Configuration configuration;
        InterfaceC1588880rL9 interfaceC1588880rL9LLJI;
        InterfaceC1585630rFu interfaceC1585630rFuLJI = C1578090r3k.LJI();
        if (interfaceC1585630rFuLJI != null && (interfaceC1588880rL9LLJI = interfaceC1585630rFuLJI.LLJI()) != null) {
            return interfaceC1588880rL9LLJI.LLJILJIL();
        }
        Context contextLJI = C1621630sBy.LJI();
        if (contextLJI == null || (resources = contextLJI.getResources()) == null || (configuration = resources.getConfiguration()) == null) {
            return 1.0f;
        }
        float f = configuration.fontScale;
        if (f <= 1.0f) {
            return 1.0f;
        }
        if (f >= 1.3f) {
            return 1.3f;
        }
        return 1.15f;
    }

    public static PublicScreenSpeedConfig LJI(IRoom iRoom) {
        PublicScreenSpeedConfig publicScreenSpeedConfig;
        if (iRoom != null && (publicScreenSpeedConfig = iRoom.getPublicScreenSpeedConfig()) != null && publicScreenSpeedConfig.interval >= 0 && publicScreenSpeedConfig.updateScrollSize >= 0 && publicScreenSpeedConfig.updateFoldSize >= 0 && publicScreenSpeedConfig.scrollSpeed >= 0) {
            return publicScreenSpeedConfig;
        }
        return null;
    }

    public static float LJFF(boolean z) {
        float f;
        if ((FoldScreenUtils.LJFF() && !PublicScreenABHelper.LJIIJ().LIZLLL) || !z || !PublicScreenABHelper.LJIIJ().LIZIZ) {
            return 1.0f;
        }
        if (PadConfigUtils.LIZJ()) {
            f = PublicScreenABHelper.LJIIJ().LJII / 1.3f;
        } else if (FoldScreenUtils.LJ()) {
            f = PublicScreenABHelper.LJIIJ().LJI * 2;
        } else {
            f = PublicScreenABHelper.LJIIJ().LJI;
        }
        C1592530rR2 c1592530rR2LJIIJ = PublicScreenABHelper.LJIIJ();
        float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(C1621630sBy.LJJIJ(LIZIZ()) / f, c1592530rR2LJIIJ.LJFF), c1592530rR2LJIIJ.LJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("screen px width:");
        sb.append(LIZIZ());
        sb.append(", dp width：");
        sb.append(C1621630sBy.LJJIJ(LIZIZ()));
        sb.append(", base width:");
        sb.append(f);
        sb.append(", scale rate：");
        sb.append(fCoerceAtMost);
        ALogger.i("PS_RESOLUTION_FIT", StringBuilderCache.release(sb));
        return fCoerceAtMost;
    }

    public static float LIZLLL(boolean z, boolean z2) {
        float f;
        if (z2) {
            f = 1.0f;
        } else {
            f = PublicScreenABHelper.LJIIJ().LJIIIIZZ / 14.0f;
        }
        return LJFF(z) * f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static float LIZJ(boolean z, boolean z2) {
        float fFloatValue = 1.0f;
        if (z) {
            int iLIZJ = PublicScreenStyleHelper.LIZJ();
            if (iLIZJ != 1) {
                if (iLIZJ == 2) {
                    fFloatValue = 1.2857143f;
                }
            } else {
                fFloatValue = 1.1428572f;
            }
        } else if (C1869107Dq.LIZ().LIZ) {
            T tLIZ = new PluginProperty("audience_public_screen_setting_saved", Boolean.FALSE).LIZ();
            Intrinsics.checkNotNullExpressionValue(tLIZ, "getValue(...)");
            if (((Boolean) tLIZ).booleanValue()) {
                C1592690rRI c1592690rRI = C1592690rRI.LIZ;
                fFloatValue = c1592690rRI.LIZIZ(c1592690rRI.LIZ().LIZIZ()).floatValue() / LJIIIIZZ();
            }
        }
        return fFloatValue * LIZLLL(z2, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int LJ(boolean r4, boolean r5) {
        /*
            X.0rR2 r0 = com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper.LJIIJ()
            boolean r0 = r0.LIZJ
            r3 = 2
            r2 = 1
            if (r0 == 0) goto L32
            if (r4 != 0) goto L32
            X.0rRJ r0 = X.C1592700rRJ.LIZIZ
            X.0rRg r0 = r0.LIZIZ()
            int r0 = r0.LIZ()
            if (r0 == r2) goto L2f
            if (r0 == r3) goto L2c
            int r1 = com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper.LIZJ
        L1c:
            X.0rR2 r0 = com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper.LJIIJ()
            boolean r0 = r0.LIZJ
            if (r0 == 0) goto L2b
            float r1 = (float) r1
            float r0 = LJFF(r5)
            float r1 = r1 * r0
            int r1 = (int) r1
        L2b:
            return r1
        L2c:
            int r1 = com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper.LJ
            goto L1c
        L2f:
            int r1 = com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper.LIZLLL
            goto L1c
        L32:
            boolean r0 = com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper.LJIILJJIL
            if (r0 == 0) goto L4b
            int r1 = com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper.LJIIZILJ
            boolean r0 = com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper.LJI(r1)
            if (r0 == 0) goto L48
            if (r1 == r2) goto L45
            if (r1 != r3) goto L48
            int r1 = com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper.LJ
            goto L1c
        L45:
            int r1 = com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper.LIZLLL
            goto L1c
        L48:
            int r1 = com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper.LIZJ
            goto L1c
        L4b:
            int r1 = com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper.LIZIZ
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1592520rR1.LJ(boolean, boolean):int");
    }

    @JvmStatic
    public static final C1588990rLK LIZ(InterfaceC1588880rL9 textConfig, boolean z, boolean z2) {
        C1588480rKV c1588480rKVLLJJ;
        float f;
        Intrinsics.checkNotNullParameter(textConfig, "textConfig");
        if (!z && textConfig.LLJILLL()) {
            c1588480rKVLLJJ = textConfig.LLJJI();
        } else {
            c1588480rKVLLJJ = textConfig.LLJJ();
        }
        float f2 = c1588480rKVLLJJ.LIZ;
        int i = c1588480rKVLLJJ.LIZJ;
        Typeface typeface = c1588480rKVLLJJ.LIZIZ;
        int iLIZJ = C1621630sBy.LIZJ(c1588480rKVLLJJ.LIZLLL.left);
        int iLIZJ2 = C1621630sBy.LIZJ(c1588480rKVLLJJ.LIZLLL.top);
        int iLIZJ3 = C1621630sBy.LIZJ(c1588480rKVLLJJ.LIZLLL.right);
        int iLIZJ4 = C1621630sBy.LIZJ(c1588480rKVLLJJ.LIZLLL.bottom);
        if (PublicScreenStyleHelper.LJIILJJIL) {
            f = PublicScreenStyleHelper.LJI;
        } else {
            f = PublicScreenStyleHelper.LJFF;
        }
        return new C1588990rLK(f2, i, typeface, iLIZJ, iLIZJ2, iLIZJ3, iLIZJ4, f, LIZJ(z2, z));
    }

    public static C0AY0 LJII(C1592540rR3 config, int i, PublicScreenSpeedConfig publicScreenSpeedConfig) {
        Object next;
        Intrinsics.checkNotNullParameter(config, "config");
        if (publicScreenSpeedConfig != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("use server config. ");
            sb.append(publicScreenSpeedConfig);
            ALogger.i("PSSpeedConfig", StringBuilderCache.release(sb));
            return new C0AY0(publicScreenSpeedConfig.interval, publicScreenSpeedConfig.updateScrollSize, publicScreenSpeedConfig.updateFoldSize, publicScreenSpeedConfig.scrollSpeed);
        }
        List<C268630AXy> listLIZIZ = config.LIZIZ();
        Object obj = null;
        if (listLIZIZ != null) {
            Iterator<T> it = listLIZIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((C268630AXy) next).LIZ() == i) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C268630AXy c268630AXy = (C268630AXy) next;
            if (c268630AXy != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("use dynamic strategy. ");
                sb2.append(c268630AXy);
                ALogger.i("PSSpeedConfig", StringBuilderCache.release(sb2));
                return C268640AXz.LIZ(c268630AXy);
            }
        }
        List<C268630AXy> listLIZIZ2 = config.LIZIZ();
        if (listLIZIZ2 != null) {
            Iterator<T> it2 = listLIZIZ2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (((C268630AXy) next2).LIZ() == config.LIZ()) {
                    obj = next2;
                    break;
                }
            }
            C268630AXy c268630AXy2 = (C268630AXy) obj;
            if (c268630AXy2 != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("use default level. ");
                sb3.append(c268630AXy2);
                ALogger.i("PSSpeedConfig", StringBuilderCache.release(sb3));
                return C268640AXz.LIZ(c268630AXy2);
            }
        }
        C268630AXy c268630AXy3 = new C268630AXy(2, 1000L, 2, 1, 550);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("use fallback config. ");
        sb4.append(c268630AXy3);
        ALogger.i("PSSpeedConfig", StringBuilderCache.release(sb4));
        return C268640AXz.LIZ(c268630AXy3);
    }
}
