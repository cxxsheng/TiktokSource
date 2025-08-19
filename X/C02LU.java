package X;

import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.02LU, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02LU implements C02LW {
    public static C02LU LIZIZ;
    public final C02LS LIZ;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.02LT] */
    @Override // X.C02LW
    public final C02LT LIZ(String pageUrl, InterfaceC618002Ml dataHolder) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        final C02LM c02lmLIZ = this.LIZ.LIZ(pageUrl, dataHolder);
        if (c02lmLIZ == null) {
            return null;
        }
        return new InterfaceC1537020pzV() { // from class: X.02LT
            @Override // X.InterfaceC1537020pzV
            public final boolean LIZ(String templateVersion) {
                Intrinsics.checkNotNullParameter(templateVersion, "templateVersion");
                return TextUtils.equals(c02lmLIZ.LIZ, templateVersion);
            }

            @Override // X.InterfaceC1537020pzV
            public final JSONObject LIZIZ(String pageUrl2, InterfaceC618002Ml dataHolder2, InterfaceC617402Mf bridge) {
                Intrinsics.checkNotNullParameter(pageUrl2, "pageUrl");
                Intrinsics.checkNotNullParameter(dataHolder2, "dataHolder");
                Intrinsics.checkNotNullParameter(bridge, "bridge");
                this.LIZ.LIZ.LIZIZ(pageUrl2, c02lmLIZ, dataHolder2, bridge);
                return c02lmLIZ.LIZJ;
            }
        };
    }

    public C02LU(String str, C02LO c02lo, C02LJ c02lj) {
        this.LIZ = c02lo;
    }
}
