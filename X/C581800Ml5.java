package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ml5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C581800Ml5 implements InterfaceC581770Ml2 {
    public final String LIZ;

    @Override // X.InterfaceC581770Ml2
    public final boolean LJ() {
        return true;
    }

    @Override // X.InterfaceC581770Ml2
    public final String LIZ() {
        return this.LIZ;
    }

    public C581800Ml5() {
        String NO_ACTION = SystemContent.StyleType.NO_ACTION;
        Intrinsics.checkNotNullExpressionValue(NO_ACTION, "NO_ACTION");
        this.LIZ = NO_ACTION;
    }

    @Override // X.InterfaceC581770Ml2
    public final void LIZLLL(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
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
        C1747390vSo.LIZ(iconIv, leftIconUrl, new InterfaceC1747450vSu() { // from class: X.0Ml7
            @Override // X.InterfaceC1747450vSu
            public final void onFail() {
                iconIv.setVisibility(8);
            }

            @Override // X.InterfaceC1747450vSu
            public final void LIZ(Drawable drawable) {
                Intrinsics.checkNotNullParameter(drawable, "drawable");
                iconIv.setVisibility(0);
                iconIv.setImageDrawable(drawable);
            }
        });
    }

    @Override // X.InterfaceC581770Ml2
    public final void LJI(Message msg, SystemContent systemContent, Context context, SessionInfo sessionInfo) {
        String schema;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(context, "context");
        C581490Mka.LIZIZ(msg, context);
        if (systemContent != null) {
            schema = systemContent.getSchema();
        } else {
            schema = null;
        }
        SmartRouter.buildRoute(context, schema).open();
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
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("generaNotice show: text=");
        sb.append((Object) textView.getText());
        sb.append(", visible=");
        sb.append(textView.getVisibility());
        sb.append(" ## ");
        sb.append(msg.getConversationId());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }
}
