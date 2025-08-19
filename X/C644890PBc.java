package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0PBc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C644890PBc {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public final int LIZLLL;

    public C644890PBc() {
        this(0, 0);
    }

    public final boolean LIZIZ() {
        int i = this.LIZ;
        if (i == 1 && i == this.LIZIZ) {
            return true;
        }
        return false;
    }

    public final boolean LIZ(int i) {
        if (i == 1) {
            if (i != this.LIZ || i != this.LIZIZ) {
                if (i != this.LIZIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("start change, currentState: ");
                    sb.append(this.LIZIZ);
                    sb.append(", newState: ");
                    sb.append(i);
                    ALogger.i("SpeechRecognitionAedState", StringBuilderCache.release(sb));
                    this.LIZIZ = i;
                    if (this.LIZ != i) {
                        return false;
                    }
                }
                int i2 = this.LIZ;
                int i3 = this.LIZIZ;
                if (i2 != i3 && i3 == i) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("update state, targetState: ");
                    sb2.append(this.LIZ);
                    sb2.append(", newState: ");
                    sb2.append(i);
                    ALogger.i("SpeechRecognitionAedState", StringBuilderCache.release(sb2));
                    this.LIZ = i;
                    return true;
                }
            }
        } else {
            if (i == this.LIZ && i == this.LIZIZ) {
                return false;
            }
            if (i == this.LIZIZ) {
                this.LIZJ++;
            } else {
                this.LIZJ = 1;
            }
            this.LIZIZ = i;
            if (this.LIZJ == this.LIZLLL) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.LIZLLL);
                sb3.append(" times change, new state: ");
                sb3.append(i);
                sb3.append(", currentState: ");
                sb3.append(this.LIZIZ);
                ALogger.i("SpeechRecognitionAedState", StringBuilderCache.release(sb3));
                this.LIZ = this.LIZIZ;
                return true;
            }
        }
        return false;
    }

    public C644890PBc(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZLLL = C668970Q5s.LJIJ().LIZ();
    }
}
