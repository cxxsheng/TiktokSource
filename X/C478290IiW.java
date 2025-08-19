package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IiW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C478290IiW {
    public static final /* synthetic */ int LJFF = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public String LIZLLL;
    public String LJ;

    public C478290IiW(String signature, String encrypteddata, String iv, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(signature, "signature");
        Intrinsics.checkNotNullParameter(encrypteddata, "encrypteddata");
        Intrinsics.checkNotNullParameter(iv, "iv");
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.LIZ = signature;
        this.LIZIZ = encrypteddata;
        this.LIZJ = iv;
    }
}
