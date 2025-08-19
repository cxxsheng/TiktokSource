package X;

import Y.ACListenerS71S0100000_34;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MessageEditManager;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0uVD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1710440uVD implements InterfaceC1716930ufg {
    public final SessionInfo a;
    public final View b;
    public final Function0<Unit> c;
    public final Function0<Unit> d;
    public final Function1<? super C1710440uVD, Unit> e;
    public final DmtTextView f;
    public Message g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;

    public void LIZ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.InterfaceC1716930ufg
    public View getDividerLine() {
        return null;
    }

    @Override // X.InterfaceC1716930ufg
    public final ExternalRefInfo getExternalRef() {
        return null;
    }

    @Override // X.InterfaceC1716930ufg
    public final Message getRefMsg() {
        return null;
    }

    @Override // X.InterfaceC1716930ufg
    public final void onActivateStatusChange(boolean z) {
    }

    @Override // X.InterfaceC1716930ufg
    public final boolean onMsgAwemeStatusChange(Message message) {
        return false;
    }

    @Override // X.InterfaceC1716930ufg
    public final void updateByCurMsg() {
    }

    @Override // X.InterfaceC1716930ufg
    public final View getContainerView() {
        return this.b;
    }

    @Override // X.InterfaceC1716930ufg
    public final void hideNow() {
        this.b.setVisibility(8);
    }

    @Override // X.InterfaceC1716930ufg
    public final void panelClear() {
        this.b.setVisibility(8);
        this.g = null;
        this.c.invoke();
    }

    @Override // X.InterfaceC1716930ufg
    public final void showNow() {
        this.b.setVisibility(0);
        this.d.invoke();
    }

    @Override // X.InterfaceC1716930ufg
    public final boolean hasContent() {
        if (this.g == null) {
            return false;
        }
        CharSequence text = this.f.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (text.length() <= 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1716930ufg
    public final boolean onMsgCracking(Message message) {
        return LIZIZ(message);
    }

    @Override // X.InterfaceC1716930ufg
    public final boolean onMsgDeleted(Message message) {
        return LIZIZ(message);
    }

    @Override // X.InterfaceC1716930ufg
    public final boolean onMsgEdited(Message message) {
        return LIZIZ(message);
    }

    @Override // X.InterfaceC1716930ufg
    public final boolean onMsgHidden(Message message) {
        return LIZIZ(message);
    }

    @Override // X.InterfaceC1716930ufg
    public final boolean onMsgReCalled(Message message) {
        return LIZIZ(message);
    }

    public final boolean LIZIZ(Message message) {
        Message message2;
        MessageEditManager messageEditManager = (MessageEditManager) this.h.getValue();
        if ((messageEditManager != null && messageEditManager.k) || message == null || (message2 = this.g) == null || message2.getMsgId() != message.getMsgId()) {
            return false;
        }
        panelClear();
        return true;
    }

    @Override // X.InterfaceC1716930ufg
    public final void bindView(Object any) {
        String str;
        Intrinsics.checkNotNullParameter(any, "any");
        if (!(any instanceof Message)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enter edit msg type: ");
        Message message = (Message) any;
        sb.append(message.getMsgType());
        sb.append(" isSelf: ");
        sb.append(message.isSelf());
        IMLog.i(StringBuilderCache.release(sb));
        if (C1710350uV4.LIZ(message)) {
            this.g = message;
            this.b.setVisibility(0);
            C1716730ufM c1716730ufMLIZ = C1715320ud5.LIZ(message);
            if (c1716730ufMLIZ != null && (str = c1716730ufMLIZ.LIZ) != null && !StringsKt__StringsKt.isBlank(str)) {
                this.b.setVisibility(0);
                DmtTextView dmtTextView = this.f;
                C576840Md5 c576840Md5 = MessageEditManager.l;
                Context context = dmtTextView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                c576840Md5.getClass();
                dmtTextView.setText(C576840Md5.LIZIZ(context, message, str, false));
                if (str.length() <= Constants.LIZLLL) {
                    EmojiViewHelper.LJII(this.f, "EditSubDraftTitlePanel.updateEditMsgHint", "chat_room_input");
                }
                LIZ(message);
                this.d.invoke();
                return;
            }
            this.b.setVisibility(8);
            return;
        }
        this.g = null;
    }

    public C1710440uVD(View containerView, SessionInfo sessionInfo, Function0 onReset, Function0 onShow, Function1 function1) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(onReset, "onReset");
        Intrinsics.checkNotNullParameter(onShow, "onShow");
        this.a = sessionInfo;
        this.b = containerView;
        this.c = onReset;
        this.d = onShow;
        this.e = function1;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.tv_hint);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.iv_close);
        C1710470uVG.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS71S0100000_34(this, 30));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "apply(...)");
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 545));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 546));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 547));
    }
}
