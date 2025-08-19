package X;

import android.app.Activity;
import android.content.res.Resources;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV1;
import com.ss.android.ugc.aweme.backflow.service.CommandServiceImpl;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.share.utils.ShareCommandManager;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eU5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1094700eU5 {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new LinkedHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0095  */
    /* JADX WARN: Type inference failed for: r0v36, types: [T, java.lang.Boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r7, boolean r8, boolean r9) {
        /*
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.ss.aweme.paas.CallScope r2 = new com.ss.aweme.paas.CallScope
            r2.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r2.getHasMatched()
            if (r0 != 0) goto L1b
            com.ss.aweme.paas.CallResult r1 = r2.getCallResult()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.value = r0
        L1b:
            com.ss.aweme.paas.CallResult r0 = r2.getCallResult()
            T r0 = r0.value
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            r5 = 0
            if (r8 != 0) goto L5d
            com.bytedance.ies.abmock.ABManager r4 = com.bytedance.ies.abmock.ABManager.getInstance()
            java.lang.String r1 = "auto_copy"
            r0 = 31744(0x7c00, float:4.4483E-41)
            r2 = 1
            r3 = 3
            int r1 = r4.getIntValue(r2, r1, r0, r3)
            r0 = 2
            if (r1 == r0) goto L3d
            if (r1 != r3) goto L5d
        L3d:
            boolean r0 = r7.isMeteor()
            if (r0 != 0) goto L5d
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r1 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            boolean r0 = r1.LIZ(r7)
            if (r0 != 0) goto L5d
            boolean r0 = r1.LJIIJJI(r7)
            if (r0 != 0) goto L5d
            com.ss.android.ugc.aweme.feed.model.AwemeStatus r0 = r7.getStatus()
            if (r0 == 0) goto L5e
            boolean r0 = r0.isProhibited()
            if (r0 != r2) goto L5e
        L5d:
            return r5
        L5e:
            com.ss.android.ugc.aweme.profile.model.User r0 = r7.getAuthor()
            if (r0 == 0) goto L95
            com.ss.android.ugc.aweme.account.service.IAccountService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.get()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r1 = r0.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r7.getAuthor()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r0 = r0.getUid()
            boolean r0 = r1.isMe(r0)
            if (r0 == 0) goto Lc1
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            if (r0 == 0) goto Lc1
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            boolean r0 = r0.isSecret()
        L93:
            if (r0 != 0) goto L5d
        L95:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "分享---是否是红包视频 = "
            r1.append(r0)
            com.ss.android.ugc.aweme.feed.model.AwemeLiteStruct r0 = r7.getLiteInfo()
            if (r0 == 0) goto Lbf
            int r0 = r0.getIsRedPacketVideo()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        Lac:
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.feed.model.AwemeLiteStruct r0 = r7.getLiteInfo()
            if (r0 == 0) goto Lcd
            int r0 = r0.getIsRedPacketVideo()
            if (r0 != r2) goto Lcd
            return r5
        Lbf:
            r0 = 0
            goto Lac
        Lc1:
            com.ss.android.ugc.aweme.profile.model.User r0 = r7.getAuthor()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isSecret()
            goto L93
        Lcd:
            if (r9 != 0) goto L5d
            java.lang.String r0 = r7.getHotSpot()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L5d
            com.ss.ugc.aweme.CircleTipStruct r0 = r7.circleInfo
            if (r0 != 0) goto L5d
            if (r6 != 0) goto L5d
            r5 = 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1094700eU5.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, boolean, boolean):boolean");
    }

    public static void LIZIZ(Activity activity, Aweme aweme, boolean z, boolean z2, C0JZT listener, int i) throws Resources.NotFoundException {
        ShareInfo shareInfo;
        boolean z3 = z2;
        if ((i & 8) != 0) {
            z3 = false;
        }
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (LIZ(aweme, z, z3)) {
            SharePackage aweme2 = ShareProxyService.shareService().parseAweme(activity, aweme, 0, "", "");
            Intrinsics.checkNotNull(aweme2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage");
            AwemeSharePackage awemeSharePackage = (AwemeSharePackage) aweme2;
            final ALambdaS890S0100000_6 aLambdaS890S0100000_6 = new ALambdaS890S0100000_6(activity, 707);
            if (awemeSharePackage instanceof AwemeSharePackage) {
                AbstractC20673315oG abstractC20673315oGSelectContent = awemeSharePackage.selectContent(new QQChannel());
                Aweme aweme3 = awemeSharePackage.a;
                Serializable serializableLIZIZ = abstractC20673315oGSelectContent.LIZIZ("share_info");
                String nickname = null;
                if ((serializableLIZIZ instanceof ShareInfo) && (shareInfo = (ShareInfo) serializableLIZIZ) != null) {
                    String strLIZJ = abstractC20673315oGSelectContent.LIZJ("desc");
                    if (strLIZJ.length() == 0) {
                        strLIZJ = shareInfo.getShareTitle();
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sslocal://aweme/detail/");
                    sb.append(aweme3.getAid());
                    String strRelease = StringBuilderCache.release(sb);
                    int iLIZIZ = CommandServiceImpl.LIZJ().LIZIZ(aweme3);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("{1} @");
                    User author = aweme3.getAuthor();
                    if (author != null) {
                        nickname = author.getNickname();
                    }
                    sb2.append(nickname);
                    sb2.append(' ');
                    String strRelease2 = StringBuilderCache.release(sb2);
                    String string = activity.getResources().getString(R.string.__res_0x7f11814a);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease2);
                    sb3.append(string);
                    String strRelease3 = StringBuilderCache.release(sb3);
                    C1094660eU1 c1094660eU1 = new C1094660eU1();
                    c1094660eU1.LJII = iLIZIZ;
                    String aid = aweme3.getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    c1094660eU1.LJIIIIZZ = new CommandMessageV1(aid, new HashMap(), strRelease);
                    c1094660eU1.LJIIIZ = "share_publish_video";
                    c1094660eU1.LJFF = true;
                    c1094660eU1.LJIIJ = C21692819oJ.LIZIZ(strRelease3);
                    if (strLIZJ == null) {
                        strLIZJ = "";
                    }
                    c1094660eU1.LIZ(CollectionsKt__CollectionsJVMKt.listOf(strLIZJ));
                    c1094660eU1.LJIILJJIL = awemeSharePackage.getIdentifier();
                    c1094660eU1.LJIIL = awemeSharePackage.getExtras().getString("enter_from");
                    ShareCommandManager.LIZLLL(new C1094720eU7(c1094660eU1), activity, new C1094630eTy() { // from class: X.0eU6
                        @Override // X.C1094630eTy
                        public final void LIZJ(String desc) {
                            Intrinsics.checkNotNullParameter(desc, "desc");
                            aLambdaS890S0100000_6.invoke(Boolean.TRUE);
                        }
                    });
                }
            }
        }
    }
}
