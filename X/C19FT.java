package X;

import android.content.Context;
import android.os.Build;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.19FT, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19FT implements InterfaceC1449520niN {
    public final Context LIZ;
    public final FragmentManager LIZIZ;
    public final C19FW LIZJ;

    @Override // X.InterfaceC1449520niN
    public final void show() {
        this.LIZJ.show(this.LIZIZ, "live_landing_page");
        this.LIZIZ.executePendingTransactions();
        C21546919Ea.LIZ++;
        if (C0HHR.LIZIZ(this.LIZ)) {
            if (Build.VERSION.SDK_INT >= 28) {
                View view = this.LIZJ.getView();
                if (view != null) {
                    view.setAccessibilityPaneTitle(this.LIZ.getResources().getString(R.string.__res_0x7f11519c));
                    return;
                }
                return;
            }
            View view2 = this.LIZJ.getView();
            if (view2 == null) {
                return;
            }
            view2.announceForAccessibility(this.LIZ.getResources().getString(R.string.__res_0x7f11519c));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x05a9  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x05bb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x019e A[PHI: r25
      0x019e: PHI (r25v4 android.os.Bundle) = (r25v0 android.os.Bundle), (r25v2 android.os.Bundle), (r25v6 android.os.Bundle) binds: [B:99:0x01fe, B:115:0x023a, B:83:0x019c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C19FT(android.content.Context r31, android.os.Bundle r32, androidx.fragment.app.FragmentManager r33) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19FT.<init>(android.content.Context, android.os.Bundle, androidx.fragment.app.FragmentManager):void");
    }
}
