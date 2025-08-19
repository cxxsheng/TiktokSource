package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;

/* renamed from: X.0TDC, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TDC {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(BaseShortVideoContext baseShortVideoContext, boolean z) {
        if (AccountProxyService.userService().getCurUser().isSecret()) {
            return 1;
        }
        if (C0TDB.LJFF(baseShortVideoContext, null)) {
            return 2;
        }
        if (C0TDB.LJ(baseShortVideoContext)) {
            return 3;
        }
        if (baseShortVideoContext.getPublishModel().isFromShortCutPublish() && z) {
            return 4;
        }
        return -1;
    }

    public static String LIZIZ(BaseShortVideoContext baseShortVideoContext, boolean z) {
        String string;
        StringBuilder sb = new StringBuilder();
        if (AccountProxyService.userService().getCurUser().isSecret()) {
            string = " 私密账号";
        } else if (C0TDB.LJFF(baseShortVideoContext, null)) {
            string = " 视频权限为私密";
        } else if (C0TDB.LJ(baseShortVideoContext)) {
            string = " 视频权限为朋友可见";
        } else if (baseShortVideoContext.getPublishModel().isFromShortCutPublish() && z) {
            string = BrandService.INSTANCE.getString(" 视频为{social_brand}");
        } else {
            string = "";
        }
        sb.append(string);
        sb.append("mIsFromDraft: ");
        sb.append(baseShortVideoContext.fromDraft());
        sb.append(" ;isFromShortCutPublish");
        sb.append(baseShortVideoContext.getPublishModel().isFromShortCutPublish());
        return sb.toString();
    }
}
