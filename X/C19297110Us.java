package X;

import android.graphics.Color;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.ProfileUrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.settings.ProfileCoverSettingStruct;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.10Us, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19297110Us {
    public static int LIZ() {
        int i;
        try {
            if (TiktokSkinHelper.isNightMode()) {
                ProfileCoverSettingStruct profileCoverSettingStruct = C19297210Ut.LIZ;
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(C19297210Ut.LIZIZ.getDarkBackboneColor());
            }
            ProfileCoverSettingStruct profileCoverSettingStruct2 = C19297210Ut.LIZ;
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(C19297210Ut.LIZIZ.getWhiteBackboneColor());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.use2", "gbac8col", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            if (TiktokSkinHelper.isNightMode()) {
                i = 0;
            } else {
                i = 226;
            }
            return Color.rgb(i, i, i);
        }
    }

    public static int LIZJ() {
        try {
            ProfileCoverSettingStruct profileCoverSettingStruct = C19297210Ut.LIZ;
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(C19297210Ut.LIZIZ.getDefaultCoverColor());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.use2", "gdefthecol", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            return Color.rgb(51, 51, 51);
        }
    }

    public static boolean LJFF(User user) {
        if (user != null && user.getCoverInfo() != null && !CollectionUtils.isEmpty(user.getCoverInfo().getCoverList())) {
            return false;
        }
        return true;
    }

    public static int LJ(User user) {
        if (user != null && user.getThemeColors() != null) {
            try {
                if (TiktokSkinHelper.isNightMode()) {
                    if (user.getThemeColors().getDarks() == null || user.getThemeColors().getDarks().size() < 3) {
                        return 0;
                    }
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(user.getThemeColors().getDarks().get(2));
                }
                if (user.getThemeColors().getLights() == null || user.getThemeColors().getLights().size() < 3) {
                    return 0;
                }
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(user.getThemeColors().getLights().get(2));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.use2", "gusthecold", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return 0;
    }

    public static List<UrlModel> LIZIZ(User user) {
        UrlModel urlModel;
        ArrayList arrayList = null;
        if (user == null) {
            return null;
        }
        if (!LJFF(user)) {
            List<ProfileUrlModel> coverList = user.getCoverInfo().getCoverList();
            if (coverList != null) {
                arrayList = new ArrayList();
                for (ProfileUrlModel profileUrlModel : coverList) {
                    if (profileUrlModel.getUrlStruct() != null) {
                        arrayList.add(profileUrlModel.getUrlStruct());
                    }
                }
            }
            return arrayList;
        }
        UrlModel urlModel2 = C19297410Uv.LIZ;
        Integer numValueOf = Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W);
        if (urlModel2 == null) {
            if (C19297210Ut.LIZIZ.getDarkCoverUrl() != null) {
                C19297410Uv.LIZ = C19297210Ut.LIZIZ.getDarkCoverUrl();
            } else {
                UrlModel urlModel3 = new UrlModel();
                C19297410Uv.LIZ = urlModel3;
                urlModel3.setHeight(numValueOf);
                C19297410Uv.LIZ.setWidth(numValueOf);
                ArrayList arrayList2 = new ArrayList(2);
                C19297410Uv.LIZ.setUri("aweme-client-static-resource/profile_default_cover.png");
                arrayList2.add("https://p3.douyinpic.com/aweme-client-static-resource/profile_default_cover.png~tplv-obj.image");
                arrayList2.add("https://p6.douyinpic.com/aweme-client-static-resource/profile_default_cover.png~tplv-obj.image");
                arrayList2.add("https://p9.douyinpic.com/aweme-client-static-resource/profile_default_cover.png~tplv-obj.image");
                C19297410Uv.LIZ.setUrlList(arrayList2);
            }
        }
        if (C19297410Uv.LIZIZ == null) {
            if (C19297210Ut.LIZIZ.getWhiteCoverUrl() != null) {
                C19297410Uv.LIZIZ = C19297210Ut.LIZIZ.getWhiteCoverUrl();
            } else {
                UrlModel urlModel4 = new UrlModel();
                C19297410Uv.LIZIZ = urlModel4;
                urlModel4.setHeight(numValueOf);
                C19297410Uv.LIZIZ.setWidth(numValueOf);
                ArrayList arrayList3 = new ArrayList(2);
                C19297410Uv.LIZIZ.setUri("aweme-client-static-resource/profile_white_cover.jpeg");
                arrayList3.add("https://p3.douyinpic.com/aweme-client-static-resource/profile_white_cover.jpeg~tplv-obj.image");
                arrayList3.add("https://p6.douyinpic.com/aweme-client-static-resource/profile_white_cover.jpeg~tplv-obj.image");
                arrayList3.add("https://p9.douyinpic.com/aweme-client-static-resource/profile_white_cover.jpeg~tplv-obj.image");
                C19297410Uv.LIZIZ.setUrlList(arrayList3);
            }
        }
        if (TiktokSkinHelper.isNightMode()) {
            urlModel = C19297410Uv.LIZ;
        } else {
            urlModel = C19297410Uv.LIZIZ;
        }
        return Collections.singletonList(urlModel);
    }

    public static int LIZLLL(int i, User user) {
        String whiteCoverColor;
        if (user == null) {
            return LIZ();
        }
        if (user.getCoverInfo() != null && !CollectionUtils.isEmpty(user.getCoverInfo().getCoverList())) {
            try {
                if (TiktokSkinHelper.isNightMode()) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(user.getCoverInfo().getCoverList().get(i).getDarkCoverColor());
                }
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(user.getCoverInfo().getCoverList().get(i).getLightCoverColor());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.use2", "gusthecola", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
                return LIZJ();
            }
        }
        try {
            if (TiktokSkinHelper.isNightMode()) {
                whiteCoverColor = C19297210Ut.LIZIZ.getDarkCoverColor();
            } else {
                whiteCoverColor = C19297210Ut.LIZIZ.getWhiteCoverColor();
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(whiteCoverColor);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.uti.use2", "gdefcovthecol", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e2);
            if (TiktokSkinHelper.isNightMode()) {
                return Color.rgb(38, 71, 80);
            }
            return Color.rgb(128, 128, 144);
        }
    }
}
