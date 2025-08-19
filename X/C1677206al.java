package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.livesdk.chatroom.replay.view.ReplayUnionLiveAvatarImageView;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.06al, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1677206al extends RecyclerView.Adapter<C1677306am> {
    public final List<IBaseUser> a = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return RangesKt___RangesKt.coerceAtMost(((ArrayList) this.a).size(), 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d40d4, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1677306am(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLIL, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(C1677306am holder, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iLIZJ;
        Intrinsics.checkNotNullParameter(holder, "holder");
        IBaseUser anchor = (IBaseUser) ((ArrayList) this.a).get(i);
        int itemCount = getItemCount();
        holder.getClass();
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        ImageLoader.LIZ(holder.a, anchor.getAvatarMedium(), UtilityKotlinExtentionsKt.LIZJ(18), UtilityKotlinExtentionsKt.LIZJ(18));
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        boolean z = false;
        if (marginLayoutParams != null) {
            if (i == 0) {
                iLIZJ = 0;
            } else {
                iLIZJ = UtilityKotlinExtentionsKt.LIZJ(-8);
            }
            marginLayoutParams.leftMargin = iLIZJ;
        }
        ReplayUnionLiveAvatarImageView replayUnionLiveAvatarImageView = holder.a;
        if (itemCount >= 2 && i != itemCount - 1) {
            z = true;
        }
        replayUnionLiveAvatarImageView.setEnable(z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        C1677306am holder = (C1677306am) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
            return;
        }
        boolean z = false;
        if (!Intrinsics.areEqual(payloads.get(0), (Object) 898)) {
            return;
        }
        int itemCount = getItemCount();
        ReplayUnionLiveAvatarImageView replayUnionLiveAvatarImageView = holder.a;
        if (itemCount >= 2 && i != itemCount - 1) {
            z = true;
        }
        replayUnionLiveAvatarImageView.setEnable(z);
    }
}
