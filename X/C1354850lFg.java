package X;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lFg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1354850lFg {
    public final Aweme LIZ;
    public final String LIZIZ;
    public final Activity LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1354850lFg)) {
            return false;
        }
        C1354850lFg c1354850lFg = (C1354850lFg) obj;
        return Intrinsics.areEqual(this.LIZ, c1354850lFg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1354850lFg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1354850lFg.LIZJ);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Activity activity = this.LIZJ;
        return iHashCode2 + (activity != null ? activity.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAnchorEventDeps(aweme=");
        sb.append(this.LIZ);
        sb.append(", eventType=");
        sb.append(this.LIZIZ);
        sb.append(", activity=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1354850lFg(Activity activity, Aweme aweme, String str) {
        this.LIZ = aweme;
        this.LIZIZ = str;
        this.LIZJ = activity;
    }
}
