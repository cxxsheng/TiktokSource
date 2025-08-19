package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XO9, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XO9 {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("big_title")
    public final String LIZIZ;

    @SerializedName("schema")
    public final String LIZJ;

    @SerializedName("tag")
    public final String LIZLLL;

    @SerializedName("need_badge")
    public final boolean LJ;

    @SerializedName("max_badge_show_time")
    public final int LJFF;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Boolean.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0XO9) {
            return CheckNpe.checkEqual(((C0XO9) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FollowingItemCategoryModel:%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LJFF;
    }

    public final boolean LIZJ() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final String LJI() {
        return this.LIZ;
    }

    public C0XO9() {
        this("", "", "", "", false, 0);
    }

    public C0XO9(String title, String bigTitle, String schema, String tag, boolean z, int i) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(bigTitle, "bigTitle");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = title;
        this.LIZIZ = bigTitle;
        this.LIZJ = schema;
        this.LIZLLL = tag;
        this.LJ = z;
        this.LJFF = i;
    }
}
