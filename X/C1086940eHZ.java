package X;

import android.content.Context;
import com.bd.im.model.share.ShareFunctionKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eHZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1086940eHZ extends AbstractC1089880eMJ {
    public static final List<? extends InterfaceC1082590eAY> LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.others, SceneType.isprivate});

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return Integer.valueOf(R.drawable.__res_0x7f082d20);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.MIX_MANAGE_SUPPORT.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        return Integer.valueOf(R.drawable.__res_0x7f082d25);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        String string = C1740710vI2.LIZJ().getString(C1090950eO2.LIZ(this.LIZ.LIZ(), "drawer_panel", true));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZJ() {
        Aweme awemeLIZ = this.LIZ.LIZ();
        if (C1086670eH8.LIZ) {
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            if (!privacyPermissionService.LJFF(awemeLIZ) && !privacyPermissionService.LJJJJLI(awemeLIZ)) {
                return false;
            }
        }
        MixStruct mixInfo = awemeLIZ.getMixInfo();
        if (mixInfo != null && C1694890u68.LIZJ(mixInfo)) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        C1088100eJR c1088100eJR = this.LIZ;
        SharePackage sharePackage = c1088100eJR.LIZ;
        Context context = c1088100eJR.LIZIZ;
        if (context != null && sharePackage != null) {
            C20841116aE c20841116aELJJJJLL = ShareActionImpl.LJJJLIIL().LJJJJLL(this.LIZ.LIZ());
            if (c20841116aELJJJJLL != null) {
                c20841116aELJJJJLL.execute(context, sharePackage);
                return true;
            }
            return true;
        }
        C559630LqQ.LJFF("MixManageSupport context or sharePackage is null", false, false, false, 14);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00c8  */
    @Override // X.AbstractC1089880eMJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ() {
        /*
            r5 = this;
            X.0eJR r0 = r5.LIZ
            X.0eAY r1 = r0.LIZIZ()
            java.util.List<? extends X.0eAY> r0 = X.C1086940eHZ.LJII
            boolean r0 = X.C1085300eEv.LIZ(r0, r1)
            r4 = 0
            if (r0 != 0) goto L10
            return r4
        L10:
            X.0eJR r0 = r5.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r0.LIZ()
            X.0eJR r0 = r5.LIZ
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r1 = r0.LIZ
            int r2 = r3.getAwemeType()
            r0 = 13
            if (r2 == r0) goto L3f
            boolean r0 = r3.isStory()
            if (r0 != 0) goto L3f
            boolean r0 = r3.isMeteor()
            if (r0 != 0) goto L3f
            boolean r0 = r3.isAwemeFromXiGua()
            if (r0 != 0) goto L3f
            com.ss.android.ugc.aweme.feed.model.VideoControl r0 = r3.getVideoControl()
            r2 = 1
            if (r0 == 0) goto L40
            int r0 = r0.timerStatus
            if (r0 != 0) goto L40
        L3f:
            return r4
        L40:
            com.bytedance.ies.ugc.aweme.photos.service.PhotosService r0 = com.bytedance.ies.ugc.aweme.photos.service.PhotosService.LIZIZ
            com.bytedance.ies.ugc.aweme.photos.service.ISlidesService r0 = r0.LJJJ()
            boolean r0 = r0.isSlides(r3)
            if (r0 != 0) goto L3f
            boolean r0 = r3.isDelete()
            if (r0 != 0) goto L3f
            boolean r0 = r3.isSelfSee()
            if (r0 != 0) goto L3f
            boolean r0 = r3.isProhibited()
            if (r0 != 0) goto L3f
            boolean r0 = r3.isInReviewing()
            if (r0 != 0) goto L3f
            com.ss.ugc.aweme.SeriesStructV2 r0 = r3.seriesInfo
            if (r0 != 0) goto L3f
            boolean r0 = X.C21629519e6.LJJJJLL(r3)
            if (r0 == 0) goto L3f
            if (r1 == 0) goto L3f
            android.os.Bundle r1 = r1.getExtras()
            if (r1 == 0) goto L3f
            java.lang.String r0 = "in_my_publish"
            boolean r0 = r1.getBoolean(r0)
            if (r0 != r2) goto L3f
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            if (r0 == 0) goto L3f
            int r0 = r0.getMixCreatePermission()
            if (r0 == 0) goto L3f
            boolean r0 = X.C21629519e6.LJJJIL(r3)
            if (r0 != 0) goto La2
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r1 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            boolean r0 = r1.LJFF(r3)
            if (r0 != 0) goto Lcc
            boolean r0 = r1.LJJJJLI(r3)
            if (r0 != 0) goto Lcc
        La2:
            int r1 = r3.getAwemeType()
            r0 = 68
            if (r1 != r0) goto Lca
            boolean r0 = X.C1086880eHT.LIZ
            if (r0 == 0) goto Lca
            r2 = 1
        Laf:
            boolean r0 = X.C1086670eH8.LIZ
            if (r0 == 0) goto Lc8
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r1 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            boolean r0 = r1.LJFF(r3)
            if (r0 != 0) goto Lc8
            boolean r0 = r1.LJJJJLI(r3)
            if (r0 != 0) goto Lc8
            r0 = 1
        Lc2:
            if (r2 != 0) goto Lc6
            if (r0 == 0) goto L3f
        Lc6:
            r4 = 1
            return r4
        Lc8:
            r0 = 0
            goto Lc2
        Lca:
            r2 = 0
            goto Laf
        Lcc:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1086940eHZ.LIZ():boolean");
    }
}
