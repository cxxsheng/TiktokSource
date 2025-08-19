package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Gy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19516111Gy {
    public final Map<String, Object> LIZ;
    public final C19516011Gx LIZIZ;
    public final C21139117hC LIZJ;

    public C19516111Gy(String templateUrl, Map<String, ? extends Object> lynxCreateParams) {
        Intrinsics.checkNotNullParameter(templateUrl, "templateUrl");
        Intrinsics.checkNotNullParameter(lynxCreateParams, "lynxCreateParams");
        this.LIZ = lynxCreateParams;
        this.LIZIZ = new C19516011Gx(lynxCreateParams);
        this.LIZJ = new C21139117hC(templateUrl, lynxCreateParams);
    }
}
