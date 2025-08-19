package X;

import com.ss.android.ugc.aweme.bizlogic.diffusion.sharereflow.ShareRecommendTextSettings;

/* renamed from: X.1IB2, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IB2 {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final String LJ;
    public static final String LJFF;

    static {
        String switchTitle = ShareRecommendTextSettings.LIZ().getSwitchTitle();
        if (switchTitle == null) {
            switchTitle = "通过分享的链接找到我";
        }
        LIZ = switchTitle;
        String switchSubTitle = ShareRecommendTextSettings.LIZ().getSwitchSubTitle();
        if (switchSubTitle == null) {
            switchSubTitle = "关闭后，将不再互相推荐与你分享过链接的人。";
        }
        LIZIZ = switchSubTitle;
        String tipsContentShare = ShareRecommendTextSettings.LIZ().getTipsContentShare();
        if (tipsContentShare == null) {
            tipsContentShare = "复制成功，可能会向打开该链接的用户推荐你，可随时在 隐私设置 中关闭。";
        }
        LIZJ = tipsContentShare;
        String tipsHighlightShare = ShareRecommendTextSettings.LIZ().getTipsHighlightShare();
        String str = "隐私设置";
        if (tipsHighlightShare == null) {
            tipsHighlightShare = "隐私设置";
        }
        LIZLLL = tipsHighlightShare;
        String tipsContentShareFrom = ShareRecommendTextSettings.LIZ().getTipsContentShareFrom();
        if (tipsContentShareFrom == null) {
            tipsContentShareFrom = "可能会向分享该链接的用户推荐你，可随时在 隐私设置 中关闭。";
        }
        LJ = tipsContentShareFrom;
        String tipsHighlightShare_from = ShareRecommendTextSettings.LIZ().getTipsHighlightShare_from();
        if (tipsHighlightShare_from != null) {
            str = tipsHighlightShare_from;
        }
        LJFF = str;
    }
}
