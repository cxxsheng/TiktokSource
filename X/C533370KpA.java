package X;

import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.mangguo.MangguoNetpi;
import com.ss.android.ugc.aweme.im.business.mangguo.answer.response.RecognizeSenseAnswerGetResponse;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import io.reactivex.Observable;

/* renamed from: X.0KpA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C533370KpA {
    public static final MangguoNetpi LIZ = (MangguoNetpi) PlatformAbility.LIZIZ.getNetwork().LIZ(MangguoNetpi.class, Constants.LIZ);

    public static Observable<RecognizeSenseAnswerGetResponse> LIZ(C533360Kp9 c533360Kp9) {
        int iIntValue;
        int iIntValue2;
        MangguoNetpi mangguoNetpi = LIZ;
        String strLJIIIIZZ = c533360Kp9.LJIIIIZZ();
        String strLJII = c533360Kp9.LJII();
        String strLJFF = c533360Kp9.LJFF();
        String strLJI = c533360Kp9.LJI();
        if (c533360Kp9.LIZ() == null) {
            iIntValue = 1;
        } else {
            iIntValue = c533360Kp9.LIZ().intValue();
        }
        Long lLIZJ = c533360Kp9.LIZJ();
        String strLIZIZ = c533360Kp9.LIZIZ();
        boolean z = false;
        if (c533360Kp9.LIZLLL() == null) {
            iIntValue2 = 0;
        } else {
            iIntValue2 = c533360Kp9.LIZLLL().intValue();
        }
        Long lLJIIIZ = c533360Kp9.LJIIIZ();
        if (c533360Kp9.LJ() == null || c533360Kp9.LJ().booleanValue()) {
            z = true;
        }
        return mangguoNetpi.queryAnswerInfo(strLJIIIIZZ, strLJII, strLJFF, strLJI, iIntValue, lLIZJ, strLIZIZ, iIntValue2, lLJIIIZ, z);
    }
}
