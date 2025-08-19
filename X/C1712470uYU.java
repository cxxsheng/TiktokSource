package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uYU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1712470uYU extends AbstractC1843740xyD<C13335053q, Emoji> {
    public Function2<? super View, ? super Integer, Unit> y;

    public C1712470uYU() {
        super(null);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C13335053q(parent);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.aweme.AwemeReplyEmojiViewHolder");
        C13335053q c13335053q = (C13335053q) viewHolder;
        Emoji item = getItem(i);
        if (item != null) {
            c13335053q.getClass();
            c13335053q.a.setImageDrawable(EmojiServiceProxy.get().getSmartAdapter().getRealDrawable(c13335053q.a.getContext(), item.getDisplayName()));
            RemoteImageView remoteImageView = c13335053q.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(item.getDisplayName());
            sb.append(',');
            sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a90));
            C1435805cv.LIZIZ(remoteImageView, StringBuilderCache.release(sb));
            c13335053q.b = this.y;
        }
    }
}
