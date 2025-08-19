package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yPz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1860960yPz extends AbstractC1860890yPs {

    @SerializedName("emoji")
    public final String LIZLLL;

    public final String LIZJ() {
        return this.LIZLLL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1860960yPz(int i, int i2, String emoji) {
        super(1, i, i2);
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        this.LIZLLL = emoji;
    }
}
