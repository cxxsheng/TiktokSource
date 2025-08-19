package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0LfE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C552690LfE {

    @SerializedName("enable_continues_chat_ui")
    public final int LIZ;

    @SerializedName("continues_widget_guide_style")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C552690LfE) {
            return CheckNpe.checkEqual(((C552690LfE) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMWidgetContinuesChatConfig:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C552690LfE() {
        this(0, 0);
    }

    public C552690LfE(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
