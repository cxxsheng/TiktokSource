package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.CommerceShoppingCartDetail;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l2s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1346910l2s {
    public final Context LIZ;
    public final CommerceShoppingCartDetail LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final Runnable LJFF;
    public final Runnable LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1346910l2s)) {
            return false;
        }
        C1346910l2s c1346910l2s = (C1346910l2s) obj;
        return Intrinsics.areEqual(this.LIZ, c1346910l2s.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1346910l2s.LIZIZ) && this.LIZJ == c1346910l2s.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1346910l2s.LIZLLL) && this.LJ == c1346910l2s.LJ && Intrinsics.areEqual(this.LJFF, c1346910l2s.LJFF) && Intrinsics.areEqual(this.LJI, c1346910l2s.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LJ) * 31;
        Runnable runnable = this.LJFF;
        int iHashCode3 = (iHashCode2 + (runnable == null ? 0 : runnable.hashCode())) * 31;
        Runnable runnable2 = this.LJI;
        return iHashCode3 + (runnable2 != null ? runnable2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NationalTaskDialogInfo(context=");
        sb.append(this.LIZ);
        sb.append(", commerceShoppingCartDetail=");
        sb.append(this.LIZIZ);
        sb.append(", taskType=");
        sb.append(this.LIZJ);
        sb.append(", taskId=");
        sb.append(this.LIZLLL);
        sb.append(", goodsType=");
        sb.append(this.LJ);
        sb.append(", hasShoppingCartAuthorityCallback=");
        sb.append(this.LJFF);
        sb.append(", withoutShoppingCartAuthorityCallback=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1346910l2s(Context context, CommerceShoppingCartDetail commerceShoppingCartDetail, int i, String str, int i2, Runnable runnable, Runnable runnable2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(commerceShoppingCartDetail, "commerceShoppingCartDetail");
        this.LIZ = context;
        this.LIZIZ = commerceShoppingCartDetail;
        this.LIZJ = i;
        this.LIZLLL = str;
        this.LJ = i2;
        this.LJFF = runnable;
        this.LJI = runnable2;
    }
}
