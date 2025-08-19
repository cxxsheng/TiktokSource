package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B6F, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B6F {
    public static final /* synthetic */ int LIZJ = 0;

    @SerializedName("keyword")
    public String LIZ;

    @SerializedName("int")
    public int LIZIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public C0B6F(String word) {
        Intrinsics.checkNotNullParameter(word, "word");
        this.LIZIZ = 1;
        this.LIZ = word;
    }

    public final boolean equals(Object obj) {
        C0B6F c0b6f;
        String str = null;
        if ((obj instanceof C0B6F) && (c0b6f = (C0B6F) obj) != null) {
            str = c0b6f.LIZ;
        }
        return Intrinsics.areEqual(str, this.LIZ);
    }
}
