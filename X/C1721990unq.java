package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0unq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1721990unq extends AbstractC1718440ui7 {
    public String LJIIJ;
    public String LJIIJJI;

    @Override // X.AbstractC1722200uoB
    public final int LIZLLL() {
        return 18;
    }

    @Override // X.AbstractC1718440ui7, X.AbstractC1722200uoB
    public final int LJ() {
        return R.drawable.im_ic_my_favorite;
    }

    @Override // X.AbstractC1718440ui7, X.AbstractC1722200uoB
    public final int LJFF() {
        return R.string.__res_0x7f11450b;
    }

    @Override // X.AbstractC1718440ui7
    public final int LJIIJ() {
        return R.drawable.im_ic_my_favorite;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1721990unq(InputPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIJ = "";
        this.LJIIJJI = "";
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x008d A[Catch: Exception -> 0x009e, TryCatch #0 {Exception -> 0x009e, blocks: (B:18:0x008d, B:19:0x0098, B:16:0x0087), top: B:24:0x0087 }] */
    @Override // X.AbstractC1722200uoB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJII(android.content.Context r8, androidx.fragment.app.Fragment r9) {
        /*
            r7 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r0 = r7.LIZ
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r0.LIZ
            java.lang.String r1 = r0.getConversationId()
            r0 = 18
            X.C1719980ukb.LIZIZ(r0, r1)
            java.lang.String r0 = r7.LJIIJJI
            boolean r0 = X.C1748690vUu.LIZ(r0)
            java.lang.String r5 = "action_bar"
            if (r0 == 0) goto L7a
            java.lang.String r6 = r7.LJIIJJI
        L1e:
            java.lang.String r0 = r7.LJIIJ
            boolean r0 = X.C1748690vUu.LIZ(r0)
            if (r0 == 0) goto L77
            java.lang.String r2 = r7.LJIIJ
        L28:
            X.0LpS r1 = X.C1866710yZG.LIZLLL()
            X.0y7D r1 = (X.C1849320y7D) r1
            java.lang.String r0 = "enter_from"
            r1.LJJIFFI(r0, r2)
            java.lang.String r0 = "enter_method"
            r1.LJJIFFI(r0, r6)
            java.util.Map r1 = r1.builder()
            java.lang.String r0 = "enter_like_list"
            X.C1866710yZG.LJFF(r0, r1)
            X.0kVS r1 = com.ss.android.ugc.aweme.im.business.favoriteawemedialog.MyFavoriteAwemeDialog.Companion
            com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r0 = r7.LIZ
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r4 = r0.LIZ
            r1.getClass()
            java.lang.String r0 = "sessionInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.ss.android.ugc.aweme.im.business.favoriteawemedialog.MyFavoriteAwemeDialog r3 = new com.ss.android.ugc.aweme.im.business.favoriteawemedialog.MyFavoriteAwemeDialog
            r3.<init>()
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r1 = "key_conversationId"
            java.lang.String r0 = r4.getConversationId()
            r2.putString(r1, r0)
            r3.setArguments(r2)
            java.lang.String r0 = r7.LJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            r5 = 1
            r0 = r0 ^ 1
            r3.setSwitchInputView(r0)
            r3.setEnterMethod(r6)
            if (r9 == 0) goto L8d
            goto L87
        L77:
            java.lang.String r2 = "chat"
            goto L28
        L7a:
            java.lang.String r0 = r7.LJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto L84
            r6 = r5
            goto L1e
        L84:
            java.lang.String r6 = "plus_more"
            goto L1e
        L87:
            androidx.fragment.app.FragmentManager r1 = r9.getChildFragmentManager()     // Catch: java.lang.Exception -> L9e
            if (r1 != 0) goto L98
        L8d:
            androidx.fragment.app.FragmentActivity r8 = (androidx.fragment.app.FragmentActivity) r8     // Catch: java.lang.Exception -> L9e
            androidx.fragment.app.FragmentManager r1 = r8.getSupportFragmentManager()     // Catch: java.lang.Exception -> L9e
            java.lang.String r0 = "getSupportFragmentManager(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L9e
        L98:
            java.lang.String r0 = ""
            r3.show(r1, r0)     // Catch: java.lang.Exception -> L9e
            return r5
        L9e:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.bu.cha.fea.inp.pa.cha1.myf"
            java.lang.String r2 = "opcha2"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            r1 = 14
            r0 = 0
            X.C559630LqQ.LJI(r4, r0, r0, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1721990unq.LJII(android.content.Context, androidx.fragment.app.Fragment):boolean");
    }
}
