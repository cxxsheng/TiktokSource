package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12cN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19835212cN {
    public final String LIZ;
    public final String LIZIZ;
    public final C19834012cB LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19835212cN)) {
            return false;
        }
        C19835212cN c19835212cN = (C19835212cN) obj;
        return Intrinsics.areEqual(this.LIZ, c19835212cN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19835212cN.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19835212cN.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        C19834012cB c19834012cB = this.LIZJ;
        return iHashCode + (c19834012cB == null ? 0 : c19834012cB.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BDLynxUriEntity(groupId=");
        sb.append(this.LIZ);
        sb.append(", cardId=");
        sb.append(this.LIZIZ);
        sb.append(", extras=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19835212cN(String groupId, String cardId, C19834012cB c19834012cB) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        this.LIZ = groupId;
        this.LIZIZ = cardId;
        this.LIZJ = c19834012cB;
    }
}
