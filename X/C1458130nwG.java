package X;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.MenuType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nwG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1458130nwG extends RecyclerView.ViewHolder implements InterfaceC1458260nwT {
    public final View a;

    @Override // X.InterfaceC1458260nwT
    public final RecyclerView LLLLII() {
        return null;
    }

    @Override // X.InterfaceC1458260nwT
    public final void bind() {
    }

    @Override // X.InterfaceC1458260nwT
    public final List<View> e1() {
        return null;
    }

    @Override // X.InterfaceC1458260nwT
    public final RecyclerView.ViewHolder getViewHolder() {
        return this;
    }

    @Override // X.InterfaceC1458260nwT
    public final void onHide() {
    }

    @Override // X.InterfaceC1458260nwT
    public final void onShow() {
    }

    @Override // X.InterfaceC1458260nwT
    public final View getRootView() {
        return this.a;
    }

    @Override // X.InterfaceC1458260nwT
    public final MenuType getType() {
        return MenuType.UNKNOWN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1458130nwG(Context context, View view) {
        super(view);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
    }
}
