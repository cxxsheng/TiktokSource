package X;

import android.content.Context;
import android.os.Bundle;
import com.bd.im.model.share.MobParams;
import com.bd.im.model.share.ShareFunctionKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.JxContentManagerOpt;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.service.IExternalGroupService;
import com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene;
import com.ss.android.ugc.aweme.im.share.group.GroupLinkAction;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.action.BaseCopyAction;
import com.ss.android.ugc.aweme.shareplatform.root.ChannelUiKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eE6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1084790eE6 extends AbstractC1089880eMJ {
    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.COPY_LINK.getFunctionKey();
    }

    public final boolean LJIILJJIL() {
        Bundle extras;
        SharePackage sharePackage = this.LIZ.LIZ;
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null && extras.getBoolean("is_jingxuan_content_management")) {
            C963860b53 c963860b53 = JxContentManagerOpt.LIZ;
            if (JxContentManagerOpt.LIZJ) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LJIILL() {
        if (this.LIZ.LIZJ() == 1 && this.LIZ.LJ != ChannelUiKey.LANDSCAPE_UI_TYPE.getKey() && this.LIZ.LJ != ChannelUiKey.LANDSCAPE_UI_TYPE_V2.getKey() && !MusicCardExtKt.LIZIZ(this.LIZ.LIZ())) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        String str;
        String str2;
        String str3;
        C1089860eMH c1089860eMH = this.LIZ.LIZLLL;
        String str4 = null;
        if (c1089860eMH != null) {
            str = c1089860eMH.LIZ;
        } else {
            str = null;
        }
        SharePanelScene sharePanelScene = SharePanelScene.USER_CARD_SHARE_PANEL;
        if (!Intrinsics.areEqual(str, sharePanelScene.getScene())) {
            C1089860eMH c1089860eMH2 = this.LIZ.LIZLLL;
            if (c1089860eMH2 != null) {
                str2 = c1089860eMH2.LIZ;
            } else {
                str2 = null;
            }
            if (!Intrinsics.areEqual(str2, sharePanelScene.getScene())) {
                C1089860eMH c1089860eMH3 = this.LIZ.LIZLLL;
                if (c1089860eMH3 != null) {
                    str3 = c1089860eMH3.LIZ;
                } else {
                    str3 = null;
                }
                if (!Intrinsics.areEqual(str3, SharePanelScene.GROUP_SHARE_PANEL.getScene())) {
                    C1089860eMH c1089860eMH4 = this.LIZ.LIZLLL;
                    if (c1089860eMH4 != null) {
                        str4 = c1089860eMH4.LIZ;
                    }
                    if (!Intrinsics.areEqual(str4, SharePanelScene.TEMPLATE_SHARE_PANEL.getScene())) {
                        return ShareActionImpl.LJJJLIIL().LJJJJZ(this.LIZ.LIZJ(), this.LIZ.LIZIZ(), this.LIZ.LIZ());
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZJ() {
        String str;
        String str2;
        Bundle extras;
        C1089860eMH c1089860eMH = this.LIZ.LIZLLL;
        String str3 = null;
        if (c1089860eMH != null) {
            str = c1089860eMH.LIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, SharePanelScene.MINI_PROGRAM_SHARE_PANEL.getScene())) {
            C1089860eMH c1089860eMH2 = this.LIZ.LIZLLL;
            if (c1089860eMH2 != null) {
                str2 = c1089860eMH2.LIZ;
            } else {
                str2 = null;
            }
            if (!Intrinsics.areEqual(str2, SharePanelScene.USER_CARD_SHARE_PANEL.getScene())) {
                C1089860eMH c1089860eMH3 = this.LIZ.LIZLLL;
                if (c1089860eMH3 != null) {
                    str3 = c1089860eMH3.LIZ;
                }
                if (!Intrinsics.areEqual(str3, SharePanelScene.GROUP_SHARE_PANEL.getScene())) {
                    int iLIZJ = this.LIZ.LIZJ();
                    SharePackage sharePackage = this.LIZ.LIZ;
                    boolean z = false;
                    if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
                        z = extras.getBoolean(ExtraKey.privateType.getValue(), false);
                    }
                    return ShareActionImpl.LJJJLIIL().LIZLLL(iLIZJ, this.LIZ.LIZ(), z);
                }
                return true;
            }
            return true;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    @Override // X.AbstractC1089880eMJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Integer LJFF() {
        /*
            r3 = this;
            X.0eJR r0 = r3.LIZ
            X.0eMH r0 = r0.LIZLLL
            r2 = 0
            if (r0 == 0) goto L61
            java.lang.String r1 = r0.LIZ
        L9:
            com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene r0 = com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene.USER_CARD_SHARE_PANEL
            java.lang.String r0 = r0.getScene()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L5d
            X.0eJR r0 = r3.LIZ
            X.0eMH r0 = r0.LIZLLL
            if (r0 == 0) goto L5b
            java.lang.String r1 = r0.LIZ
        L1d:
            com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene r0 = com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene.MINI_PROGRAM_SHARE_PANEL
            java.lang.String r0 = r0.getScene()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L5d
            X.0eJR r0 = r3.LIZ
            X.0eMH r0 = r0.LIZLLL
            if (r0 == 0) goto L59
            java.lang.String r1 = r0.LIZ
        L31:
            com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene r0 = com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene.GROUP_SHARE_PANEL
            java.lang.String r0 = r0.getScene()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L5d
            X.0eJR r0 = r3.LIZ
            X.0eMH r0 = r0.LIZLLL
            if (r0 == 0) goto L45
            java.lang.String r2 = r0.LIZ
        L45:
            com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene r0 = com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene.TEMPLATE_SHARE_PANEL
            java.lang.String r0 = r0.getScene()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L5d
            r0 = 2131241681(0x7f082ad1, float:1.8099732E38)
        L54:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L59:
            r1 = r2
            goto L31
        L5b:
            r1 = r2
            goto L1d
        L5d:
            r0 = 2131242337(0x7f082d61, float:1.8101063E38)
            goto L54
        L61:
            r1 = r2
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1084790eE6.LJFF():java.lang.Integer");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    @Override // X.AbstractC1089880eMJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Integer LJIIJ() {
        /*
            r3 = this;
            X.0eJR r0 = r3.LIZ
            X.0eMH r0 = r0.LIZLLL
            r2 = 0
            if (r0 == 0) goto L61
            java.lang.String r1 = r0.LIZ
        L9:
            com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene r0 = com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene.USER_CARD_SHARE_PANEL
            java.lang.String r0 = r0.getScene()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L5d
            X.0eJR r0 = r3.LIZ
            X.0eMH r0 = r0.LIZLLL
            if (r0 == 0) goto L5b
            java.lang.String r1 = r0.LIZ
        L1d:
            com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene r0 = com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene.MINI_PROGRAM_SHARE_PANEL
            java.lang.String r0 = r0.getScene()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L5d
            X.0eJR r0 = r3.LIZ
            X.0eMH r0 = r0.LIZLLL
            if (r0 == 0) goto L59
            java.lang.String r1 = r0.LIZ
        L31:
            com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene r0 = com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene.GROUP_SHARE_PANEL
            java.lang.String r0 = r0.getScene()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L5d
            X.0eJR r0 = r3.LIZ
            X.0eMH r0 = r0.LIZLLL
            if (r0 == 0) goto L45
            java.lang.String r2 = r0.LIZ
        L45:
            com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene r0 = com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene.TEMPLATE_SHARE_PANEL
            java.lang.String r0 = r0.getScene()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L5d
            r0 = 2131242685(0x7f082ebd, float:1.8101769E38)
        L54:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L59:
            r1 = r2
            goto L31
        L5b:
            r1 = r2
            goto L1d
        L5d:
            r0 = 2131242343(0x7f082d67, float:1.8101075E38)
            goto L54
        L61:
            r1 = r2
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1084790eE6.LJIIJ():java.lang.Integer");
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        String str;
        String str2;
        C1089860eMH c1089860eMH = this.LIZ.LIZLLL;
        String str3 = null;
        if (c1089860eMH != null) {
            str = c1089860eMH.LIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, SharePanelScene.USER_CARD_SHARE_PANEL.getScene())) {
            C1089860eMH c1089860eMH2 = this.LIZ.LIZLLL;
            if (c1089860eMH2 != null) {
                str2 = c1089860eMH2.LIZ;
            } else {
                str2 = null;
            }
            if (!Intrinsics.areEqual(str2, SharePanelScene.MINI_PROGRAM_SHARE_PANEL.getScene())) {
                C1089860eMH c1089860eMH3 = this.LIZ.LIZLLL;
                if (c1089860eMH3 != null) {
                    str3 = c1089860eMH3.LIZ;
                }
                if (Intrinsics.areEqual(str3, SharePanelScene.GROUP_SHARE_PANEL.getScene())) {
                    String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113da4);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    return string;
                }
                if (LJIILJJIL()) {
                    String string2 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1149f1);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    return string2;
                }
                if (LJIILL()) {
                    String str4 = C244300qE.LIZ;
                    if (str4 != null && str4.length() != 0) {
                        return str4;
                    }
                    return "分享至";
                }
                String string3 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11804e);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return string3;
            }
        }
        String string4 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11804e);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        return string4;
    }

    @Override // X.AbstractC1089880eMJ
    public final void LJIILIIL() {
        String str;
        String str2;
        String string;
        String uid;
        Bundle extras;
        Bundle extras2;
        C1089860eMH c1089860eMH = this.LIZ.LIZLLL;
        String str3 = null;
        if (c1089860eMH != null) {
            str = c1089860eMH.LIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, SharePanelScene.MINI_PROGRAM_SHARE_PANEL.getScene())) {
            C1089860eMH c1089860eMH2 = this.LIZ.LIZLLL;
            if (c1089860eMH2 != null) {
                str2 = c1089860eMH2.LIZ;
            } else {
                str2 = null;
            }
            if (!Intrinsics.areEqual(str2, SharePanelScene.USER_CARD_SHARE_PANEL.getScene())) {
                C1089860eMH c1089860eMH3 = this.LIZ.LIZLLL;
                if (c1089860eMH3 != null) {
                    str3 = c1089860eMH3.LIZ;
                }
                if (!Intrinsics.areEqual(str3, SharePanelScene.GROUP_SHARE_PANEL.getScene()) && this.LIZ.LIZJ() == 1) {
                    SharePackage sharePackage = this.LIZ.LIZ;
                    if (sharePackage != null && (extras2 = sharePackage.getExtras()) != null && !extras2.getBoolean(ExtraKey.privateType.getValue(), false)) {
                        return;
                    }
                    SharePackage sharePackage2 = this.LIZ.LIZ;
                    String str4 = "";
                    if (sharePackage2 == null || (extras = sharePackage2.getExtras()) == null || (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) == null) {
                        string = "";
                    }
                    if (LJIILL()) {
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", string);
                        eventMapBuilderNewBuilder.appendParam("button_name", "share_to");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("off_site_share_button_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.CopyLinkFunction", "com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.CopyLinkFunction", "onFunctionShow", "()V", "0");
                        return;
                    }
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam("enter_from", string);
                    eventMapBuilderNewBuilder2.appendParam("group_id", this.LIZ.LIZ().getAid());
                    User author = this.LIZ.LIZ().getAuthor();
                    if (author != null && (uid = author.getUid()) != null) {
                        str4 = uid;
                    }
                    eventMapBuilderNewBuilder2.appendParam("author_id", str4);
                    eventMapBuilderNewBuilder2.appendParam("enter_method", "click_share_button");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("show_ad_copy_link_entrance", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.CopyLinkFunction", "com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.CopyLinkFunction", "onFunctionShow", "()V", "0");
                }
            }
        }
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        String str;
        String str2;
        String str3;
        String str4;
        MobParams mobParams;
        String str5;
        C1088100eJR c1088100eJR = this.LIZ;
        SharePackage sharePackage = c1088100eJR.LIZ;
        Context context = c1088100eJR.LIZIZ;
        if (context != null && sharePackage != null) {
            C1089860eMH c1089860eMH = c1088100eJR.LIZLLL;
            String enterFrom = null;
            User user = null;
            enterFrom = null;
            if (c1089860eMH != null) {
                str = c1089860eMH.LIZ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, SharePanelScene.MINI_PROGRAM_SHARE_PANEL.getScene())) {
                AbstractC1089880eMJ.LJIIL(ShareProxyService.shareService().getMicroCopyLinkChannel(sharePackage), sharePackage, context);
                return true;
            }
            C1089860eMH c1089860eMH2 = this.LIZ.LIZLLL;
            if (c1089860eMH2 != null) {
                str2 = c1089860eMH2.LIZ;
            } else {
                str2 = null;
            }
            if (Intrinsics.areEqual(str2, SharePanelScene.USER_CARD_SHARE_PANEL.getScene())) {
                C1089860eMH c1089860eMH3 = this.LIZ.LIZLLL;
                if (c1089860eMH3 != null) {
                    user = c1089860eMH3.LJIJI;
                }
                if (C10W6.LJIL(user)) {
                    str5 = "personal_homepage";
                } else {
                    str5 = "others_homepage";
                }
                new BaseCopyAction(4, str5, true).execute(context, sharePackage);
                return true;
            }
            C1089860eMH c1089860eMH4 = this.LIZ.LIZLLL;
            if (c1089860eMH4 != null) {
                str3 = c1089860eMH4.LIZ;
            } else {
                str3 = null;
            }
            if (Intrinsics.areEqual(str3, SharePanelScene.GROUP_SHARE_PANEL.getScene())) {
                C1089860eMH c1089860eMH5 = this.LIZ.LIZLLL;
                if (c1089860eMH5 != null && (mobParams = c1089860eMH5.LJIILLIIL) != null) {
                    enterFrom = mobParams.getEnterFrom();
                }
                IExternalGroupService groupService = IMProxy.get().getGroupService();
                C1089860eMH c1089860eMH6 = this.LIZ.LIZLLL;
                if (c1089860eMH6 == null || (str4 = c1089860eMH6.LJIIL) == null) {
                    str4 = "";
                }
                GroupLinkAction groupLinkActionLJJIIJZLJL = groupService.LJJIIJZLJL(str4, enterFrom);
                if (groupLinkActionLJJIIJZLJL != null) {
                    groupLinkActionLJJIIJZLJL.execute(context, sharePackage);
                }
                return true;
            }
            if (!LJIILL() && !LJIILJJIL()) {
                if (this.LIZ.LIZ().getAwemeType() == 68) {
                    sharePackage.getExtras().putInt("schema_type", 37);
                }
                int iLIZJ = this.LIZ.LIZJ();
                if (MusicCardExtKt.LIZIZ(this.LIZ.LIZ())) {
                    iLIZJ = 57;
                }
                BaseCopyAction baseCopyActionLJI = ShareActionImpl.LJJJLIIL().LJI(iLIZJ, sharePackage);
                if (baseCopyActionLJI != null) {
                    baseCopyActionLJI.execute(context, sharePackage);
                }
                return true;
            }
            if (this.LIZ.LIZ().getAwemeType() == 68) {
                sharePackage.getExtras().putInt("schema_type", 37);
            }
            ShareActionImpl.LJJJLIIL().LJJJJJL(this.LIZ.LIZJ(), sharePackage).execute(context, sharePackage);
            return true;
        }
        C559630LqQ.LJFF("CopyLinkFunction context or sharePackage is null", false, false, false, 14);
        return false;
    }
}
