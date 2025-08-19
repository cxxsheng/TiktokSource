package X;

import com.bytedance.android.ec.hybrid.list.entity.dto.SSRDataDecodingFormat;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NJU, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NJU {
    public static final /* synthetic */ int LJ = 0;

    @SerializedName("ssr_data")
    public final String LIZ;

    @SerializedName("hydrate_data")
    public final String LIZIZ;

    @SerializedName("hydrate_url")
    public final String LIZJ;

    @SerializedName("ssr_data_decoding_format")
    public final SSRDataDecodingFormat LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NJU)) {
            return false;
        }
        C0NJU c0nju = (C0NJU) obj;
        return Intrinsics.areEqual(this.LIZ, c0nju.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0nju.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0nju.LIZJ) && this.LIZLLL == c0nju.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        SSRDataDecodingFormat sSRDataDecodingFormat = this.LIZLLL;
        return iHashCode3 + (sSRDataDecodingFormat != null ? sSRDataDecodingFormat.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShopLynxSsrVO(ssrData=");
        sb.append(this.LIZ);
        sb.append(", hydrateData=");
        sb.append(this.LIZIZ);
        sb.append(", hydrateUrl=");
        sb.append(this.LIZJ);
        sb.append(", ssrDataDecodingFormat=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C0NJU() {
        this(null, null, null, null);
    }

    public C0NJU(String str, String str2, String str3, SSRDataDecodingFormat sSRDataDecodingFormat) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = sSRDataDecodingFormat;
    }
}
