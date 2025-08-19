package X;

import android.content.Context;
import android.os.Bundle;
import com.bd.im.model.share.ShareFunctionKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.AwemeCommerceStruct;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.utils.AwemeStatusUtils;
import com.ss.android.ugc.aweme.profile.model.CommerceUserInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.ugc.aweme.XiGuaBaseInfo;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eIt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1087760eIt extends AbstractC1089880eMJ {
    public static final List<? extends InterfaceC1082590eAY> LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.isprivate, SceneType.others});

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return Integer.valueOf(R.drawable.__res_0x7f082cc0);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.PERMISSION.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        return Integer.valueOf(R.drawable.__res_0x7f082cc3);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114a85);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        Aweme awemeLIZ = this.LIZ.LIZ();
        if (!C1085300eEv.LIZ(LJII, this.LIZ.LIZIZ()) || !SharePrefCache.inst().getIsPrivateAvailable().getCache().booleanValue() || !C21629519e6.LJJJJLL(awemeLIZ)) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZIZ() {
        IAccountUserService iAccountUserServiceUserService;
        User curUser;
        CommerceUserInfo commerceUserInfo;
        AwemeCommerceStruct commerceVideoAuthInfo;
        Aweme awemeLIZ = this.LIZ.LIZ();
        if (C21629519e6.LJJJJLL(awemeLIZ) && (iAccountUserServiceUserService = AccountProxyService.userService()) != null && (curUser = iAccountUserServiceUserService.getCurUser()) != null && (commerceUserInfo = curUser.getCommerceUserInfo()) != null && commerceUserInfo.isAdPartner() && (commerceVideoAuthInfo = awemeLIZ.getCommerceVideoAuthInfo()) != null && commerceVideoAuthInfo.getAuthStatus() == 2) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        Bundle extras;
        String string;
        C1088100eJR c1088100eJR = this.LIZ;
        Context context = c1088100eJR.LIZIZ;
        SharePackage sharePackage = c1088100eJR.LIZ;
        String str = "";
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
            str = string;
        }
        if (context != null && sharePackage != null) {
            C1087880eJ5 c1087880eJ5LJIILL = ShareActionImpl.LJJJLIIL().LJIILL(this.LIZ.LIZ(), str);
            if (c1087880eJ5LJIILL != null) {
                c1087880eJ5LJIILL.execute(context, sharePackage);
                return true;
            }
            return true;
        }
        C559630LqQ.LJFF("PermissionFunction context or sharePackage is null", false, false, false, 14);
        return false;
    }

    public final boolean LJIILJJIL() {
        Aweme awemeLIZ = this.LIZ.LIZ();
        if (awemeLIZ.isMixAweme() && awemeLIZ.getMixInfo() != null) {
            MixStruct mixInfo = awemeLIZ.getMixInfo();
            Intrinsics.checkNotNull(mixInfo);
            if (mixInfo.mixType != 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZJ() {
        XiGuaBaseInfo xiGuaBaseInfo;
        Aweme awemeLIZ = this.LIZ.LIZ();
        AwemeStatusUtils.INSTANCE.getClass();
        if (AwemeStatusUtils.LIZ(awemeLIZ)) {
            return false;
        }
        if (AccountProxyService.userService().getCurUser().canChangedXGPermission() && awemeLIZ.isVideoHorizontal() && !AccountProxyService.userService().getCurUser().isDxVisibleSetPermission() && (xiGuaBaseInfo = awemeLIZ.xiguaBaseInfo) != null && xiGuaBaseInfo.starAltarType == 1) {
            return false;
        }
        if (!LJIILJJIL() && !awemeLIZ.isSeriesAweme()) {
            return true;
        }
        if ((!LJIILJJIL() || !C1086670eH8.LIZ) && !awemeLIZ.isSeriesAweme() && !C1699130uCy.LJIJ(awemeLIZ.getMixInfo())) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1089880eMJ
    public final void LJIILIIL() {
        String string;
        Bundle extras;
        Aweme awemeLIZ = this.LIZ.LIZ();
        SharePackage sharePackage = this.LIZ.LIZ;
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
            string = extras.getString(ExtraKey.enterFrom.getValue(), "");
        } else {
            string = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", awemeLIZ.getAid());
        eventMapBuilderNewBuilder.appendParam("enter_from", string);
        eventMapBuilderNewBuilder.appendParam("type", "inside_button");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_privacy_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.PermissionFunction", "com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.PermissionFunction", "onFunctionShow", "()V", "0");
    }
}
