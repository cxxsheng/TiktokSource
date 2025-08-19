package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xap, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C855720Xap {

    @SerializedName("guide_bubble_id")
    public final String LIZ;

    @SerializedName("guide_text")
    public final String LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C855720Xap) {
            return CheckNpe.checkEqual(((C855720Xap) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("C2SwitchDirectlySnackBarBubbleConfig:%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C855720Xap() {
        this("square_snackbar_setting_success_bubble", "设置成功,长按首页可更改");
    }

    public C855720Xap(String bubbleId, String text) {
        Intrinsics.checkNotNullParameter(bubbleId, "bubbleId");
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = bubbleId;
        this.LIZIZ = text;
    }
}
