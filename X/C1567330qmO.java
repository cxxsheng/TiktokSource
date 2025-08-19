package X;

import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qmO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1567330qmO {
    public int LIZ;
    public String LIZIZ;
    public final AwemeRawAd LIZJ;
    public final LifecycleOwner LIZLLL;
    public final Bundle LJ;

    public C1567330qmO() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1567330qmO)) {
            return false;
        }
        C1567330qmO c1567330qmO = (C1567330qmO) obj;
        return this.LIZ == c1567330qmO.LIZ && Intrinsics.areEqual(this.LIZIZ, c1567330qmO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1567330qmO.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1567330qmO.LIZLLL) && Intrinsics.areEqual(this.LJ, c1567330qmO.LJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        AwemeRawAd awemeRawAd = this.LIZJ;
        int iHashCode2 = (iHashCode + (awemeRawAd == null ? 0 : awemeRawAd.hashCode())) * 31;
        LifecycleOwner lifecycleOwner = this.LIZLLL;
        return ((iHashCode2 + (lifecycleOwner != null ? lifecycleOwner.hashCode() : 0)) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BusinessParams(clickFrom=");
        sb.append(this.LIZ);
        sb.append(", url=");
        sb.append(this.LIZIZ);
        sb.append(", awemeRawAd=");
        sb.append(this.LIZJ);
        sb.append(", lifecycleOwner=");
        sb.append(this.LIZLLL);
        sb.append(", bundle=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1567330qmO(int i) {
        Bundle bundle = new Bundle();
        this.LIZ = 0;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = bundle;
    }
}
