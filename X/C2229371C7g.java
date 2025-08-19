package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1C7g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2229371C7g {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final long LJI;
    public Integer LJII;
    public String LJIIIIZZ;

    public C2229371C7g(String datatype, String value, String openid, String secuid, String userimg, String nickname, long j, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(datatype, "datatype");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(openid, "openid");
        Intrinsics.checkNotNullParameter(secuid, "secuid");
        Intrinsics.checkNotNullParameter(userimg, "userimg");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.LIZ = datatype;
        this.LIZIZ = value;
        this.LIZJ = openid;
        this.LIZLLL = secuid;
        this.LJ = userimg;
        this.LJFF = nickname;
        this.LJI = j;
    }
}
