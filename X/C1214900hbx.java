package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hbx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1214900hbx {
    public final int LIZ;
    public final int LIZIZ;
    public final FeedStructModel LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1214900hbx)) {
            return false;
        }
        C1214900hbx c1214900hbx = (C1214900hbx) obj;
        return this.LIZ == c1214900hbx.LIZ && this.LIZIZ == c1214900hbx.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1214900hbx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1214900hbx.LIZLLL);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        FeedStructModel feedStructModel = this.LIZJ;
        int iHashCode = (i + (feedStructModel == null ? 0 : feedStructModel.hashCode())) * 31;
        String str = this.LIZLLL;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopOneViewData(height=");
        sb.append(this.LIZ);
        sb.append(", viewType=");
        sb.append(this.LIZIZ);
        sb.append(", feedStructModel=");
        sb.append(this.LIZJ);
        sb.append(", searchId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1214900hbx(int i, int i2, FeedStructModel feedStructModel, String str) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = feedStructModel;
        this.LIZLLL = str;
    }
}
