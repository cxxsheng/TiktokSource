package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y86, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y86 implements InterfaceC871950Y2k {
    public final View a;
    public View.OnClickListener b;

    @Override // X.InterfaceC871950Y2k
    public final void LIZ() {
    }

    @Override // X.InterfaceC871950Y2k
    public final void LIZJ() {
        View.OnClickListener onClickListener = this.b;
        if (onClickListener != null) {
            onClickListener.onClick(this.a);
        }
    }

    public C0Y86(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = itemView;
    }

    @Override // X.InterfaceC871950Y2k
    public final void LIZIZ(C0Y88 param) {
        Intrinsics.checkNotNullParameter(param, "param");
        View view = this.a;
        view.setTag(view.getId(), param);
        View.OnClickListener onClickListener = this.b;
        if (onClickListener != null) {
            onClickListener.onClick(this.a);
        }
        View view2 = this.a;
        view2.setTag(view2.getId(), null);
    }
}
