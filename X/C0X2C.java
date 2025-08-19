package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X2C, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X2C {

    @SerializedName("name")
    public String LIZ;

    @SerializedName("image_uri")
    public UrlModel LIZIZ;

    @SerializedName("image_uri_light")
    public UrlModel LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0X2C)) {
            return false;
        }
        C0X2C c0x2c = (C0X2C) obj;
        return Intrinsics.areEqual(this.LIZ, c0x2c.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0x2c.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0x2c.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlModel urlModel = this.LIZIZ;
        int iHashCode2 = (iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.LIZJ;
        return iHashCode2 + (urlModel2 != null ? urlModel2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionResponse(name=");
        sb.append(this.LIZ);
        sb.append(", image=");
        sb.append(this.LIZIZ);
        sb.append(", imageLight=");
        sb.append(this.LIZJ);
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

    public C0X2C() {
        this("", null, null);
    }

    public C0X2C(String str, UrlModel urlModel, UrlModel urlModel2) {
        this.LIZ = str;
        this.LIZIZ = urlModel;
        this.LIZJ = urlModel2;
    }
}
