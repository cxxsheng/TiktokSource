package X;

import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.tools.extension.SupportedBusiness;

/* renamed from: X.0RaC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public class C702450RaC implements InterfaceC702510RaI {
    public final /* synthetic */ ShortVideoContext LIZ;

    public C702450RaC(ShortVideoContext shortVideoContext) {
        this.LIZ = shortVideoContext;
    }

    @Override // X.InterfaceC702510RaI
    public final void LIZ(SupportedBusiness supportedBusiness, String str) {
        int i = C702480RaF.LIZ[supportedBusiness.ordinal()];
        if (i != 1) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        if (i == 6) {
                            this.LIZ.V3.g = str;
                            return;
                        }
                        return;
                    }
                    this.LIZ.V3.f = str;
                    return;
                }
                this.LIZ.V3.e = str;
                return;
            }
            this.LIZ.V3.c = str;
            return;
        }
        this.LIZ.V3.a = str;
    }
}
