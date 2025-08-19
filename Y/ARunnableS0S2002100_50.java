package Y;

import com.ss.android.agilelogger.ALog;

/* loaded from: classes47.dex */
public class ARunnableS0S2002100_50 implements Runnable {
    public final int $t;
    public int i2;
    public int i3;
    public long j4;
    public String s0;
    public String s1;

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

    public static final void run$0(ARunnableS0S2002100_50 aRunnableS0S2002100_50) {
        ALog.writeAsyncLog(aRunnableS0S2002100_50.i2, aRunnableS0S2002100_50.s0, aRunnableS0S2002100_50.s1, aRunnableS0S2002100_50.i3, aRunnableS0S2002100_50.j4);
    }

    public static final void run$1(ARunnableS0S2002100_50 aRunnableS0S2002100_50) {
        ALog.writeAsyncLog(aRunnableS0S2002100_50.i2, aRunnableS0S2002100_50.s0, aRunnableS0S2002100_50.s1, aRunnableS0S2002100_50.i3, aRunnableS0S2002100_50.j4);
    }

    public ARunnableS0S2002100_50(int i, int i2, long j, String str, String str2, int i3) {
        this.$t = i3;
        this.i2 = i;
        this.s0 = str;
        this.s1 = str2;
        this.i3 = i2;
        this.j4 = j;
    }
}
