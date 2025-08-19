package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1C7h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2229381C7h {
    public static final /* synthetic */ int LJ = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public C2229381C7h(String openid, String secuid, String userimg, String nickname, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(openid, "openid");
        Intrinsics.checkNotNullParameter(secuid, "secuid");
        Intrinsics.checkNotNullParameter(userimg, "userimg");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.LIZ = openid;
        this.LIZIZ = secuid;
        this.LIZJ = userimg;
        this.LIZLLL = nickname;
    }
}
