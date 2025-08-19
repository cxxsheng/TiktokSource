package X;

import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a77, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC926700a77 extends AbstractC874350YBq {
    @Override // X.InterfaceC1332560kfj
    public final void K0() {
    }

    @Override // X.AbstractC874350YBq
    public final void q2() {
    }

    @Override // X.AbstractC874350YBq
    public final boolean t2() {
        return true;
    }

    @Override // X.AbstractC874350YBq
    public final void u2() {
    }

    @Override // X.AbstractC874350YBq
    public final void v2(float f) {
    }

    @Override // X.AbstractC874350YBq
    public final void w2() {
    }

    public abstract void z2();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC874350YBq
    public final String r2() {
        String aid = ((Aweme) this.a).getAid();
        if (aid == null) {
            return "";
        }
        return aid;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC926700a77(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void x2(Aweme aweme, int i) {
        if (this.b != null) {
            bind(aweme, i);
        }
        if (aweme != 0) {
            this.a = aweme;
        }
        if (C1003020c6D.LIZ()) {
            z2();
        }
    }
}
