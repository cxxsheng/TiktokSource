package X;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Choreographer;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.android.ugc.playerkit.radar.StartFailed;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13YI, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13YI implements InterfaceC1664770tJY {
    public final void LIZIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ISimRadar(");
        sb.append("VideoViewComponent");
        sb.append(")");
        SimRadar.errorScan(StringBuilderCache.release(sb), str, new StartFailed(str2), new Object[0]);
    }

    public final void LIZ(View view, String str, String str2, String str3, String str4) {
        boolean z;
        String str5;
        String strSubstring;
        if (view.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        final C13YN c13ynLIZLLL = C13YK.LIZLLL(str3);
        if (c13ynLIZLLL != null && z != c13ynLIZLLL.LJIJ) {
            c13ynLIZLLL.LJIJ = z;
            if (z) {
                if (c13ynLIZLLL.LJIIIZ < 0) {
                    c13ynLIZLLL.LJIILL = true;
                }
            } else {
                c13ynLIZLLL.LJFF = SystemClock.elapsedRealtime();
                Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: X.0tyy
                    @Override // android.view.Choreographer.FrameCallback
                    public final void doFrame(long j) {
                        float f;
                        C13YN c13yn = c13ynLIZLLL;
                        if (!c13yn.LJIJ) {
                            c13yn.LJI = SystemClock.elapsedRealtime();
                            C1690440tyx c1690440tyx = c13ynLIZLLL.LJIIZILJ;
                            c1690440tyx.LIZJ = true;
                            float f2 = c1690440tyx.LIZ;
                            if (f2 == 0.0f) {
                                c1690440tyx.LIZ = 1.0f;
                                return;
                            }
                            if (c1690440tyx.LIZLLL == null || !C1690440tyx.LIZ(f2)) {
                                return;
                            }
                            if (Intrinsics.areEqual(c1690440tyx.LIZLLL, Boolean.TRUE)) {
                                f = c1690440tyx.LIZ;
                            } else {
                                f = 1 - c1690440tyx.LIZ;
                            }
                            c1690440tyx.LIZ = f;
                        }
                    }
                });
            }
        }
        if (TextUtils.isEmpty(str4)) {
            str4 = "From-Empty";
        }
        if (z) {
            str5 = "showCover";
        } else {
            str5 = "hideCover:";
        }
        if (TextUtils.isEmpty(str2)) {
            strSubstring = "";
        } else {
            strSubstring = str2.substring(0, Math.min(6, str2.length()));
        }
        if (TextUtils.isEmpty(str3)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ISimRadar(");
            sb.append(str);
            sb.append(")");
            SimRadar.keyScan(StringBuilderCache.release(sb), str5, strSubstring, str4);
            return;
        }
        SimRadar.analyzer().getClass();
        C13Y1 c13y1LIZ = C13XM.LIZ(str3);
        if (c13y1LIZ != null) {
            if (z) {
                c13y1LIZ.showCover();
            } else {
                c13y1LIZ.hideCover();
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ISimRadar(");
        sb2.append(str);
        sb2.append(")");
        SimRadar.keyScan(StringBuilderCache.release(sb2), str5, strSubstring, str3, str4);
    }
}
