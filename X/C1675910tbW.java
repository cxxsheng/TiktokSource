package X;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AccountVerifyInfo;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.CoverAndHeadImageInfo;
import com.ss.android.ugc.aweme.profile.model.ProfileUrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tbW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1675910tbW {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(UrlModel urlModel) {
        if (urlModel != null && urlModel.getUrlList() != null) {
            List<String> urlList = urlModel.getUrlList();
            Intrinsics.checkNotNull(urlList);
            if (!urlList.isEmpty()) {
                List<String> urlList2 = urlModel.getUrlList();
                Intrinsics.checkNotNull(urlList2);
                Iterator<String> it = urlList2.iterator();
                while (it.hasNext()) {
                    if (!TextUtils.isEmpty(it.next())) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static int LIZJ(User user) {
        String lightCoverColor;
        Intrinsics.checkNotNullParameter(user, "user");
        if (user.getCoverInfo() != null) {
            CoverAndHeadImageInfo coverInfo = user.getCoverInfo();
            Intrinsics.checkNotNull(coverInfo);
            List<ProfileUrlModel> coverList = coverInfo.getCoverList();
            if (!CollectionUtils.isEmpty(coverList)) {
                Intrinsics.checkNotNull(coverList);
                if (coverList.size() > 0) {
                    ProfileUrlModel profileUrlModel = coverList.get(0);
                    try {
                        if (TiktokSkinHelper.isNightMode()) {
                            lightCoverColor = profileUrlModel.getDarkCoverColor();
                        } else {
                            lightCoverColor = profileUrlModel.getLightCoverColor();
                        }
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(lightCoverColor);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.rec18.uti.rec58", "gusthecol", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.logException(e);
                    }
                }
            }
        }
        return Color.rgb(51, 51, 51);
    }

    public static SpannableString LIZIZ(Context context, User user) {
        Drawable drawable;
        Intrinsics.checkNotNullParameter(user, "user");
        AccountVerifyInfo accountVerifyInfoFromUser = AccountProxyService.accountPrivilegesService().getAccountVerifyInfoFromUser(user, AFLambdaS391S0000000_33.get$arr$(132));
        C1109804Fp c1109804Fp = null;
        if (accountVerifyInfoFromUser == null || Integer.valueOf(accountVerifyInfoFromUser.getIcon()) == null || accountVerifyInfoFromUser.getVerifyText() == null) {
            return null;
        }
        String verifyText = accountVerifyInfoFromUser.getVerifyText();
        Intrinsics.checkNotNull(verifyText);
        int icon = accountVerifyInfoFromUser.getIcon();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("  ");
        sb.append(verifyText);
        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
        int iDp2px = UnitUtils.dp2px(12.0d);
        if (context != null && (drawable = ContextCompat.getDrawable(context, icon)) != null) {
            drawable.setBounds(0, 0, iDp2px, iDp2px);
            c1109804Fp = new C1109804Fp(drawable);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c1109804Fp, 0, 1, 33);
        return spannableString;
    }
}
