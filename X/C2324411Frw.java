package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Frw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324411Frw extends AbstractC2324251Frg {
    public final String LJI;
    public final String LJII;
    public final C14S8 LJIIIIZZ;
    public final List<AbstractC2301711EwQ> LJIIIZ;
    public final long LJIIJ;
    public final Integer LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2324411Frw)) {
            return false;
        }
        C2324411Frw c2324411Frw = (C2324411Frw) obj;
        return Intrinsics.areEqual(this.LJI, c2324411Frw.LJI) && Intrinsics.areEqual(this.LJII, c2324411Frw.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2324411Frw.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2324411Frw.LJIIIZ) && this.LJIIJ == c2324411Frw.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c2324411Frw.LJIIJJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LJI.hashCode() * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31;
        long j = this.LJIIJ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        Integer num = this.LJIIJJI;
        return i + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatReceiveMoreRecommendData(text=");
        sb.append(this.LJI);
        sb.append(", messageId=");
        sb.append(this.LJII);
        sb.append(", saveData=");
        sb.append(this.LJIIIIZZ);
        sb.append(", cardList=");
        sb.append(this.LJIIIZ);
        sb.append(", id=");
        sb.append(this.LJIIJ);
        sb.append(", expandNum=");
        sb.append(this.LJIIJJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC2325061Fsz
    public final long LIZ() {
        return this.LJIIJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2324411Frw(String text, String messageId, C14S8 saveData, List<? extends AbstractC2301711EwQ> cardList, long j, Integer num) {
        super(j);
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(saveData, "saveData");
        Intrinsics.checkNotNullParameter(cardList, "cardList");
        this.LJI = text;
        this.LJII = messageId;
        this.LJIIIIZZ = saveData;
        this.LJIIIZ = cardList;
        this.LJIIJ = j;
        this.LJIIJJI = num;
        this.LIZLLL = C047S.LIZ(16);
        this.LJ = C047S.LIZ(16);
    }
}
