package X;

import android.view.ViewGroup;
import com.GlobalProxyLancet;

/* renamed from: X.0GhN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C426620GhN implements InterfaceC426630GhO {
    public final /* synthetic */ C426610GhM LIZ;

    public C426620GhN(C426610GhM c426610GhM) {
        this.LIZ = c426610GhM;
    }

    public final void LIZ(int i, boolean z) {
        int i2;
        int i3;
        C426610GhM c426610GhM = this.LIZ;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) c426610GhM.c.getLayoutParams();
        int i4 = 1;
        if (C0RKJ.LIZ(c426610GhM.b.getContext())) {
            int i5 = marginLayoutParams.leftMargin;
            if (z) {
                i4 = -1;
            }
            i2 = i5 + (i * i4);
            i3 = marginLayoutParams.rightMargin;
        } else {
            i2 = marginLayoutParams.leftMargin;
            int i6 = marginLayoutParams.rightMargin;
            if (!z) {
                i4 = -1;
            }
            i3 = (i * i4) + i6;
        }
        marginLayoutParams.leftMargin = i2;
        marginLayoutParams.rightMargin = i3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c426610GhM.c, marginLayoutParams);
    }
}
