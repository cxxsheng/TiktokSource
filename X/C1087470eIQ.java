package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.AwemeACLStruct;

/* renamed from: X.0eIQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1087470eIQ {
    public static boolean LIZJ(Aweme aweme) {
        return TextUtils.equals(AccountProxyService.userService().getCurUserId(), aweme.getAuthorUid());
    }

    public static boolean LIZIZ(Aweme aweme) {
        Integer cache = C818910Vxe.LIZ.LIZIZ().getCache();
        if (cache == null || cache.intValue() != 2) {
            return false;
        }
        User curUser = AccountProxyService.userService().getCurUser();
        if (aweme == null || curUser == null || !TextUtils.equals(aweme.getRegion(), curUser.getRegion()) || aweme.isReviewed() || LIZJ(aweme)) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(Aweme aweme) {
        boolean z;
        if (aweme == null || LJ(aweme) || LIZIZ(aweme)) {
            return false;
        }
        if (aweme.getVideo() != null && aweme.getVideo().isHasWaterMark()) {
            z = true;
        } else {
            z = false;
        }
        aweme.isReviewed();
        if (!LIZJ(aweme) && !aweme.isImage() && z) {
            return false;
        }
        return true;
    }

    public static boolean LJ(Aweme aweme) {
        if (aweme != null && aweme.getStatus() != null && aweme.getStatus().isReviewed() && aweme.getStatus().isSelfSee()) {
            C1IMO c1imo = C818910Vxe.LIZ;
            if (c1imo.LJFF == null) {
                c1imo.LJFF = new SharePrefCacheItem<>("self_see_water_mark_switch", Boolean.TRUE);
            }
            if (c1imo.LJFF.getCache().booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZ(Context context, Aweme aweme) {
        if (aweme == null || aweme.getDownloadStatus() == 0) {
            return true;
        }
        AwemeACLStruct.LIZ().setToastMsg(context.getString(R.string.__res_0x7f1132d7));
        C1086980eHd.LIZIZ(aweme, "");
        if (aweme.getDownloadStatus() == 2) {
            DmtToast.makeNeutralToast(context, R.string.__res_0x7f1180a6).show();
        } else {
            DmtToast.makeNegativeToast(context, context.getString(R.string.__res_0x7f1132d7)).show();
        }
        FeedRawAdLogServiceImpl.LJLLI().LJII(aweme);
        return false;
    }
}
