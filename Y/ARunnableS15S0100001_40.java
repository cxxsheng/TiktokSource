package Y;

import X.C13ZJ;
import com.ss.android.ugc.aweme.player.sdk.impl.SimplifyPlayerImpl;

/* loaded from: classes36.dex */
public class ARunnableS15S0100001_40 implements Runnable {
    public final int $t;
    public float f1;
    public Object l0;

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

    public static final void run$0(ARunnableS15S0100001_40 aRunnableS15S0100001_40) {
        C13ZJ c13zj = (C13ZJ) aRunnableS15S0100001_40.l0;
        c13zj.d.setPlaySpeed(aRunnableS15S0100001_40.f1);
    }

    public static final void run$1(ARunnableS15S0100001_40 aRunnableS15S0100001_40) {
        ((SimplifyPlayerImpl) aRunnableS15S0100001_40.l0).seekTo(aRunnableS15S0100001_40.f1);
    }

    public ARunnableS15S0100001_40(Object obj, float f, int i) {
        this.$t = i;
        this.l0 = obj;
        this.f1 = f;
    }
}
