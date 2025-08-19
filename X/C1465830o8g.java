package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0o8g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1465830o8g extends C1466100o97 {
    public final long LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final long LJIIJ;
    public final String LJIIJJI;
    public final int LJIIL;
    public final String LJIILIIL;
    public final boolean LJIILJJIL;
    public final String LJIILL;
    public final int LJIILLIIL;
    public int LJIIZILJ;
    public final boolean LJIJ;
    public final boolean LJIJI;
    public final int LJIJJ;
    public final Map<String, String> LJIJJLI;
    public final boolean LJIL;
    public Boolean LJJ;
    public final JSONObject LJJI;
    public final boolean LJJIFFI;
    public String LJJII;
    public final boolean LJJIII;
    public final boolean LJJIIJ;

    public C1465830o8g() {
        throw null;
    }

    @Override // X.C1466100o97
    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObjectLIZ = super.LIZ();
        jSONObjectLIZ.put("schema", this.LJII);
        jSONObjectLIZ.put("mode", this.LJIIJ);
        jSONObjectLIZ.put("developer", this.LJIILL);
        jSONObjectLIZ.put("current_game_identifer", this.LJIIJJI);
        jSONObjectLIZ.put("current_game_version", this.LJI);
        jSONObjectLIZ.put("business_type", this.LJIILLIIL);
        jSONObjectLIZ.put("game_category", this.LJIILIIL);
        JSONObject jSONObjectPut = jSONObjectLIZ.put("hide_user_entrance", this.LJIL);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "run(...)");
        return jSONObjectPut;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1465830o8g(long j, String appVersion, long j2, long j3, String appId, String schema, String str, String str2, long j4, String str3, int i, String str4, boolean z, String str5, int i2, int i3, boolean z2, boolean z3, int i4, Map map, boolean z4, Boolean bool, JSONObject jSONObject, boolean z5, String str6, boolean z6, boolean z7, int i5) {
        boolean z8 = z7;
        boolean z9 = z5;
        JSONObject jSONObject2 = jSONObject;
        String str7 = str6;
        boolean z10 = z4;
        boolean z11 = z6;
        Map map2 = map;
        int i6 = i4;
        boolean z12 = z3;
        int i7 = i3;
        long j5 = j3;
        String str8 = str4;
        boolean z13 = z2;
        String str9 = str;
        boolean z14 = z;
        String str10 = str2;
        int i8 = i;
        String str11 = str3;
        int i9 = i2;
        Boolean bool2 = bool;
        long j6 = (i5 & 4) != 0 ? 0L : j2;
        j5 = (i5 & 8) != 0 ? 0L : j5;
        str9 = (i5 & 64) != 0 ? "" : str9;
        str10 = (i5 & 128) != 0 ? "" : str10;
        long j7 = (i5 & 256) == 0 ? j4 : 0L;
        str11 = (i5 & 512) != 0 ? "" : str11;
        i8 = (i5 & 1024) != 0 ? 0 : i8;
        str8 = (i5 & 2048) != 0 ? null : str8;
        z14 = (i5 & 4096) != 0 ? false : z14;
        String developer = (i5 & 8192) == 0 ? str5 : "";
        i9 = (i5 & 16384) != 0 ? 0 : i9;
        i7 = (32768 & i5) != 0 ? 1 : i7;
        z13 = (65536 & i5) != 0 ? false : z13;
        z12 = (131072 & i5) != 0 ? false : z12;
        i6 = (262144 & i5) != 0 ? 0 : i6;
        map2 = (4194304 & i5) != 0 ? null : map2;
        z10 = (16777216 & i5) != 0 ? false : z10;
        bool2 = (33554432 & i5) != 0 ? null : bool2;
        jSONObject2 = (67108864 & i5) != 0 ? null : jSONObject2;
        z9 = (134217728 & i5) != 0 ? false : z9;
        str7 = (268435456 & i5) != 0 ? null : str7;
        z11 = (536870912 & i5) != 0 ? false : z11;
        z8 = (i5 & 1073741824) != 0 ? false : z8;
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(schema, "schema");
        String name = str9;
        Intrinsics.checkNotNullParameter(name, "name");
        String iconUrl = str10;
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        String gameIdentifier = str11;
        Intrinsics.checkNotNullParameter(gameIdentifier, "gameIdentifier");
        Intrinsics.checkNotNullParameter(developer, "developer");
        super(appId, j6, j5, j5);
        this.LJFF = j;
        this.LJI = appVersion;
        this.LJII = schema;
        this.LJIIIIZZ = str9;
        this.LJIIIZ = str10;
        this.LJIIJ = j7;
        this.LJIIJJI = str11;
        this.LJIIL = i8;
        this.LJIILIIL = str8;
        this.LJIILJJIL = z14;
        this.LJIILL = developer;
        this.LJIILLIIL = i9;
        this.LJIIZILJ = i7;
        this.LJIJ = z13;
        this.LJIJI = z12;
        this.LJIJJ = i6;
        this.LJIJJLI = map2;
        this.LJIL = z10;
        this.LJJ = bool2;
        this.LJJI = jSONObject2;
        this.LJJIFFI = z9;
        this.LJJII = str7;
        this.LJJIII = z11;
        this.LJJIIJ = z8;
    }
}
