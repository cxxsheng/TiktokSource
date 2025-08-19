package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdkapi.depend.model.live.episode.AlbumItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aDg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractViewOnAttachStateChangeListenerC930770aDg extends RecyclerView.ViewHolder implements View.OnAttachStateChangeListener {
    public abstract void h2(AlbumItem albumItem);

    public abstract void i2(boolean z);

    public abstract void j2();

    public void k2(InterfaceC930720aDb interfaceC930720aDb) {
    }

    public void onViewAttachedToWindow(View p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
    }

    public void onViewDetachedFromWindow(View p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
    }

    public void onViewRecycled() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractViewOnAttachStateChangeListenerC930770aDg(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        itemView.addOnAttachStateChangeListener(this);
    }
}
