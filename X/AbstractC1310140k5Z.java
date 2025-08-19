package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k5Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1310140k5Z extends RecyclerView.ViewHolder implements InterfaceC1310180k5d, InterfaceC1310170k5c {
    public final View a;
    public final AbstractC1309930k5E<?> b;

    public abstract void h2(InterfaceC1310030k5O interfaceC1310030k5O, int i);

    @Override // X.InterfaceC1310180k5d
    public final InterfaceC1309980k5J W() {
        InterfaceC1310180k5d interfaceC1310180k5d;
        Object obj = this.b;
        if (!(obj instanceof InterfaceC1310180k5d) || (interfaceC1310180k5d = (InterfaceC1310180k5d) obj) == null) {
            return null;
        }
        return interfaceC1310180k5d.W();
    }

    @Override // X.InterfaceC1310170k5c
    public final void a0() {
        InterfaceC1310170k5c interfaceC1310170k5c;
        Object obj = this.b;
        if ((obj instanceof InterfaceC1310170k5c) && (interfaceC1310170k5c = (InterfaceC1310170k5c) obj) != null) {
            interfaceC1310170k5c.a0();
        }
    }

    @Override // X.InterfaceC1310170k5c
    public final List<View> getMobShowDetectViews() {
        InterfaceC1310170k5c interfaceC1310170k5c;
        Object obj = this.b;
        if (!(obj instanceof InterfaceC1310170k5c) || (interfaceC1310170k5c = (InterfaceC1310170k5c) obj) == null) {
            return null;
        }
        return interfaceC1310170k5c.getMobShowDetectViews();
    }

    @Override // X.InterfaceC1310180k5d
    public final View getVideoPlayerView() {
        InterfaceC1310180k5d interfaceC1310180k5d;
        Object obj = this.b;
        if (!(obj instanceof InterfaceC1310180k5d) || (interfaceC1310180k5d = (InterfaceC1310180k5d) obj) == null) {
            return null;
        }
        return interfaceC1310180k5d.getVideoPlayerView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1310140k5Z(View v, AbstractC1309930k5E<?> abstractC1309930k5E) {
        super(v);
        Intrinsics.checkNotNullParameter(v, "v");
        this.a = v;
        this.b = abstractC1309930k5E;
    }
}
