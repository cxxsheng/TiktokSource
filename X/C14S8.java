package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.repo.content.HistoryChatCard;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14S8, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14S8 {

    @SerializedName("more_card_id")
    public final String LIZ;

    @SerializedName("more_text")
    public final String LIZIZ;

    @SerializedName("card_list")
    public final List<HistoryChatCard> LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HistoryChatMoreCard(moreCardId=");
        sb.append(this.LIZ);
        sb.append(", moreText=");
        sb.append(this.LIZIZ);
        sb.append(", cardList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<HistoryChatCard> LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C14S8() {
        this(null, null, null);
    }

    public final int hashCode() {
        int iHashCode;
        String str = this.LIZIZ;
        int iHashCode2 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        List<HistoryChatCard> list = this.LIZJ;
        if (list != null) {
            iHashCode2 = list.hashCode();
        }
        return i + iHashCode2;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C14S8.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commerce.sdk.assistant.repo.content.HistoryChatMoreCard");
        C14S8 c14s8 = (C14S8) obj;
        if (!Intrinsics.areEqual(this.LIZ, c14s8.LIZ) || !Intrinsics.areEqual(this.LIZIZ, c14s8.LIZIZ)) {
            return false;
        }
        List<HistoryChatCard> list = this.LIZJ;
        if (list == null) {
            if (c14s8.LIZJ == null) {
                return true;
            }
            return false;
        }
        if (c14s8.LIZJ == null || list.size() != c14s8.LIZJ.size()) {
            return false;
        }
        int size = this.LIZJ.size();
        for (int i = 0; i < size; i++) {
            if (!Intrinsics.areEqual(CollectionsKt___CollectionsKt.getOrNull(this.LIZJ, i), CollectionsKt___CollectionsKt.getOrNull(c14s8.LIZJ, i))) {
                return false;
            }
        }
        return true;
    }

    public C14S8(String str, String str2, List<HistoryChatCard> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
    }
}
