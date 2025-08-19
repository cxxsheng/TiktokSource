package com.bytedance.android.livesdk.interactivity.chatchannel.widget.adapter.viewbinder;

import X.C05F3;
import X.C0XF0;
import X.C1579010r5E;
import X.C1586190rGo;
import X.C1621630sBy;
import X.InterfaceC1586250rGu;
import android.os.BaseBundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ChannelMemberTitleViewBinder extends C0XF0<C1586190rGo, ItemViewHolder> {
    public final InterfaceC1586250rGu b;

    public ChannelMemberTitleViewBinder(C1579010r5E clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.b = clickListener;
    }

    public static final class ItemViewHolder extends RecyclerView.ViewHolder {
        public C1586190rGo a;
        public final TextView b;
        public final TextView c;
        public final LinearLayout d;
        public final ImageView e;
        public final TextView f;
        public final LinearLayout g;
        public final ImageView h;
        public final TextView i;

        public final void h2(C1586190rGo item) {
            String strLJJIIJ;
            Intrinsics.checkNotNullParameter(item, "item");
            this.a = item;
            this.b.setText(item.LIZ);
            LiveAccessibilityHelper.LIZ(this.b, item.LIZ);
            LiveAccessibilityHelper.LIZ(this.d, C1621630sBy.LJJIII(R.string.__res_0x7f119350));
            LiveAccessibilityHelper.LIZ(this.d, C1621630sBy.LJJIII(R.string.__res_0x7f119346));
            LiveAccessibilityHelper.LIZ(this.g, C1621630sBy.LJJIII(R.string.__res_0x7f11933b));
            if (item.LJFF) {
                UtilityKotlinExtentionsKt.LJIL(this.g);
            } else {
                UtilityKotlinExtentionsKt.LJIJI(this.g);
            }
            long j = item.LIZIZ;
            long j2 = item.LIZJ;
            C1586190rGo c1586190rGo = this.a;
            C1586190rGo c1586190rGo2 = null;
            if (c1586190rGo == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
                c1586190rGo = null;
            }
            c1586190rGo.LIZIZ = j;
            C1586190rGo c1586190rGo3 = this.a;
            if (c1586190rGo3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
                c1586190rGo3 = null;
            }
            c1586190rGo3.LIZJ = j2;
            C1586190rGo c1586190rGo4 = this.a;
            if (c1586190rGo4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
            } else {
                c1586190rGo2 = c1586190rGo4;
            }
            if (c1586190rGo2.LJFF) {
                strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11ae3f, String.valueOf(j), String.valueOf(j2));
            } else {
                strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11ae3e, String.valueOf(j));
            }
            this.c.setText(strLJJIIJ);
            LiveAccessibilityHelper.LIZ(this.c, strLJJIIJ);
            if (item.LIZLLL) {
                this.e.setAlpha(1.0f);
                this.f.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d51));
            } else {
                this.e.setAlpha(0.3f);
                this.f.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d5b));
            }
            if (item.LJ) {
                this.h.setAlpha(1.0f);
                this.i.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d51));
            } else {
                this.h.setAlpha(0.3f);
                this.i.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d5b));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemViewHolder(View itemView, InterfaceC1586250rGu clickListener) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            Intrinsics.checkNotNullParameter(clickListener, "clickListener");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v0__res_0x7f0a901a);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e91);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xze);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            this.d = linearLayout;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l7_);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m7o);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
            this.e = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2ic_res_0x7f0ab95c);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
            this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sdm);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
            LinearLayout linearLayout2 = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
            this.g = linearLayout2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m_l_res_0x7f0a5969);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
            this.h = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2s3_res_0x7f0abb0b);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
            this.i = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, C05F3.LIZ(500L, new ALambdaS916S0100000_32(clickListener, 658)));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, C05F3.LIZ(500L, new ALambdaS916S0100000_32(clickListener, 659)));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, C05F3.LIZ(500L, new ALambdaS916S0100000_32(clickListener, 660)));
        }
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1586190rGo c1586190rGo) {
        ItemViewHolder holder = (ItemViewHolder) viewHolder;
        C1586190rGo item = c1586190rGo;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.h2(item);
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d28, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new ItemViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
    }

    @Override // X.C0XF0
    public final void LIZJ(Object obj, RecyclerView.ViewHolder viewHolder, List payloads) {
        ItemViewHolder holder = (ItemViewHolder) viewHolder;
        C1586190rGo item = (C1586190rGo) obj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.size() == 0) {
            holder.h2(item);
            return;
        }
        Object obj2 = payloads.get(payloads.size() - 1);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.os.Bundle");
        Iterator<String> it = ((BaseBundle) obj2).keySet().iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next(), "payload_key_channel_title")) {
                holder.h2(item);
            }
        }
    }
}
