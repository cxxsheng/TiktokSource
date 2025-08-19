package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat.CardItem;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14QB, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14QB {

    @SerializedName("more_text")
    public final String LIZ;

    @SerializedName("card_list")
    public final List<CardItem> LIZIZ;

    @SerializedName("expand_num")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14QB)) {
            return false;
        }
        C14QB c14qb = (C14QB) obj;
        return Intrinsics.areEqual(this.LIZ, c14qb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c14qb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c14qb.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<CardItem> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.LIZJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MoreCard(moreText=");
        sb.append(this.LIZ);
        sb.append(", cardList=");
        sb.append(this.LIZIZ);
        sb.append(", expandNum=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<CardItem> LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C14QB() {
        this(null, null, null);
    }

    public C14QB(String str, List<CardItem> list, Integer num) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = num;
    }
}
