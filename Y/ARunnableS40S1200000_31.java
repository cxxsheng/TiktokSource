package Y;

import X.C1506630pCU;
import android.content.Context;
import org.json.JSONException;

/* loaded from: classes26.dex */
public class ARunnableS40S1200000_31 implements Runnable {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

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

    /* JADX WARN: Removed duplicated region for block: B:6:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void run$0(Y.ARunnableS40S1200000_31 r5) throws org.json.JSONException {
        /*
            java.lang.Object r4 = r5.l1
            android.content.Context r4 = (android.content.Context) r4
            java.lang.String r2 = r5.s0
            java.lang.Object r3 = r5.l2
            X.0pCa r3 = (X.InterfaceC1506690pCa) r3
            java.lang.String r0 = "$iReturn"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.ies.android.base.runtime.depend.IHostStyleUIDepend r1 = X.C1544500qBZ.LJ
            if (r1 == 0) goto L1e
            java.lang.String r0 = "message"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.Boolean r0 = r1.showToast(r4, r2)
            if (r0 != 0) goto L26
        L1e:
            r0 = 0
            android.widget.Toast r0 = android.widget.Toast.makeText(r4, r2, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(r0)
        L26:
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r1 = "code"
            r0 = 1
            r2.put(r1, r0)
            r3.onRawSuccess(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ARunnableS40S1200000_31.run$0(Y.ARunnableS40S1200000_31):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void run$1(Y.ARunnableS40S1200000_31 r5) throws org.json.JSONException {
        /*
            java.lang.Object r4 = r5.l1
            android.content.Context r4 = (android.content.Context) r4
            java.lang.String r2 = r5.s0
            java.lang.Object r3 = r5.l2
            X.0pCa r3 = (X.InterfaceC1506690pCa) r3
            java.lang.String r0 = "$iReturn"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.ies.android.base.runtime.depend.IHostStyleUIDepend r1 = X.C1544500qBZ.LJ
            if (r1 == 0) goto L1e
            java.lang.String r0 = "message"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.Boolean r0 = r1.showToast(r4, r2)
            if (r0 != 0) goto L26
        L1e:
            r0 = 0
            android.widget.Toast r0 = android.widget.Toast.makeText(r4, r2, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(r0)
        L26:
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r1 = "code"
            r0 = 1
            r2.put(r1, r0)
            r3.onRawSuccess(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ARunnableS40S1200000_31.run$1(Y.ARunnableS40S1200000_31):void");
    }

    public ARunnableS40S1200000_31(Context context, String str, C1506630pCU c1506630pCU, int i) {
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
        this.l2 = c1506630pCU;
    }
}
