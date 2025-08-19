package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mVR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1403060mVR {
    public static final boolean LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        return Intrinsics.areEqual(aweme.getOtherParam("key_aggregation_fake_aweme"), Boolean.TRUE);
    }

    public static final boolean LIZJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        return Intrinsics.areEqual(aweme.getOtherParam("MOMENT_LOAD_FROM_CACHE"), Boolean.TRUE);
    }

    public static final InterfaceC1400690mRc LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (aweme.cfItemType != 1 && !C21629519e6.LJJLIIIJL(aweme)) {
            if (aweme.cfItemType != 7 && !C21629519e6.LJJLIIIJJI(aweme)) {
                if (aweme.cfItemType != 8 && !C21629519e6.LJJLIIIJILLIZJL(aweme)) {
                    if (aweme.cfItemType != 9 && !C21629519e6.LJJLIIIJ(aweme)) {
                        int i = aweme.cfItemType;
                        if (i == -3) {
                            return C1402590mUg.LIZJ;
                        }
                        if (i == -2) {
                            return C1402600mUh.LIZJ;
                        }
                        if (i == -1) {
                            return C1402610mUi.LIZJ;
                        }
                        return new C2397081Ilr(aweme, null);
                    }
                    return new C1406650mbE(aweme, null);
                }
                return new C1403070mVS(aweme, null);
            }
            return new C2397131Ilw(aweme, null);
        }
        return new C2397111Ilu(aweme, null);
    }
}
