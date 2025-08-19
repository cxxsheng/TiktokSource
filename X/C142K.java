package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.142K, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C142K {

    @SerializedName("unread_title_up")
    public String LIZ;

    @SerializedName("unread_title_down")
    public String LIZIZ;

    @SerializedName("capsule_title")
    public String LIZJ;

    @SerializedName("unread_title_up_limit")
    public int LIZLLL;

    @SerializedName("unread_title_down_limit")
    public int LJ;

    @SerializedName("capsule_title_limit")
    public int LJFF;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C142K) {
            return CheckNpe.checkEqual(((C142K) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SkylightTextSettingsConfig:%s,%s,%s,%s,%s,%s", LIZJ());
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final int LJI() {
        return this.LIZLLL;
    }

    public C142K() {
        this("有更新 ($)", "共 $ 人", "$ 个更新", 99, 99, 99);
    }

    public C142K(String unreadTitleUp, String unReadTitleDown, String capsuleTitle, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(unreadTitleUp, "unreadTitleUp");
        Intrinsics.checkNotNullParameter(unReadTitleDown, "unReadTitleDown");
        Intrinsics.checkNotNullParameter(capsuleTitle, "capsuleTitle");
        this.LIZ = unreadTitleUp;
        this.LIZIZ = unReadTitleDown;
        this.LIZJ = capsuleTitle;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = i3;
    }
}
