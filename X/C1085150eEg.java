package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bd.im.model.share.ShareFunctionKey;
import com.bytedance.ies.hunter.popup.HunterPopup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.dislike.ab.DislikePopupSettings;
import com.ss.android.ugc.aweme.dislike.ab.FeedDislikeInterestDialogAb;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.share.ShareExtService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.improve.action.DislikeAction;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eEg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1085150eEg extends AbstractC1089880eMJ {
    public static final List<? extends InterfaceC1082590eAY> LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.forward, SceneType.landscape, SceneType.others, SceneType.xiGua, SceneType.miniLuna});

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return Integer.valueOf(R.drawable.__res_0x7f082d09);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.DISLIKE.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        return Integer.valueOf(R.drawable.__res_0x7f082d11);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        C1085170eEi c1085170eEi = C1085160eEh.LIZ;
        return C1085160eEh.LIZ.LIZIZ();
    }

    public final boolean LJIILJJIL() {
        Bundle extras;
        String string;
        SharePackage sharePackage = this.LIZ.LIZ;
        String str = "";
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
            str = string;
        }
        return Intrinsics.areEqual(str, "recommend_page");
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        SharePackage sharePackage;
        Aweme aweme;
        ShareExtService shareExtServiceExtService;
        Bundle extras;
        String string;
        Bundle extras2;
        String string2;
        if (LJIILJJIL()) {
            return true;
        }
        C1088100eJR c1088100eJR = this.LIZ;
        if (c1088100eJR != null) {
            sharePackage = c1088100eJR.LIZ;
        } else {
            sharePackage = null;
        }
        InterfaceC1082590eAY interfaceC1082590eAYLIZIZ = c1088100eJR.LIZIZ();
        C1088100eJR c1088100eJR2 = this.LIZ;
        if (c1088100eJR2 != null) {
            aweme = c1088100eJR2.LIZ();
        } else {
            aweme = new Aweme();
        }
        if (!C1085300eEv.LIZ(LJII, interfaceC1082590eAYLIZIZ)) {
            return false;
        }
        String str = "";
        if (sharePackage != null && (extras2 = sharePackage.getExtras()) != null && (string2 = extras2.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
            str = string2;
        }
        if (Intrinsics.areEqual(str, "close_friends_moment")) {
            return false;
        }
        if (interfaceC1082590eAYLIZIZ == SceneType.landscape) {
            String str2 = "type_common";
            if (sharePackage != null && (extras = sharePackage.getExtras()) != null && (string = extras.getString("share_panel_type", "type_common")) != null) {
                str2 = string;
            }
            if (Intrinsics.areEqual(str, "landscape_mode") || Intrinsics.areEqual(str2, "type_landscape")) {
                return true;
            }
            return false;
        }
        if ((interfaceC1082590eAYLIZIZ != SceneType.forward || aweme.isReversionForwardAweme()) && (shareExtServiceExtService = ShareProxyService.extService()) != null && shareExtServiceExtService.LJFF(aweme, str, "click_share_button") && !Intrinsics.areEqual(str, "general_search")) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        FragmentActivity fragmentActivity;
        C1088100eJR c1088100eJR = this.LIZ;
        SharePackage sharePackage = c1088100eJR.LIZ;
        Context context = c1088100eJR.LIZIZ;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity != null && sharePackage != null) {
            if (LJIILJJIL()) {
                C1091610eP6 c1091610eP6LJJJI = ShareActionImpl.LJJJLIIL().LJJJI(this.LIZ.LIZ(), fragmentActivity, sharePackage);
                if (c1091610eP6LJJJI != null) {
                    c1091610eP6LJJJI.execute(fragmentActivity, sharePackage);
                }
                return true;
            }
            Bundle extras = sharePackage.getExtras();
            ExtraKey extraKey = ExtraKey.enterFrom;
            String str = "";
            String string = extras.getString(extraKey.getValue(), "");
            if (string != null && string.equals("homepage_hot") && !ComplianceBusinessServiceImpl.LIZ().isPersonalRecommendOn() && !TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn() && AccountProxyService.userService().isLogin() && ((Boolean) FeedDislikeInterestDialogAb.LIZ.getValue()).booleanValue()) {
                HunterPopup.Companion companion = HunterPopup.Companion;
                StringBuilder sb = StringBuilderCache.get();
                sb.append((String) DislikePopupSettings.LIZ.getValue());
                sb.append("&enter_method=click_share_button");
                Uri uri = Uri.parse(StringBuilderCache.release(sb));
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                companion.showPopup(fragmentActivity, uri, null, null);
                Aweme awemeLIZ = this.LIZ.LIZ();
                String string2 = sharePackage.getExtras().getString(extraKey.getValue(), "");
                if (string2 != null) {
                    str = string2;
                }
                C19P2.LIZ(awemeLIZ, str, "click_share_button");
                return true;
            }
            String string3 = sharePackage.getExtras().getString(extraKey.getValue(), "");
            if (string3 != null) {
                str = string3;
            }
            DislikeAction dislikeActionLJIILIIL = ShareActionImpl.LJJJLIIL().LJIILIIL(0, 0, this.LIZ.LIZ(), sharePackage, str, "click_share_button", "");
            if (dislikeActionLJIILIIL != null) {
                dislikeActionLJIILIIL.execute(fragmentActivity, sharePackage);
            }
            return true;
        }
        C559630LqQ.LJFF("DislikeFunction context or sharePackage is null", false, false, false, 14);
        return false;
    }
}
