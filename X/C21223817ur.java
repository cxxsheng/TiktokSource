package X;

import com.bytedance.android.live.api.IImageModelBase;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17ur, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21223817ur {

    @SerializedName("diamond_image")
    public final IImageModelBase LIZ;

    @SerializedName("available_diamonds")
    public final long LIZIZ;

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final IImageModelBase LIZIZ() {
        return this.LIZ;
    }

    public C21223817ur(IImageModelBase diamondImage, long j) {
        Intrinsics.checkNotNullParameter(diamondImage, "diamondImage");
        this.LIZ = diamondImage;
        this.LIZIZ = j;
    }
}
