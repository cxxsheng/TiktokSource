package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0yDR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853180yDR extends C1853130yDM {
    public final boolean LIZLLL;

    @Override // X.C1853130yDM
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImSessionColorRingInfo {uid = ");
        sb.append(this.LIZ);
        sb.append(", isLiveRingShow = ");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1853180yDR(boolean z, String str) {
        this(z, str, 0.0f, 360.0f);
    }

    public C1853180yDR(boolean z, String str, float f, float f2) {
        super(str, f, f2);
        this.LIZLLL = z;
    }
}
