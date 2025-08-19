package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.07Wz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1919407Wz extends C07X1 {
    public final String LIZLLL;
    public final String LJ;

    @Override // X.C07X1
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxStatusTab —————— tabName: ");
        sb.append(this.LIZIZ);
        sb.append(", changeInfo:");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public C1919407Wz(String str, String str2, String str3, String str4, String str5) {
        super(str, str2, str3);
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
