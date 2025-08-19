package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b6e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964850b6e {

    @SerializedName("combo_id")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("author_nickname")
    public final String LIZJ;

    @SerializedName("author_avatar")
    public final UrlModel LIZLLL;

    @SerializedName("poi_images")
    public final List<UrlModel> LJ;

    @SerializedName("entry_schema")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964850b6e)) {
            return false;
        }
        C964850b6e c964850b6e = (C964850b6e) obj;
        return Intrinsics.areEqual(this.LIZ, c964850b6e.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964850b6e.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c964850b6e.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c964850b6e.LIZLLL) && Intrinsics.areEqual(this.LJ, c964850b6e.LJ) && Intrinsics.areEqual(this.LJFF, c964850b6e.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        UrlModel urlModel = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        List<UrlModel> list = this.LJ;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.LJFF;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiCategoryStruct(id=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", userName=");
        sb.append(this.LIZJ);
        sb.append(", userAvatar=");
        sb.append(this.LIZLLL);
        sb.append(", imgsList=");
        sb.append(this.LJ);
        sb.append(", schema=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<UrlModel> LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final UrlModel LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public C964850b6e() {
        this(null, null, null, null, new ArrayList(), null);
    }

    public C964850b6e(String str, String str2, String str3, UrlModel urlModel, List<UrlModel> list, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = urlModel;
        this.LJ = list;
        this.LJFF = str4;
    }
}
