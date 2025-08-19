package X;

import Y.AObjectS88S0200000_34;
import android.view.ViewTreeObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.utils.ChatLocalMessageSender;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import com.ss.android.ugc.aweme.im.widget.CustomRecyclerView;

/* renamed from: X.0uu1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC1725820uu1 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ ChatListUI a;
    public final /* synthetic */ CustomRecyclerView b;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        MutableLiveData<C1710510uVK> mutableLiveData;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.a.getSessionInfo().getConversationId());
        MutableLiveData<InfoOtherResponse> mutableLiveData2 = null;
        if (conversationLJII != null) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.a.getInjectionAware().get(LifecycleOwner.class, null);
            ChatBusinessServiceLogic businessServiceLogic = this.a.getBusinessServiceLogic();
            if (businessServiceLogic != null) {
                mutableLiveData2 = businessServiceLogic.c;
            }
            ChatLocalMessageSender.LIZLLL(mutableLiveData2, conversationLJII, lifecycleOwner);
        } else {
            ChatListUI chatListUI = this.a;
            AObjectS88S0200000_34 aObjectS88S0200000_34 = new AObjectS88S0200000_34(chatListUI, this, 3);
            ConversationInfoServiceLogic conversationInfoServiceLogic = chatListUI.getConversationInfoServiceLogic();
            if (conversationInfoServiceLogic != null && (mutableLiveData = conversationInfoServiceLogic.h) != null) {
                mutableLiveData.observe((LifecycleOwner) this.a.getInjectionAware().get(LifecycleOwner.class, null), aObjectS88S0200000_34);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.b.getViewTreeObserver(), this);
    }

    public ViewTreeObserverOnGlobalLayoutListenerC1725820uu1(ChatListUI chatListUI, CustomRecyclerView customRecyclerView) {
        this.a = chatListUI;
        this.b = customRecyclerView;
    }
}
