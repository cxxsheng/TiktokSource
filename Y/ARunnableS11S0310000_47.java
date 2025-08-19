package Y;

import X.AbstractC2211781Baf;
import com.byted.cast.common.source.ServiceInfo;
import com.ss.cast.command.bean.api.BaseCmd;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class ARunnableS11S0310000_47 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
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

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0025, code lost:
    
        if (r1 == r3.LIZJ) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void run$0(Y.ARunnableS11S0310000_47 r8) throws org.json.JSONException {
        /*
            java.lang.Object r7 = r8.l0
            X.1Baf r7 = (X.AbstractC2211781Baf) r7
            java.lang.Object r6 = r8.l1
            com.byted.cast.common.source.ServiceInfo r6 = (com.byted.cast.common.source.ServiceInfo) r6
            java.lang.Object r5 = r8.l2
            com.ss.cast.command.bean.api.BaseCmd r5 = (com.ss.cast.command.bean.api.BaseCmd) r5
            boolean r4 = r8.z3
            if (r6 == 0) goto L27
            r0 = r7
            X.1BaS r0 = (X.C2211651BaS) r0
            X.1Bab r3 = r0.LJJIII
            if (r3 == 0) goto L2b
            java.lang.String r2 = r6.ip
            int r1 = r6.port
            java.lang.String r0 = r3.LIZIZ
            boolean r0 = android.text.TextUtils.equals(r2, r0)
            if (r0 == 0) goto L2b
            int r0 = r3.LIZJ
            if (r1 != r0) goto L2b
        L27:
            r7.LJIIIIZZ(r5, r4)
            return
        L2b:
            r7.LJIIJ(r6, r5, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ARunnableS11S0310000_47.run$0(Y.ARunnableS11S0310000_47):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0025, code lost:
    
        if (r1 == r3.LIZJ) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void run$1(Y.ARunnableS11S0310000_47 r8) throws org.json.JSONException {
        /*
            java.lang.Object r7 = r8.l0
            X.1Baf r7 = (X.AbstractC2211781Baf) r7
            java.lang.Object r6 = r8.l1
            com.byted.cast.common.source.ServiceInfo r6 = (com.byted.cast.common.source.ServiceInfo) r6
            java.lang.Object r5 = r8.l2
            com.ss.cast.command.bean.api.BaseCmd r5 = (com.ss.cast.command.bean.api.BaseCmd) r5
            boolean r4 = r8.z3
            if (r6 == 0) goto L27
            r0 = r7
            X.1BaS r0 = (X.C2211651BaS) r0
            X.1Bab r3 = r0.LJJIII
            if (r3 == 0) goto L2b
            java.lang.String r2 = r6.ip
            int r1 = r6.port
            java.lang.String r0 = r3.LIZIZ
            boolean r0 = android.text.TextUtils.equals(r2, r0)
            if (r0 == 0) goto L2b
            int r0 = r3.LIZJ
            if (r1 != r0) goto L2b
        L27:
            r7.LJIIIIZZ(r5, r4)
            return
        L2b:
            r7.LJIIJ(r6, r5, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ARunnableS11S0310000_47.run$1(Y.ARunnableS11S0310000_47):void");
    }

    public ARunnableS11S0310000_47(AbstractC2211781Baf abstractC2211781Baf, ServiceInfo serviceInfo, BaseCmd baseCmd, boolean z, int i) {
        this.$t = i;
        this.l0 = abstractC2211781Baf;
        this.l1 = serviceInfo;
        this.l2 = baseCmd;
        this.z3 = z;
    }
}
