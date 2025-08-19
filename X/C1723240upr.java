package X;

import Y.ACListenerS50S0100000_13;
import Y.ACallableS2S1001000_34;
import Y.AObjectS171S0100000_34;
import android.content.Context;
import android.content.res.Resources;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.abtest.IMFansGroupCardHideSettings;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.group.model.JoinFansGroupContent;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApi;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.components.common.LiveDataComponent;
import com.ss.android.ugc.aweme.im.sdk.components.panel.BaseChatPanelComponent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.CardEntryResponse;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.views.InterceptTouchConstraintLayout;
import java.util.HashMap;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0upr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1723240upr extends BasicViewHolder<C0MTK> implements WeakHandler.IHandler {
    public AvatarImageView M4;
    public InterceptTouchConstraintLayout N4;
    public DmtTextView O4;
    public DmtTextView P4;
    public int Q4;
    public IMUser R4;
    public IMUser S4;
    public final WeakHandler T4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean K2() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean R2(boolean z) {
        return z;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void B3() {
        String secUid;
        String conversationId;
        String uid;
        super.B3();
        BaseContent baseContent = this.C1;
        Integer numValueOf = null;
        if ((baseContent instanceof JoinFansGroupContent) && baseContent != null && baseContent.getType() == 11000) {
            return;
        }
        WeakHandler weakHandler = this.T4;
        IMUser iMUser = this.R4;
        if (iMUser != null) {
            secUid = iMUser.getSecUid();
        } else {
            secUid = null;
        }
        ChatRoomApi chatRoomApi = ChatRoomApiUtil.LIZ;
        C1008460cEz.LIZIZ().LIZ(weakHandler, new ACallableS2S1001000_34(secUid, 0), 2080);
        SessionInfo sessionInfo = this.n4;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        IMUser iMUser2 = this.R4;
        if (iMUser2 != null) {
            uid = iMUser2.getUid();
        } else {
            uid = null;
        }
        IMUser iMUser3 = this.R4;
        if (iMUser3 != null) {
            numValueOf = Integer.valueOf(iMUser3.getFollowStatus());
        }
        C1854550yFe.LLFF(conversationId, uid, String.valueOf(numValueOf));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        BaseContent baseContent = this.C1;
        String conversationId = null;
        if ((baseContent instanceof JoinFansGroupContent) && baseContent != null && baseContent.getType() == 11000) {
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            SessionInfo sessionInfo = this.n4;
            if (sessionInfo != null) {
                conversationId = sessionInfo.getConversationId();
            }
            C1866710yZG.LJFF("invite_join_group_card_show", MapsKt__MapsKt.mapOf(TuplesKt.to("group_type", ConversationExtKt.LJJJLZIJ(c20433414qfLIZ.LJII(conversationId))), TuplesKt.to("show_type", "invite_join_group")));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        LiveDataComponent liveDataComponent;
        BaseChatPanelComponent.BaseChatLiveData baseChatLiveData;
        super.s3();
        this.M4 = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.avatar);
        this.N4 = (InterceptTouchConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.root_view);
        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.uvg);
        this.P4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.title);
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 142));
        }
        this.V1.LJIIL(this.x);
        LiveDataComponent liveDataComponent2 = (LiveDataComponent) Y2(BaseChatPanelComponent.class);
        if ((liveDataComponent2 != null && (baseChatLiveData = (BaseChatPanelComponent.BaseChatLiveData) liveDataComponent2.LJIJ()) != null) || ((liveDataComponent = (LiveDataComponent) Y2(C1719280ujT.class)) != null && (baseChatLiveData = (BaseChatPanelComponent.BaseChatLiveData) liveDataComponent.LJIJ()) != null)) {
            LiveData liveData = (LiveData) baseChatLiveData.LIZ.getValue();
            Object context = this.itemView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            liveData.observe((LifecycleOwner) context, new AObjectS171S0100000_34(this, 84));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1723240upr(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "JoinFansGroupViewHolder_<init>_mWeakHandler");
        this.T4 = weakHandler;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void L3(ChatRoomState chatRoomState) {
        boolean z;
        Intrinsics.checkNotNullParameter(chatRoomState, "chatRoomState");
        super.L3(chatRoomState);
        InterceptTouchConstraintLayout interceptTouchConstraintLayout = this.N4;
        if (interceptTouchConstraintLayout != null) {
            if (chatRoomState != ChatRoomState.NORMAL) {
                z = true;
            } else {
                z = false;
            }
            interceptTouchConstraintLayout.setIntercept(z);
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Integer numValueOf;
        CardEntryResponse cardEntryResponse = null;
        if (message != null && (numValueOf = Integer.valueOf(message.what)) != null && numValueOf.intValue() == 2080) {
            try {
                Object obj = message.obj;
                if (obj instanceof CardEntryResponse) {
                    cardEntryResponse = (CardEntryResponse) obj;
                }
                o4(cardEntryResponse);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.gr.joi1", "hms", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log("JoinFansGroupViewHolder", e.toString());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(com.bytedance.im.core.model.Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
        }
        DmtTextView dmtTextView = this.P4;
        if (dmtTextView != null) {
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), c0mysLIZ.LJIIJJI));
        }
        DmtTextView dmtTextView2 = this.O4;
        if (dmtTextView2 != null) {
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), c0mysLIZ.LJIIL));
        }
    }

    public final void o4(CardEntryResponse cardEntryResponse) throws Resources.NotFoundException {
        int iIntValue;
        Integer numLJJLIIIJLJLI;
        Integer numLJJLIIIJLJLI2;
        HashMap<String, String> localMap;
        String subtitle;
        String title;
        SessionInfo sessionInfo = this.n4;
        String conversationId = null;
        if (sessionInfo != null && (localMap = sessionInfo.getLocalMap()) != null) {
            if (cardEntryResponse != null) {
                subtitle = cardEntryResponse.getSubtitle();
            } else {
                subtitle = null;
            }
            localMap.put("msg_local_invite_fans_group_subtitle", subtitle);
            if (cardEntryResponse != null) {
                title = cardEntryResponse.getTitle();
            } else {
                title = null;
            }
            localMap.put("msg_local_invite_fansgroup_title", title);
        }
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        SessionInfo sessionInfo2 = this.n4;
        if (sessionInfo2 != null) {
            conversationId = sessionInfo2.getConversationId();
        }
        int iIntValue2 = 0;
        if (cardEntryResponse != null && (numLJJLIIIJLJLI2 = cardEntryResponse.LJJLIIIJLJLI()) != null) {
            iIntValue = numLJJLIIIJLJLI2.intValue();
        } else {
            iIntValue = 0;
        }
        c1754050vdYLJ.LJL(iIntValue, conversationId);
        if (cardEntryResponse != null && (numLJJLIIIJLJLI = cardEntryResponse.LJJLIIIJLJLI()) != null) {
            iIntValue2 = numLJJLIIIJLJLI.intValue();
        }
        this.Q4 = iIntValue2;
        p4(this.R4, this.S4);
    }

    public final void p4(IMUser iMUser, IMUser iMUser2) throws Resources.NotFoundException {
        Boolean boolValueOf;
        int i;
        ViewGroup.LayoutParams layoutParams;
        Context context;
        ViewGroup.LayoutParams layoutParams2;
        Context context2;
        String string;
        HashMap<String, String> localMap;
        String string2;
        HashMap<String, String> localMap2;
        View view;
        this.R4 = iMUser;
        this.S4 = iMUser2;
        UrlModel avatarThumb = null;
        if (iMUser != null) {
            boolValueOf = Boolean.valueOf(iMUser.isBlocked());
        } else {
            boolValueOf = null;
        }
        if (((Boolean) IMFansGroupCardHideSettings.LIZ.getValue()).booleanValue()) {
            ContentViewContainer contentViewContainer = this.x;
            if (contentViewContainer != null && (view = contentViewContainer.LIZ) != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        if (this.Q4 > 0 && Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            DmtTextView dmtTextView = this.O4;
            if (dmtTextView != null) {
                SessionInfo sessionInfo = this.n4;
                if (sessionInfo == null || (localMap2 = sessionInfo.getLocalMap()) == null || (string2 = localMap2.get("msg_local_invite_fans_group_subtitle")) == null) {
                    string2 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114367);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                }
                dmtTextView.setText(string2);
            }
            DmtTextView dmtTextView2 = this.P4;
            if (dmtTextView2 != null) {
                SessionInfo sessionInfo2 = this.n4;
                if (sessionInfo2 == null || (localMap = sessionInfo2.getLocalMap()) == null || (string = localMap.get("msg_local_invite_fansgroup_title")) == null) {
                    string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114368);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                dmtTextView2.setText(string);
            }
            DmtTextView dmtTextView3 = this.P4;
            if (dmtTextView3 != null && (layoutParams2 = dmtTextView3.getLayoutParams()) != null) {
                DmtTextView dmtTextView4 = this.P4;
                if (dmtTextView4 != null) {
                    context2 = dmtTextView4.getContext();
                } else {
                    context2 = null;
                }
                layoutParams2.height = (int) UIUtils.dip2Px(context2, 21.0f);
                layoutParams2.width = -2;
            }
            DmtTextView dmtTextView5 = this.O4;
            if (dmtTextView5 != null) {
                dmtTextView5.setVisibility(0);
            }
        } else {
            Resources resources = C1740710vI2.LIZJ().getResources();
            if (iMUser != null && iMUser.getGender() == 2) {
                i = R.string.__res_0x7f113ff6;
            } else {
                i = R.string.__res_0x7f113ffa;
            }
            String string3 = resources.getString(i);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String string4 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113f34, string3);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            DmtTextView dmtTextView6 = this.P4;
            if (dmtTextView6 != null) {
                dmtTextView6.setText(string4);
            }
            DmtTextView dmtTextView7 = this.P4;
            if (dmtTextView7 != null && (layoutParams = dmtTextView7.getLayoutParams()) != null) {
                layoutParams.height = -2;
                DmtTextView dmtTextView8 = this.P4;
                if (dmtTextView8 != null) {
                    context = dmtTextView8.getContext();
                } else {
                    context = null;
                }
                layoutParams.width = (int) UIUtils.dip2Px(context, 179.0f);
            }
            DmtTextView dmtTextView9 = this.O4;
            if (dmtTextView9 != null) {
                dmtTextView9.setVisibility(8);
            }
        }
        C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
        IMUser iMUser3 = this.R4;
        if (iMUser3 != null) {
            avatarThumb = iMUser3.getAvatarThumb();
        }
        c555440Ljf.LIZ.setUrlModel(avatarThumb);
        c555440Ljf.LIZ("cause_JoinFansGroupViewHolder2");
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) throws Resources.NotFoundException {
        boolean z;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        BaseContent baseContent = (BaseContent) item.LIZIZ;
        if (baseContent != null && baseContent.getType() == 11000) {
            z = true;
        } else {
            z = false;
        }
        IMUser singleChatFromUser = null;
        String conversationId = null;
        if (z) {
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            SessionInfo sessionInfo = this.n4;
            if (sessionInfo != null) {
                conversationId = sessionInfo.getConversationId();
            }
            Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
            DmtTextView dmtTextView = this.P4;
            if (dmtTextView != null) {
                dmtTextView.setText("邀请粉丝进群");
            }
            DmtTextView dmtTextView2 = this.O4;
            if (dmtTextView2 != null) {
                dmtTextView2.setText("想要群活跃，快试试邀请更多粉丝进群吧~");
            }
            UrlModel urlModelLJJII = C1754270vdu.LIZLLL().LJJII(conversationLJII);
            C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
            c555440Ljf.LIZ.setUrlModel(urlModelLJJII);
            c555440Ljf.LIZ("cause_JoinFansGroupViewHolder");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            return;
        }
        this.Q4 = C1754050vdY.LJ().LJIIL(item.LIZ.getConversationId());
        SessionInfo sessionInfo2 = this.n4;
        if (sessionInfo2 != null) {
            singleChatFromUser = sessionInfo2.getSingleChatFromUser();
        }
        p4(singleChatFromUser, this.b2);
    }
}
