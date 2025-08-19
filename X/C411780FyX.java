package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0FyX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411780FyX {

    @SerializedName("style")
    public final int LIZ;

    @SerializedName("max_device_available_size_GB")
    public final float LIZIZ;

    @SerializedName("min_draft_size_MB")
    public final float LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C411780FyX) {
            return CheckNpe.checkEqual(((C411780FyX) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DraftBoxPrompt$Config:%s,%s,%s", LIZJ());
    }

    public final float LIZ() {
        return this.LIZIZ;
    }

    public final float LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public C411780FyX() {
        this(0, 4.0f, 300.0f);
    }

    public C411780FyX(int i, float f, float f2) {
        this.LIZ = i;
        this.LIZIZ = f;
        this.LIZJ = f2;
    }
}
