package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveBaseMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E13, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E13 extends RecyclerView.Adapter<C1E16> {
    public final Context a;
    public final LifecycleOwner b;
    public final ArrayList<FormatLiveBaseMessage> c;
    public final LayoutInflater d;
    public final String e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.c.get(i).LIZ();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        C1E16 holder = (C1E16) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        holder.onViewAttachedToWindow();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        C1E16 holder = (C1E16) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        holder.onViewDetachedFromWindow();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        C1E16 holder = (C1E16) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        holder.unbind();
    }

    public final void LLLLIL(int i, FormatLiveBaseMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (i >= 0 && i <= this.c.size()) {
            this.c.add(i, message);
            notifyItemInserted(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1E16 holder = (C1E16) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        FormatLiveBaseMessage formatLiveBaseMessage = this.c.get(i);
        Intrinsics.checkNotNullExpressionValue(formatLiveBaseMessage, "get(...)");
        String str = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBindViewHolder ");
        sb.append(holder);
        sb.append(' ');
        sb.append(i);
        ALogger.i(str, StringBuilderCache.release(sb));
        holder.h2(formatLiveBaseMessage);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        String str = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreateViewHolder ");
        sb.append(i);
        ALogger.i(str, StringBuilderCache.release(sb));
        if (i == FormatLiveBaseMessage.MessageType.CHAT.getType()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.d, R.layout.__res_0x7f0d3b97, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new C2277851Dz2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        if (i == FormatLiveBaseMessage.MessageType.SYSTEM.getType()) {
            LifecycleOwner lifecycleOwner = this.b;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.d, R.layout.__res_0x7f0d3b96, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
            return new C1E19(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, lifecycleOwner);
        }
        if (i == FormatLiveBaseMessage.MessageType.REPLY.getType()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.d, R.layout.__res_0x7f0d3b95, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
            return new C2277371DyG(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.d, R.layout.__res_0x7f0d3b97, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "inflate(...)");
        return new C2277851Dz2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
    }

    public C1E13(Context context, LifecycleOwner lifecycleOwner, ArrayList<FormatLiveBaseMessage> messages) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(messages, "messages");
        this.a = context;
        this.b = lifecycleOwner;
        this.c = messages;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.d = layoutInflaterFrom;
        this.e = "FormatLiveMessageAdapter";
    }
}
