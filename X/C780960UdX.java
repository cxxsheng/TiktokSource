package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UdX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780960UdX {

    @SerializedName("type")
    public int LIZ;

    @SerializedName("right_desc")
    public String LIZIZ;

    @SerializedName("jump_confirm_title")
    public String LIZJ;

    @SerializedName("checkbox_default_status")
    public boolean LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C780960UdX) {
            return CheckNpe.checkEqual(((C780960UdX) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NewsArticleDiversionSettingsModel:%s,%s,%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public C780960UdX() {
        this(0, "去头条了解", "即将打开「今日头条」", false);
    }

    public C780960UdX(int i, String right_desc, String jump_confirm_title, boolean z) {
        Intrinsics.checkNotNullParameter(right_desc, "right_desc");
        Intrinsics.checkNotNullParameter(jump_confirm_title, "jump_confirm_title");
        this.LIZ = i;
        this.LIZIZ = right_desc;
        this.LIZJ = jump_confirm_title;
        this.LIZLLL = z;
    }
}
