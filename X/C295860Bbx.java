package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.linkpanel.util.HighScoreSongBadgeProvider;
import com.bytedance.android.live.liveinteract.linkpanel.viewholder.LinkPanelGuestViewHolder;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Bbx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C295860Bbx extends C0XF0<ILinkPlayerInfoBridge, LinkPanelGuestViewHolder> {
    public final InterfaceC295530BbQ b;
    public final int c;

    public C295860Bbx(InterfaceC295530BbQ callback, int i) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.b = callback;
        this.c = i;
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        LinkPanelGuestViewHolder holder = (LinkPanelGuestViewHolder) viewHolder;
        ILinkPlayerInfoBridge item = iLinkPlayerInfoBridge;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        if (this.c == 1 && item.getListUserType() == 1 && !item.isHasExposed()) {
            IBaseUser user = item.getUser();
            Intrinsics.checkNotNull(user);
            String idString = user.getIdString();
            boolean zIsActive = item.isActive();
            boolean zIsHasInvited = item.isHasInvited();
            IBaseUser user2 = item.getUser();
            Intrinsics.checkNotNull(user2);
            C295180Bar.LJIIIZ(idString, "audience", true, zIsActive, zIsHasInvited, user2.isSubscriber());
            item.setHasExposed(true);
        }
        holder.h2(item);
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3cb4, parent, false);
        List<InterfaceC295990BcA> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC295990BcA[]{C295890Bc0.LIZ, HighScoreSongBadgeProvider.LIZ, C295910Bc2.LIZ, C295900Bc1.LIZ, C295930Bc4.LIZ, C296120BcN.LIZ});
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10)), 16));
        for (InterfaceC295990BcA interfaceC295990BcA : listListOf) {
            AbstractC296050BcG abstractC296050BcGLIZIZ = interfaceC295990BcA.LIZIZ();
            Context context = inflater.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Pair pair = new Pair(abstractC296050BcGLIZIZ, interfaceC295990BcA.LIZ(context, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rx5)));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new LinkPanelGuestViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.c, this.b, linkedHashMap);
    }
}
