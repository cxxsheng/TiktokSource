package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.CircleOptions;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.model.WechatCALink;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import java.util.HashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08ch, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2198808ch extends RecyclerView.Adapter<C08TB> {
    public final List<WechatCALink> a;
    public final Function2<WechatCALink, C08TB, Unit> b;
    public final HashSet<WechatCALink> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<WechatCALink> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2198808ch(List<WechatCALink> list, Function2<? super WechatCALink, ? super C08TB, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = list;
        this.b = callback;
        this.c = new HashSet<>();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1b73, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C08TB(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        WechatCALink wechatCALink;
        String avatarUrl;
        C08TB holder = (C08TB) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<WechatCALink> list = this.a;
        String name = null;
        if (list != null) {
            wechatCALink = list.get(i);
        } else {
            wechatCALink = null;
        }
        boolean zContains = CollectionsKt___CollectionsKt.contains(this.c, wechatCALink);
        holder.d = wechatCALink;
        holder.e = zContains;
        C555440Ljf c555440Ljf = new C555440Ljf(holder.c);
        c555440Ljf.LIZ("cause_WechatLinkViewHolder");
        if (wechatCALink != null) {
            avatarUrl = wechatCALink.getAvatarUrl();
        } else {
            avatarUrl = null;
        }
        c555440Ljf.LIZ.LIZLLL = avatarUrl;
        CircleOptions.Builder builder = new CircleOptions.Builder();
        builder.cornersRadius(UExKt.dp(6));
        CircleOptions circleOptionsBuild = builder.build();
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJJ = circleOptionsBuild;
        ImFrescoHelper.loadFresco(frescoLoadParams);
        DuxTextView duxTextView = holder.a;
        if (duxTextView != null) {
            if (wechatCALink != null) {
                name = wechatCALink.getName();
            }
            duxTextView.setText(name);
        }
        holder.h2();
    }
}
