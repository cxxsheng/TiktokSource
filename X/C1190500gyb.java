package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gyb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1190500gyb extends C1190620gyn implements C0ZH1 {
    public final Map<String, C891240Yr1> c = new LinkedHashMap();

    @Override // X.C0ZH1
    public final C891240Yr1 eS(String identification) {
        Intrinsics.checkNotNullParameter(identification, "identification");
        C891240Yr1 c891240Yr1 = (C891240Yr1) ((LinkedHashMap) this.c).get(identification);
        if (c891240Yr1 != null) {
            this.c.remove(identification);
        }
        return c891240Yr1;
    }

    @Override // X.C0ZH1
    public final void Hu(String identification, C891240Yr1 savedState) {
        Intrinsics.checkNotNullParameter(identification, "identification");
        Intrinsics.checkNotNullParameter(savedState, "savedState");
        this.c.put(identification, savedState);
    }
}
