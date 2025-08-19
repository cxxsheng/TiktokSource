package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.15lt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20658615lt {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final JSONObject LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C20658615lt() {
        int i = 0;
        this(i, i, (String) null, (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (JSONObject) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), 1023);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20658615lt) {
            return CheckNpe.checkEqual(((C20658615lt) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BeforeShareDTO:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C20658615lt(int i, int i2, String itemId, String marketingChannel, String schema, String channelId, String channelType, JSONObject extra, String detailUrl, String bcmChain) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(marketingChannel, "marketingChannel");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(channelType, "channelType");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(detailUrl, "detailUrl");
        Intrinsics.checkNotNullParameter(bcmChain, "bcmChain");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = itemId;
        this.LIZLLL = marketingChannel;
        this.LJ = schema;
        this.LJFF = channelId;
        this.LJI = channelType;
        this.LJII = extra;
        this.LJIIIIZZ = detailUrl;
        this.LJIIIZ = bcmChain;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C20658615lt(int i, int i2, String str, String str2, String str3, String str4, String str5, JSONObject jSONObject, String str6, int i3) {
        String str7;
        String str8 = str5;
        String str9 = str4;
        JSONObject jSONObject2 = jSONObject;
        String str10 = str3;
        String str11 = str2;
        String str12 = str;
        int i4 = i2;
        int i5 = (i3 & 1) != 0 ? -1 : i;
        i4 = (i3 & 2) != 0 ? -1 : i4;
        str12 = (i3 & 4) != 0 ? "" : str12;
        str11 = (i3 & 8) != 0 ? "" : str11;
        str10 = (i3 & 16) != 0 ? "" : str10;
        str9 = (i3 & 32) != 0 ? "" : str9;
        str8 = (i3 & 64) != 0 ? "" : str8;
        jSONObject2 = (i3 & 128) != 0 ? new JSONObject() : jSONObject2;
        if ((i3 & 256) != 0) {
            str7 = "";
        } else {
            str7 = null;
        }
        this(i5, i4, str12, str11, str10, str9, str8, jSONObject2, str7, (i3 & 512) == 0 ? str6 : "");
    }
}
