package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BeM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2214071BeM {
    public final String LIZ;
    public final String LIZIZ;
    public final Map<String, Object> LIZJ;

    public C2214071BeM(String merchantId, String cjAppId, Map<String, Object> eventParams) {
        Intrinsics.checkNotNullParameter(merchantId, "merchantId");
        Intrinsics.checkNotNullParameter(cjAppId, "cjAppId");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        this.LIZ = merchantId;
        this.LIZIZ = cjAppId;
        this.LIZJ = eventParams;
    }
}
