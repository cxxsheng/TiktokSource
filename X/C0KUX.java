package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KUX, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KUX {

    @SerializedName("image_width")
    public final int LIZ;

    @SerializedName("image_height")
    public final int LIZIZ;

    @SerializedName("image_uri")
    public final String LIZJ;
    public final Uri LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0KUX)) {
            return false;
        }
        C0KUX c0kux = (C0KUX) obj;
        return this.LIZ == c0kux.LIZ && this.LIZIZ == c0kux.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0kux.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0kux.LIZLLL);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadScreenShot(width=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", uri=");
        sb.append(this.LIZJ);
        sb.append(", fileUri=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public C0KUX(int i, int i2, String str, Uri fileUri) {
        Intrinsics.checkNotNullParameter(fileUri, "fileUri");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
        this.LIZLLL = fileUri;
    }
}
