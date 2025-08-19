package X;

import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.util.SurfaceWrapper;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.radar.IRadarTransmitter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Y0, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13Y0 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ() {
        IRadarTransmitter iRadarTransmitterLJIIIIZZ = C20059413Tx.LJIIIIZZ();
        if (iRadarTransmitterLJIIIIZZ != null && iRadarTransmitterLJIIIIZZ.enabled()) {
            return true;
        }
        return false;
    }

    public static String LIZIZ() {
        Integer numValueOf;
        IRadarTransmitter iRadarTransmitterLJIIIIZZ = C20059413Tx.LJIIIIZZ();
        if (iRadarTransmitterLJIIIIZZ != null && (numValueOf = Integer.valueOf(iRadarTransmitterLJIIIIZZ.networkQualityType())) != null) {
            if (numValueOf.intValue() == -1) {
                return "Fake";
            }
            if (numValueOf.intValue() == 1) {
                return "OffLine";
            }
            if (numValueOf.intValue() == 2) {
                return "Slow2G";
            }
            if (numValueOf.intValue() == 3) {
                return "2G";
            }
            if (numValueOf.intValue() == 4) {
                return "3G";
            }
            if (numValueOf.intValue() == 5) {
                return "Slow4G";
            }
            if (numValueOf.intValue() == 6) {
                return "Moderate4G";
            }
            if (numValueOf.intValue() == 7) {
                return "Good4G";
            }
            if (numValueOf.intValue() == 8) {
                return "Excellent4G";
            }
            return "Unknown";
        }
        return "Unknown";
    }

    public static String LJ(Surface surface) {
        if (surface == null) {
            return "null";
        }
        if (PlayerSettingCenter.isEnableSurfaceLogPrintOptimize()) {
            if (surface instanceof SurfaceWrapper) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TextureSurface@0x");
                sb.append(Integer.toHexString(System.identityHashCode(surface)));
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Surface@0x");
            sb2.append(Integer.toHexString(System.identityHashCode(surface)));
            return StringBuilderCache.release(sb2);
        }
        return surface.toString();
    }

    public static int LIZ(String errorTag) {
        Intrinsics.checkNotNullParameter(errorTag, "errorTag");
        switch (errorTag.hashCode()) {
            case -1739983850:
                if (!errorTag.equals("Illegal-Video-Key")) {
                    return -1;
                }
                return 5;
            case -1472362992:
                if (!errorTag.equals("Not-Render")) {
                    return -1;
                }
                return 2;
            case -782671117:
                if (!errorTag.equals("Short-Stop")) {
                    return -1;
                }
                return 4;
            case -355504186:
                if (!errorTag.equals("Stop-B4-Render")) {
                    return -1;
                }
                return 4;
            case 16226426:
                if (!errorTag.equals("Pause-B4-Render")) {
                    return -1;
                }
                return 3;
            case 313977769:
                if (!errorTag.equals("IE-ShowCoverAfterRender")) {
                    return -1;
                }
                return 5;
            case 1503668517:
                if (!errorTag.equals("Short-Pause")) {
                    return -1;
                }
                return 3;
            case 1909244093:
                if (!errorTag.equals("IE-HideCoverTimeout")) {
                    return -1;
                }
                return 3;
            case 2126688395:
                if (!errorTag.equals("IE-SurfaceNotSet")) {
                    return -1;
                }
                return 5;
            default:
                return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZLLL(java.lang.Object r6, java.lang.String r7, java.lang.Object... r8) {
        /*
            java.lang.String r0 = "ownerClass"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "methodLabel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "extra"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r6)
            java.lang.String r0 = ":"
            r5.append(r0)
            r5.append(r7)
            int r0 = r8.length
            r4 = 0
            if (r0 == 0) goto L61
            java.lang.String r0 = "["
            r5.append(r0)
            java.util.List r0 = kotlin.collections.ArraysKt.toList(r8)
            java.util.Iterator r3 = r0.iterator()
        L30:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L5c
            java.lang.Object r2 = r3.next()
            int r1 = r4 + 1
            if (r4 >= 0) goto L59
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L41:
            java.lang.String r0 = ","
            r5.append(r0)
        L46:
            boolean r0 = r2 instanceof android.view.Surface
            if (r0 == 0) goto L55
            android.view.Surface r2 = (android.view.Surface) r2
            java.lang.String r0 = LJ(r2)
            r5.append(r0)
        L53:
            r4 = r1
            goto L30
        L55:
            r5.append(r2)
            goto L53
        L59:
            if (r4 == 0) goto L46
            goto L41
        L5c:
            java.lang.String r0 = "]"
            r5.append(r0)
        L61:
            java.lang.String r1 = r5.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13Y0.LIZLLL(java.lang.Object, java.lang.String, java.lang.Object[]):java.lang.String");
    }
}
