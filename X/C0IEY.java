package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IEY, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IEY {

    @SerializedName("timeId")
    public float LIZ;

    @SerializedName("text")
    public String LIZIZ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final float LIZIZ() {
        return this.LIZ;
    }

    public C0IEY(float f, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = f;
        this.LIZIZ = text;
    }
}
