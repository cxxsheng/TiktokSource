package X;

import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.tools.extension.SupportedBusiness;

/* renamed from: X.0RaD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C702460RaD implements InterfaceC702520RaJ {
    public final /* synthetic */ ShortVideoContext LIZ;

    public C702460RaD(ShortVideoContext shortVideoContext) {
        this.LIZ = shortVideoContext;
    }

    @Override // X.InterfaceC702520RaJ
    public final String LIZ(SupportedBusiness supportedBusiness) {
        int i = C702480RaF.LIZ[supportedBusiness.ordinal()];
        if (i != 1) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        if (i != 6) {
                            return null;
                        }
                        return this.LIZ.V3.g;
                    }
                    return this.LIZ.V3.f;
                }
                return this.LIZ.V3.e;
            }
            return this.LIZ.V3.c;
        }
        return this.LIZ.V3.a;
    }
}
