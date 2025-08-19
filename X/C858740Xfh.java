package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;

/* renamed from: X.0Xfh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C858740Xfh {
    public final Class<? extends CommonPageFragment> LIZ;
    public final String LIZIZ;
    public final Bundle LIZJ;
    public float LIZLLL;
    public final int LJ;
    public final int LJFF;

    public final int hashCode() {
        return (this.LIZIZ.hashCode() * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mPageName: ");
        sb.append(this.LIZIZ);
        sb.append(" mPageIndex: ");
        sb.append(this.LJFF);
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C858740Xfh) {
            C858740Xfh c858740Xfh = (C858740Xfh) obj;
            if (this.LIZIZ.equals(c858740Xfh.LIZIZ) && this.LJFF == c858740Xfh.LJFF) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C858740Xfh(String str, int i, Class cls) {
        this.LIZ = cls;
        this.LIZIZ = str;
        this.LIZJ = null;
        this.LJFF = 0;
        this.LJ = i;
    }

    public C858740Xfh(Class<? extends CommonPageFragment> cls, String str, int i, float f, Bundle bundle) {
        this.LIZ = cls;
        this.LIZIZ = str;
        this.LIZJ = bundle;
        this.LJFF = i;
        this.LIZLLL = f;
    }
}
