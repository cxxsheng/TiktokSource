package com.bytedance.android.livesdk.ktvimpl.base.skin.viewHolder;

import X.C0XF0;
import X.C1621630sBy;
import X.C659040PmN;
import X.C659080PmR;
import X.InterfaceC659110PmU;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.plantform.model.MicPosTagInfo;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt;
import com.bytedance.android.livesdkapi.depend.message.DressPageItemCommon;
import com.bytedance.android.livesdkapi.depend.message.GetDressPageListMode;
import com.bytedance.android.livesdkapi.depend.message.TagDressPageItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class KtvHonorTagViewBinder extends C0XF0<C659080PmR, KtvHonorTagViewHolder> {
    public final InterfaceC659110PmU b;
    public final C659040PmN c;

    public KtvHonorTagViewBinder(InterfaceC659110PmU interfaceC659110PmU, C659040PmN reportWrapper) {
        Intrinsics.checkNotNullParameter(reportWrapper, "reportWrapper");
        this.b = interfaceC659110PmU;
        this.c = reportWrapper;
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d90, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new KtvHonorTagViewHolder(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public final class KtvHonorTagViewHolder extends RecyclerView.ViewHolder {
        public final Lazy a;
        public final Lazy b;
        public final Lazy c;
        public final Lazy d;
        public final /* synthetic */ KtvHonorTagViewBinder e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public KtvHonorTagViewHolder(KtvHonorTagViewBinder ktvHonorTagViewBinder, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.e = ktvHonorTagViewBinder;
            this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 384));
            this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 386));
            this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 387));
            this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 385));
        }
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C659080PmR c659080PmR) {
        boolean z;
        String str;
        final boolean z2;
        int i;
        final MicPosTagInfo micPosTagInfo;
        final Boolean boolValueOf;
        DressPageItemCommon dressPageItemCommon;
        DressPageItemCommon dressPageItemCommon2;
        DressPageItemCommon dressPageItemCommon3;
        String str2;
        DressPageItemCommon dressPageItemCommon4;
        DressPageItemCommon dressPageItemCommon5;
        DressPageItemCommon dressPageItemCommon6;
        final MicPosTagInfo micPosTagInfo2;
        TextView textView;
        TextView textView2;
        final KtvHonorTagViewHolder viewHolder2 = (KtvHonorTagViewHolder) viewHolder;
        final C659080PmR data = c659080PmR;
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        Intrinsics.checkNotNullParameter(data, "data");
        final String str3 = null;
        LiveImageUtils.LJJI((HSImageView) viewHolder2.a.getValue(), data.LIZ);
        TagDressPageItem tagDressPageItem = data.LIZIZ;
        if (tagDressPageItem != null && (micPosTagInfo2 = tagDressPageItem.micPosTagInfo) != null) {
            View view = (View) viewHolder2.b.getValue();
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0PiG
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View view2 = (View) viewHolder2.b.getValue();
                        IImageModel bgColorImg = micPosTagInfo2.getBgColorImg();
                        if (!(bgColorImg instanceof IImageModel)) {
                            bgColorImg = null;
                        }
                        KtvUtilsKt.LJIIIZ(view2, bgColorImg);
                    }
                });
            }
            String positionTagName = micPosTagInfo2.getPositionTagName();
            if (positionTagName != null && (textView2 = (TextView) viewHolder2.b.getValue()) != null) {
                textView2.setText(positionTagName);
            }
            if (!TextUtils.isEmpty(micPosTagInfo2.getTextColor()) && (textView = (TextView) viewHolder2.b.getValue()) != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(micPosTagInfo2.getTextColor()));
            }
        }
        TagDressPageItem tagDressPageItem2 = data.LIZIZ;
        if (tagDressPageItem2 != null && (dressPageItemCommon6 = tagDressPageItem2.common) != null && dressPageItemCommon6.isUnlocked) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ((View) viewHolder2.c.getValue()).setVisibility(8);
        } else {
            ((View) viewHolder2.c.getValue()).setVisibility(0);
        }
        TagDressPageItem tagDressPageItem3 = data.LIZIZ;
        if (tagDressPageItem3 != null && (dressPageItemCommon5 = tagDressPageItem3.common) != null) {
            str = dressPageItemCommon5.expireText;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            ((View) viewHolder2.d.getValue()).setVisibility(0);
            TextView textView3 = (TextView) viewHolder2.d.getValue();
            TagDressPageItem tagDressPageItem4 = data.LIZIZ;
            if (tagDressPageItem4 != null && (dressPageItemCommon4 = tagDressPageItem4.common) != null) {
                str2 = dressPageItemCommon4.expireText;
            } else {
                str2 = null;
            }
            textView3.setText(str2);
        } else {
            ((View) viewHolder2.d.getValue()).setVisibility(8);
        }
        TagDressPageItem tagDressPageItem5 = data.LIZIZ;
        if (tagDressPageItem5 != null && (dressPageItemCommon3 = tagDressPageItem5.common) != null && dressPageItemCommon3.isSelected) {
            z2 = true;
        } else {
            z2 = false;
        }
        View view2 = viewHolder2.itemView;
        if (z2) {
            i = R.drawable.__res_0x7f08629a;
        } else {
            i = R.drawable.__res_0x7f0862a3;
        }
        view2.setBackgroundResource(i);
        Integer numValueOf = Integer.valueOf(data.LIZJ);
        int value = GetDressPageListMode.LIST_MODE_FULL.getValue();
        if (numValueOf != null && numValueOf.intValue() == value) {
            View itemView = viewHolder2.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            LayoutParamExtensionsKt.LJIIJJI(itemView, C1621630sBy.LIZJ(7.0f));
        } else {
            View itemView2 = viewHolder2.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
            LayoutParamExtensionsKt.LJIIJJI(itemView2, C1621630sBy.LIZJ(14.0f));
        }
        TagDressPageItem tagDressPageItem6 = data.LIZIZ;
        if (tagDressPageItem6 != null) {
            micPosTagInfo = tagDressPageItem6.micPosTagInfo;
        } else {
            micPosTagInfo = null;
        }
        TagDressPageItem tagDressPageItem7 = data.LIZIZ;
        if (tagDressPageItem7 != null && (dressPageItemCommon2 = tagDressPageItem7.common) != null) {
            boolValueOf = Boolean.valueOf(dressPageItemCommon2.isUnlocked);
        } else {
            boolValueOf = null;
        }
        View view3 = viewHolder2.itemView;
        final KtvHonorTagViewBinder ktvHonorTagViewBinder = viewHolder2.e;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new View.OnClickListener() { // from class: X.0PmP
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                ViewEventTracker.onViewClick(view4);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view4);
                } else {
                    OperateMonitor.onClick(view4, ViewOnClickListenerC659060PmP.class.getName());
                    LIZ(this, view4);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:100:0x0153  */
            /* JADX WARN: Removed duplicated region for block: B:103:0x0158  */
            /* JADX WARN: Removed duplicated region for block: B:105:0x0164  */
            /* JADX WARN: Removed duplicated region for block: B:106:0x0167  */
            /* JADX WARN: Removed duplicated region for block: B:107:0x0169  */
            /* JADX WARN: Removed duplicated region for block: B:108:0x016b  */
            /* JADX WARN: Removed duplicated region for block: B:75:0x00fa  */
            /* JADX WARN: Removed duplicated region for block: B:78:0x0112  */
            /* JADX WARN: Removed duplicated region for block: B:94:0x0137  */
            /* JADX WARN: Removed duplicated region for block: B:97:0x0147  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static void LIZ(X.ViewOnClickListenerC659060PmP r20, android.view.View r21) {
                /*
                    Method dump skipped, instructions count: 471
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC659060PmP.LIZ(X.0PmP, android.view.View):void");
            }
        });
        C659040PmN c659040PmN = viewHolder2.e.c;
        c659040PmN.getClass();
        final List<String> list = c659040PmN.LIZ.get("ksong");
        TagDressPageItem tagDressPageItem8 = data.LIZIZ;
        if (tagDressPageItem8 != null && (dressPageItemCommon = tagDressPageItem8.common) != null) {
            str3 = dressPageItemCommon.dressId;
        }
        View view4 = viewHolder2.itemView;
        final KtvHonorTagViewBinder ktvHonorTagViewBinder2 = viewHolder2.e;
        final MicPosTagInfo micPosTagInfo3 = micPosTagInfo;
        final Boolean bool = boolValueOf;
        TimonTransmit.android_view_View_post(view4, new Runnable() { // from class: X.0PmM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str4;
                String string;
                String str5;
                if (viewHolder2.itemView.isShown() && (str4 = str3) != null && !StringsKt__StringsKt.isBlank(str4)) {
                    List<String> list2 = list;
                    if (list2 != null && list2.contains(str3)) {
                        return;
                    }
                    ktvHonorTagViewBinder2.c.LIZ("ksong", str3);
                    MicPosTagInfo micPosTagInfo4 = micPosTagInfo3;
                    String positionTagName2 = null;
                    if (micPosTagInfo4 != null) {
                        string = Long.valueOf(micPosTagInfo4.getTagType()).toString();
                    } else {
                        string = null;
                    }
                    MicPosTagInfo micPosTagInfo5 = micPosTagInfo3;
                    if (micPosTagInfo5 != null) {
                        positionTagName2 = micPosTagInfo5.getPositionTagName();
                    }
                    if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
                        str5 = "0";
                    } else {
                        str5 = ProfileManager.VERSION;
                    }
                    KtvLoggerHelper.LJJJJJL(string, positionTagName2, "ksong", str5, null, 48);
                }
            }
        });
    }
}
