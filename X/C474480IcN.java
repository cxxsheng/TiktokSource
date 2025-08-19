package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IcN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C474480IcN {
    public static final /* synthetic */ int LJ = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public C474480IcN(String accessKeyId, String secretAccessKey, String serviceID, String sessionToken, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(accessKeyId, "accessKeyId");
        Intrinsics.checkNotNullParameter(secretAccessKey, "secretAccessKey");
        Intrinsics.checkNotNullParameter(serviceID, "serviceID");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.LIZ = accessKeyId;
        this.LIZIZ = secretAccessKey;
        this.LIZJ = serviceID;
        this.LIZLLL = sessionToken;
    }
}
