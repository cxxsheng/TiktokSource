package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.13GR, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13GR {
    public long LIZ;
    public boolean LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final JSONObject LJI;
    public final String LJII;

    public C13GR(int i, int i2, String serverSideParam, String abParams, String clientSideParam, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(serverSideParam, "serverSideParam");
        Intrinsics.checkNotNullParameter(abParams, "abParams");
        Intrinsics.checkNotNullParameter(clientSideParam, "clientSideParam");
        this.LIZJ = i;
        this.LIZLLL = serverSideParam;
        this.LJ = abParams;
        this.LJFF = i2;
        this.LJI = jSONObject;
        this.LJII = clientSideParam;
        this.LIZ = -1L;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C13GR(int i, String str, String str2, int i2, JSONObject jSONObject, String str3, int i3) {
        String str4 = str3;
        JSONObject jSONObject2 = jSONObject;
        int i4 = i2;
        String str5 = str2;
        String str6 = str;
        int i5 = (i3 & 1) != 0 ? -1 : i;
        str6 = (i3 & 2) != 0 ? "" : str6;
        str5 = (i3 & 4) != 0 ? "" : str5;
        this(i5, (i3 & 8) != 0 ? -1 : i4, str6, str5, (i3 & 32) != 0 ? "" : str4, (i3 & 16) != 0 ? null : jSONObject2);
    }
}
