package X;

import Y.ACListenerS7S0101000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.057l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C13434057l extends RecyclerView.Adapter<C13435057m> {
    public final List<C13436057n> a;
    public final InterfaceC13431057i b;
    public int c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public C13434057l(List bubbleList, C1115740f21 listener) {
        Intrinsics.checkNotNullParameter(bubbleList, "bubbleList");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = bubbleList;
        this.b = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d4340, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C13435057m(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        C13435057m holder = (C13435057m) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        int i2 = 0;
        holder.setIsRecyclable(false);
        C13436057n bubble = this.a.get(i);
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        HSImageView hSImageView = holder.b;
        IImageModel iImageModel = bubble.LIZIZ;
        Intrinsics.checkNotNullParameter(hSImageView, "<this>");
        ImageLoader.LJIIJJI(hSImageView, iImageModel);
        if (i == this.c) {
            z = true;
        } else {
            z = false;
        }
        View view = holder.a;
        if (!z) {
            i2 = 8;
        }
        view.setVisibility(i2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS7S0101000_2(i, this, 69));
    }
}
