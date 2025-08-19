package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FlT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C403680FlT {

    @SerializedName("card_list")
    public List<C1211140hVt> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C403680FlT) && Intrinsics.areEqual(this.LIZ, ((C403680FlT) obj).LIZ);
    }

    public final int hashCode() {
        List<C1211140hVt> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchGeneralCardListStatus(cardList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1211140hVt> LIZ() {
        return this.LIZ;
    }

    public C403680FlT() {
        this(null);
    }

    public C403680FlT(List<C1211140hVt> list) {
        this.LIZ = list;
    }
}
