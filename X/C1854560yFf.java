package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yFf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1854560yFf {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1854560yFf)) {
            return false;
        }
        C1854560yFf c1854560yFf = (C1854560yFf) obj;
        return Intrinsics.areEqual(this.LIZ, c1854560yFf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1854560yFf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1854560yFf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1854560yFf.LIZLLL) && Intrinsics.areEqual(this.LJ, c1854560yFf.LJ) && Intrinsics.areEqual(this.LJFF, c1854560yFf.LJFF) && Intrinsics.areEqual(this.LJI, c1854560yFf.LJI) && Intrinsics.areEqual(this.LJII, c1854560yFf.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1854560yFf.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        String str = this.LJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        return ((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FamiliarMobData(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", chatType=");
        sb.append(this.LIZIZ);
        sb.append(", toUserId=");
        sb.append(this.LIZJ);
        sb.append(", conversationId=");
        sb.append(this.LIZLLL);
        sb.append(", relationTag=");
        sb.append(this.LJ);
        sb.append(", groupType=");
        sb.append(this.LJFF);
        sb.append(", messageShowCnt=");
        sb.append(this.LJI);
        sb.append(", onlineDot=");
        sb.append(this.LJII);
        sb.append(", index=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1854560yFf(String chatType, String toUserId, String conversationId, String str, String str2, String messageShowCnt, String onlineDot, String index) {
        Intrinsics.checkNotNullParameter(chatType, "chatType");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(messageShowCnt, "messageShowCnt");
        Intrinsics.checkNotNullParameter(onlineDot, "onlineDot");
        Intrinsics.checkNotNullParameter(index, "index");
        this.LIZ = "homepage_familiar";
        this.LIZIZ = chatType;
        this.LIZJ = toUserId;
        this.LIZLLL = conversationId;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = messageShowCnt;
        this.LJII = onlineDot;
        this.LJIIIIZZ = index;
    }
}
