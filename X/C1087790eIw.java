package X;

import android.content.Context;
import com.bd.im.model.share.ShareFunctionKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.EditAwemeBarInfo;
import com.ss.ugc.aweme.XiGuaBaseInfo;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0eIw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1087790eIw extends AbstractC1089880eMJ {
    public static final List<? extends InterfaceC1082590eAY> LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.isprivate, SceneType.others, SceneType.meteor});

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return Integer.valueOf(R.drawable.__res_0x7f082be3);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.REEDIT.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        return Integer.valueOf(R.drawable.__res_0x7f082be5);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        String string;
        if (this.LIZ.LIZ().isStory()) {
            string = BrandService.INSTANCE.getString("编辑{social_brand}");
        } else {
            string = "编辑作品";
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            return string;
        }
        callScope.getCallResult();
        throw new KotlinNothingValueException();
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        C1088100eJR c1088100eJR = this.LIZ;
        SharePackage sharePackage = c1088100eJR.LIZ;
        Context context = c1088100eJR.LIZIZ;
        if (context != null && sharePackage != null) {
            C1087780eIv c1087780eIvLJJII = ShareActionImpl.LJJJLIIL().LJJII(this.LIZ.LIZ());
            if (c1087780eIvLJJII != null) {
                c1087780eIvLJJII.execute(context, sharePackage);
                return true;
            }
            return true;
        }
        C559630LqQ.LJFF("ReEditFunction context or sharePackage is null", false, false, false, 14);
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        AwemeStatus status;
        EditAwemeBarInfo editAwemeBarInfo;
        InterfaceC1082590eAY interfaceC1082590eAYLIZIZ = this.LIZ.LIZIZ();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (!C1085300eEv.LIZ(LJII, interfaceC1082590eAYLIZIZ)) {
                return false;
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        Aweme awemeLIZ = this.LIZ.LIZ();
        if (!C21629519e6.LJJJJLL(awemeLIZ) || (status = awemeLIZ.getStatus()) == null || (editAwemeBarInfo = status.awemeEditInfo) == null) {
            return false;
        }
        int i = editAwemeBarInfo.buttonStatus;
        if ((i != 0 && i != 1) || !ShareProxyService.shareService().allowEditAweme()) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZJ() {
        EditAwemeBarInfo editAwemeBarInfo;
        XiGuaBaseInfo xiGuaBaseInfo;
        if (AccountProxyService.userService().getCurUser().canChangedXGPermission() && this.LIZ.LIZ().isVideoHorizontal() && !AccountProxyService.userService().getCurUser().isDxVisibleSetPermission() && (xiGuaBaseInfo = this.LIZ.LIZ().xiguaBaseInfo) != null && xiGuaBaseInfo.starAltarType == 1) {
            return false;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            AwemeStatus status = this.LIZ.LIZ().getStatus();
            if (status != null && (editAwemeBarInfo = status.awemeEditInfo) != null && editAwemeBarInfo.buttonStatus == 0) {
                return true;
            }
            return false;
        }
        callScope.getCallResult();
        throw new KotlinNothingValueException();
    }
}
