package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IEc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C467310IEc {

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

    public C467310IEc(float f, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = f;
        this.LIZIZ = text;
    }
}
