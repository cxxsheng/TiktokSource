package com.bytedance.android.live.liveinteract.enlarge.dialog.viewbinder;

import X.C05F3;
import X.C0XF0;
import X.C1621630sBy;
import X.C310120Byx;
import X.InterfaceC310150Bz0;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.List;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class MultiEnlargeGuestSelectViewBinder extends C0XF0<C310120Byx, ItemViewHolder> {
    public final int b;
    public final InterfaceC310150Bz0 c;

    public MultiEnlargeGuestSelectViewBinder(InterfaceC310150Bz0 selectedListener) {
        Intrinsics.checkNotNullParameter(selectedListener, "selectedListener");
        this.b = 4;
        this.c = selectedListener;
    }

    @Override // X.C0XF0
    public final /* bridge */ /* synthetic */ void LIZIZ(RecyclerView.ViewHolder viewHolder, C310120Byx c310120Byx) {
        LJII((ItemViewHolder) viewHolder, c310120Byx);
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a33, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        ItemViewHolder itemViewHolder = new ItemViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.c);
        C1621630sBy.LJJI();
        C1621630sBy.LIZJ(32.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemViewHolder.itemView, new ViewGroup.LayoutParams(-1, C1621630sBy.LIZJ(96.0f)));
        return itemViewHolder;
    }

    public static final class ItemViewHolder extends RecyclerView.ViewHolder {
        public final InterfaceC310150Bz0 a;
        public C310120Byx b;
        public final HSImageView c;
        public final TextView d;
        public final View e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemViewHolder(View itemView, InterfaceC310150Bz0 selectedListener) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            Intrinsics.checkNotNullParameter(selectedListener, "selectedListener");
            this.a = selectedListener;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hqs);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.c = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hqw);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xp8);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, BuildConfig.VERSION_CODE)));
        }
    }

    public static void LJII(ItemViewHolder holder, C310120Byx item) {
        IImageModel avatarMedium;
        String strRelease;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getClass();
        holder.b = item;
        HSImageView hSImageView = holder.c;
        IBaseUser user = item.LIZIZ.getUser();
        if (user != null) {
            avatarMedium = user.getAvatarMedium();
        } else {
            avatarMedium = null;
        }
        ImageUtil.LJIIL(hSImageView, avatarMedium);
        TextView textView = holder.d;
        IBaseUser user2 = item.LIZIZ.getUser();
        if (user2 == null || (strRelease = user2.getNickName()) == null) {
            strRelease = "";
        }
        int i = 0;
        if (strRelease.length() > 4) {
            StringBuilder sb = StringBuilderCache.get();
            String strSubstring = strRelease.substring(0, 4);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append("...");
            strRelease = StringBuilderCache.release(sb);
        }
        textView.setText(strRelease);
        View view = holder.e;
        if (!item.LIZ) {
            i = 8;
        }
        view.setVisibility(i);
    }

    @Override // X.C0XF0
    public final void LIZJ(Object obj, RecyclerView.ViewHolder viewHolder, List payloads) {
        BaseBundle baseBundle;
        int i;
        ItemViewHolder holder = (ItemViewHolder) viewHolder;
        C310120Byx item = (C310120Byx) obj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.size() == 0) {
            LJII(holder, item);
            return;
        }
        for (Object obj2 : payloads) {
            if ((obj2 instanceof Bundle) && (baseBundle = (BaseBundle) obj2) != null) {
                if (baseBundle.size() == 0) {
                    LJII(holder, item);
                } else {
                    holder.getClass();
                    holder.b = item;
                    for (String str : baseBundle.keySet()) {
                        if (Intrinsics.areEqual(str, "payload_key_guest_selected_state_update")) {
                            boolean z = baseBundle.getBoolean(str);
                            C310120Byx c310120Byx = holder.b;
                            if (c310120Byx != null) {
                                c310120Byx.LIZ = z;
                            }
                            View view = holder.e;
                            if (z) {
                                i = 0;
                            } else {
                                i = 8;
                            }
                            view.setVisibility(i);
                        }
                    }
                }
            }
        }
    }
}
