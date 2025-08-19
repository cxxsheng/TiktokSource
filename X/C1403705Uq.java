package X;

import Y.ACListenerS16S0200000_2;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.model.ArtStyleSingle;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Uq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1403705Uq extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Function2<Integer, ArtStyleSingle, Unit> a;
    public final List<ArtStyleSingle> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1403705Uq(Function2<? super Integer, ? super ArtStyleSingle, Unit> onItemClickListener) {
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        this.a = onItemClickListener;
        this.b = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0211, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1403805Ur(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i >= 0 && i < getItemCount()) {
            ArtStyleSingle data = (ArtStyleSingle) ((ArrayList) this.b).get(i);
            if (holder instanceof C1403805Ur) {
                C1403805Ur c1403805Ur = (C1403805Ur) holder;
                c1403805Ur.getClass();
                Intrinsics.checkNotNullParameter(data, "data");
                c1403805Ur.h2(data);
                AVFrescoHelper.bindImage(c1403805Ur.a, Uri.parse(data.getUrl()), C739390Ssg.LIZ(50.0f), C739390Ssg.LIZ(50.0f));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS16S0200000_2(holder, this, 1196));
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        ArtStyleSingle artStyleSingle;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
            return;
        }
        if (!(holder instanceof C1403805Ur)) {
            return;
        }
        Object obj = payloads.get(0);
        if (!(obj instanceof ArtStyleSingle) || (artStyleSingle = (ArtStyleSingle) obj) == null) {
            return;
        }
        ((C1403805Ur) holder).h2(artStyleSingle);
    }
}
