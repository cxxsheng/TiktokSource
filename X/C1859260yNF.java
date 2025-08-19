package X;

import android.content.Context;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yNF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1859260yNF extends AbstractC1859420yNV {
    public final AbstractC1859050yMu LJ;
    public final DmtTextView LJFF;
    public final boolean LJI;
    public boolean LJII;
    public CharSequence LJIIIIZZ;
    public long LJIIIZ;

    @Override // X.AbstractC1859420yNV
    public final int LJ() {
        return 12;
    }

    @Override // X.AbstractC1859420yNV
    public final boolean LIZJ() {
        return this.LJII;
    }

    @Override // X.AbstractC1859420yNV
    public final void LJFF() {
        super.LJFF();
        this.LJFF.setVisibility(8);
    }

    @Override // X.AbstractC1859420yNV
    public final void LJI(boolean z) {
        this.LJII = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00e5  */
    @Override // X.AbstractC1859420yNV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(int r12, kotlin.jvm.functions.Function1<? super java.lang.CharSequence, kotlin.Unit> r13) {
        /*
            r11 = this;
            java.lang.String r0 = "hintGetCallBack"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            X.0yMu r0 = r11.LJ
            r0.getClass()
            X.14qf r1 = X.C1723450uqC.LIZ()
            X.0yMu r0 = r11.LJ
            java.lang.String r0 = r0.LJIIZILJ()
            com.bytedance.im.core.model.Conversation r10 = r1.LJII(r0)
            java.util.Map<java.lang.String, java.lang.Boolean> r0 = com.ss.android.ugc.aweme.im.sdk.hello.ImSceneSayHelloHelper.LIZ
            r1 = 0
            if (r10 == 0) goto L21
            com.bytedance.im.core.model.Message r1 = r10.getLastMessage()
        L21:
            r7 = 1
            r6 = 0
            if (r1 == 0) goto Le5
            int r0 = r1.getMsgType()
            if (r0 != r7) goto Le5
            com.ss.android.ugc.aweme.im.internal.IChatRoomService r0 = X.C1754270vdu.LIZIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r1 = r0.LJLIL(r1, r7)
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent
            if (r0 == 0) goto Le5
            if (r1 == 0) goto Le5
            int r0 = r1.getType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 == 0) goto Le5
            int r1 = r0.intValue()
            r0 = 127(0x7f, float:1.78E-43)
            if (r1 != r0) goto Le5
            r0 = 1
        L4c:
            r2 = 0
            if (r0 != 0) goto L73
            if (r10 == 0) goto Lde
            com.bytedance.im.core.model.Message r0 = r10.getLastMessage()
            if (r0 == 0) goto Lde
            long r4 = r11.LJIIIZ
            com.bytedance.im.core.model.Message r0 = r10.getLastMessage()
            long r0 = X.C1750780vYH.LIZ(r0)
            long r8 = kotlin.ranges.RangesKt.coerceAtLeast(r4, r0)
            long r4 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJLIL(r10)
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 <= 0) goto Ldc
            int r0 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r0 >= 0) goto Ldc
            r2 = r4
        L73:
            android.content.Context r0 = X.C1740710vI2.LIZJ()
            java.lang.String r4 = com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils.getCreateTimeDescriptionForSessionList(r0, r2)
            X.14qf r1 = X.C1723450uqC.LIZ()
            X.0yMu r0 = r11.LJ
            java.lang.String r0 = r0.LJIIZILJ()
            com.bytedance.im.core.model.Conversation r1 = r1.LJII(r0)
            java.lang.CharSequence r5 = r11.LJIIIIZZ
            X.0yMu r0 = r11.LJ
            X.0yMw r0 = r0.LJJIJL()
            r0.LJIIZILJ(r2)
            if (r1 == 0) goto Lda
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLILZIL(r1)
            if (r0 != r7) goto Lda
        L9c:
            r1 = 8
            if (r7 == 0) goto La9
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r11.LJFF
            r0.setVisibility(r1)
        La5:
            r13.invoke(r4)
            return
        La9:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto Ld4
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto Lc9
            boolean r0 = r11.LJI
            if (r0 != 0) goto Lc9
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = " · "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        Lc9:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r11.LJFF
            r0.setText(r4)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r11.LJFF
            r0.setVisibility(r6)
            goto La5
        Ld4:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r11.LJFF
            r0.setVisibility(r1)
            goto La5
        Lda:
            r7 = 0
            goto L9c
        Ldc:
            r2 = r8
            goto L73
        Lde:
            X.0yMu r0 = r11.LJ
            long r2 = r0.LJIL()
            goto L73
        Le5:
            r0 = 0
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1859260yNF.LIZIZ(int, kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1859260yNF(Context context, AbstractC1859050yMu session, DmtTextView timestampInActiveExp, boolean z) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(timestampInActiveExp, "timestampInActiveExp");
        this.LJ = session;
        this.LJFF = timestampInActiveExp;
        this.LJI = z;
        this.LJII = true;
        this.LJIIIZ = -1L;
    }
}
