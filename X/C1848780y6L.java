package X;

import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y6L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1848780y6L {
    public final User LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final HashMap<String, String> LJ;

    public C1848780y6L(User user, String previousPage, boolean z, String qrCodeStyle, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(qrCodeStyle, "qrCodeStyle");
        this.LIZ = user;
        this.LIZIZ = previousPage;
        this.LIZJ = z;
        this.LIZLLL = qrCodeStyle;
        this.LJ = map;
    }
}
