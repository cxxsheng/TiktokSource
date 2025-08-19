package X;

import android.animation.Animator;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZcY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C907750ZcY {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final ILivePlayerClient LIZ;
    public Animator LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public int LJ;
    public String LJFF;
    public boolean LJI;
    public boolean LJII;

    public C907750ZcY(ILivePlayerClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.LIZ = client;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(boolean r5, float r6, float r7, int r8, java.lang.String r9, boolean r10) {
        /*
            r4 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "minVolume="
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = ", duration="
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = ", hasFirstFrame="
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C0ZYQ.LIZ(r0)
            android.animation.Animator r0 = r4.LIZIZ
            r2 = 1
            r1 = 0
            if (r0 == 0) goto L35
            boolean r0 = r0.isRunning()
            if (r0 != r2) goto L35
            java.lang.String r0 = "return for duplicated call"
            X.C0ZYQ.LIZ(r0)
            return
        L35:
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r0 = r4.LIZ
            boolean r0 = r0.isMute()
            if (r0 != 0) goto L42
            java.lang.String r0 = "player is not mute"
            X.C0ZYQ.LIZ(r0)
        L42:
            if (r10 != 0) goto L51
            r4.LJII = r2
            r4.LIZJ = r6
            r4.LIZLLL = r7
            r4.LJ = r8
            r4.LJFF = r9
            r4.LJI = r5
            return
        L51:
            r4.LJII = r1
            if (r5 == 0) goto L5b
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r0 = r4.LIZ
            float r7 = r0.curPlayerVolume()
        L5b:
            int r0 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r0 < 0) goto L60
            return
        L60:
            if (r9 == 0) goto L69
            int r0 = r9.hashCode()
            switch(r0) {
                case -1177812156: goto L97;
                case -1102672091: goto La5;
                case 96385: goto Lb3;
                case 99330: goto Lc1;
                default: goto L69;
            }
        L69:
            r3 = 0
        L6a:
            r0 = 2
            float[] r0 = new float[r0]
            r0[r1] = r6
            r0[r2] = r7
            android.animation.ValueAnimator r2 = android.animation.ValueAnimator.ofFloat(r0)
            long r0 = (long) r8
            r2.setDuration(r0)
            Y.AUListenerS207S0100000_22 r1 = new Y.AUListenerS207S0100000_22
            r0 = 23
            r1.<init>(r4, r0)
            r2.addUpdateListener(r1)
            r4.LIZIZ = r2
            if (r3 == 0) goto L8a
            r2.setInterpolator(r3)
        L8a:
            android.animation.Animator r0 = r4.LIZIZ
            if (r0 == 0) goto L91
            r0.start()
        L91:
            java.lang.String r0 = "fade in animator start"
            X.C0ZYQ.LIZ(r0)
            return
        L97:
            java.lang.String r0 = "acc_dec"
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L69
            android.view.animation.AccelerateDecelerateInterpolator r3 = new android.view.animation.AccelerateDecelerateInterpolator
            r3.<init>()
            goto L6a
        La5:
            java.lang.String r0 = "linear"
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L69
            android.view.animation.LinearInterpolator r3 = new android.view.animation.LinearInterpolator
            r3.<init>()
            goto L6a
        Lb3:
            java.lang.String r0 = "acc"
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L69
            android.view.animation.AccelerateInterpolator r3 = new android.view.animation.AccelerateInterpolator
            r3.<init>()
            goto L6a
        Lc1:
            java.lang.String r0 = "dec"
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L69
            android.view.animation.DecelerateInterpolator r3 = new android.view.animation.DecelerateInterpolator
            r3.<init>()
            goto L6a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C907750ZcY.LIZ(boolean, float, float, int, java.lang.String, boolean):void");
    }
}
