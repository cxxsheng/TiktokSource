package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.ISocialBrandService;
import java.util.Map;

@ABKey("friends_daily_entrance_title")
/* renamed from: X.0Bgj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C298820Bgj {
    public static final String LIZ;

    static {
        ISocialBrandService iSocialBrandServiceSocialBrandService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).socialBrandService();
        String str = "朋友{social_brand}";
        String stringValue = ABManager.getInstance().getStringValue(true, "friends_daily_entrance_title", 31744, "朋友{social_brand}");
        if (stringValue != null) {
            str = stringValue;
        }
        LIZ = ISocialBrandService.DefaultImpls.replaceBrand$default(iSocialBrandServiceSocialBrandService, str, (Map) null, 2, (Object) null);
    }
}
