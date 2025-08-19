package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RTO, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RTO extends RecyclerView.ViewHolder {
    public final EffectResourceStickerView a;
    public final InterfaceC1301804wP b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0RTO(View itemView, EffectResourceStickerView stickerImageView, C0RTM listener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(stickerImageView, "stickerImageView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = stickerImageView;
        this.b = listener;
    }
}
