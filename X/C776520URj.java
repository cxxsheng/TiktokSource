package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0URj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776520URj {

    @SerializedName("ref_title")
    public final String LIZ;

    @SerializedName("sender_mention")
    public final String LIZIZ;

    @SerializedName("receiver_mention")
    public final String LIZJ;

    @SerializedName("share_merge_mention")
    public final String LIZLLL;

    @SerializedName("default_apply_message")
    public final String LJ;

    @SerializedName("max_ref")
    public final int LJFF;

    @SerializedName("max_number_of_line")
    public final int LJI;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776520URj) {
            return CheckNpe.checkEqual(((C776520URj) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SettingsMateApplyConfig$Config:%s,%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LJI;
    }

    public final int LIZJ() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public final String LJII() {
        return this.LIZLLL;
    }

    public C776520URj() {
        this("回复朋友申请消息", "回复朋友申请消息", "回复朋友申请消息", "回复朋友申请消息", "申请加你为朋友", 1, 2);
    }

    public C776520URj(String refTitle, String senderMention, String receiverMention, String shareMergeMention, String defaultApplyMessage, int i, int i2) {
        Intrinsics.checkNotNullParameter(refTitle, "refTitle");
        Intrinsics.checkNotNullParameter(senderMention, "senderMention");
        Intrinsics.checkNotNullParameter(receiverMention, "receiverMention");
        Intrinsics.checkNotNullParameter(shareMergeMention, "shareMergeMention");
        Intrinsics.checkNotNullParameter(defaultApplyMessage, "defaultApplyMessage");
        this.LIZ = refTitle;
        this.LIZIZ = senderMention;
        this.LIZJ = receiverMention;
        this.LIZLLL = shareMergeMention;
        this.LJ = defaultApplyMessage;
        this.LJFF = i;
        this.LJI = i2;
    }
}
