package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b6N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964680b6N {

    @SerializedName("uri")
    public final String LIZ;

    @SerializedName("url_list")
    public final List<String> LIZIZ;

    @SerializedName("skey")
    public final String LIZJ;

    @SerializedName("enc_md5")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964680b6N)) {
            return false;
        }
        C964680b6N c964680b6N = (C964680b6N) obj;
        return Intrinsics.areEqual(this.LIZ, c964680b6N.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964680b6N.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c964680b6N.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c964680b6N.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EncryptAudioUrlModel(uri=");
        sb.append(this.LIZ);
        sb.append(", urlList=");
        sb.append(this.LIZIZ);
        sb.append(", skey=");
        sb.append(this.LIZJ);
        sb.append(", md5=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final List<String> LIZLLL() {
        return this.LIZIZ;
    }

    public C964680b6N() {
        this("", CollectionsKt__CollectionsKt.emptyList(), "", "");
    }

    public C964680b6N(String str, List<String> list, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
