package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ck3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2243081Ck3 {
    public final Aweme LIZ;
    public final User LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public Map<String, String> LJ;

    public C2243081Ck3(Aweme aweme, User user, String refText, String schema) {
        Map<String, String> msgExt = MapsKt__MapsKt.emptyMap();
        Intrinsics.checkNotNullParameter(refText, "refText");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(msgExt, "msgExt");
        this.LIZ = aweme;
        this.LIZIZ = user;
        this.LIZJ = refText;
        this.LIZLLL = schema;
        this.LJ = msgExt;
    }
}
