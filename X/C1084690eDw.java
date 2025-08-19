package X;

import android.content.Context;
import com.bd.im.model.share.ShareFunctionKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.share.ShareChannelImpl;
import com.ss.android.ugc.aweme.share.improve.strategy.GrDownloadForbiddenChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;

/* renamed from: X.0eDw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1084690eDw extends AbstractC1089880eMJ {
    public final Integer LJII = Integer.valueOf(R.drawable.im_share_function_blue_bg);
    public final Integer LJIIIIZZ = Integer.valueOf(R.color.__res_0x7f0610d7);

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        return "建群分享";
    }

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
    public final Integer LJFF() {
        return Integer.valueOf(R.drawable.__res_0x7f082b57);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.CREATE_GROUP.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        C1088100eJR c1088100eJR = this.LIZ;
        SharePackage sharePackage = c1088100eJR.LIZ;
        Context context = c1088100eJR.LIZIZ;
        if (context != null && sharePackage != null) {
            GrDownloadForbiddenChannel grDownloadForbiddenChannelLIZ = ShareChannelImpl.LJI().LIZ(this.LIZ.LIZ(), sharePackage, null, null);
            if (grDownloadForbiddenChannelLIZ == null) {
                C559630LqQ.LJFF("CreateGroupShareFunction channel is null", false, false, false, 14);
                return false;
            }
            AbstractC1089880eMJ.LJIIL(grDownloadForbiddenChannelLIZ, sharePackage, context);
            return true;
        }
        C559630LqQ.LJFF("CreateGroupShareFunction context or sharePackage is null", false, false, false, 14);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008d  */
    @Override // X.AbstractC1089880eMJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ() {
        /*
            r6 = this;
            r5 = 0
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(r5)
            com.ss.android.ugc.aweme.im.service.service.IExternalGroupService r0 = r0.getGroupService()
            r0.LJIILJJIL()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            boolean r0 = r0.getOnlyCreateServiceGroup()
            if (r0 == 0) goto L1b
            return r5
        L1b:
            X.0eJR r0 = r6.LIZ
            int r0 = r0.LIZJ()
            r1 = 1
            if (r0 == r1) goto L3e
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.SharePanelCreateGroupMultiMessageExp.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L3d
            com.ss.android.ugc.aweme.share.ShareDependService r0 = com.ss.android.ugc.aweme.share.ShareDependServiceImpl.LJJLIIIJ()
            com.ss.android.ugc.aweme.im.service.IIMService r0 = r0.LJIILLIIL()
            if (r0 == 0) goto L3d
            r5 = 1
        L3d:
            return r5
        L3e:
            com.ss.android.ugc.aweme.share.ShareDependService r0 = com.ss.android.ugc.aweme.share.ShareDependServiceImpl.LJJLIIIJ()
            com.ss.android.ugc.aweme.im.service.IIMService r0 = r0.LJIILLIIL()
            if (r0 == 0) goto L4f
            boolean r0 = r0.isImReduction()
            if (r0 != r1) goto L4f
            return r5
        L4f:
            X.0eJR r0 = r6.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r0.LIZ()
            X.0eJR r0 = r6.LIZ
            r0.getClass()
            int r4 = X.C1390260mAn.LJI(r3)
            r0 = 8
            boolean r2 = X.C1390260mAn.LJII(r4, r0)
            boolean r0 = X.C1390260mAn.LJIIIIZZ(r4)
            if (r0 != 0) goto L8d
            com.ss.android.ugc.aweme.profile.model.User r0 = r3.getAuthor()
            if (r0 == 0) goto L7d
            com.ss.android.ugc.aweme.profile.model.User r0 = r3.getAuthor()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isSecret()
            if (r0 != 0) goto L8d
        L7d:
            boolean r0 = r3.isLiveReplay()
            if (r0 != 0) goto L8d
            com.ss.android.ugc.aweme.feed.model.VideoControl r0 = r3.getVideoControl()
            if (r0 == 0) goto L90
            int r0 = r0.timerStatus
            if (r0 != 0) goto L90
        L8d:
            if (r2 == 0) goto L99
            return r5
        L90:
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r0 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            boolean r0 = r0.LJIIJJI(r3)
            if (r0 == 0) goto L99
            goto L8d
        L99:
            com.ss.android.ugc.aweme.feed.model.AwemeControl r0 = r3.getAwemeControl()
            boolean r0 = r0.canShare()
            if (r0 != 0) goto La4
            return r5
        La4:
            boolean r0 = r3.isAwemeFromXiGua()
            if (r0 == 0) goto Lb6
            com.ss.android.ugc.aweme.feed.model.AwemeControl r0 = r3.getAwemeControl()
            boolean r0 = r0.canShare()
            if (r0 == 0) goto Lb5
            return r1
        Lb5:
            return r5
        Lb6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1084690eDw.LIZ():boolean");
    }
}
