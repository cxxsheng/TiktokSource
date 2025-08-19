package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0btf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C995240btf extends C995320btn {

    @SerializedName("refresh_action")
    public final int LIZIZ;

    @SerializedName("nearby_dialog_open_session_id")
    public final String LIZJ;

    @SerializedName("extra_request_param")
    public final String LIZLLL;

    @SerializedName("feed_partly_refresh")
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C995240btf)) {
            return false;
        }
        C995240btf c995240btf = (C995240btf) obj;
        return this.LIZIZ == c995240btf.LIZIZ && Intrinsics.areEqual(this.LIZJ, c995240btf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c995240btf.LIZLLL) && this.LJ == c995240btf.LJ;
    }

    public final int hashCode() {
        int i = this.LIZIZ * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TriggerRefreshModel(refreshAction=");
        sb.append(this.LIZIZ);
        sb.append(", sessionId=");
        sb.append(this.LIZJ);
        sb.append(", extraRequestParam=");
        sb.append(this.LIZLLL);
        sb.append(", feedPartlyRefresh=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C995240btf() {
        this(1, null, null, true);
    }

    public C995240btf(int i, String str, String str2, boolean z) {
        super(str);
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = z;
    }
}
