package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X2D, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X2D {

    @SerializedName("name")
    public String LIZ;

    @SerializedName("image_uri")
    public UrlModel LIZIZ;

    @SerializedName("light_image_uri")
    public UrlModel LIZJ;

    @SerializedName("request_value")
    public String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0X2D)) {
            return false;
        }
        C0X2D c0x2d = (C0X2D) obj;
        return Intrinsics.areEqual(this.LIZ, c0x2d.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0x2d.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0x2d.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0x2d.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlModel urlModel = this.LIZIZ;
        int iHashCode2 = (iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Button(name=");
        sb.append(this.LIZ);
        sb.append(", image=");
        sb.append(this.LIZIZ);
        sb.append(", imageLight=");
        sb.append(this.LIZJ);
        sb.append(", reqValue=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel LIZ() {
        return this.LIZIZ;
    }

    public final UrlModel LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public C0X2D() {
        this("", null, null, "");
    }

    public C0X2D(String str, UrlModel urlModel, UrlModel urlModel2, String str2) {
        this.LIZ = str;
        this.LIZIZ = urlModel;
        this.LIZJ = urlModel2;
        this.LIZLLL = str2;
    }
}
