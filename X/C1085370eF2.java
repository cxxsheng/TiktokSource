package X;

import com.bd.im.model.share.ShareFunctionKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eF2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1085370eF2 extends AbstractC1089880eMJ {
    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        return null;
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return Integer.valueOf(R.drawable.__res_0x7f082d57);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.SHARE_COPY_TOKEN.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        String str;
        C1089860eMH c1089860eMH = this.LIZ.LIZLLL;
        if (c1089860eMH != null) {
            str = c1089860eMH.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, SharePanelScene.GROUP_SHARE_PANEL.getScene())) {
            String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1149ea);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11804f);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0057  */
    @Override // X.AbstractC1089880eMJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJJI() {
        /*
            r10 = this;
            X.0eJR r0 = r10.LIZ
            X.0eMH r0 = r0.LIZLLL
            r9 = 0
            if (r0 == 0) goto L55
            java.lang.String r1 = r0.LIZ
        L9:
            com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene r0 = com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene.GROUP_SHARE_PANEL
            java.lang.String r0 = r0.getScene()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r8 = 1
            if (r0 == 0) goto L61
            X.0eJR r0 = r10.LIZ
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r7 = r0.LIZ
            android.content.Context r6 = r0.LIZIZ
            X.0eMH r0 = r0.LIZLLL
            if (r0 == 0) goto L22
            java.lang.String r9 = r0.LJIIL
        L22:
            r5 = 14
            r4 = 0
            if (r7 == 0) goto L5b
            if (r6 == 0) goto L5b
            if (r9 == 0) goto L5b
            int r0 = r9.length()
            if (r0 == 0) goto L5b
            com.ss.android.ugc.aweme.share.ShareService r3 = com.ss.android.ugc.aweme.share.ShareProxyService.shareService()
            X.0eJR r0 = r10.LIZ
            X.0eMH r0 = r0.LIZLLL
            if (r0 == 0) goto L53
            int r2 = r0.LJIIZILJ
            com.bd.im.model.share.MobParams r1 = r0.LJIILLIIL
            if (r1 != 0) goto L47
        L41:
            com.bd.im.model.share.MobParams r1 = new com.bd.im.model.share.MobParams
            r0 = 0
            r1.<init>(r0, r0, r0)
        L47:
            X.0eTI r0 = r3.getGroupTokenShareChannel(r7, r9, r2, r1)
            if (r0 != 0) goto L57
            java.lang.String r0 = "CopyTokenFunction getGroupTokenShareChannel is null"
            X.C559630LqQ.LJFF(r0, r4, r4, r4, r5)
            return r4
        L53:
            r2 = -1
            goto L41
        L55:
            r1 = r9
            goto L9
        L57:
            X.AbstractC1089880eMJ.LJIIL(r0, r7, r6)
            return r8
        L5b:
            java.lang.String r0 = "CopyTokenFunction context or sharePackage or conversationId is null"
            X.C559630LqQ.LJFF(r0, r4, r4, r4, r5)
            return r4
        L61:
            X.0eJR r0 = r10.LIZ
            android.content.Context r3 = r0.LIZIZ
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r2 = r0.LIZ
            if (r3 == 0) goto L7c
            if (r2 == 0) goto L7c
            com.ss.android.ugc.aweme.share.ShareActionService r1 = com.ss.android.ugc.aweme.share.ShareActionImpl.LJJJLIIL()
            X.0eJR r0 = r10.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LIZ()
            X.0eTz r0 = r1.LIZIZ(r0)
            r0.execute(r3, r2)
        L7c:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1085370eF2.LJIIJJI():boolean");
    }
}
