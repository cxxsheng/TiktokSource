package X;

import com.google.gson.Gson;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.191T, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C191T {
    public final C146D LIZ;
    public int LIZIZ;

    public C191T(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = provider;
        this.LIZIZ = -1;
    }

    public final void LIZ(C191Z c191z) {
        AwemeRawAd awemeRawAdLIZIZ;
        int i;
        int iLIZ = AnonymousClass1916.LIZ(this.LIZ, true, false);
        if (this.LIZIZ != iLIZ) {
            Gson gson = C191S.LIZ;
            Aweme aweme = this.LIZ.getAweme();
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            if (!C191S.LIZ(awemeRawAdLIZIZ)) {
                C191X c191xLIZJ = C191S.LIZJ(this.LIZ.getAweme());
                int i2 = c191xLIZJ.LIZIZ;
                int i3 = this.LIZIZ;
                if (i3 > 1) {
                    i = i3 - iLIZ;
                } else {
                    i = i2 - iLIZ;
                }
                int i4 = c191xLIZJ.LJFF;
                if (i4 > 0 && i4 - i > 0) {
                    C191S.LIZLLL(c191xLIZJ, i, c191z);
                    this.LIZIZ = iLIZ;
                }
                int i5 = c191xLIZJ.LJI;
                if (i5 > 0 && i5 - i > 0) {
                    C191S.LIZLLL(c191xLIZJ, i, c191z);
                    this.LIZIZ = iLIZ;
                }
            }
        }
    }
}
