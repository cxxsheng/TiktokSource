package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ETC, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ETC implements C1ET8 {
    public final C1919850zwy a;
    public int b;

    @Override // X.C1ET8
    public final void LIZIZ() {
    }

    public C1ETC(C1919850zwy scrollToEndToken) {
        Intrinsics.checkNotNullParameter(scrollToEndToken, "scrollToEndToken");
        this.a = scrollToEndToken;
    }

    @Override // X.C1ET8
    public final void LIZ(int i, int i2) {
        this.b = i2;
        this.a.LIZIZ = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPrintStart height = ");
        sb.append(i2);
        sb.append(",width=");
        sb.append(i);
        C1225470ht0.LIZ("ScrollToEndPrintListener", StringBuilderCache.release(sb));
    }

    @Override // X.C1ET8
    public final void LIZJ(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPrinting height = ");
        sb.append(i2);
        sb.append(",width=");
        sb.append(i);
        C1225470ht0.LIZ("ScrollToEndPrintListener", StringBuilderCache.release(sb));
        if (this.b != i2) {
            this.a.LIZ = true;
            this.b = i2;
        }
    }

    @Override // X.C1ET8
    public final void LIZLLL(int i, int i2) {
        C1919850zwy c1919850zwy = this.a;
        c1919850zwy.LIZ = true;
        c1919850zwy.LIZIZ = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPrintStop height = ");
        sb.append(i2);
        sb.append(",width=");
        sb.append(i);
        C1225470ht0.LIZ("ScrollToEndPrintListener", StringBuilderCache.release(sb));
    }
}
