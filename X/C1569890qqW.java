package X;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0qqW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1569890qqW {

    @SerializedName("channel_name")
    public String LIZ;

    @SerializedName("channel_name_resource")
    public final String LIZIZ;

    @SerializedName("resourceHash")
    public final String LIZJ;

    @SerializedName("resourceSize")
    public final int LIZLLL;

    @SerializedName("resourceCount")
    public final int LJ;

    @SerializedName("prefetchDNS")
    public final List<String> LJFF;

    @SerializedName("disableHTMLIntercept")
    public boolean LJI;

    @SerializedName("preloadItems")
    public final List<C1561400qcp> LJII;

    @Expose(deserialize = false, serialize = false)
    public String LJIIIIZZ;

    @Expose(deserialize = false, serialize = false)
    public C1561390qco LJIIIZ;

    @Expose(deserialize = false, serialize = false)
    public boolean LJIIJ;

    @Expose(deserialize = false, serialize = false)
    public String LJIIJJI;

    public final String LIZ() {
        return this.LIZ;
    }

    public final List<C1561400qcp> LIZIZ() {
        return this.LJII;
    }

    static {
        new C1569890qqW(null, null, null, 0, 0, null, false, null);
    }

    public final void LIZJ(String str) {
        this.LIZ = str;
    }

    public C1569890qqW(String str, String str2, String str3, int i, int i2, List<String> list, boolean z, List<C1561400qcp> list2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = list;
        this.LJI = z;
        this.LJII = list2;
    }
}
