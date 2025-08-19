package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0U5L, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U5L {

    @SerializedName(Constants.APP_ID)
    public Long LIZ;

    @SerializedName("region_key")
    public String LIZIZ;

    @SerializedName("panel_id")
    public Long LIZJ;

    @SerializedName("panel_key")
    public String LIZLLL;

    @SerializedName("icon_uri")
    public String LJ;

    @SerializedName("name")
    public String LJFF;

    @SerializedName("categories")
    public List<C0U5C> LJI;

    @SerializedName("default_data")
    public C0U5A LJII;

    public final List<C0U5C> LIZ() {
        return this.LJI;
    }

    public final C0U5A LIZIZ() {
        return this.LJII;
    }

    public C0U5L() {
        this(0L, "", 0L, "", "", "", CollectionsKt__CollectionsKt.emptyList(), null);
    }

    public C0U5L(Long l, String str, Long l2, String str2, String str3, String str4, List<C0U5C> list, C0U5A c0u5a) {
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = l2;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = list;
        this.LJII = c0u5a;
    }
}
