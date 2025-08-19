package X;

import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.tools.extension.SupportedBusiness;

/* renamed from: X.0TL4, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TL4 implements InterfaceC702510RaI {
    public final /* synthetic */ BaseShortVideoContext LIZ;

    public C0TL4(BaseShortVideoContext baseShortVideoContext) {
        this.LIZ = baseShortVideoContext;
    }

    @Override // X.InterfaceC702510RaI
    public final void LIZ(SupportedBusiness supportedBusiness, String str) {
        int i = C702480RaF.LIZ[supportedBusiness.ordinal()];
        if (i != 1) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        if (i == 6) {
                            this.LIZ.globalData = str;
                            return;
                        }
                        return;
                    }
                    this.LIZ.techData = str;
                    return;
                }
                this.LIZ.ugData = str;
                return;
            }
            this.LIZ.poiData = str;
            return;
        }
        this.LIZ.setMainBusinessData(str);
    }
}
