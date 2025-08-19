package Y;

import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.impl.SimplifyPlayerImpl;

/* loaded from: classes36.dex */
public class ARunnableS0S1100200_40 implements Runnable {
    public final int $t;
    public long j2;
    public long j3;
    public Object l1;
    public String s0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS0S1100200_40 aRunnableS0S1100200_40) {
        float f;
        SimplifyPlayerImpl simplifyPlayerImpl = (SimplifyPlayerImpl) aRunnableS0S1100200_40.l1;
        long j = aRunnableS0S1100200_40.j2;
        long j2 = aRunnableS0S1100200_40.j3;
        String str = aRunnableS0S1100200_40.s0;
        OnUIPlayListener onUIPlayListener = simplifyPlayerImpl.C;
        if (j == 0) {
            f = 0.0f;
        } else {
            f = (j * 100.0f) / j2;
        }
        onUIPlayListener.onPlayProgressChange(f);
        simplifyPlayerImpl.C.onPlayProgressChange(str, j, j2);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void run$0(Y.ARunnableS0S1100200_40 r16) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ARunnableS0S1100200_40.run$0(Y.ARunnableS0S1100200_40):void");
    }

    public ARunnableS0S1100200_40(Object obj, long j, long j2, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.j2 = j;
        this.j3 = j2;
        this.s0 = str;
    }
}
