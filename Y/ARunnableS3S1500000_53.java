package Y;

import X.C0QQ5;
import X.C0QXO;
import X.C756160Ted;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.vesdk.VEUtils;

/* loaded from: classes50.dex */
public class ARunnableS3S1500000_53 implements Runnable {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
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

    public static final void run$0(ARunnableS3S1500000_53 aRunnableS3S1500000_53) {
        boolean z;
        DmtTextView dmtTextView = (DmtTextView) aRunnableS3S1500000_53.l1;
        C0QQ5 c0qq5 = (C0QQ5) aRunnableS3S1500000_53.l2;
        C0QXO c0qxo = (C0QXO) aRunnableS3S1500000_53.l3;
        String str = aRunnableS3S1500000_53.s0;
        C756160Ted c756160Ted = (C756160Ted) aRunnableS3S1500000_53.l4;
        C756160Ted c756160Ted2 = (C756160Ted) aRunnableS3S1500000_53.l5;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("progress: ");
        sb.append(c0qq5.getProgress());
        sb.append("\nin:");
        sb.append(c0qxo.g.getFileLocalUriPath());
        sb.append("\nout:");
        sb.append(str);
        sb.append("\nabs:");
        sb.append(FileAdapterUtils.LJIIJ(c0qxo.g));
        sb.append("\nmimetype:");
        sb.append(c756160Ted.LJIILIIL);
        sb.append(" codec: ");
        sb.append(VEUtils.getVideoEncodeTypeByID(c756160Ted.LJIIIIZZ));
        sb.append("\nin res:");
        sb.append(c756160Ted.LIZ);
        sb.append(" x ");
        sb.append(c756160Ted.LIZIZ);
        sb.append(" fps:");
        sb.append(c756160Ted.LJII);
        sb.append(" rotation:");
        sb.append(c756160Ted.LIZLLL);
        sb.append("\nout res:");
        sb.append(c756160Ted2.LIZ);
        sb.append(" x ");
        sb.append(c756160Ted2.LIZIZ);
        sb.append(" fps:");
        sb.append(c756160Ted2.LJII);
        sb.append(" rotation:");
        sb.append(c756160Ted.LIZLLL);
        sb.append("\nVE import:");
        if (c756160Ted.LJIILJJIL == 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append("\nFast import:");
        sb.append(c756160Ted.LIZ());
        dmtTextView.setText(StringBuilderCache.release(sb));
    }

    public static final void run$1(ARunnableS3S1500000_53 aRunnableS3S1500000_53) {
        boolean z;
        DmtTextView dmtTextView = (DmtTextView) aRunnableS3S1500000_53.l1;
        C0QQ5 c0qq5 = (C0QQ5) aRunnableS3S1500000_53.l2;
        C0QXO c0qxo = (C0QXO) aRunnableS3S1500000_53.l3;
        String str = aRunnableS3S1500000_53.s0;
        C756160Ted c756160Ted = (C756160Ted) aRunnableS3S1500000_53.l4;
        C756160Ted c756160Ted2 = (C756160Ted) aRunnableS3S1500000_53.l5;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("progress: ");
        sb.append(c0qq5.getProgress());
        sb.append("\nin:");
        sb.append(c0qxo.g.getFileLocalUriPath());
        sb.append("\nout:");
        sb.append(str);
        sb.append("\nabs:");
        sb.append(FileAdapterUtils.LJIIJ(c0qxo.g));
        sb.append("\nmimetype:");
        sb.append(c756160Ted.LJIILIIL);
        sb.append(" codec: ");
        sb.append(VEUtils.getVideoEncodeTypeByID(c756160Ted.LJIIIIZZ));
        sb.append("\nin res:");
        sb.append(c756160Ted.LIZ);
        sb.append(" x ");
        sb.append(c756160Ted.LIZIZ);
        sb.append(" fps:");
        sb.append(c756160Ted.LJII);
        sb.append(" rotation:");
        sb.append(c756160Ted.LIZLLL);
        sb.append("\nout res:");
        sb.append(c756160Ted2.LIZ);
        sb.append(" x ");
        sb.append(c756160Ted2.LIZIZ);
        sb.append(" fps:");
        sb.append(c756160Ted2.LJII);
        sb.append(" rotation:");
        sb.append(c756160Ted.LIZLLL);
        sb.append("\nVE import:");
        if (c756160Ted.LJIILJJIL == 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append("\nFast import:");
        sb.append(c756160Ted.LIZ());
        dmtTextView.setText(StringBuilderCache.release(sb));
    }

    public ARunnableS3S1500000_53(DmtTextView dmtTextView, C0QQ5 c0qq5, C0QXO c0qxo, String str, C756160Ted c756160Ted, C756160Ted c756160Ted2, int i) {
        this.$t = i;
        this.l1 = dmtTextView;
        this.l2 = c0qq5;
        this.l3 = c0qxo;
        this.s0 = str;
        this.l4 = c756160Ted;
        this.l5 = c756160Ted2;
    }
}
