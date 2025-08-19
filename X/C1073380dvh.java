package X;

import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.discover.alading.video.hotspot.hot_comment.SearchHotSpotCommentItemViewHolder;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0dvh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1073380dvh extends RecyclerView.Adapter<SearchHotSpotCommentItemViewHolder> implements InterfaceC1074200dx1 {
    public ArrayList<Comment> a = new ArrayList<>();
    public ItemMobParam b;
    public String c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return UserPublishActiveness.INVALID_VALUE;
    }

    @Override // X.InterfaceC1074200dx1
    public final int getRealItemCount() {
        return this.a.size();
    }

    @Override // X.InterfaceC1074200dx1
    public final int LLILL(int i) {
        return i % this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = SearchHotSpotCommentItemViewHolder.o;
        return new SearchHotSpotCommentItemViewHolder(SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d304a, parent));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        UrlModel avatarThumb;
        CharSequence text;
        SearchHotSpotCommentItemViewHolder holder = (SearchHotSpotCommentItemViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Comment comment = this.a.get(LLILL(i));
        LLILL(i);
        Intrinsics.checkNotNull(comment);
        ItemMobParam itemMob = this.b;
        Intrinsics.checkNotNull(itemMob);
        String docId = this.c;
        Intrinsics.checkNotNull(docId);
        holder.getClass();
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(itemMob, "itemMob");
        Intrinsics.checkNotNullParameter(docId, "docId");
        holder.LJJII(itemMob);
        holder.h = docId;
        holder.n = comment;
        User user = comment.getUser();
        if (user != null) {
            avatarThumb = user.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(avatarThumb));
        lightenImageRequestBuilderLoad.into((SmartImageView) holder.f9342m.getValue());
        lightenImageRequestBuilderLoad.display();
        TextView textView = holder.j;
        CharSequence charSequenceConvertToEmojiSpan = EmojiViewHelper.convertToEmojiSpan(holder.itemView.getContext(), comment.getText(), holder.j.getLineHeight());
        Intrinsics.checkNotNullExpressionValue(charSequenceConvertToEmojiSpan, "convertToEmojiSpan(...)");
        textView.setText(StringsKt__StringsKt.trim(charSequenceConvertToEmojiSpan));
        TextView textView2 = holder.l;
        if (comment.getDiggCount() != 0) {
            text = C865630Xqo.LIZ(comment.getDiggCount());
        } else {
            text = holder.getContext().getText(R.string.__res_0x7f1101cb);
        }
        textView2.setText(text);
        ViewUtils.LJIILJJIL(!C2123308Dk.LIZ(comment), holder.l, holder.k);
        if (C2123308Dk.LIZ(comment)) {
            holder.i.setBackground(holder.itemView.getResources().getDrawable(R.drawable.__res_0x7f0853fc));
            holder.j.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(holder.itemView.getContext().getResources(), R.color.__res_0x7f060156));
        } else {
            holder.i.setBackground(holder.itemView.getResources().getDrawable(R.drawable.__res_0x7f0853fb));
            holder.j.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(holder.itemView.getContext().getResources(), R.color.TextPrimary));
        }
        if (comment.isUserDigged()) {
            holder.k.setImageDrawable(holder.itemView.getContext().getResources().getDrawable(R.drawable.__res_0x7f0854e9));
            holder.l.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(holder.itemView.getContext().getResources(), R.color.__res_0x7f060156));
        } else {
            holder.k.setImageDrawable(holder.itemView.getContext().getResources().getDrawable(R.drawable.__res_0x7f0854ea));
            holder.l.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(holder.itemView.getContext().getResources(), R.color.__res_0x7f060198));
        }
    }
}
