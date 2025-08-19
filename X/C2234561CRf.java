package X;

import android.view.Choreographer;
import com.bytedance.highperformanceview.fps.unify.FpsConfig;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CRf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2234561CRf {
    public static boolean LIZ;
    public static final ChoreographerFrameCallbackC2234571CRg LIZIZ = new Choreographer.FrameCallback() { // from class: X.1CRg
        public int a;
        public long b;
        public boolean c;
        public long d;

        public final void LIZ(FpsConfig fpsConfig) {
            boolean z;
            if (!fpsConfig.drawFrameStart$library_release(this.b) && !this.c) {
                z = false;
            } else {
                z = true;
            }
            this.c = z;
        }

        public final boolean LIZIZ(FpsConfig fpsConfig) {
            if (this.d % fpsConfig.getStep() != 0 && this.b - fpsConfig.getLastDrawTimeNanos() <= fpsConfig.getDurationNanos()) {
                return false;
            }
            return true;
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            int i;
            this.b = j;
            this.d++;
            this.c = false;
            if (C2370111HjS.LIZIZ) {
                StringBuilder sb = new StringBuilder();
                sb.append(String.valueOf(this.d));
                C2234561CRf.LIZ(sb, this.d, this.b, FpsConfig.FPS_30);
                C2234561CRf.LIZ(sb, this.d, this.b, FpsConfig.FPS_15);
                C2234561CRf.LIZ(sb, this.d, this.b, FpsConfig.FPS_10);
            }
            FpsConfig fpsConfig = FpsConfig.FPS_15;
            if (LIZIZ(fpsConfig)) {
                LIZ(fpsConfig);
                LIZ(FpsConfig.FPS_30);
                FpsConfig fpsConfig2 = FpsConfig.FPS_10;
                if (LIZIZ(fpsConfig2)) {
                    LIZ(fpsConfig2);
                }
            } else {
                FpsConfig fpsConfig3 = FpsConfig.FPS_10;
                if (LIZIZ(fpsConfig3)) {
                    LIZ(fpsConfig3);
                    LIZ(FpsConfig.FPS_30);
                } else {
                    FpsConfig fpsConfig4 = FpsConfig.FPS_30;
                    if (LIZIZ(fpsConfig4)) {
                        LIZ(fpsConfig4);
                    }
                }
            }
            if (this.c) {
                i = 0;
            } else {
                i = this.a + 1;
            }
            this.a = i;
            if (i < 30) {
                Choreographer.getInstance().postFrameCallbackDelayed(this, 3L);
                return;
            }
            this.d = 0L;
            this.a = 0;
            C2234561CRf.LIZ = false;
        }
    };

    public static boolean LIZ(StringBuilder sb, long j, long j2, FpsConfig fpsConfig) {
        boolean z;
        boolean z2;
        String strRelease;
        if (j % fpsConfig.getStep() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (j2 - fpsConfig.getLastDrawTimeNanos() > fpsConfig.getDurationNanos()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z || z2) {
            sb.append(Intrinsics.stringPlus(" ", fpsConfig.name()));
            if (z) {
                strRelease = ":mod";
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(":gap(");
                sb2.append(j2 - fpsConfig.getLastDrawTimeNanos());
                sb2.append(')');
                strRelease = StringBuilderCache.release(sb2);
            }
            sb.append(strRelease);
            if (z || z2) {
                return true;
            }
            return false;
        }
        return false;
    }
}
