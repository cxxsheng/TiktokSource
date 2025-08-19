package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fAd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1121080fAd {
    public final boolean LIZ;
    public final String LIZIZ;

    public C1121080fAd() {
        this(false, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1121080fAd)) {
            return false;
        }
        C1121080fAd c1121080fAd = (C1121080fAd) obj;
        return this.LIZ == c1121080fAd.LIZ && Intrinsics.areEqual(this.LIZIZ, c1121080fAd.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloseFriendsDialogStatusEvent(isShow=");
        sb.append(this.LIZ);
        sb.append(", dialogType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1121080fAd(boolean z, int i) {
        this((i & 1) != 0 ? false : z, (String) null);
    }

    public C1121080fAd(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
