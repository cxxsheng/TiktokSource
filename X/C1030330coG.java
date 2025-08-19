package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.commerce.service.models.CommerceUser;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.math.BigDecimal;
import java.util.Locale;

/* renamed from: X.0coG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1030330coG {
    public static CharSequence LIZIZ(long j) {
        String strLIZ = C1HGI.LIZ(j);
        if (LargeFontModeService.LIZ().inFeatureListExperimentGroups() && strLIZ.contains("w")) {
            return strLIZ.replace("w", "万");
        }
        return strLIZ;
    }

    public static String LIZJ(long j) {
        if (j % 100 == 0) {
            return String.valueOf(j / 100);
        }
        if (j % 10 == 0) {
            return String.format(Locale.getDefault(), "%.1f", Double.valueOf(LIZ(j, 1)));
        }
        return String.format(Locale.getDefault(), "%.2f", Double.valueOf(LIZ(j, 2)));
    }

    public static CommerceUser LIZLLL(User user) {
        String uid;
        if (user == null) {
            return null;
        }
        CommerceUser commerceUser = new CommerceUser();
        commerceUser.setAvatarMedium(user.getAvatarMedium());
        commerceUser.setHasOrders(user.isHasOrders());
        commerceUser.setNickname(user.getNickname());
        String secUid = "";
        if (TextUtils.isEmpty(user.getUid())) {
            uid = "";
        } else {
            uid = user.getUid();
        }
        commerceUser.setUid(uid);
        if (!TextUtils.isEmpty(user.getSecUid())) {
            secUid = user.getSecUid();
        }
        commerceUser.setSecUid(secUid);
        commerceUser.setBindPhone(user.getBindPhone());
        commerceUser.setWithCommerceRights(user.isWithCommerceEntry());
        commerceUser.setWithShopEntry(user.isWithFusionShopEntry());
        commerceUser.setWithNewGoods(user.isWithNewGoods());
        commerceUser.setWithCommerceNewbieTask(user.isWithCommerceNewbieTask());
        commerceUser.setWithItemCommerceEntry(user.isWithItemCommerceEntry());
        commerceUser.setShopMicroApp(user.getShopMicroApp());
        commerceUser.setFollowStatus(Integer.valueOf(user.getFollowStatus()));
        return commerceUser;
    }

    public static double LIZ(double d, int i) {
        if (i >= 0) {
            return new BigDecimal(Double.toString(d)).divide(new BigDecimal(Double.toString(100.0d)), i, 4).doubleValue();
        }
        throw new IllegalArgumentException("The scale must be a positive integer or zero");
    }
}
