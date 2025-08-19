package X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mh1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C579280Mh1 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ BasicViewHolder<T> a;
    public final /* synthetic */ View b;

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.a.doubleTap(e);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005f  */
    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onSingleTapConfirmed(android.view.MotionEvent r9) throws java.lang.Throwable {
        /*
            r8 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            float r0 = r9.getRawX()
            int r3 = (int) r0
            float r0 = r9.getRawY()
            int r4 = (int) r0
            X.0Mh3 r1 = X.C579310Mh4.LIZJ
            com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder<T> r0 = r8.a
            com.ss.android.ugc.aweme.im.widget.ContentViewContainer r0 = r0.x
            r7 = 0
            if (r0 == 0) goto L91
            android.view.View r2 = r0.LIZ
        L1a:
            float r5 = r9.getX()
            float r6 = r9.getY()
            r1.getClass()
            boolean r0 = X.C579300Mh3.LIZIZ(r2, r3, r4, r5, r6, r7)
            if (r0 == 0) goto Ld2
            com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder<T> r0 = r8.a
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r3 = r0.n4
            r2 = 1
            if (r3 == 0) goto L93
            boolean r0 = r3.isThreadRoot()
            if (r0 == r2) goto L5f
            boolean r0 = r3.isThreadChat()
            if (r0 != r2) goto L93
            com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder<T> r0 = r8.a
            com.bytedance.im.core.model.Message r0 = r0.Z2()
            long r0 = r0.getMsgId()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo
            if (r0 == 0) goto L8f
            r0 = r3
            com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo r0 = (com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo) r0
            if (r0 == 0) goto L8f
            java.lang.String r0 = r0.getRootMsgId()
        L59:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L93
        L5f:
            com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder<T> r0 = r8.a
            com.bytedance.im.core.model.Message r0 = r0.Z2()
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.MessageExtKt.LIZ(r0)
            if (r0 != 0) goto L93
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r4 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.THREAD_INFO
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "CellComposeViewHolder click return by threadRoot, msg = "
            r1.append(r0)
            com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder<T> r0 = r8.a
            com.bytedance.im.core.model.Message r0 = r0.Z2()
            r1.append(r0)
            java.lang.String r0 = ", sessionInfo = "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r4, r0, r7)
            return r2
        L8f:
            r0 = r7
            goto L59
        L91:
            r2 = r7
            goto L1a
        L93:
            com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder<T> r0 = r8.a
            com.ss.android.ugc.aweme.im.widget.ContentViewContainer r0 = r0.x
            if (r0 == 0) goto Ld7
            Y.ACListenerS16S0200000_2 r3 = r0.LIZIZ
        L9b:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onSingleTapConfirmed called:"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r1 = "DmHelper"
            r0 = 4
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0, r1, r2)
            if (r3 == 0) goto Ld2
            com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder<T> r0 = r8.a
            com.ss.android.ugc.aweme.im.widget.ContentViewContainer r0 = r0.x
            if (r0 == 0) goto Lbb
            android.view.View r7 = r0.LIZ
        Lbb:
            r3.onClick(r7)
            android.view.View r0 = r8.b
            android.content.Context r1 = r0.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder<T> r0 = r8.a
            com.bytedance.im.core.model.Message r0 = r0.Z2()
            X.C576790Md0.LJIIIZ(r0, r1)
        Ld2:
            boolean r0 = super.onSingleTapConfirmed(r9)
            return r0
        Ld7:
            r3 = r7
            goto L9b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C579280Mh1.onSingleTapConfirmed(android.view.MotionEvent):boolean");
    }

    public C579280Mh1(BasicViewHolder<T> basicViewHolder, View view) {
        this.a = basicViewHolder;
        this.b = view;
    }
}
