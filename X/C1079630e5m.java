package X;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.im.infra.utils.ImFrescoUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.model.IMFastChatEmoji;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e5m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1079630e5m extends RecyclerView.Adapter<C1079640e5n> {
    public Function3<? super View, ? super IMFastChatEmoji, ? super Integer, Unit> b;
    public final List<IMFastChatEmoji> a = new ArrayList();
    public final Map<Integer, String> c = new LinkedHashMap();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        C1079640e5n holder = (C1079640e5n) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        IMFastChatEmoji iMFastChatEmoji = holder.e;
        if (iMFastChatEmoji != null) {
            LLLLIL(holder.getAdapterPosition(), iMFastChatEmoji);
        }
    }

    public final void setData(List<IMFastChatEmoji> emojiList) {
        Intrinsics.checkNotNullParameter(emojiList, "emojiList");
        ((ArrayList) this.a).clear();
        ((ArrayList) this.a).addAll(emojiList);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C1079640e5n c1079640e5n = new C1079640e5n(parent);
        c1079640e5n.d = this.b;
        return c1079640e5n;
    }

    public final void LLLLIL(int i, IMFastChatEmoji item) {
        Intrinsics.checkNotNullParameter(item, "item");
        String strLJ = item.LJ();
        if (strLJ != null && strLJ.length() != 0) {
            if (!Intrinsics.areEqual(((LinkedHashMap) this.c).get(Integer.valueOf(i)), strLJ)) {
                String str = C1848800y6N.LIZ;
                C1848800y6N.LJIIJJI(i, "familiar_favorite_reply", strLJ, item.LJIIIIZZ(), item.LJIIIZ(), item.LJIIJJI());
                this.c.put(Integer.valueOf(i), strLJ);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        IMFastChatEmoji iMFastChatEmoji;
        C1746130vQm c1746130vQmUserFrescoImCache;
        C1079640e5n holder = (C1079640e5n) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        UrlModel staticUrl = null;
        if (i >= 0 && i < ((ArrayList) this.a).size() && (iMFastChatEmoji = (IMFastChatEmoji) ((ArrayList) this.a).get(i)) != null) {
            holder.e = iMFastChatEmoji;
            boolean z = false;
            if (iMFastChatEmoji.LIZLLL() == null && iMFastChatEmoji.LIZ() == null) {
                String strLJ = iMFastChatEmoji.LJ();
                holder.b.setVisibility(0);
                holder.c.setVisibility(8);
                Drawable drawableLIZJ = iMFastChatEmoji.LIZJ();
                if (drawableLIZJ != null) {
                    holder.b.setImageDrawable(drawableLIZJ);
                } else {
                    holder.b.setImageDrawable(holder.f);
                }
                holder.b.setContentDescription(strLJ + ',' + holder.b.getContext().getString(R.string.__res_0x7f11016c));
                return;
            }
            holder.b.setVisibility(8);
            holder.c.setVisibility(0);
            if (iMFastChatEmoji.LIZ() != null) {
                ImFrescoUtils.INSTANCE.bindImage(holder.c, iMFastChatEmoji.LIZ(), "BarEmojiViewHolder");
                return;
            }
            Emoji emojiLIZLLL = iMFastChatEmoji.LIZLLL();
            if (emojiLIZLLL != null) {
                emojiLIZLLL.getDisplayName();
            }
            LoadParams.Builder builder = new LoadParams.Builder(holder.c);
            Emoji emojiLIZLLL2 = iMFastChatEmoji.LIZLLL();
            if (emojiLIZLLL2 != null) {
                staticUrl = emojiLIZLLL2.getStaticUrl();
            }
            LoadParams loadParams = builder.LIZIZ;
            loadParams.LIZIZ = staticUrl;
            loadParams.LJI = false;
            IIMMainProxy imMainProxy = IMProxy.get().getImMainProxy();
            if (imMainProxy != null && (c1746130vQmUserFrescoImCache = imMainProxy.userFrescoImCache()) != null && c1746130vQmUserFrescoImCache.LIZ) {
                z = true;
            }
            builder.LIZIZ(z);
            C1883590z0U.LIZIZ(builder.LIZ());
            return;
        }
        holder.getClass();
    }
}
