package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0g6S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1156930g6S implements InterfaceC1156970g6W {
    public boolean LIZ = true;
    public final InterfaceC1156970g6W LIZIZ;

    @Override // X.InterfaceC1156970g6W
    public final void LIZ() {
        if (this.LIZ) {
            this.LIZIZ.LIZ();
        }
    }

    @Override // X.InterfaceC1156970g6W
    public final void onInitSuccess() {
        if (this.LIZ) {
            this.LIZIZ.onInitSuccess();
        }
    }

    public final void LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set lynx init callback ");
        sb.append(false);
        StringBuilderCache.release(sb);
        this.LIZ = false;
    }

    public C1156930g6S(C1156920g6R c1156920g6R) {
        this.LIZIZ = c1156920g6R;
    }
}
