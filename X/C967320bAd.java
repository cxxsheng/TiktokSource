package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0bAd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967320bAd implements InterfaceC2377121Hul {
    public final String LIZ;

    @Override // X.InterfaceC2377111Huk
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.InterfaceC2377121Hul
    public final String LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2377111Huk
    public final int LIZJ() {
        return this.LIZ.length();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextImpl{literal='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C967320bAd(String str) {
        this.LIZ = str;
    }
}
