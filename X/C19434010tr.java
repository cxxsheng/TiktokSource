package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10tr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19434010tr {

    @SerializedName("dialog_main_title")
    public final String LIZ;

    @SerializedName("dialog_sub_title")
    public final String LIZIZ;

    @SerializedName("notice_bar_content")
    public final String LIZJ;

    @SerializedName("notice_bar_end_text")
    public final String LIZLLL;

    @SerializedName("interval_days")
    public final int LJ;

    @SerializedName("max_show_count")
    public final int LJFF;

    public final Object[] LJI() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19434010tr) {
            return CheckNpe.checkEqual(((C19434010tr) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InvitationConfig:%s,%s,%s,%s,%s,%s", LJI());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LJFF;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public C19434010tr() {
        this("邀请你来轻颜创作", "诚邀你加入轻颜社区，分享你的生活日常与宝贵经验，让更多人看到你的优质内容。", "轻颜社区首批创作者招募，诚邀热爱创作的你！", "去看看", 1, 2);
    }

    public C19434010tr(String dialogMainTitle, String dialogSubTitle, String noticeBarContent, String noticeBarEndText, int i, int i2) {
        Intrinsics.checkNotNullParameter(dialogMainTitle, "dialogMainTitle");
        Intrinsics.checkNotNullParameter(dialogSubTitle, "dialogSubTitle");
        Intrinsics.checkNotNullParameter(noticeBarContent, "noticeBarContent");
        Intrinsics.checkNotNullParameter(noticeBarEndText, "noticeBarEndText");
        this.LIZ = dialogMainTitle;
        this.LIZIZ = dialogSubTitle;
        this.LIZJ = noticeBarContent;
        this.LIZLLL = noticeBarEndText;
        this.LJ = i;
        this.LJFF = i2;
    }
}
