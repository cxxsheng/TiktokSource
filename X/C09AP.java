package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09AP, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09AP {
    public final HashMap<String, String> LIZ;
    public final Uri.Builder LIZIZ;
    public final Uri.Builder LIZJ;
    public final HashMap<String, String> LIZLLL;

    public final Uri LIZIZ() {
        HashMap<String, String> map;
        if (this.LIZJ != null && (map = this.LIZLLL) != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.LIZJ.appendQueryParameter(entry.getKey(), entry.getValue());
            }
            this.LIZ.put("url", this.LIZJ.build().toString());
        }
        for (Map.Entry<String, String> entry2 : this.LIZ.entrySet()) {
            this.LIZIZ.appendQueryParameter(entry2.getKey(), entry2.getValue());
        }
        Uri uriBuild = this.LIZIZ.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    public final void LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.put(key, ProfileManager.VERSION);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C09AP(android.net.Uri.Builder r4, java.util.HashMap r5) {
        /*
            r3 = this;
            java.lang.String r0 = "paramsMap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "uriBuilder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r3.<init>()
            r3.LIZ = r5
            r3.LIZIZ = r4
            java.lang.String r0 = "url"
            java.lang.Object r0 = r5.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            r2 = 0
            if (r0 == 0) goto L35
            android.net.Uri r1 = android.net.Uri.parse(r0)
            if (r1 == 0) goto L36
            java.util.HashMap r0 = X.C09AQ.LIZ(r1)
        L26:
            r3.LIZLLL = r0
            if (r1 == 0) goto L32
            android.net.Uri$Builder r0 = r1.buildUpon()
            android.net.Uri$Builder r2 = r0.clearQuery()
        L32:
            r3.LIZJ = r2
            return
        L35:
            r1 = r2
        L36:
            r0 = r2
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C09AP.<init>(android.net.Uri$Builder, java.util.HashMap):void");
    }
}
