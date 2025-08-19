package X;

import Y.ACListenerS79S0100000_42;
import Y.ACListenerS84S0100000_48;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.view.SmartAvatarBorderView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.ImAdvancedNoticeStatusResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.LiveAnnouncementStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.SubscribeInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.WebcastAnnouncementInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LiveAdvancedNoticeContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

@Deprecated(message = "已下线,3340以后无量")
/* renamed from: X.1Cuc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2249631Cuc extends BasicViewHolder<C0MTL> {
    public final String M4;
    public TextView N4;
    public View O4;
    public TextView P4;
    public ConstraintLayout Q4;
    public ConstraintLayout R4;
    public TextView S4;
    public DmtTextView T4;
    public ConstraintLayout U4;
    public AvatarImageView V4;
    public LottieAnimationView W4;
    public DmtTextView X4;
    public final RecyclerView Y4;
    public Conversation Z4;
    public Message a5;
    public C2249621Cub b5;
    public final C1722340uoP c5;
    public Message d5;
    public long e5;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean K2() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean P2() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        int i;
        super.onAttachedToWindow();
        if (!this.g2) {
            C2249621Cub c2249621Cub = this.b5;
            Integer status = null;
            if (c2249621Cub == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noticeCache");
                c2249621Cub = null;
            }
            if (c2249621Cub.LIZ != null) {
                String conversationId = Z2().getConversationId();
                C2249621Cub c2249621Cub2 = this.b5;
                if (c2249621Cub2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("noticeCache");
                    c2249621Cub2 = null;
                }
                ImAdvancedNoticeStatusResponse imAdvancedNoticeStatusResponse = c2249621Cub2.LIZ;
                if (imAdvancedNoticeStatusResponse != null) {
                    status = imAdvancedNoticeStatusResponse.getStatus();
                }
                int status2 = LiveAnnouncementStatus.StatusLiving.getStatus();
                if (status != null && status.intValue() == status2) {
                    i = 2;
                } else {
                    int status3 = LiveAnnouncementStatus.StatusNormal.getStatus();
                    if (status != null && status.intValue() == status3) {
                        i = 1;
                    }
                    q4("livesdk_live_announce_card_show");
                }
                C1854550yFe.LJLILLLLZI(i, conversationId, String.valueOf(Z2().getSender()));
                q4("livesdk_live_announce_card_show");
            }
        }
        EventBusWrapper.register(this);
    }

    public final void s4() {
        Integer subscribeCount;
        SubscribeInfo subscribeInfoLJJLIIIJLLLLLLLZ;
        int iIntValue;
        Integer subscribeCount2;
        C2249621Cub c2249621Cub = this.b5;
        if (c2249621Cub == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noticeCache");
            c2249621Cub = null;
        }
        ImAdvancedNoticeStatusResponse imAdvancedNoticeStatusResponse = c2249621Cub.LIZ;
        if (imAdvancedNoticeStatusResponse != null) {
            SubscribeInfo subscribeInfoLJJLIIIJLLLLLLLZ2 = imAdvancedNoticeStatusResponse.LJJLIIIJLLLLLLLZ();
            if (subscribeInfoLJJLIIIJLLLLLLLZ2 != null) {
                subscribeInfoLJJLIIIJLLLLLLLZ2.setSubscribeStatus(0);
            }
            SubscribeInfo subscribeInfoLJJLIIIJLLLLLLLZ3 = imAdvancedNoticeStatusResponse.LJJLIIIJLLLLLLLZ();
            if (subscribeInfoLJJLIIIJLLLLLLLZ3 != null) {
                SubscribeInfo subscribeInfoLJJLIIIJLLLLLLLZ4 = imAdvancedNoticeStatusResponse.LJJLIIIJLLLLLLLZ();
                if (subscribeInfoLJJLIIIJLLLLLLLZ4 != null && (subscribeCount2 = subscribeInfoLJJLIIIJLLLLLLLZ4.getSubscribeCount()) != null) {
                    iIntValue = subscribeCount2.intValue();
                } else {
                    iIntValue = 1;
                }
                subscribeInfoLJJLIIIJLLLLLLLZ3.setSubscribeCount(Integer.valueOf(iIntValue - 1));
            }
            SubscribeInfo subscribeInfoLJJLIIIJLLLLLLLZ5 = imAdvancedNoticeStatusResponse.LJJLIIIJLLLLLLLZ();
            if (subscribeInfoLJJLIIIJLLLLLLLZ5 != null && (subscribeCount = subscribeInfoLJJLIIIJLLLLLLLZ5.getSubscribeCount()) != null && subscribeCount.intValue() < 0 && (subscribeInfoLJJLIIIJLLLLLLLZ = imAdvancedNoticeStatusResponse.LJJLIIIJLLLLLLLZ()) != null) {
                subscribeInfoLJJLIIIJLLLLLLLZ.setSubscribeCount(0);
            }
            C20847116bC.LIZIZ(imAdvancedNoticeStatusResponse.LJJLIIIJLLLLLLLZ());
            u4(imAdvancedNoticeStatusResponse);
            r4(imAdvancedNoticeStatusResponse.LJJLIIIJLLLLLLLZ(), null);
        }
    }

    public final void t4() {
        int iIntValue;
        Integer subscribeCount;
        C2249621Cub c2249621Cub = this.b5;
        if (c2249621Cub == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noticeCache");
            c2249621Cub = null;
        }
        ImAdvancedNoticeStatusResponse imAdvancedNoticeStatusResponse = c2249621Cub.LIZ;
        if (imAdvancedNoticeStatusResponse != null) {
            SubscribeInfo subscribeInfoLJJLIIIJLLLLLLLZ = imAdvancedNoticeStatusResponse.LJJLIIIJLLLLLLLZ();
            if (subscribeInfoLJJLIIIJLLLLLLLZ != null) {
                subscribeInfoLJJLIIIJLLLLLLLZ.setSubscribeStatus(1);
            }
            SubscribeInfo subscribeInfoLJJLIIIJLLLLLLLZ2 = imAdvancedNoticeStatusResponse.LJJLIIIJLLLLLLLZ();
            if (subscribeInfoLJJLIIIJLLLLLLLZ2 != null) {
                SubscribeInfo subscribeInfoLJJLIIIJLLLLLLLZ3 = imAdvancedNoticeStatusResponse.LJJLIIIJLLLLLLLZ();
                if (subscribeInfoLJJLIIIJLLLLLLLZ3 != null && (subscribeCount = subscribeInfoLJJLIIIJLLLLLLLZ3.getSubscribeCount()) != null) {
                    iIntValue = subscribeCount.intValue();
                } else {
                    iIntValue = 0;
                }
                subscribeInfoLJJLIIIJLLLLLLLZ2.setSubscribeCount(Integer.valueOf(iIntValue + 1));
            }
            C20847116bC.LIZJ(imAdvancedNoticeStatusResponse.LJJLIIIJLLLLLLLZ());
            u4(imAdvancedNoticeStatusResponse);
            r4(imAdvancedNoticeStatusResponse.LJJLIIIJLLLLLLLZ(), null);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        View view;
        super.s3();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.qsp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.N4 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.d_r_res_0x7f0a1fe5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.O4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.oz0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.P4 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ze__res_0x7f0aa5ea);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.Q4 = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ze8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.R4 = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ze9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.S4 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zeg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.T4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.pbe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.U4 = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.pbd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.V4 = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.n_z_res_0x7f0a5f46);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.W4 = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ozz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.X4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        ACListenerS84S0100000_48 aCListenerS84S0100000_48 = new ACListenerS84S0100000_48(this, 6);
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(aCListenerS84S0100000_48);
        }
        ContentViewContainer contentViewContainer2 = this.x;
        if (contentViewContainer2 != null && (view = contentViewContainer2.LIZ) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, aCListenerS84S0100000_48);
        }
        DmtTextView dmtTextView = this.T4;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subscribeBtnTv");
            dmtTextView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS79S0100000_42(this, 31));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0184  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o4() {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2249631Cuc.o4():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2249631Cuc(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.M4 = "LiveAdvancedAnnounceViewHolder";
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        RecyclerView recyclerView = (RecyclerView) InjectionViewModelKt.LIZIZ(context, "recycler_view");
        this.Y4 = recyclerView;
        this.c5 = new C1722340uoP(recyclerView, itemView, H2(R.id.content));
    }

    public final void p4(LiveAnnouncementStatus liveAnnouncementStatus) {
        C2249621Cub c2249621Cub = this.b5;
        if (c2249621Cub == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noticeCache");
            c2249621Cub = null;
        }
        ImAdvancedNoticeStatusResponse imAdvancedNoticeStatusResponse = c2249621Cub.LIZ;
        if (imAdvancedNoticeStatusResponse != null) {
            imAdvancedNoticeStatusResponse.LJJLJLI(Integer.valueOf(liveAnnouncementStatus.getStatus()));
            imAdvancedNoticeStatusResponse.LJJLL(null);
            imAdvancedNoticeStatusResponse.LJJLJ(null);
        }
        Message message = this.a5;
        if (message != null) {
            message.addLocalExt("ext_is_final", ProfileManager.VERSION);
            message.addLocalExt("ext_status", String.valueOf(liveAnnouncementStatus.getStatus()));
            message.addLocalExt("ext_status_desc", liveAnnouncementStatus.getDesc());
            message.clearLocalExt("ext_subscriber_count");
            message.clearLocalExt("ext_subscriber_avatar_urls");
            message.clearLocalExt("ext_subscribe_status");
            message.clearLocalExt("ext_room_id");
            MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
            IRequestListener<Message> iRequestListener = new IRequestListener<Message>() { // from class: X.1Cuj
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Message message2) {
                    IMLog.i(this.a.M4, "makeStatusFinalAndSolid success");
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    Integer numValueOf;
                    String statusMsg;
                    String logId;
                    String str = this.a.M4;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("makeStatusFinalAndSolid fail!:code:");
                    String checkMsg = null;
                    if (iMError != null) {
                        numValueOf = Integer.valueOf(iMError.getCode());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(", statusMsg: ");
                    if (iMError != null) {
                        statusMsg = iMError.getStatusMsg();
                    } else {
                        statusMsg = null;
                    }
                    sb.append(statusMsg);
                    sb.append(", logId: ");
                    if (iMError != null) {
                        logId = iMError.getLogId();
                    } else {
                        logId = null;
                    }
                    sb.append(logId);
                    sb.append(", checkMsg: ");
                    if (iMError != null) {
                        checkMsg = iMError.getCheckMsg();
                    }
                    sb.append(checkMsg);
                    IMLog.e(str, StringBuilderCache.release(sb));
                }
            };
            UpdateMessageParam.LJIIIIZZ.getClass();
            messageOperatorImplLIZ.LJIILIIL(message, iRequestListener, UpdateMessageParam.LJIIJJI);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
        if (this.u2) {
            ContentViewContainer contentViewContainer = this.x;
            if (contentViewContainer != null) {
                contentViewContainer.LIZ(this.c5);
            }
        } else {
            ContentViewContainer contentViewContainer2 = this.x;
            if (contentViewContainer2 != null) {
                contentViewContainer2.LIZIZ(c0mysLIZ.LJIIJ);
            }
        }
        TextView textView = this.N4;
        DmtTextView dmtTextView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageTitleTv");
            textView = null;
        }
        TextView textView2 = this.N4;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageTitleTv");
            textView2 = null;
        }
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView2.getContext(), c0mysLIZ.LIZLLL));
        View view = this.O4;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("devider");
            view = null;
        }
        view.setBackgroundResource(c0mysLIZ.LJIL);
        TextView textView3 = this.P4;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liveMessageContentTv");
            textView3 = null;
        }
        TextView textView4 = this.P4;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liveMessageContentTv");
            textView4 = null;
        }
        textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView4.getContext(), c0mysLIZ.LIZLLL));
        TextView textView5 = this.S4;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subscriberCountTv");
            textView5 = null;
        }
        TextView textView6 = this.S4;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subscriberCountTv");
            textView6 = null;
        }
        textView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView6.getContext(), c0mysLIZ.LJJ));
        DmtTextView dmtTextView2 = this.X4;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liveDisableStatusTv");
            dmtTextView2 = null;
        }
        DmtTextView dmtTextView3 = this.X4;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liveDisableStatusTv");
            dmtTextView3 = null;
        }
        dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), c0mysLIZ.LJJI));
        DmtTextView dmtTextView4 = this.X4;
        if (dmtTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liveDisableStatusTv");
        } else {
            dmtTextView = dmtTextView4;
        }
        dmtTextView.setBackgroundResource(c0mysLIZ.LJJII);
    }

    @Subscribe
    public final void onLiveAnnouncementInfoCheck(C20550915My event) {
        Integer subscribeStatus;
        Integer subscribeStatus2;
        Integer subscribeStatus3;
        SubscribeInfo subscribeInfoLJJLIIIJLLLLLLLZ;
        SubscribeInfo subscribeInfoLJJLIIIJLLLLLLLZ2;
        Integer subscribeStatus4;
        Intrinsics.checkNotNullParameter(event, "event");
        WebcastAnnouncementInfo webcastAnnouncementInfo = event.LIZ;
        Message message = this.d5;
        if (message != null && webcastAnnouncementInfo.getMsgId() == message.getMsgId()) {
            C2249621Cub c2249621Cub = this.b5;
            if (c2249621Cub == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noticeCache");
                c2249621Cub = null;
            }
            ImAdvancedNoticeStatusResponse imAdvancedNoticeStatusResponse = c2249621Cub.LIZ;
            if (imAdvancedNoticeStatusResponse != null) {
                Integer status = imAdvancedNoticeStatusResponse.getStatus();
                int status2 = LiveAnnouncementStatus.StatusNormal.getStatus();
                if (status != null && status.intValue() == status2) {
                    C2249621Cub c2249621Cub2 = this.b5;
                    if (c2249621Cub2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("noticeCache");
                        c2249621Cub2 = null;
                    }
                    ImAdvancedNoticeStatusResponse imAdvancedNoticeStatusResponse2 = c2249621Cub2.LIZ;
                    if (imAdvancedNoticeStatusResponse2 == null || (subscribeInfoLJJLIIIJLLLLLLLZ2 = imAdvancedNoticeStatusResponse2.LJJLIIIJLLLLLLLZ()) == null || (subscribeStatus4 = subscribeInfoLJJLIIIJLLLLLLLZ2.getSubscribeStatus()) == null || subscribeStatus4.intValue() != 2) {
                        C2249621Cub c2249621Cub3 = this.b5;
                        if (c2249621Cub3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("noticeCache");
                            c2249621Cub3 = null;
                        }
                        ImAdvancedNoticeStatusResponse imAdvancedNoticeStatusResponse3 = c2249621Cub3.LIZ;
                        if (imAdvancedNoticeStatusResponse3 != null && (subscribeInfoLJJLIIIJLLLLLLLZ = imAdvancedNoticeStatusResponse3.LJJLIIIJLLLLLLLZ()) != null) {
                            subscribeStatus = subscribeInfoLJJLIIIJLLLLLLLZ.getSubscribeStatus();
                        } else {
                            subscribeStatus = null;
                        }
                        SubscribeInfo subscribeInfo = webcastAnnouncementInfo.getSubscribeInfo();
                        if (subscribeInfo != null) {
                            subscribeStatus2 = subscribeInfo.getSubscribeStatus();
                        } else {
                            subscribeStatus2 = null;
                        }
                        if (!Intrinsics.areEqual(subscribeStatus, subscribeStatus2)) {
                            SubscribeInfo subscribeInfo2 = webcastAnnouncementInfo.getSubscribeInfo();
                            if (subscribeInfo2 != null && (subscribeStatus3 = subscribeInfo2.getSubscribeStatus()) != null) {
                                if (subscribeStatus3.intValue() == 1) {
                                    t4();
                                    return;
                                } else {
                                    s4();
                                    return;
                                }
                            }
                            return;
                        }
                    }
                }
            }
            C2249621Cub c2249621Cub4 = this.b5;
            if (c2249621Cub4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noticeCache");
                c2249621Cub4 = null;
            }
            ImAdvancedNoticeStatusResponse imAdvancedNoticeStatusResponse4 = c2249621Cub4.LIZ;
            if (imAdvancedNoticeStatusResponse4 != null) {
                r4(imAdvancedNoticeStatusResponse4.LJJLIIIJLLLLLLLZ(), null);
            }
        }
    }

    public final void q4(String str) {
        Object contentObj;
        LiveAdvancedNoticeContent liveAdvancedNoticeContent;
        long owner;
        boolean z;
        String str2;
        String string;
        Long announcementId;
        SubscribeInfo subscribeInfoLJJLIIIJLLLLLLLZ;
        Integer subscribeStatus;
        Member member;
        ConversationCoreInfo coreInfo;
        Message message = this.a5;
        C2249621Cub c2249621Cub = null;
        if (message != null) {
            contentObj = message.getContentObj();
        } else {
            contentObj = null;
        }
        if (contentObj instanceof LiveAdvancedNoticeContent) {
            liveAdvancedNoticeContent = (LiveAdvancedNoticeContent) contentObj;
        } else {
            liveAdvancedNoticeContent = null;
        }
        Conversation conversation = this.Z4;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null) {
            owner = coreInfo.getOwner();
        } else {
            owner = 0;
        }
        Conversation conversation2 = this.Z4;
        if (conversation2 != null && (member = conversation2.getMember()) != null && member.getRole() == GroupRole.OWNER.getValue()) {
            z = true;
        } else {
            z = false;
        }
        String str3 = "0";
        if (!z) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        C2249621Cub c2249621Cub2 = this.b5;
        if (c2249621Cub2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noticeCache");
        } else {
            c2249621Cub = c2249621Cub2;
        }
        ImAdvancedNoticeStatusResponse imAdvancedNoticeStatusResponse = c2249621Cub.LIZ;
        if (imAdvancedNoticeStatusResponse != null && (subscribeInfoLJJLIIIJLLLLLLLZ = imAdvancedNoticeStatusResponse.LJJLIIIJLLLLLLLZ()) != null && (subscribeStatus = subscribeInfoLJJLIIIJLLLLLLLZ.getSubscribeStatus()) != null && subscribeStatus.intValue() == 0) {
            str3 = ProfileManager.VERSION;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("anchor_id", String.valueOf(owner));
        c1849320y7D.LJJIFFI("enter_from_merge", "chat");
        c1849320y7D.LJJIFFI("enter_method", "fans_group");
        if (liveAdvancedNoticeContent == null || (announcementId = liveAdvancedNoticeContent.getAnnouncementId()) == null || (string = announcementId.toString()) == null) {
            string = "";
        }
        c1849320y7D.LJJIFFI("appointment_id", string);
        c1849320y7D.LJJIFFI("push_open_type", PlatformAbility.LIZIZ.getLive().LJIIIIZZ());
        c1849320y7D.LJJIFFI("is_anchor", str2);
        c1849320y7D.LJJIFFI("is_able_click", str3);
        try {
            c1849320y7D.LJJIFFI("__need_pass_other_fields__", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("int64_features", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("event_author_id", owner)))));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.gr.liv513", "mlivann1care", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
        }
        C1866710yZG.LJFF(str, c1849320y7D.builder());
    }

    public final void u4(ImAdvancedNoticeStatusResponse imAdvancedNoticeStatusResponse) {
        String string;
        String strJoinToString$default;
        Integer subscribeStatus;
        String string2;
        List<String> localAvatarUrl;
        Integer subscribeCount;
        Message message = this.a5;
        if (message != null) {
            String str = "0";
            message.addLocalExt("ext_is_final", "0");
            message.addLocalExt("ext_status", String.valueOf(imAdvancedNoticeStatusResponse.LJJZ().getStatus()));
            message.addLocalExt("ext_status_desc", imAdvancedNoticeStatusResponse.LJJZ().getDesc());
            SubscribeInfo subscribeInfoLJJLIIIJLLLLLLLZ = imAdvancedNoticeStatusResponse.LJJLIIIJLLLLLLLZ();
            if (subscribeInfoLJJLIIIJLLLLLLLZ == null || (subscribeCount = subscribeInfoLJJLIIIJLLLLLLLZ.getSubscribeCount()) == null || (string = subscribeCount.toString()) == null) {
                string = "0";
            }
            message.addLocalExt("ext_subscriber_count", string);
            SubscribeInfo subscribeInfoLJJLIIIJLLLLLLLZ2 = imAdvancedNoticeStatusResponse.LJJLIIIJLLLLLLLZ();
            String string3 = null;
            if (subscribeInfoLJJLIIIJLLLLLLLZ2 != null && (localAvatarUrl = subscribeInfoLJJLIIIJLLLLLLLZ2.getLocalAvatarUrl()) != null && !localAvatarUrl.isEmpty()) {
                int size = 4;
                if (localAvatarUrl.size() < 4) {
                    size = localAvatarUrl.size();
                }
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(localAvatarUrl.subList(0, size), ";", null, null, 0, null, null, 62, null);
            } else {
                strJoinToString$default = null;
            }
            message.addLocalExt("ext_subscriber_avatar_urls", strJoinToString$default);
            SubscribeInfo subscribeInfoLJJLIIIJLLLLLLLZ3 = imAdvancedNoticeStatusResponse.LJJLIIIJLLLLLLLZ();
            if (subscribeInfoLJJLIIIJLLLLLLLZ3 != null && (subscribeStatus = subscribeInfoLJJLIIIJLLLLLLLZ3.getSubscribeStatus()) != null && (string2 = subscribeStatus.toString()) != null) {
                str = string2;
            }
            message.addLocalExt("ext_subscribe_status", str);
            Long lLJJLIIIJLJLI = imAdvancedNoticeStatusResponse.LJJLIIIJLJLI();
            if (lLJJLIIIJLJLI != null) {
                string3 = lLJJLIIIJLJLI.toString();
            }
            message.addLocalExt("ext_room_id", string3);
            MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
            IRequestListener<Message> iRequestListener = new IRequestListener<Message>() { // from class: X.1Cul
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Message message2) {
                    IMLog.i(this.a.M4, "updateMsgLocalExt success");
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    Integer numValueOf;
                    String statusMsg;
                    String logId;
                    String str2 = this.a.M4;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updateMsgLocalExt fail!:code:");
                    String checkMsg = null;
                    if (iMError != null) {
                        numValueOf = Integer.valueOf(iMError.getCode());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(", statusMsg: ");
                    if (iMError != null) {
                        statusMsg = iMError.getStatusMsg();
                    } else {
                        statusMsg = null;
                    }
                    sb.append(statusMsg);
                    sb.append(", logId: ");
                    if (iMError != null) {
                        logId = iMError.getLogId();
                    } else {
                        logId = null;
                    }
                    sb.append(logId);
                    sb.append(", checkMsg: ");
                    if (iMError != null) {
                        checkMsg = iMError.getCheckMsg();
                    }
                    sb.append(checkMsg);
                    IMLog.e(str2, StringBuilderCache.release(sb));
                }
            };
            UpdateMessageParam.LJIIIIZZ.getClass();
            messageOperatorImplLIZ.LJIILIIL(message, iRequestListener, UpdateMessageParam.LJIIJJI);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v49, types: [androidx.constraintlayout.widget.ConstraintLayout] */
    public final void r4(SubscribeInfo subscribeInfo, Boolean bool) {
        int size;
        List listReversed;
        boolean z;
        String strLIZ;
        Integer subscribeStatus;
        int i = 8;
        TextView textView = null;
        if (subscribeInfo == null) {
            ?? r0 = this.Q4;
            if (r0 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("subscriberWrapper");
            } else {
                textView = r0;
            }
            textView.setVisibility(8);
            return;
        }
        DmtTextView dmtTextView = this.T4;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subscribeBtnTv");
            dmtTextView = null;
        }
        if (this.g2 || (Intrinsics.areEqual(bool, Boolean.TRUE) && (subscribeStatus = subscribeInfo.getSubscribeStatus()) != null && subscribeStatus.intValue() == 2)) {
            dmtTextView.setVisibility(8);
        } else {
            dmtTextView.setVisibility(0);
            Integer subscribeStatus2 = subscribeInfo.getSubscribeStatus();
            if (subscribeStatus2 != null && subscribeStatus2.intValue() == 0) {
                z = true;
            } else {
                z = false;
            }
            dmtTextView.setSelected(z);
            if (dmtTextView.isSelected()) {
                strLIZ = C0FEA.LIZ(R.string.__res_0x7f114285);
            } else {
                strLIZ = C0FEA.LIZ(R.string.__res_0x7f114283);
            }
            dmtTextView.setText(strLIZ);
            if (dmtTextView.isSelected()) {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtTextView.getResources(), R.color.__res_0x7f060156));
            } else {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtTextView.getResources(), R.color.__res_0x7f060187));
            }
        }
        ConstraintLayout constraintLayout = this.R4;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subscriberCl");
            constraintLayout = null;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            ConstraintLayout constraintLayout2 = this.R4;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subscriberCl");
                constraintLayout2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(constraintLayout2, i2).setVisibility(8);
        }
        ConstraintLayout constraintLayout3 = this.R4;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subscriberCl");
            constraintLayout3 = null;
        }
        List<String> localAvatarUrl = subscribeInfo.getLocalAvatarUrl();
        if (localAvatarUrl != null && !localAvatarUrl.isEmpty()) {
            i = 0;
        }
        constraintLayout3.setVisibility(i);
        List<String> localAvatarUrl2 = subscribeInfo.getLocalAvatarUrl();
        if (localAvatarUrl2 != null) {
            size = localAvatarUrl2.size();
        } else {
            size = 0;
        }
        List<String> localAvatarUrl3 = subscribeInfo.getLocalAvatarUrl();
        if (localAvatarUrl3 != null) {
            if (size > 3) {
                size = 3;
            }
            List<String> listSubList = localAvatarUrl3.subList(0, size);
            if (listSubList != null && (listReversed = CollectionsKt___CollectionsKt.reversed(listSubList)) != null) {
                int i3 = 0;
                for (Object obj : listReversed) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    String str = (String) obj;
                    ConstraintLayout constraintLayout4 = this.R4;
                    if (constraintLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("subscriberCl");
                        constraintLayout4 = null;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(constraintLayout4, i3);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type com.im.infra.view.SmartAvatarBorderView");
                    SmartAvatarBorderView smartAvatarBorderView = (SmartAvatarBorderView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                    smartAvatarBorderView.setVisibility(0);
                    smartAvatarBorderView.setBorderColor(MessageCellStyleHelper.LIZ(this.u2).LJJIFFI);
                    smartAvatarBorderView.setBorderWidth(2);
                    FrescoLoadParams frescoLoadParams = new FrescoLoadParams(smartAvatarBorderView);
                    frescoLoadParams.LIZLLL = str;
                    frescoLoadParams.setCallerId("cause_LiveAdvancedAnnounceViewHolder");
                    ImFrescoHelper.loadFresco(frescoLoadParams);
                    i3 = i4;
                }
            }
        }
        TextView textView2 = this.S4;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subscriberCountTv");
        } else {
            textView = textView2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(subscribeInfo.getSubscribeCount());
        sb.append("人想看");
        textView.setText(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0253  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r28, int r29, java.util.List r30) {
        /*
            Method dump skipped, instructions count: 602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2249631Cuc.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
    }
}
