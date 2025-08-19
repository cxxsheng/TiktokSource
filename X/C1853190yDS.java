package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0yDS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853190yDS extends C1853130yDM {
    public final boolean LIZLLL;

    public C1853190yDS() {
        this((String) null, 3);
    }

    @Override // X.C1853130yDM
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NotificationColorRingInfo {uid = ");
        sb.append(this.LIZ);
        sb.append(", isAvatarVisible = ");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1853190yDS(boolean z, String str) {
        super(str, 6);
        this.LIZLLL = z;
    }

    public /* synthetic */ C1853190yDS(String str, int i) {
        this(false, (i & 2) != 0 ? "" : str);
    }
}
