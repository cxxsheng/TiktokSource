package X;

import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.abtest.IMFormatBrandAdEnableSetting;
import com.ss.android.ugc.aweme.im.abtest.IMFormatFpsOptExp;
import com.ss.android.ugc.aweme.im.abtest.ImAiSugLoadingSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.AITextStreamViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.event.InterruptSource;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatInterruptChatServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatSendMsgLoggerLogic;
import com.ss.android.ugc.aweme.im.format.tts.FormatDHSpeakServiceLogic;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0uQh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1707640uQh extends AITextStreamViewHolder {
    public final FormatDHSpeakServiceLogic c5;
    public final FormatInterruptChatServiceLogic d5;
    public final FormatSendMsgLoggerLogic e5;
    public final FormatPlayServiceLogic f5;
    public IMMsgTextView g5;
    public int h5;
    public final ViewTreeObserverOnGlobalLayoutListenerC1707660uQj i5;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public boolean L2() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.AITextStreamViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1702180uHt U2() {
        final View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return new C1706360uOd(this, itemView) { // from class: X.0uOi
            public final boolean d;
            public final /* synthetic */ C1707640uQh e;

            @Override // X.C1706310uOY, X.InterfaceC1702180uHt
            public final void LIZIZ(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (this.d) {
                    super.LIZIZ(msg);
                } else {
                    if (!C1708980uSr.LJIIJ(msg) || !this.e.X4) {
                        return;
                    }
                    super.LIZIZ(msg);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(itemView);
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                this.e = this;
                this.d = ImAiSugLoadingSetting.LIZ();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.AITextStreamViewHolder
    public final void u4() {
        FormatDHSpeakServiceLogic formatDHSpeakServiceLogic = this.c5;
        if (formatDHSpeakServiceLogic != null) {
            formatDHSpeakServiceLogic.LJIJI("stream");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean K2() {
        if (super.K2() && C1708980uSr.LJIIJ(Z2()) && this.X4) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver;
        super.onDetachedFromWindow();
        if (!IMFormatFpsOptExp.LIZLLL()) {
            IMMsgTextView iMMsgTextView = this.g5;
            if (iMMsgTextView != null && (viewTreeObserver = iMMsgTextView.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.i5);
            }
            this.h5 = 0;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.AITextStreamViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public void s3() {
        super.s3();
        this.h5 = 0;
        this.g5 = (IMMsgTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.content_layout);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.AITextStreamViewHolder
    public final void t4() {
        FormatSendMsgLoggerLogic formatSendMsgLoggerLogic;
        FormatInterruptChatServiceLogic formatInterruptChatServiceLogic = this.d5;
        if (formatInterruptChatServiceLogic != null) {
            formatInterruptChatServiceLogic.LJIILLIIL(new C1707680uQl(InterruptSource.TextStreamInterrupt));
        }
        Message message = this.Y4;
        if (message != null && (formatSendMsgLoggerLogic = this.e5) != null) {
            formatSendMsgLoggerLogic.onEvent(new C1707590uQc(message));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        String uuid;
        IMMsgTextView iMMsgTextView;
        ViewTreeObserver viewTreeObserver;
        Conversation conversationLJII;
        IMMsgTextView iMMsgTextView2;
        ViewTreeObserver viewTreeObserver2;
        List<Message> messageList;
        Message message;
        super.onAttachedToWindow();
        ListLogicApi listLogicApi = this.L0;
        if (listLogicApi != null && (messageList = listLogicApi.getMessageList()) != null && (message = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) messageList)) != null) {
            uuid = message.getUuid();
        } else {
            uuid = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(uuid, Z2().getUuid());
        if (!C1708980uSr.LJIIJ(Z2()) && zAreEqual) {
            if (!IMFormatFpsOptExp.LIZLLL() && (iMMsgTextView2 = this.g5) != null && (viewTreeObserver2 = iMMsgTextView2.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver2, this.i5);
            }
            if (((Boolean) IMFormatBrandAdEnableSetting.LIZ.getValue()).booleanValue() && (conversationLJII = C1723450uqC.LIZ().LJII(Z2().getConversationId())) != null) {
                String str = conversationLJII.getLocalKV().get("btm");
                if (str == null || str.length() == 0) {
                    FormatPlayServiceLogic formatPlayServiceLogic = this.f5;
                    View itemView = this.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    conversationLJII.addLocalKV("btm", FormatExtensionKtKt.toJSONString(C2250831CwY.LIZ(formatPlayServiceLogic, itemView)));
                    return;
                }
                return;
            }
            return;
        }
        if (IMFormatFpsOptExp.LIZLLL() || (iMMsgTextView = this.g5) == null || (viewTreeObserver = iMMsgTextView.getViewTreeObserver()) == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.i5);
    }

    @Subscribe
    public final void onInterruptDHTextStreamEvent(C1707670uQk event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC576170Mc0
    public final boolean handleContentLongClick(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (K2()) {
            super.handleContentLongClick(v);
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0uQj] */
    public C1707640uQh(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        RipsScene ripsScene = RipsScene.ChatRoom;
        this.c5 = (FormatDHSpeakServiceLogic) RipsDslKt.getRipsService(context, FormatDHSpeakServiceLogic.class, ripsScene);
        Context context2 = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.d5 = (FormatInterruptChatServiceLogic) RipsDslKt.getRipsService(context2, FormatInterruptChatServiceLogic.class, ripsScene);
        Context context3 = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        this.e5 = (FormatSendMsgLoggerLogic) RipsDslKt.getRipsService(context3, FormatSendMsgLoggerLogic.class, ripsScene);
        Context context4 = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        this.f5 = (FormatPlayServiceLogic) RipsDslKt.getRipsService(context4, FormatPlayServiceLogic.class, ripsScene);
        this.i5 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0uQj
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                ListLogicApi listLogicApi;
                IMMsgTextView iMMsgTextView = this.a.g5;
                if (iMMsgTextView != null) {
                    Integer numValueOf = Integer.valueOf(iMMsgTextView.getHeight());
                    if (numValueOf.intValue() != this.a.h5) {
                        C1707640uQh c1707640uQh = this.a;
                        c1707640uQh.h5 = numValueOf.intValue();
                        ListLogicApi listLogicApi2 = c1707640uQh.L0;
                        if ((listLogicApi2 != null && listLogicApi2.longClickWindowsIsShowing()) || (listLogicApi = c1707640uQh.L0) == null) {
                            return;
                        }
                        listLogicApi.startSmoothScrollToBottom("FormatTextStreamViewHolder");
                    }
                }
            }
        };
    }
}
