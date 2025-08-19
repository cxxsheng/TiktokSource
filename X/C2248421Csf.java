package X;

import Y.ACListenerS71S0100000_34;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGameInviteShareConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IMGameShareInviteContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Csf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2248421Csf extends C570420MIr<C1703820uKX> {
    public TextView U4;
    public TextView V4;
    public RemoteImageView W4;
    public Disposable X4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean v3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.X4;
        if (disposable != null && !disposable.isDisposed()) {
            Disposable disposable2 = this.X4;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.X4 = null;
        }
    }

    @Override // X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        this.U4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2bw_res_0x7f0ab855);
        this.W4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.v_y_res_0x7f0a921c);
        this.V4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2bs_res_0x7f0ab851);
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new ACListenerS71S0100000_34(this, 38));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        IMGameShareInviteContent iMGameShareInviteContent;
        String str;
        String str2;
        String string;
        String str3;
        String str4;
        super.onAttachedToWindow();
        if (!this.u2) {
            BaseContent baseContent = this.C1;
            if ((baseContent instanceof IMGameShareInviteContent) && (iMGameShareInviteContent = (IMGameShareInviteContent) baseContent) != null) {
                boolean zIsInstalledApp = ToolUtils.isInstalledApp(this.itemView.getContext(), iMGameShareInviteContent.getPackageName());
                if (iMGameShareInviteContent.getSchemeDomain() == IMGameShareInviteContent.SchemeDomain.OUTSTATION.getValue() && !zIsInstalledApp) {
                    str = "download";
                } else if (iMGameShareInviteContent.getRoomStatus() == IMGameShareInviteContent.RoomStatus.ACCESSIBLE.getValue()) {
                    str = "available";
                } else {
                    str = "unavailable";
                }
                if (C20456814uR.LIZIZ(Z2())) {
                    str2 = "group";
                } else {
                    str2 = "private";
                }
                Integer gameId = iMGameShareInviteContent.getGameId();
                String str5 = "";
                if (gameId == null || (string = gameId.toString()) == null) {
                    string = "";
                }
                Map<String, String> extra = iMGameShareInviteContent.getExtra();
                if (extra == null || (str3 = extra.get("link_id")) == null) {
                    str3 = "";
                }
                Map<String, String> extra2 = iMGameShareInviteContent.getExtra();
                if (extra2 != null && (str4 = extra2.get("invite_type")) != null) {
                    str5 = str4;
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("status", str);
                eventMapBuilderNewBuilder.appendParam("chat_type", str2);
                eventMapBuilderNewBuilder.appendParam("game_app_id", string);
                eventMapBuilderNewBuilder.appendParam("link_id", str3);
                eventMapBuilderNewBuilder.appendParam("params_for_special", "game_invite");
                eventMapBuilderNewBuilder.appendParam("invite_type", str5);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("game_invite_card_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.gameinvite.basic.GameShareInviteViewHolder", "com.ss.android.ugc.aweme.im.sdk.chat.gameinvite.basic.GameShareInviteViewHolder", "logGameInviteCardShow", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/im/sdk/chat/model/IMGameShareInviteContent;Ljava/lang/String;)V", "0");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2248421Csf(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        super.i4(msg);
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.g2);
        TextView textView = this.U4;
        if (textView != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), c0mysLIZ.LJIIJJI));
        }
    }

    public final void o4(int i) {
        IMGameShareInviteContent iMGameShareInviteContent;
        String str;
        String str2;
        String string;
        String str3;
        String str4;
        if (Z2().isSelf()) {
            return;
        }
        BaseContent baseContent = this.C1;
        if ((baseContent instanceof IMGameShareInviteContent) && (iMGameShareInviteContent = (IMGameShareInviteContent) baseContent) != null) {
            if (i == IMGameShareInviteContent.JumpGameResult.PULLSTATION.getValue()) {
                str = "download";
            } else if (i == IMGameShareInviteContent.JumpGameResult.SUCCESS.getValue()) {
                str = "inflow_success";
            } else if (i == IMGameShareInviteContent.JumpGameResult.INNER.getValue()) {
                str = "inner";
            } else if (i == IMGameShareInviteContent.JumpGameResult.INTERCEPT.getValue()) {
                str = "intercept";
            } else {
                str = "inflow_fail";
            }
            if (C20456814uR.LIZIZ(Z2())) {
                str2 = "group";
            } else {
                str2 = "private";
            }
            Integer gameId = iMGameShareInviteContent.getGameId();
            String str5 = "";
            if (gameId == null || (string = gameId.toString()) == null) {
                string = "";
            }
            Map<String, String> extra = iMGameShareInviteContent.getExtra();
            if (extra != null && (str4 = extra.get("link_id")) != null) {
                str5 = str4;
            }
            Map<String, String> extra2 = iMGameShareInviteContent.getExtra();
            if (extra2 == null || (str3 = extra2.get("invite_type")) == null || str3.length() == 0) {
                if (iMGameShareInviteContent.getType() == 9701) {
                    str3 = "from_game";
                } else {
                    str3 = "from_camp";
                }
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("status", str);
            eventMapBuilderNewBuilder.appendParam("chat_type", str2);
            eventMapBuilderNewBuilder.appendParam("game_app_id", string);
            eventMapBuilderNewBuilder.appendParam("link_id", str5);
            eventMapBuilderNewBuilder.appendParam("params_for_special", "game_invite");
            eventMapBuilderNewBuilder.appendParam("invite_type", str3);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("game_invite_card_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.gameinvite.basic.GameShareInviteViewHolder", "com.ss.android.ugc.aweme.im.sdk.chat.gameinvite.basic.GameShareInviteViewHolder", "logGameInviteCardClick", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/im/sdk/chat/model/IMGameShareInviteContent;Ljava/lang/String;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0uIe
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                Intrinsics.checkNotNull(context);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC577610MeK
    public final void i2(InterfaceC1702790uIs interfaceC1702790uIs, int i, List payloads) {
        String title;
        C0MXR item = (C0MXR) interfaceC1702790uIs;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.i2(item, i, payloads);
        TextView textView = this.U4;
        if (textView != null) {
            IMGameShareInviteContent iMGameShareInviteContent = (IMGameShareInviteContent) item.LIZIZ;
            if (iMGameShareInviteContent != null) {
                title = iMGameShareInviteContent.getTitle(false);
            } else {
                title = null;
            }
            textView.setText(title);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC577610MeK
    public final void j2(InterfaceC1702790uIs interfaceC1702790uIs, int i, List payloads) {
        String title;
        C0MXR item = (C0MXR) interfaceC1702790uIs;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.j2(item, i, payloads);
        TextView textView = this.U4;
        if (textView != null) {
            IMGameShareInviteContent iMGameShareInviteContent = (IMGameShareInviteContent) item.LIZIZ;
            if (iMGameShareInviteContent != null) {
                title = iMGameShareInviteContent.getTitle(true);
            } else {
                title = null;
            }
            textView.setText(title);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        IMGameShareInviteContent iMGameShareInviteContent;
        String strLIZLLL;
        IMGameShareInviteContent iMGameShareInviteContent2;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        IMGameShareInviteContent iMGameShareInviteContent3 = (IMGameShareInviteContent) item.LIZIZ;
        if (iMGameShareInviteContent3 != null) {
            TextView textView = this.V4;
            if (textView != null) {
                T t2 = this.v2;
                if (t2 != 0 && (iMGameShareInviteContent2 = (IMGameShareInviteContent) t2.LIZIZ) != null) {
                    if (iMGameShareInviteContent2.getShouldCheckAppExists() && !ToolUtils.isInstalledApp(this.itemView.getContext(), iMGameShareInviteContent2.getPackageName())) {
                        strLIZLLL = this.itemView.getContext().getString(R.string.__res_0x7f114026);
                        Intrinsics.checkNotNullExpressionValue(strLIZLLL, "getString(...)");
                    } else {
                        strLIZLLL = iMGameShareInviteContent2.getDescription();
                    }
                } else {
                    strLIZLLL = ImGameInviteShareConfig.LIZ().LIZLLL();
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                }
                textView.setText(strLIZLLL);
            }
            TextView textView2 = this.V4;
            if (textView2 != null) {
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                boolean z = this.g2;
                BaseContent baseContent = this.C1;
                Integer numValueOf = null;
                if ((baseContent instanceof IMGameShareInviteContent) && (iMGameShareInviteContent = (IMGameShareInviteContent) baseContent) != null) {
                    numValueOf = Integer.valueOf(iMGameShareInviteContent.getRoomStatus());
                }
                int value = IMGameShareInviteContent.RoomStatus.ACCESSIBLE.getValue();
                if (numValueOf != null && numValueOf.intValue() == value) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061053);
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, MessageCellStyleHelper.LIZ(z).LJIIL);
                }
                textView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            if (!TextUtils.isEmpty(iMGameShareInviteContent3.getCoverUrl())) {
                C555440Ljf c555440Ljf = new C555440Ljf(this.W4);
                String coverUrl = iMGameShareInviteContent3.getCoverUrl();
                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                frescoLoadParams.LIZLLL = coverUrl;
                frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
                c555440Ljf.LIZ("cause_GameShareInviteViewHolder1");
                Drawable drawable = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_ic_game_invite);
                FrescoLoadParams frescoLoadParams2 = c555440Ljf.LIZ;
                frescoLoadParams2.LJJIIZ = drawable;
                ImFrescoHelper.loadFresco(frescoLoadParams2);
            } else {
                C555440Ljf c555440Ljf2 = new C555440Ljf(this.W4);
                c555440Ljf2.LIZ.LJ = R.drawable.im_msg_game_default;
                c555440Ljf2.LIZ("cause_GameShareInviteViewHolder2");
                ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
            }
            if (iMGameShareInviteContent3.needUpdateDescription()) {
                LruCache<Long, C19518611Hx> lruCache = C20461614vD.LIZ;
                C20461614vD.LIZ(Long.valueOf(Z2().getMsgId()), Z2().getUuid(), Long.valueOf(Z2().getConversationShortId()), Z2().getConversationId(), this.itemView.getContext(), iMGameShareInviteContent3.getRequestNetworkInternalTime(), iMGameShareInviteContent3.getShouldCheckAppExists(), iMGameShareInviteContent3.getPackageName());
            }
        }
    }
}
