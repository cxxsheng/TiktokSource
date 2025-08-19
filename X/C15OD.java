package X;

import Y.ACListenerS0S0210000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.services.clonex.UserStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15OD, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15OD extends RecyclerView.Adapter<C15OE> {
    public final InterfaceC1272304re a;
    public List<UserStruct> b;
    public Set<UserStruct> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public C15OD(C2185971Aa8 eventHandler) {
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        this.a = eventHandler;
        this.b = CollectionsKt__CollectionsKt.emptyList();
        this.c = SetsKt__SetsKt.emptySet();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2b6d, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C15OE(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        List<String> urlList;
        C15OE holder = (C15OE) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        UserStruct item = this.b.get(i);
        Set<UserStruct> set = this.c;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((UserStruct) it.next()).getUid());
        }
        boolean zContains = arrayList.contains(this.b.get(i).getUid());
        InterfaceC1272304re eventHandler = this.a;
        holder.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        UrlModel avatarThumb = item.getAvatarThumb();
        if (avatarThumb != null && (urlList = avatarThumb.getUrlList()) != null) {
            str = urlList.get(0);
        } else {
            str = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) str);
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.roundAsCircle(true);
        lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
        lightenImageRequestBuilderLoad.autoPlayAnimations(false);
        lightenImageRequestBuilderLoad.LIZJ();
        lightenImageRequestBuilderLoad.into(holder.b);
        lightenImageRequestBuilderLoad.display();
        holder.d.setText(item.getNickname());
        if (zContains) {
            holder.c.setVisibility(0);
        } else {
            holder.c.setVisibility(4);
        }
        holder.c.setChecked(zContains);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, new ACListenerS0S0210000_2(eventHandler, zContains, item, 0));
    }
}
