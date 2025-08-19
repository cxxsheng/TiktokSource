package X;

import android.app.Activity;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.trade.goods.share.GoodsSharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15pg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20682115pg {
    public static final void LIZ(Activity activity, GoodsSharePackage sharePackage, String str, final BaseCommonJavaMethod.IReturn iReturn, ITipParams iTipParams) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String str2 = "";
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(activity, "", "click_shareim_button");
            if (iReturn != null) {
                iReturn.onFailed(0, "has not login");
                return;
            }
            return;
        }
        String url = sharePackage.getUrl();
        if (TextUtils.isEmpty(null)) {
            if (!TextUtils.isEmpty(str)) {
                if (str == null) {
                    str = "";
                }
                str2 = str;
            } else {
                str2 = url;
            }
        }
        if (!TextUtils.equals(str2, sharePackage.getUrl())) {
            SharePackage.Builder builder = new SharePackage.Builder();
            builder.LJ = sharePackage.getUrl();
            builder.LJFF = sharePackage.getUrlV2();
            builder.LJI = sharePackage.getUrlV2Version();
            builder.LIZLLL = sharePackage.getDescription();
            builder.LIZJ = sharePackage.getTitle();
            builder.LIZIZ = sharePackage.getIdentifier();
            builder.LIZ = sharePackage.getItemType();
            builder.LJIIJ.putAll(sharePackage.getExtras());
            builder.LJII(str2);
            sharePackage = new GoodsSharePackage(builder, null, null);
        }
        EnterRelationParams.V2.getClass();
        EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(1, null);
        EnterRelationParams enterRelationParams = builderLIZ.LIZ;
        enterRelationParams.b = sharePackage;
        enterRelationParams.W = iTipParams;
        builderLIZ.setCallback(new Callback() { // from class: X.15pk
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            public final void run(Object obj) {
                RelationPanelData relationPanelData = (RelationPanelData) obj;
                BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                if (iReturn2 != null) {
                    if (relationPanelData.getShareStatus() == 1) {
                        iReturn2.onSuccess("", relationPanelData.getShareStatus(), "share succeed");
                    } else {
                        iReturn2.onFailed(relationPanelData.getShareStatus(), "share failed");
                    }
                }
            }
        });
        IMProxy.get().getContactSelectPanelService().enterChooseContact(activity, builderLIZ.LIZ);
        ShareUtilImpl.LJJJLIIL().recordLastShareType("common");
    }
}
