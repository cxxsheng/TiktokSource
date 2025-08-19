package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gpo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C431850Gpo {

    @SerializedName("ing_title")
    public final String LIZ;

    @SerializedName("ing_subtitle")
    public final String LIZIZ;

    @SerializedName("done_title_suffix")
    public final String LIZJ;

    @SerializedName("done_subtitle")
    public final String LIZLLL;

    @SerializedName("done_action_title")
    public final String LJ;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C431850Gpo) {
            return CheckNpe.checkEqual(((C431850Gpo) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AITemplateQueuePushText$PushText:%s,%s,%s,%s,%s", LIZLLL());
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public C431850Gpo() {
        this("AI 制作中...", "已帮你存入草稿箱", "已制作完成", "已帮你存入草稿箱", "去查看");
    }

    public C431850Gpo(String title, String subtitle, String doneTitleSuffix, String doneSubtitle, String doneActionTitle) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(doneTitleSuffix, "doneTitleSuffix");
        Intrinsics.checkNotNullParameter(doneSubtitle, "doneSubtitle");
        Intrinsics.checkNotNullParameter(doneActionTitle, "doneActionTitle");
        this.LIZ = title;
        this.LIZIZ = subtitle;
        this.LIZJ = doneTitleSuffix;
        this.LIZLLL = doneSubtitle;
        this.LJ = doneActionTitle;
    }
}
