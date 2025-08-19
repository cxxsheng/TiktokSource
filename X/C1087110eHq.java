package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bd.im.model.share.ShareFunctionKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.AllSceneShareChannelImpl;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.sharer.ext.WeiboChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eHq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1087110eHq extends AbstractC1089880eMJ {
    public final Integer LJII = Integer.valueOf(R.drawable.__res_0x7f083377);

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return null;
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        return "微博";
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        return null;
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIIZ() {
        return this.LJII;
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.WEIBO.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZJ() {
        String str;
        String str2;
        C1089860eMH c1089860eMH = this.LIZ.LIZLLL;
        String str3 = null;
        if (c1089860eMH != null) {
            str = c1089860eMH.LIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, SharePanelScene.FEED_SHARE_PANEL.getScene())) {
            C1089860eMH c1089860eMH2 = this.LIZ.LIZLLL;
            if (c1089860eMH2 != null) {
                str2 = c1089860eMH2.LIZ;
            } else {
                str2 = null;
            }
            if (!Intrinsics.areEqual(str2, SharePanelScene.LANDSCAPE_SHARE_PANEL.getScene())) {
                C1089860eMH c1089860eMH3 = this.LIZ.LIZLLL;
                if (c1089860eMH3 != null) {
                    str3 = c1089860eMH3.LIZ;
                }
                if (!Intrinsics.areEqual(str3, SharePanelScene.FEED_AD_SHARE_PANEL.getScene())) {
                    return true;
                }
            }
        }
        if (this.LIZ.LIZJ() != 1) {
            return true;
        }
        return this.LIZ.LIZ().getAwemeControl().canShare();
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        String str;
        String str2;
        String str3;
        C1089860eMH c1089860eMH = this.LIZ.LIZLLL;
        if (c1089860eMH != null) {
            str = c1089860eMH.LIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, SharePanelScene.FEED_SHARE_PANEL.getScene())) {
            C1089860eMH c1089860eMH2 = this.LIZ.LIZLLL;
            if (c1089860eMH2 != null) {
                str2 = c1089860eMH2.LIZ;
            } else {
                str2 = null;
            }
            if (!Intrinsics.areEqual(str2, SharePanelScene.LANDSCAPE_SHARE_PANEL.getScene())) {
                C1089860eMH c1089860eMH3 = this.LIZ.LIZLLL;
                if (c1089860eMH3 != null) {
                    str3 = c1089860eMH3.LIZ;
                } else {
                    str3 = null;
                }
                if (!Intrinsics.areEqual(str3, SharePanelScene.FEED_AD_SHARE_PANEL.getScene())) {
                    return !(this instanceof C1087160eHv);
                }
            }
        }
        if (!new WeiboChannel(null, null, 3, null).isInstalled(AppContextManager.INSTANCE.getApplicationContext())) {
            return false;
        }
        if (this.LIZ.LIZJ() == 1) {
            if (C1390260mAn.LJII(C1390260mAn.LJI(this.LIZ.LIZ()), 32)) {
                return false;
            }
            if (this.LIZ.LIZ().isAwemeFromXiGua()) {
                return C1085760eFf.LIZ();
            }
        }
        return true;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        String str;
        String str2;
        Activity activity;
        String string;
        String str3;
        User user;
        Activity activity2;
        C1088100eJR c1088100eJR = this.LIZ;
        SharePackage sharePackage = c1088100eJR.LIZ;
        Context context = c1088100eJR.LIZIZ;
        if (sharePackage != null && context != null) {
            C1089860eMH c1089860eMH = c1088100eJR.LIZLLL;
            String str4 = null;
            if (c1089860eMH != null) {
                str = c1089860eMH.LIZ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, SharePanelScene.USER_CARD_SHARE_PANEL.getScene())) {
                C1089860eMH c1089860eMH2 = this.LIZ.LIZLLL;
                if (c1089860eMH2 != null && (user = c1089860eMH2.LJIJI) != null) {
                    if ((context instanceof Activity) && (activity2 = (Activity) context) != null) {
                        AbstractC1089880eMJ.LJIIL(ShareProxyService.shareService().getUserWeiboShareChannel(sharePackage, user, activity2), sharePackage, context);
                        return true;
                    }
                    C559630LqQ.LJFF("QQFunction context is not Activity", false, false, false, 14);
                    return false;
                }
                C559630LqQ.LJFF("QQFunction user is null", false, false, false, 14);
                return false;
            }
            C1089860eMH c1089860eMH3 = this.LIZ.LIZLLL;
            if (c1089860eMH3 != null) {
                str2 = c1089860eMH3.LIZ;
            } else {
                str2 = null;
            }
            if (!Intrinsics.areEqual(str2, SharePanelScene.FEED_SHARE_PANEL.getScene())) {
                C1089860eMH c1089860eMH4 = this.LIZ.LIZLLL;
                if (c1089860eMH4 != null) {
                    str3 = c1089860eMH4.LIZ;
                } else {
                    str3 = null;
                }
                if (!Intrinsics.areEqual(str3, SharePanelScene.LANDSCAPE_SHARE_PANEL.getScene())) {
                    C1089860eMH c1089860eMH5 = this.LIZ.LIZLLL;
                    if (c1089860eMH5 != null) {
                        str4 = c1089860eMH5.LIZ;
                    }
                    if (!Intrinsics.areEqual(str4, SharePanelScene.FEED_AD_SHARE_PANEL.getScene())) {
                        return false;
                    }
                }
            }
            Bundle extras = sharePackage.getExtras();
            String str5 = "";
            if (extras != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
                str5 = string;
            }
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                InterfaceC1094210eTI interfaceC1094210eTILJIIJJI = AllSceneShareChannelImpl.LJIILLIIL().LJIIJJI(activity, this.LIZ.LIZ(), sharePackage, str5, this.LIZ.LIZJ());
                if (interfaceC1094210eTILJIIJJI == null) {
                    C559630LqQ.LJFF("WeiboFunction channel is null", false, false, false, 14);
                    return false;
                }
                AbstractC1089880eMJ.LJIIL(interfaceC1094210eTILJIIJJI, sharePackage, context);
                return true;
            }
            C559630LqQ.LJFF("WeiboFunction context is not Activity", false, false, false, 14);
            return false;
        }
        C559630LqQ.LJFF("QQFunction sharePackage or context is null", false, false, false, 14);
        return false;
    }
}
