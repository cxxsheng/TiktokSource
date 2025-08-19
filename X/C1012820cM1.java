package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cM1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1012820cM1 {
    public static void LIZ(InterfaceC1012830cM2 interfaceC1012830cM2, Aweme aweme) {
        boolean zLJIILLIIL;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        boolean zIsEmpty = TextUtils.isEmpty(aweme.getExposureTextOnCover());
        if (interfaceC1012830cM2.LLILIL()) {
            zLJIILLIIL = C1012790cLy.LIZIZ.LIZ();
        } else {
            zLJIILLIIL = C1006140cBF.LJIILLIIL();
        }
        if (!zLJIILLIIL || TextUtils.isEmpty(aweme.getDistance()) || !zIsEmpty || (!SimpleLocationHelper.Companion.isLocationEnabled() && aweme.getDistanceType() == 0)) {
            interfaceC1012830cM2.LLZZZIL().setVisibility(8);
            interfaceC1012830cM2.v0().setVisibility(8);
        } else {
            interfaceC1012830cM2.LLZZZIL().setVisibility(0);
            interfaceC1012830cM2.v0().setVisibility(0);
            interfaceC1012830cM2.v0().setText(aweme.getDistance());
        }
    }
}
