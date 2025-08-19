package X;

import android.view.Surface;
import com.bytedance.grecorder.UnityRecorderV2;
import com.bytedance.grecorder.base.api.IRecorderListener;
import com.bytedance.grecorder.base.log.RecorderLog;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0wQS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1784370wQS {
    public volatile int LIZ;
    public final RunnableC1784320wQN LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public IRecorderListener LJ;

    public final void LIZJ() {
        int i = this.LIZ;
        this.LIZ = 0;
        this.LIZIZ.LJFF();
        if (i <= 1) {
            this.LIZIZ.LIZ();
        }
        this.LIZLLL = 0L;
        IRecorderListener iRecorderListener = this.LJ;
        if (iRecorderListener != null) {
            iRecorderListener.onStop();
        }
    }

    public final void LIZIZ(Surface surface) {
        if (RecorderLog.LIZJ()) {
            RecorderLog.LIZ("GlRecorderCore", "startRecord");
        }
        this.LIZIZ.LJFF();
        this.LIZIZ.x = surface;
        this.LIZLLL = 0L;
        this.LIZ = 1;
    }

    public C1784370wQS(UnityRecorderV2 unityRecorderV2, C1784430wQY c1784430wQY, UnityRecorderV2 unityRecorderV22) {
        this.LIZIZ = new RunnableC1784320wQN(unityRecorderV2, c1784430wQY, unityRecorderV22);
    }

    public final void LIZ(int i, int i2, int i3, int i4) {
        RunnableC1784320wQN runnableC1784320wQN = this.LIZIZ;
        if (i3 <= 0) {
            runnableC1784320wQN.getClass();
            RecorderLog.LJFF("RgbaReaderBase", new IllegalArgumentException("Frame rate must be greater than 0."));
        }
        runnableC1784320wQN.b = i;
        runnableC1784320wQN.c = i2;
        runnableC1784320wQN.g = 1000 / i3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Frame rate is ");
        sb.append(i3);
        sb.append(", interval is ");
        sb.append(runnableC1784320wQN.g);
        sb.append(", w = ");
        sb.append(i);
        sb.append(" , h = ");
        sb.append(i2);
        RecorderLog.LIZ("RgbaReaderBase", StringBuilderCache.release(sb));
        runnableC1784320wQN.y = i4;
        this.LIZJ = 1000000000 / (i3 + 15);
    }
}
