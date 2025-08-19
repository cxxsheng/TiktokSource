package X;

import com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService;
import com.ss.android.ugc.aweme.commerce_challenge_impl.service.CommerceChallengeServiceImpl;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kyr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1344420kyr extends AbstractC942680aWt {
    @Override // X.AbstractC942680aWt
    public final String LIZJ() {
        return "challenge";
    }

    @Override // X.AbstractC942680aWt
    public final boolean LIZIZ(ScanResult data) {
        ICommerceChallengeService iCommerceChallengeServiceLJJ;
        Intrinsics.checkNotNullParameter(data, "data");
        String result = data.getResult();
        if (result != null && (iCommerceChallengeServiceLJJ = CommerceChallengeServiceImpl.LJJ()) != null) {
            iCommerceChallengeServiceLJJ.LIZLLL(result, data.LJFF, data.LJI);
            Boolean bool = Boolean.TRUE;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }
        return false;
    }
}
