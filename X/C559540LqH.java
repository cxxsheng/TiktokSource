package X;

import Y.ACListenerS26S0200000_13;
import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.innerstream.impl.feed.IMDetailFeedContextImpl;
import com.ss.android.ugc.exview.ImImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LqH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C559540LqH extends AbstractC559280Lpr implements InterfaceC1732180v4H {
    public final View LIZIZ;
    public final IMDetailFeedContextImpl LIZJ;
    public Editable LIZLLL;

    @Override // X.InterfaceC1732180v4H
    public final EditText LIZIZ() {
        return null;
    }

    @Override // X.InterfaceC1732180v4H
    public final Editable getEditText() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC559400Lq3
    public final void LIZJ() {
        IMDetailFeedContextImpl iMDetailFeedContextImpl = this.LIZJ;
        View view = this.LIZIZ;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS26S0200000_13(iMDetailFeedContextImpl, this, 50));
        }
    }

    @Override // X.InterfaceC1732180v4H
    public final String getHint() {
        Message messageLJIIL;
        int i;
        String strLIZJ;
        Conversation conversationLJII;
        ConversationCoreInfo coreInfo;
        Context contextLIZJ = C1740710vI2.LIZJ();
        IMDetailFeedContextImpl iMDetailFeedContextImpl = this.LIZJ;
        if (C559640LqR.LIZIZ(iMDetailFeedContextImpl.LJIIJJI())) {
            i = R.string.__res_0x7f114a8c;
        } else if ((iMDetailFeedContextImpl.LJIIIIZZ() != 3 && iMDetailFeedContextImpl.LJIIIIZZ() != 10) || ((messageLJIIL = iMDetailFeedContextImpl.LJIIL()) != null && messageLJIIL.isSelf() && (C1729600v07.LJJJJ(messageLJIIL) || C1729600v07.LJJJIL(messageLJIIL)))) {
            i = R.string.__res_0x7f113d52;
        } else {
            i = R.string.__res_0x7f114899;
        }
        Object[] objArr = new Object[1];
        IMDetailFeedContextImpl iMDetailFeedContextImpl2 = this.LIZJ;
        Message messageLJIIL2 = iMDetailFeedContextImpl2.LJIIL();
        String str = "";
        if (messageLJIIL2 != null) {
            if (iMDetailFeedContextImpl2.LJIIIIZZ() != 3 && iMDetailFeedContextImpl2.LJIIIIZZ() != 10) {
                strLIZJ = C1729700v0H.LJFF(iMDetailFeedContextImpl2.LJIIZILJ(), iMDetailFeedContextImpl2.LJIIJ());
                if (C559550LqI.LIZ() && C1709040uSx.LJI(messageLJIIL2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strLIZJ);
                    sb.append(C000J.LIZ);
                    strLIZJ = StringBuilderCache.release(sb);
                }
            } else {
                strLIZJ = C1729700v0H.LIZJ(messageLJIIL2.getConversationId(), String.valueOf(messageLJIIL2.getSender()), messageLJIIL2.getSecSender());
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                if (strLIZJ.length() != 0 || ((conversationLJII = C1723450uqC.LIZ().LJII(iMDetailFeedContextImpl2.LJIIJ())) != null && (coreInfo = conversationLJII.getCoreInfo()) != null && (strLIZJ = coreInfo.getName()) != null)) {
                }
            }
            str = strLIZJ;
        }
        objArr[0] = str;
        return contextLIZJ.getString(i, objArr);
    }

    @Override // X.InterfaceC1732180v4H
    public final void LIZ(Editable editable) {
        this.LIZLLL = editable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C559540LqH(ImImageView imImageView, IMDetailFeedContextImpl imContext) {
        super(imContext);
        Intrinsics.checkNotNullParameter(imContext, "imContext");
        this.LIZIZ = imImageView;
        this.LIZJ = imContext;
    }
}
