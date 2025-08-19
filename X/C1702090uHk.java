package X;

import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uHk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1702090uHk implements InterfaceC579650Mhc {
    public ImageView LIZ;
    public ImageView LIZIZ;
    public LinearLayout LIZJ;
    public DmtTextView LIZLLL;
    public ViewOnAttachStateChangeListenerC1703170uJU LJ;

    @Override // X.InterfaceC579650Mhc
    public final void LIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // X.InterfaceC579650Mhc
    public final void LIZIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // X.InterfaceC579650Mhc
    public final void LIZJ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    static {
        UExKt.dp(2);
        UExKt.dp(8);
        UExKt.dp(15);
        UExKt.dp(22);
    }

    public static void LJ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMessageStatus visible: ");
        sb.append(i);
        IMLog.i(StringBuilderCache.release(sb));
    }

    public static void LIZLLL(C1702090uHk c1702090uHk, Message currentMessage) {
        c1702090uHk.getClass();
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        ViewOnAttachStateChangeListenerC1703170uJU viewOnAttachStateChangeListenerC1703170uJU = c1702090uHk.LJ;
        if (viewOnAttachStateChangeListenerC1703170uJU != null) {
            viewOnAttachStateChangeListenerC1703170uJU.b.setTag(50331648, 6);
            viewOnAttachStateChangeListenerC1703170uJU.b.setTag(67108864, currentMessage);
            viewOnAttachStateChangeListenerC1703170uJU.a = currentMessage;
            viewOnAttachStateChangeListenerC1703170uJU.LIZJ();
            viewOnAttachStateChangeListenerC1703170uJU.b.setClickable(true);
            int msgStatus = viewOnAttachStateChangeListenerC1703170uJU.a.getMsgStatus();
            if (msgStatus != 0 && msgStatus != 1) {
                if (msgStatus != 2) {
                    if (msgStatus != 3) {
                        if (msgStatus != 5) {
                            return;
                        }
                    } else {
                        viewOnAttachStateChangeListenerC1703170uJU.LIZ();
                        InterfaceC579650Mhc interfaceC579650Mhc = viewOnAttachStateChangeListenerC1703170uJU.d;
                        if (interfaceC579650Mhc == null) {
                            return;
                        }
                        interfaceC579650Mhc.LIZ(viewOnAttachStateChangeListenerC1703170uJU.a);
                        return;
                    }
                }
                viewOnAttachStateChangeListenerC1703170uJU.LIZIZ();
                InterfaceC579650Mhc interfaceC579650Mhc2 = viewOnAttachStateChangeListenerC1703170uJU.d;
                if (interfaceC579650Mhc2 == null) {
                    return;
                }
                interfaceC579650Mhc2.LIZJ(viewOnAttachStateChangeListenerC1703170uJU.a);
                return;
            }
            viewOnAttachStateChangeListenerC1703170uJU.b.setClickable(false);
            viewOnAttachStateChangeListenerC1703170uJU.LIZLLL();
            InterfaceC579650Mhc interfaceC579650Mhc3 = viewOnAttachStateChangeListenerC1703170uJU.d;
            if (interfaceC579650Mhc3 == null) {
                return;
            }
            interfaceC579650Mhc3.LIZIZ(viewOnAttachStateChangeListenerC1703170uJU.a);
        }
    }
}
