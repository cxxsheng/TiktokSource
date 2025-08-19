package X;

import Y.ACListenerS16S0200000_2;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0581, reason: invalid class name */
/* loaded from: classes23.dex */
public final class AnonymousClass0581 extends RecyclerView.Adapter<AnonymousClass0580> {
    public final AnonymousClass0582 a;
    public List<? extends MixStruct> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<? extends MixStruct> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public AnonymousClass0581(AnonymousClass0582 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        MixStruct mixStruct;
        AnonymousClass0580 holder = (AnonymousClass0580) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<? extends MixStruct> list = this.b;
        if (list != null && (mixStruct = list.get(i)) != null) {
            holder.getClass();
            Drawable drawable = ContextCompat.getDrawable(holder.itemView.getContext(), R.drawable.__res_0x7f081fcc);
            String str = mixStruct.mixName;
            if (str == null) {
                str = "";
            }
            ACListenerS16S0200000_2 aCListenerS16S0200000_2 = new ACListenerS16S0200000_2(holder, mixStruct, 1302);
            holder.d.setImageDrawable(drawable);
            holder.c.setText(str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, aCListenerS16S0200000_2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d11bf, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new AnonymousClass0580(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a);
    }
}
