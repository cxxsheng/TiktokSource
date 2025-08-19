package X;

import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.text.Editable;
import android.widget.EditText;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.innerstream.impl.feed.IMDetailFeedContextImpl;
import com.ss.android.ugc.aweme.im.innerstream.impl.feed.ImDetailFeedParam;
import com.ss.android.ugc.aweme.im.service.model.ThreadInfo;
import com.ss.android.ugc.aweme.im.widget.SearchableEditText;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0LqJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C559560LqJ implements InterfaceC1732180v4H, InterfaceC559400Lq3 {
    public final DmtEditText LIZ;
    public final IMDetailFeedContextImpl LIZIZ;

    @Override // X.InterfaceC1732180v4H
    public final EditText LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1732180v4H
    public final Editable getEditText() {
        DmtEditText dmtEditText = this.LIZ;
        if (dmtEditText != null) {
            return dmtEditText.getText();
        }
        return null;
    }

    @Override // X.InterfaceC1732180v4H
    public final String getHint() {
        CharSequence hint;
        DmtEditText dmtEditText = this.LIZ;
        if (dmtEditText != null && (hint = dmtEditText.getHint()) != null) {
            return hint.toString();
        }
        return null;
    }

    @Override // X.InterfaceC559400Lq3
    public final void LIZJ() {
        Message messageLJIIL;
        int i;
        String rootConversationId;
        String strLJIIJ;
        ConversationCoreInfo coreInfo;
        String name;
        IMDetailFeedContextImpl iMDetailFeedContextImpl = this.LIZIZ;
        Context contextLIZJ = C1740710vI2.LIZJ();
        if (C559640LqR.LIZIZ(iMDetailFeedContextImpl.LJIIJJI())) {
            i = R.string.__res_0x7f114a8c;
        } else if ((iMDetailFeedContextImpl.LJIIIIZZ() != 3 && iMDetailFeedContextImpl.LJIIIIZZ() != 10) || ((messageLJIIL = iMDetailFeedContextImpl.LJIIL()) != null && messageLJIIL.isSelf() && (C1729600v07.LJJJJ(messageLJIIL) || C1729600v07.LJJJIL(messageLJIIL)))) {
            i = R.string.__res_0x7f113d52;
        } else {
            i = R.string.__res_0x7f114899;
        }
        Object[] objArr = new Object[1];
        Message messageLJIIL2 = iMDetailFeedContextImpl.LJIIL();
        String str = "";
        if (messageLJIIL2 != null) {
            if (iMDetailFeedContextImpl.LJIIIIZZ() != 3 && iMDetailFeedContextImpl.LJIIIIZZ() != 10) {
                name = C1729700v0H.LJFF(iMDetailFeedContextImpl.LJIIZILJ(), iMDetailFeedContextImpl.LJIIJ());
                if (C559550LqI.LIZ() && C1709040uSx.LJI(messageLJIIL2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(name);
                    sb.append(C000J.LIZ);
                    name = StringBuilderCache.release(sb);
                }
            } else {
                String strLIZJ = C1729700v0H.LIZJ(messageLJIIL2.getConversationId(), String.valueOf(messageLJIIL2.getSender()), messageLJIIL2.getSecSender());
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                if (strLIZJ.length() == 0) {
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(iMDetailFeedContextImpl.LJIIJ());
                    if (conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null && (name = coreInfo.getName()) != null) {
                    }
                } else {
                    str = strLIZJ;
                }
            }
            str = name;
        }
        objArr[0] = str;
        final String string = contextLIZJ.getString(i, objArr);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        DmtEditText dmtEditText = this.LIZ;
        if (dmtEditText != null) {
            TimonTransmit.android_view_View_post(dmtEditText, new Runnable() { // from class: X.0LqK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DmtEditText dmtEditText2 = this.a.LIZ;
                    if (dmtEditText2 != null) {
                        dmtEditText2.setHint(string);
                    }
                }
            });
        }
        DmtEditText dmtEditText2 = this.LIZ;
        if (dmtEditText2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtEditText2, new ACListenerS50S0100000_13(iMDetailFeedContextImpl, 177));
        }
        if (iMDetailFeedContextImpl.LJIIIIZZ() == 3) {
            Message messageLJIIL3 = iMDetailFeedContextImpl.LJIIL();
            DmtEditText dmtEditText3 = this.LIZ;
            if (dmtEditText3 != null) {
                if (messageLJIIL3 == null || (strLJIIJ = messageLJIIL3.getConversationId()) == null) {
                    strLJIIJ = iMDetailFeedContextImpl.LJIIJ();
                }
                C1744080vNT.LIZJ(dmtEditText3, strLJIIJ);
                return;
            }
            return;
        }
        if (iMDetailFeedContextImpl.LJIIIIZZ() == 10) {
            DmtEditText dmtEditText4 = this.LIZ;
            if (dmtEditText4 == null) {
                return;
            }
            ThreadInfo threadInfo = ((ImDetailFeedParam) iMDetailFeedContextImpl.j.LJJIL()).getThreadInfo();
            if (threadInfo != null) {
                rootConversationId = threadInfo.getRootConversationId();
            } else {
                rootConversationId = null;
            }
            C1744080vNT.LIZJ(dmtEditText4, rootConversationId);
            return;
        }
        DmtEditText dmtEditText5 = this.LIZ;
        if (dmtEditText5 == null) {
            return;
        }
        C1744080vNT.LIZJ(dmtEditText5, iMDetailFeedContextImpl.LJIIJ());
    }

    @Override // X.InterfaceC1732180v4H
    public final void LIZ(Editable editable) {
        DmtEditText dmtEditText = this.LIZ;
        if (dmtEditText != null) {
            dmtEditText.setText(editable);
        }
    }

    public C559560LqJ(SearchableEditText searchableEditText, IMDetailFeedContextImpl imContext) {
        Intrinsics.checkNotNullParameter(imContext, "imContext");
        this.LIZ = searchableEditText;
        this.LIZIZ = imContext;
    }
}
