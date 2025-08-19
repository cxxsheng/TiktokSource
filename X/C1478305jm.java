package X;

import Y.ACListenerS16S0200000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.AdFeedbackTag;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05jm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1478305jm extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public Function1<? super AdFeedbackTag, Unit> a;
    public List<? extends AdFeedbackTag> b = CollectionsKt__CollectionsKt.emptyList();
    public int c = -1;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return i == 0 ? 1 : 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0938, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C1478505jo(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0937, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new C1478405jn(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(holder, "holder");
        AdFeedbackTag adFeedbackTag = this.b.get(i);
        String str = "";
        if (holder instanceof C1478505jo) {
            DuxTextView duxTextView = ((C1478505jo) holder).a;
            String name = adFeedbackTag.getName();
            if (name != null) {
                str = name;
            }
            duxTextView.setText(str);
            return;
        }
        if (!(holder instanceof C1478405jn)) {
            return;
        }
        C1478405jn c1478405jn = (C1478405jn) holder;
        DuxTextView duxTextView2 = c1478405jn.a;
        String name2 = adFeedbackTag.getName();
        if (name2 != null) {
            str = name2;
        }
        duxTextView2.setText(str);
        DuxImageView duxImageView = c1478405jn.b;
        if (this.c == c1478405jn.getLayoutPosition()) {
            z = true;
        } else {
            z = false;
        }
        duxImageView.setSelected(z);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS16S0200000_2(holder, this, MediaPlayer.MEDIA_PLAYER_OPTION_CODECPOOL_RESPONSE));
    }
}
