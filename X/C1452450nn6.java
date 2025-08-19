package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nn6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1452450nn6 {

    @SerializedName("show_notice_duration")
    public final long LIZ;

    @SerializedName("hide_notice_delay")
    public final long LIZIZ;

    @SerializedName("show_notice_limit")
    public final int LIZJ;

    @SerializedName("show_toolbar_notice_duration")
    public final long LIZLLL;

    @SerializedName("toolbar_notice_content")
    public final String LJ;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1452450nn6) {
            return CheckNpe.checkEqual(((C1452450nn6) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InLiveGamePromoteConfig:%s,%s,%s,%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final long LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final long LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public C1452450nn6() {
        this(5000L, 1000L, 1, PageSessionHandleDelay.DEFAULT, "查看实时下载数据及更多推广工具");
    }

    public C1452450nn6(long j, long j2, int i, long j3, String toolbarNoticeContent) {
        Intrinsics.checkNotNullParameter(toolbarNoticeContent, "toolbarNoticeContent");
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = i;
        this.LIZLLL = j3;
        this.LJ = toolbarNoticeContent;
    }
}
