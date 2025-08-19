package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gpn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C431840Gpn {

    @SerializedName("ing_title")
    public final String LIZ;

    @SerializedName("ing_subtitle")
    public final String LIZIZ;

    @SerializedName("done_title_suffix")
    public final String LIZJ;

    @SerializedName("done_subtitle")
    public final String LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C431840Gpn) {
            return CheckNpe.checkEqual(((C431840Gpn) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AICreationQueuePushText$PushText:%s,%s,%s,%s", LIZJ());
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public C431840Gpn() {
        this("AI 制作中...", "已帮你存入草稿箱", "已制作完成", "已帮你存入草稿箱");
    }

    public C431840Gpn(String title, String subtitle, String doneTitleSuffix, String doneSubtitle) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(doneTitleSuffix, "doneTitleSuffix");
        Intrinsics.checkNotNullParameter(doneSubtitle, "doneSubtitle");
        this.LIZ = title;
        this.LIZIZ = subtitle;
        this.LIZJ = doneTitleSuffix;
        this.LIZLLL = doneSubtitle;
    }
}
