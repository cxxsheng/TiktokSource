package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Cr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21288618Cr {

    @SerializedName("wallet_show")
    public final boolean LIZ;

    @SerializedName("wallet_url")
    public final String LIZIZ;

    @SerializedName("schema_path_whitelist")
    public final String[] LIZJ;

    @SerializedName("page_limit")
    public final int LIZLLL;

    @SerializedName("disableScroll")
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21288618Cr)) {
            return false;
        }
        C21288618Cr c21288618Cr = (C21288618Cr) obj;
        return this.LIZ == c21288618Cr.LIZ && Intrinsics.areEqual(this.LIZIZ, c21288618Cr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21288618Cr.LIZJ) && this.LIZLLL == c21288618Cr.LIZLLL && this.LJ == c21288618Cr.LJ;
    }

    public final int hashCode() {
        return ((((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31) + Arrays.hashCode(this.LIZJ)) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(walletShow=");
        sb.append(this.LIZ);
        sb.append(", walletUrl=");
        sb.append(this.LIZIZ);
        sb.append(", schemaPathWhiteList=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(", pageLimit=");
        sb.append(this.LIZLLL);
        sb.append(", disableScroll=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final String[] LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C21288618Cr() {
        this(false, "", new String[]{"/webview", "/webcast_webview", "/lynxview", "/lynx_page"}, 5, false);
    }

    public C21288618Cr(boolean z, String walletUrl, String[] schemaPathWhiteList, int i, boolean z2) {
        Intrinsics.checkNotNullParameter(walletUrl, "walletUrl");
        Intrinsics.checkNotNullParameter(schemaPathWhiteList, "schemaPathWhiteList");
        this.LIZ = z;
        this.LIZIZ = walletUrl;
        this.LIZJ = schemaPathWhiteList;
        this.LIZLLL = i;
        this.LJ = z2;
    }
}
