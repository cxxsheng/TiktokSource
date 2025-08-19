package X;

import android.content.Context;
import android.os.Bundle;
import com.bd.im.model.share.ShareFunctionKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService;
import com.ss.android.ugc.aweme.jingxuan.core.api.praise.JXPraiseTriggerScene;
import com.ss.android.ugc.aweme.share.ShareChannelImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;

/* renamed from: X.0eDv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1084680eDv extends AbstractC1089880eMJ {
    public final Integer LJII = Integer.valueOf(R.drawable.im_share_function_blue_bg);
    public final Integer LJIIIIZZ = Integer.valueOf(R.color.__res_0x7f0610d7);
    public final String LJIIIZ;

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        return null;
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LIZLLL() {
        return this.LJII;
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJ() {
        return this.LJIIIIZZ;
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        return this.LJIIIZ;
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return Integer.valueOf(R.drawable.__res_0x7f082aac);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.CHAT_MERGE.getFunctionKey();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1084680eDv() {
        /*
            r2 = this;
            r2.<init>()
            r0 = 2131246992(0x7f083f90, float:1.8110504E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.LJII = r0
            r0 = 2131103959(0x7f0610d7, float:1.7820399E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.LJIIIIZZ = r0
            com.ss.android.ugc.aweme.share.ShareDependService r0 = com.ss.android.ugc.aweme.share.ShareDependServiceImpl.LJJLIIIJ()
            com.ss.android.ugc.aweme.im.service.IIMService r0 = r0.LJIILLIIL()
            r1 = 1
            if (r0 == 0) goto L5d
            X.10ZF r0 = r0.getXPlanService()
            if (r0 == 0) goto L5d
            boolean r0 = r0.LIZIZ()
            if (r0 != r1) goto L5d
            r0 = 1
        L2d:
            java.lang.String r1 = ""
            if (r0 == 0) goto L5a
            com.ss.android.ugc.aweme.share.ShareDependService r0 = com.ss.android.ugc.aweme.share.ShareDependServiceImpl.LJJLIIIJ()
            X.1Isj r0 = r0.LJJJJLL()
            if (r0 == 0) goto L5a
            java.lang.String r0 = r0.LIZLLL()
            if (r0 != 0) goto L5b
        L41:
            X.1HOC r0 = com.ss.android.ugc.aweme.im.service.experiment.ImSharePanelTextConfigExp.LIZ()
            java.lang.String r0 = r0.LIZ()
            java.lang.String r1 = com.ss.android.ugc.aweme.im.service.experiment.ImSharePanelTextConfigExp.LIZIZ(r1, r0)
            if (r1 == 0) goto L55
            int r0 = r1.length()
            if (r0 != 0) goto L57
        L55:
            java.lang.String r1 = "私信"
        L57:
            r2.LJIIIZ = r1
            return
        L5a:
            r0 = r1
        L5b:
            r1 = r0
            goto L41
        L5d:
            r0 = 0
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1084680eDv.<init>():void");
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        String string;
        C1088100eJR c1088100eJR = this.LIZ;
        final SharePackage sharePackage = c1088100eJR.LIZ;
        Context context = c1088100eJR.LIZIZ;
        if (sharePackage != null && context != null) {
            if (c1088100eJR.LIZJ() == 1) {
                Bundle extras = sharePackage.getExtras();
                final String str = "";
                if (extras != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
                    str = string;
                }
                InterfaceC1094210eTI interfaceC1094210eTILIZLLL = ShareChannelImpl.LJI().LIZLLL(sharePackage, str, 8, new Callback(sharePackage, str) { // from class: X.0eDu
                    @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                    public final void run(Object obj) {
                        ((IAwemeJingxuanService) ServiceManager.get().getService(IAwemeJingxuanService.class)).LJIILJJIL(JXPraiseTriggerScene.SHARE);
                    }
                });
                if (interfaceC1094210eTILIZLLL == null) {
                    C559630LqQ.LJFF("ShareToIMFunction channel is null", false, false, false, 14);
                    return false;
                }
                AbstractC1089880eMJ.LJIIL(interfaceC1094210eTILIZLLL, sharePackage, context);
                return true;
            }
            InterfaceC1094210eTI interfaceC1094210eTILIZLLL2 = ShareChannelImpl.LJI().LIZLLL(sharePackage, "", -1, null);
            if (interfaceC1094210eTILIZLLL2 == null) {
                C559630LqQ.LJFF("ShareToIMFunction channel is null", false, false, false, 14);
                return false;
            }
            AbstractC1089880eMJ.LJIIL(interfaceC1094210eTILIZLLL2, sharePackage, context);
            return true;
        }
        IMLog.i("ShareToIMFunction sharePackage or context is null");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006c  */
    @Override // X.AbstractC1089880eMJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ() {
        /*
            r6 = this;
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.abtest.IMSharePanelRemoveChatExp.LIZ
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r5 = 0
            if (r0 == 0) goto L10
            return r5
        L10:
            X.0eJR r0 = r6.LIZ
            int r0 = r0.LIZJ()
            r1 = 1
            if (r0 == r1) goto L21
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
            if (r0 == 0) goto L20
            r5 = 1
        L20:
            return r5
        L21:
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
            boolean r0 = r0.isImReduction()
            if (r0 != r1) goto L31
            java.lang.String r0 = "Share panel isImReduction false"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            return r5
        L31:
            X.0eJR r0 = r6.LIZ
            if (r0 == 0) goto L7d
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.LIZ()
        L39:
            int r4 = X.C1390260mAn.LJI(r2)
            r0 = 8
            boolean r3 = X.C1390260mAn.LJII(r4, r0)
            boolean r0 = X.C1390260mAn.LJIIIIZZ(r4)
            if (r0 != 0) goto L6c
            com.ss.android.ugc.aweme.profile.model.User r0 = r2.getAuthor()
            if (r0 == 0) goto L5c
            com.ss.android.ugc.aweme.profile.model.User r0 = r2.getAuthor()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isSecret()
            if (r0 != 0) goto L6c
        L5c:
            boolean r0 = r2.isLiveReplay()
            if (r0 != 0) goto L6c
            com.ss.android.ugc.aweme.feed.model.VideoControl r0 = r2.getVideoControl()
            if (r0 == 0) goto L74
            int r0 = r0.timerStatus
            if (r0 != 0) goto L74
        L6c:
            if (r3 == 0) goto L83
            java.lang.String r0 = "Share panel banChatChannel false"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            return r5
        L74:
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r0 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            boolean r0 = r0.LJIIJJI(r2)
            if (r0 == 0) goto L83
            goto L6c
        L7d:
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = new com.ss.android.ugc.aweme.feed.model.Aweme
            r2.<init>()
            goto L39
        L83:
            com.ss.android.ugc.aweme.feed.model.AwemeControl r0 = r2.getAwemeControl()
            boolean r0 = r0.canShare()
            if (r0 != 0) goto Laf
            com.ss.android.ugc.aweme.feed.model.AwemeControl r0 = r2.getAwemeControl()
            boolean r0 = r0.fromGoldenHouse()
            if (r0 != 0) goto Laf
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Share panel aweme canShare false aweme aid"
            r1.append(r0)
            java.lang.String r0 = r2.getAid()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            return r5
        Laf:
            boolean r0 = r2.isAwemeFromXiGua()
            if (r0 == 0) goto Ld0
            com.ss.android.ugc.aweme.feed.model.AwemeControl r0 = r2.getAwemeControl()
            boolean r0 = r0.canShare()
            if (r0 == 0) goto Lca
            com.ss.android.ugc.aweme.feed.model.AwemeControl r0 = r2.getAwemeControl()
            boolean r0 = r0.fromGoldenHouse()
            if (r0 != 0) goto Lca
            return r1
        Lca:
            java.lang.String r0 = "Share panel aweme isAwemeFromXiGua false"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            return r5
        Ld0:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1084680eDv.LIZ():boolean");
    }
}
