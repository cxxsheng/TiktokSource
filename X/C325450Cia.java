package X;

import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cia, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C325450Cia {
    public static final /* synthetic */ int LIZLLL = 0;

    @SerializedName("url")
    public final String LIZ;

    @SerializedName("btm_id")
    public final String LIZIZ;

    @SerializedName("callback")
    public final IAction LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C325450Cia)) {
            return false;
        }
        C325450Cia c325450Cia = (C325450Cia) obj;
        return Intrinsics.areEqual(this.LIZ, c325450Cia.LIZ) && Intrinsics.areEqual(this.LIZIZ, c325450Cia.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c325450Cia.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        IAction iAction = this.LIZJ;
        return iHashCode2 + (iAction != null ? iAction.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenPayParams(url=");
        sb.append(this.LIZ);
        sb.append(", btmId=");
        sb.append(this.LIZIZ);
        sb.append(", callback=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final IAction LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C325450Cia() {
        this(null, null, null);
    }

    public C325450Cia(String str, String str2, IAction iAction) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = iAction;
    }
}
