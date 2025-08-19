package X;

import android.view.View;
import android.view.ViewStub;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QXb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C676080QXb<T extends View> {
    public final ViewStub LIZ;
    public boolean LIZIZ;
    public View LIZJ;

    public final T LIZ() {
        if (!this.LIZIZ) {
            this.LIZJ = this.LIZ.inflate();
            this.LIZIZ = true;
        }
        T t2 = (T) this.LIZJ;
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.album.widget.ViewStubWrap");
        return t2;
    }

    public C676080QXb(ViewStub viewStub) {
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        this.LIZ = viewStub;
    }

    public final void LIZIZ(int i) {
        View view;
        if (i != 0) {
            if ((i != 4 && i != 8) || !this.LIZIZ || (view = this.LIZJ) == null) {
                return;
            }
            view.setVisibility(i);
            return;
        }
        LIZ().setVisibility(0);
    }
}
