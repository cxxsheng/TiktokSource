package X;

import Y.ACallableS127S0200000_34;
import bolts.Task;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.inline.IInlineManager;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vOJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1744600vOJ implements InterfaceC1745080vP5 {
    public abstract void LIZJ(C1744610vOK c1744610vOK, BaseContent baseContent, String str, boolean z);

    public abstract IInlineManager LIZLLL();

    public abstract C1737410vCi LJ(C1744610vOK c1744610vOK, C1737400vCh c1737400vCh);

    public abstract void LJI(long j, Message message, boolean z);

    @Override // X.InterfaceC1745080vP5
    public final void LIZIZ(C1744610vOK uploadContext) {
        Intrinsics.checkNotNullParameter(uploadContext, "uploadContext");
        Task.call(new ACallableS127S0200000_34(this, uploadContext, 26), ThreadPoolHelper.getScheduledExecutor());
    }

    public static void LJFF(AbstractC1744600vOJ abstractC1744600vOJ, C1744610vOK uploadContext, Message message, Conversation conversation, boolean z, boolean z2, long j) {
        C1737400vCh c1737400vCh;
        InterfaceC1709990uUU interfaceC1709990uUU;
        C1737400vCh c1737400vCh2;
        InterfaceC1709990uUU interfaceC1709990uUU2;
        abstractC1744600vOJ.getClass();
        Intrinsics.checkNotNullParameter(uploadContext, "uploadContext");
        if (z2) {
            C1737420vCj c1737420vCj = uploadContext.LIZIZ;
            if ((c1737420vCj instanceof C1737400vCh) && (c1737400vCh2 = (C1737400vCh) c1737420vCj) != null && (interfaceC1709990uUU2 = c1737400vCh2.LJI) != null) {
                interfaceC1709990uUU2.LIZ(conversation, message);
            }
        } else {
            C1737420vCj c1737420vCj2 = uploadContext.LIZIZ;
            if ((c1737420vCj2 instanceof C1737400vCh) && (c1737400vCh = (C1737400vCh) c1737420vCj2) != null && (interfaceC1709990uUU = c1737400vCh.LJI) != null) {
                interfaceC1709990uUU.LIZIZ(conversation, message, null);
            }
        }
        abstractC1744600vOJ.LJI(j, message, z2);
    }
}
