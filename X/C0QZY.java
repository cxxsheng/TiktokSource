package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.shortvideo.adapter.CoverThumbImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QZY, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QZY extends AbstractC676590QZa {
    public C0QZY() {
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!(holder instanceof C0QZZ)) {
            return;
        }
        Intrinsics.checkNotNull(holder.itemView, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.adapter.CoverThumbImageView");
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final CoverThumbImageView coverThumbImageView = new CoverThumbImageView(context, null, 0);
        coverThumbImageView.setAlpha(0.5f);
        coverThumbImageView.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(coverThumbImageView, new ViewGroup.MarginLayoutParams(0, 0));
        return new RecyclerView.ViewHolder(coverThumbImageView) { // from class: X.0QZZ
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(coverThumbImageView);
                Intrinsics.checkNotNullParameter(coverThumbImageView, "itemView");
            }
        };
    }
}
