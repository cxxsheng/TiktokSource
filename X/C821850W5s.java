package X;

import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W5s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C821850W5s {

    @SerializedName("dialog_title")
    public final String LIZ;

    @SerializedName("dialog_content")
    public final String LIZIZ;

    @SerializedName("dialog_cancel")
    public final String LIZJ;

    @SerializedName("dialog_confirm")
    public final String LIZLLL;

    @SerializedName("dialog_show_interval")
    public final int LJ;

    @SerializedName("dialog_show_max_times")
    public final int LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C821850W5s)) {
            return false;
        }
        C821850W5s c821850W5s = (C821850W5s) obj;
        return Intrinsics.areEqual(this.LIZ, c821850W5s.LIZ) && Intrinsics.areEqual(this.LIZIZ, c821850W5s.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c821850W5s.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c821850W5s.LIZLLL) && this.LJ == c821850W5s.LJ && this.LJFF == c821850W5s.LJFF;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return ((((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.LJ) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Face2Face24hLocationDialogInfo(dialogTitle=");
        sb.append(this.LIZ);
        sb.append(", dialogContent=");
        sb.append(this.LIZIZ);
        sb.append(", dialogCancel=");
        sb.append(this.LIZJ);
        sb.append(", dialogConfirm=");
        sb.append(this.LIZLLL);
        sb.append(", dialogShowInterval=");
        sb.append(this.LJ);
        sb.append(", dialogShowMaxTimes=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public C821850W5s() {
        this(ApplicationHolder.getApplication().getString(R.string.__res_0x7f1133ad), ApplicationHolder.getApplication().getString(R.string.__res_0x7f1133ac), ApplicationHolder.getApplication().getString(R.string.__res_0x7f1133a8), ApplicationHolder.getApplication().getString(R.string.__res_0x7f1133a9), 5, 2);
    }

    public C821850W5s(String str, String str2, String str3, String str4, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = i;
        this.LJFF = i2;
    }
}
