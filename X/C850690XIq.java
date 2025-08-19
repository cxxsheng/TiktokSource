package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XIq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C850690XIq {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("size")
    public final String LIZIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public C850690XIq(String text, String size) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(size, "size");
        this.LIZ = text;
        this.LIZIZ = size;
    }
}
