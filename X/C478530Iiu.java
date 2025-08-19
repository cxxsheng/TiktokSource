package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Iiu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C478530Iiu {
    public static final /* synthetic */ int LJII = 0;
    public final String LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public JSONObject LJFF;
    public Boolean LJI;

    public C478530Iiu(String encrypteddata, String iv, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(encrypteddata, "encrypteddata");
        Intrinsics.checkNotNullParameter(iv, "iv");
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.LIZ = encrypteddata;
        this.LIZIZ = iv;
    }
}
