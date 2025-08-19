package X;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system.SystemNoticeMobHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ml4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C581790Ml4 implements InterfaceC581770Ml2 {
    public final String LIZ;
    public View LIZIZ;

    @Override // X.InterfaceC581770Ml2
    public final boolean LJ() {
        return false;
    }

    @Override // X.InterfaceC581770Ml2
    public final String LIZ() {
        return this.LIZ;
    }

    public C581790Ml4() {
        String NO_ACTION = SystemContent.StyleType.NO_ACTION;
        Intrinsics.checkNotNullExpressionValue(NO_ACTION, "NO_ACTION");
        this.LIZ = NO_ACTION;
    }

    @Override // X.InterfaceC581770Ml2
    public final void LIZLLL(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZIZ = itemView;
    }

    @Override // X.InterfaceC581770Ml2
    public final void LIZIZ(Message msg, SystemContent systemContent) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.InterfaceC581770Ml2
    public final void LJIIIIZZ(SystemContent systemContent, RemoteImageView remoteImageView, int i) {
        C581490Mka.LIZ(systemContent, remoteImageView, i);
    }

    @Override // X.InterfaceC581770Ml2
    public final void LJII(Message msg, SessionInfo sessionInfo, SystemContent systemContent) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        SystemNoticeMobHelper.LJFF(msg, systemContent, new ALambdaS486S0200000_13(msg, sessionInfo, 75));
    }

    @Override // X.InterfaceC581770Ml2
    public final void LJFF(SystemContent systemContent, final RemoteImageView iconIv, boolean z) {
        String leftIconUrl;
        Intrinsics.checkNotNullParameter(iconIv, "iconIv");
        if (systemContent != null) {
            leftIconUrl = systemContent.getLeftIconUrl();
        } else {
            leftIconUrl = null;
        }
        C1747390vSo.LIZ(iconIv, leftIconUrl, new InterfaceC1747450vSu() { // from class: X.0Ml6
            @Override // X.InterfaceC1747450vSu
            public final void onFail() {
                RemoteImageView remoteImageView = iconIv;
                remoteImageView.setImageDrawable(ContextCompat.getDrawable(remoteImageView.getContext(), R.drawable.im_icon_ai_shoot_together_complete_notice));
            }

            @Override // X.InterfaceC1747450vSu
            public final void LIZ(Drawable drawable) {
                Intrinsics.checkNotNullParameter(drawable, "drawable");
                iconIv.setImageDrawable(drawable);
            }
        });
    }

    @Override // X.InterfaceC581770Ml2
    public final void LIZJ(Message msg, SystemContent systemContent, TextView textView, boolean z) {
        String style;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (systemContent != null) {
            style = systemContent.getStyle();
        } else {
            style = null;
        }
        MessageViewHelper.LJIIZILJ(msg, systemContent, textView, style, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
    @Override // X.InterfaceC581770Ml2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(com.bytedance.im.core.model.Message r7, com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent r8, android.content.Context r9, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r10) {
        /*
            r6 = this;
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            X.C581490Mka.LIZIZ(r7, r9)
            r1 = 0
            if (r8 == 0) goto Lbb
            java.lang.String r3 = r8.getSchema()
        L14:
            java.lang.String r2 = "system_notice_message"
            java.lang.String r0 = "smart_router"
            X.C1726060uuP.LIZJ(r3, r2, r0)
            X.14qf r2 = X.C1723450uqC.LIZ()
            if (r10 == 0) goto Lb8
            java.lang.String r0 = r10.getConversationId()
        L25:
            com.bytedance.im.core.model.Conversation r5 = r2.LJII(r0)
            java.util.Map r2 = r7.getExt()
            if (r2 == 0) goto L40
            java.lang.String r0 = "a:mix_photo_notice_type"
            java.lang.Object r2 = r2.get(r0)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L40
            int r0 = r2.hashCode()
            switch(r0) {
                case 49: goto L6b;
                case 50: goto L76;
                case 51: goto L81;
                case 52: goto L8c;
                case 53: goto L97;
                case 54: goto La2;
                case 55: goto Lad;
                default: goto L40;
            }
        L40:
            java.lang.String r4 = "go_visit"
        L42:
            java.lang.String r0 = X.C1848800y6N.LIZ
            r3 = 1
            if (r5 == 0) goto L68
            boolean r0 = r5.isSingleChat()
            if (r0 != r3) goto L68
            java.lang.String r2 = "private"
        L4f:
            if (r5 == 0) goto L65
            boolean r0 = r5.isSingleChat()
            if (r0 != r3) goto L65
            java.lang.String r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJIL(r5)
        L5b:
            if (r5 == 0) goto L61
            java.lang.String r1 = r5.getConversationId()
        L61:
            X.C1848800y6N.LLI(r2, r0, r1, r4)
            return
        L65:
            java.lang.String r0 = ""
            goto L5b
        L68:
            java.lang.String r2 = "group"
            goto L4f
        L6b:
            java.lang.String r0 = "1"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L40
            java.lang.String r4 = "go_invite"
            goto L42
        L76:
            java.lang.String r0 = "2"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L40
            java.lang.String r4 = "go_initiate"
            goto L42
        L81:
            java.lang.String r0 = "3"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L40
            java.lang.String r4 = "new_participator"
            goto L42
        L8c:
            java.lang.String r0 = "4"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L40
            java.lang.String r4 = "generating"
            goto L42
        L97:
            java.lang.String r0 = "5"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L40
            java.lang.String r4 = "done"
            goto L42
        La2:
            java.lang.String r0 = "6"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L40
            java.lang.String r4 = "failure"
            goto L42
        Lad:
            java.lang.String r0 = "7"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L40
            java.lang.String r4 = "reflux_chat_notice"
            goto L42
        Lb8:
            r0 = r1
            goto L25
        Lbb:
            r3 = r1
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C581790Ml4.LJI(com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent, android.content.Context, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo):void");
    }
}
