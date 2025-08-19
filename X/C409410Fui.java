package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409410Fui {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("count")
    public final Integer LIZIZ;

    @SerializedName("images")
    public final List<UrlStruct> LIZJ;

    @SerializedName("need_cover")
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409410Fui)) {
            return false;
        }
        C409410Fui c409410Fui = (C409410Fui) obj;
        return Intrinsics.areEqual(this.LIZ, c409410Fui.LIZ) && Intrinsics.areEqual(this.LIZIZ, c409410Fui.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c409410Fui.LIZJ) && this.LIZLLL == c409410Fui.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        List<UrlStruct> list = this.LIZJ;
        return ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsgReachResource(text=");
        sb.append(this.LIZ);
        sb.append(", count=");
        sb.append(this.LIZIZ);
        sb.append(", images=");
        sb.append(this.LIZJ);
        sb.append(", needCover=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final List<UrlStruct> LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C409410Fui() {
        this(null, null, null, 0);
    }

    public C409410Fui(String str, Integer num, List<UrlStruct> list, int i) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = list;
        this.LIZLLL = i;
    }
}
