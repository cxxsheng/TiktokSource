package com.bytedance.android.livesdk.interactivity.chatchannel.widget.adapter.viewbinder;

import X.C05F3;
import X.C0XF0;
import X.C1586040rGZ;
import X.C1586350rH4;
import X.C1621630sBy;
import X.InterfaceC1586050rGa;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.interactivity.chatchannel.model.ChannelLinkUserInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ChannelLinkerSeatUserViewBinder extends C0XF0<ChannelLinkUserInfo, ItemViewHolder> {
    public final InterfaceC1586050rGa b;

    public ChannelLinkerSeatUserViewBinder(C1586040rGZ clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.b = clickListener;
    }

    public static final class ItemViewHolder extends RecyclerView.ViewHolder {
        public ChannelLinkUserInfo a;
        public final HSImageView b;
        public final View c;
        public final HSImageView d;
        public final ProgressBar e;

        public final void h2(ChannelLinkUserInfo.LinkUserInfo linkUserInfo) {
            String nickName;
            String nickName2;
            if (linkUserInfo == null) {
                UtilityKotlinExtentionsKt.LJIJI(this.c);
                UtilityKotlinExtentionsKt.LJIJI(this.d);
                UtilityKotlinExtentionsKt.LJIJI(this.e);
                return;
            }
            UtilityKotlinExtentionsKt.LJIL(this.c);
            UtilityKotlinExtentionsKt.LJIL(this.d);
            String str = "";
            ChannelLinkUserInfo channelLinkUserInfo = null;
            if (linkUserInfo.getSilenceStatus() == 0) {
                ChannelLinkUserInfo channelLinkUserInfo2 = this.a;
                if (channelLinkUserInfo2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                } else {
                    channelLinkUserInfo = channelLinkUserInfo2;
                }
                User user = channelLinkUserInfo.LIZ;
                if (user != null && (nickName2 = user.getNickName()) != null) {
                    str = nickName2;
                }
                ImageLoader.LIZIZ(this.d, R.drawable.__res_0x7f087129);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f119338));
                String strRelease = StringBuilderCache.release(sb);
                HSImageView hSImageView = this.b;
                if (hSImageView != null) {
                    hSImageView.setImportantForAccessibility(1);
                }
                LiveAccessibilityHelper.LIZIZ(this.itemView, strRelease, true);
                UtilityKotlinExtentionsKt.LJIL(this.e);
                this.e.setProgress(C1586350rH4.LIZ(linkUserInfo.getVolumeLevel()));
                return;
            }
            ChannelLinkUserInfo channelLinkUserInfo3 = this.a;
            if (channelLinkUserInfo3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
            } else {
                channelLinkUserInfo = channelLinkUserInfo3;
            }
            User user2 = channelLinkUserInfo.LIZ;
            if (user2 != null && (nickName = user2.getNickName()) != null) {
                str = nickName;
            }
            UtilityKotlinExtentionsKt.LJIJI(this.e);
            ImageLoader.LIZIZ(this.d, R.drawable.__res_0x7f087128);
            HSImageView hSImageView2 = this.b;
            if (hSImageView2 != null) {
                hSImageView2.setImportantForAccessibility(1);
            }
            LiveAccessibilityHelper.LIZIZ(this.itemView, str, true);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemViewHolder(View itemView, InterfaceC1586050rGa clickListener) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            Intrinsics.checkNotNullParameter(clickListener, "clickListener");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dco);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.b = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qx__res_0x7f0a7028);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qyu);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            this.d = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ow8);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            this.e = (ProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, C05F3.LIZ(500L, new ALambdaS505S0200000_32(clickListener, this, 177)));
        }
    }

    @Override // X.C0XF0
    public final /* bridge */ /* synthetic */ void LIZIZ(RecyclerView.ViewHolder viewHolder, ChannelLinkUserInfo channelLinkUserInfo) {
        LJII((ItemViewHolder) viewHolder, channelLinkUserInfo);
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3c96, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new ItemViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
    }

    public static void LJII(ItemViewHolder holder, ChannelLinkUserInfo item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getClass();
        holder.a = item;
        ChannelLinkUserInfo channelLinkUserInfo = null;
        User user = item.LIZ;
        ImageUtil.LJIIL(holder.b, user.getAvatarThumb());
        String nickName = user.getNickName();
        Intrinsics.checkNotNullExpressionValue(nickName, "<get-nickName>(...)");
        HSImageView hSImageView = holder.b;
        if (hSImageView != null) {
            hSImageView.setImportantForAccessibility(1);
        }
        LiveAccessibilityHelper.LIZIZ(holder.itemView, nickName, true);
        ChannelLinkUserInfo channelLinkUserInfo2 = holder.a;
        if (channelLinkUserInfo2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        } else {
            channelLinkUserInfo = channelLinkUserInfo2;
        }
        holder.h2(channelLinkUserInfo.LIZJ);
    }

    @Override // X.C0XF0
    public final void LIZJ(Object obj, RecyclerView.ViewHolder viewHolder, List payloads) {
        ChannelLinkUserInfo.LinkUserInfo linkUserInfo;
        ItemViewHolder holder = (ItemViewHolder) viewHolder;
        ChannelLinkUserInfo item = (ChannelLinkUserInfo) obj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.size() == 0) {
            LJII(holder, item);
            return;
        }
        Object obj2 = payloads.get(payloads.size() - 1);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.os.Bundle");
        Bundle bundle = (Bundle) obj2;
        Iterator<String> it = bundle.keySet().iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next(), "link_user_info_changed")) {
                Serializable serializable = bundle.getSerializable("link_user_info_changed");
                ChannelLinkUserInfo channelLinkUserInfo = null;
                if (serializable instanceof ChannelLinkUserInfo.LinkUserInfo) {
                    linkUserInfo = (ChannelLinkUserInfo.LinkUserInfo) serializable;
                } else {
                    linkUserInfo = null;
                }
                ChannelLinkUserInfo channelLinkUserInfo2 = holder.a;
                if (channelLinkUserInfo2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                    channelLinkUserInfo2 = null;
                }
                channelLinkUserInfo2.LIZJ = linkUserInfo;
                ChannelLinkUserInfo channelLinkUserInfo3 = holder.a;
                if (channelLinkUserInfo3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                } else {
                    channelLinkUserInfo = channelLinkUserInfo3;
                }
                holder.h2(channelLinkUserInfo.LIZJ);
            }
        }
    }
}
