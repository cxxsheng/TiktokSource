package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C0R, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C0R extends C0C1L {
    public final String LJFF;

    @Override // X.C0C1L
    public final int LIZIZ() {
        return 2;
    }

    @Override // X.C0C1L
    public final int LIZLLL() {
        return 0;
    }

    @Override // X.C0C1L
    public final String LJIIIZ() {
        return "";
    }

    @Override // X.C0C1L
    public final void LJIIJ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    @Override // X.C0C1L
    public final String LJ() {
        return this.LJFF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0C0R(InterfaceC310990C0w action, String url) {
        super(action);
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(url, "url");
        this.LJFF = url;
    }
}
