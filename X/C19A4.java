package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl;
import com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService;
import com.ss.android.ugc.aweme.commercialize.abtest.StarlinkMonitorUrl;
import com.ss.android.ugc.aweme.commercialize.model.LinkData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeNationalTask;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStarAtlas;
import com.ss.android.ugc.aweme.feed.model.StarAtlasLink;
import com.ss.android.ugc.aweme.global.config.settings.pojo.CommentListAdMigration;
import com.ss.ugc.aweme.MusicPromoteCommentAnchorStruct;

/* renamed from: X.19A4, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19A4 {
    public static String LIZIZ(int i) {
        switch (i) {
            case 50:
                return "shop";
            case 51:
                return "window";
            case 52:
                return "product";
            default:
                return null;
        }
    }

    public static String LIZ(Context context, Aweme aweme) {
        String enterpriseTag;
        LinkData linkDataLIZ;
        MusicPromoteCommentAnchorStruct musicPromoteCommentAnchorStruct;
        AwemeStarAtlas starAtlasInfo;
        AwemeNationalTask awemeNationalTask;
        StarAtlasLink starAtlasLink;
        boolean z;
        IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL;
        String string = context.getString(R.string.__res_0x7f111dae);
        String string2 = context.getString(R.string.__res_0x7f1150d3);
        String string3 = context.getString(R.string.__res_0x7f1173da);
        try {
            CommentListAdMigration commentListAdMigration = C01Z8.LIZIZ.LIZ.getCommentListAdMigration();
            if (!TextUtils.isEmpty(commentListAdMigration.getEnterpriseTag())) {
                enterpriseTag = commentListAdMigration.getEnterpriseTag();
            } else {
                enterpriseTag = string;
            }
            try {
                if (!TextUtils.isEmpty(commentListAdMigration.getStarAtlasTag())) {
                    string2 = commentListAdMigration.getStarAtlasTag();
                }
                if (!TextUtils.isEmpty(commentListAdMigration.getTaskTag())) {
                    string3 = commentListAdMigration.getTaskTag();
                }
            } catch (NullValueException e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.lin.lin2", "glinspatx", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                linkDataLIZ = C408470FtC.LIZ(aweme);
                if (linkDataLIZ == null) {
                }
                musicPromoteCommentAnchorStruct = aweme.musicPromoteCommentAnchor;
                if (musicPromoteCommentAnchorStruct == null) {
                }
                starAtlasInfo = aweme.getStarAtlasInfo();
                if (starAtlasInfo == null) {
                }
                awemeNationalTask = aweme.getAwemeNationalTask();
                if (awemeNationalTask == null) {
                }
                return string;
            }
        } catch (NullValueException e2) {
            e = e2;
            enterpriseTag = string;
        }
        linkDataLIZ = C408470FtC.LIZ(aweme);
        if (linkDataLIZ == null && linkDataLIZ.linkType == 0) {
            if (!TextUtils.isEmpty(linkDataLIZ.saiyanLinkName)) {
                return linkDataLIZ.saiyanLinkName;
            }
            return enterpriseTag;
        }
        musicPromoteCommentAnchorStruct = aweme.musicPromoteCommentAnchor;
        if (musicPromoteCommentAnchorStruct == null && !TextUtils.isEmpty(musicPromoteCommentAnchorStruct.tag)) {
            return musicPromoteCommentAnchorStruct.tag;
        }
        starAtlasInfo = aweme.getStarAtlasInfo();
        if (starAtlasInfo == null && (starAtlasLink = starAtlasInfo.getStarAtlasLink()) != null) {
            String id = starAtlasLink.getId();
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getCreativeId().longValue() != 0) {
                id = String.valueOf(awemeRawAdLIZIZ.getCreativeId());
                z = true;
            } else {
                z = false;
            }
            String str = (String) StarlinkMonitorUrl.LIZ.getValue();
            if (!TextUtils.isEmpty(str) && (iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL()) != null) {
                iAdLandPagePreloadServiceLJIILL.LIZJ(str, id, z);
            }
            return string2;
        }
        awemeNationalTask = aweme.getAwemeNationalTask();
        if (awemeNationalTask == null && awemeNationalTask.getNationalTaskLink() != null) {
            return string3;
        }
        return string;
    }
}
