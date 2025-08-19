package X;

import android.view.View;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;

/* renamed from: X.0Mgx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractViewOnClickListenerC579240Mgx implements View.OnClickListener, C0MFH {
    public final /* synthetic */ CellInteract a;

    public AbstractViewOnClickListenerC579240Mgx(CellInteract cellInteract) {
        this.a = cellInteract;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick(android.view.View r5) {
        /*
            r4 = this;
            com.ss.android.ugc.route_monitor.impl.ViewEventTracker.onViewClick(r5)
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract r0 = r4.a
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r0.x
            boolean r0 = r0.isThreadRoot()
            r3 = 0
            if (r0 != 0) goto L47
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract r0 = r4.a
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r0.x
            boolean r0 = r0.isThreadChat()
            if (r0 == 0) goto L7f
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract r0 = r4.a
            com.bytedance.im.core.model.Message r0 = r0.LJJIL()
            if (r0 == 0) goto L7d
            long r0 = r0.getMsgId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r2 = r0.toString()
        L31:
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract r0 = r4.a
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r1 = r0.x
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo
            if (r0 == 0) goto L7b
            com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo r1 = (com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo) r1
            if (r1 == 0) goto L7b
            java.lang.String r0 = r1.getRootMsgId()
        L41:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L7f
        L47:
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract r0 = r4.a
            com.bytedance.im.core.model.Message r0 = r0.LJJIL()
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.MessageExtKt.LIZ(r0)
            if (r0 != 0) goto L7f
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.THREAD_INFO
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "CellComposeViewHolder click return by threadRoot, msg = "
            r1.append(r0)
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract r0 = r4.a
            com.bytedance.im.core.model.Message r0 = r0.LJJIL()
            r1.append(r0)
            java.lang.String r0 = ", sessionInfo = "
            r1.append(r0)
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract r0 = r4.a
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r0.x
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r3)
            return
        L7b:
            r0 = r3
            goto L41
        L7d:
            r2 = r3
            goto L31
        L7f:
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract r0 = r4.a
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r1 = r0.x
            r0 = r4
            X.0Mgw r0 = (X.C579230Mgw) r0
            r0.LJI(r5, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractViewOnClickListenerC579240Mgx.onClick(android.view.View):void");
    }
}
