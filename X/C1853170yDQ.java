package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0yDQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853170yDQ extends C1853130yDM {
    public final boolean LIZLLL;

    @Override // X.C1853130yDM
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImSearchColorRingInfo {uid = ");
        sb.append(this.LIZ);
        sb.append(", isLiveRingShow = ");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1853170yDQ(boolean z, String str) {
        super(str, 0.0f, 360.0f);
        this.LIZLLL = z;
    }
}
