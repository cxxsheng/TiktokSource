package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yPx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1860940yPx extends AbstractC1860890yPs {

    @SerializedName("url")
    public final String LIZLLL;

    @SerializedName("width")
    public final int LJ;

    @SerializedName("height")
    public final int LJFF;

    public final int LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1860940yPx(int i, int i2, String url, int i3, int i4) {
        super(3, i, i2);
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZLLL = url;
        this.LJ = i3;
        this.LJFF = i4;
    }
}
