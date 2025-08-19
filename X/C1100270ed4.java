package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ecom.pigeon.conv.dto.RichTextPlaceholderStyle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ed4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1100270ed4 {

    @SerializedName("hint_type")
    public final int LIZ;

    @SerializedName("message_id")
    public final long LIZIZ;

    @SerializedName("hint")
    public final String LIZJ;

    @SerializedName("create_time")
    public final long LIZLLL;

    @SerializedName("expire_time")
    public final long LJ;

    @SerializedName("style")
    public final RichTextPlaceholderStyle LJFF;

    public final long LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final long LIZLLL() {
        return this.LIZIZ;
    }

    public final RichTextPlaceholderStyle LJ() {
        return this.LJFF;
    }

    public C1100270ed4(int i, long j, String hint, long j2, long j3, RichTextPlaceholderStyle richTextPlaceholderStyle) {
        Intrinsics.checkNotNullParameter(hint, "hint");
        Intrinsics.checkNotNullParameter(richTextPlaceholderStyle, "richTextPlaceholderStyle");
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = hint;
        this.LIZLLL = j2;
        this.LJ = j3;
        this.LJFF = richTextPlaceholderStyle;
    }
}
