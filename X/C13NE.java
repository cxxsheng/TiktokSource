package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.ml.api.SmartHARService;
import com.ss.android.ugc.aweme.video.simkit.picker.portrait.parser.AwemeTypeParser;
import com.ss.android.ugc.aweme.video.simkit.picker.portrait.parser.MyAwemeParser;
import com.ss.android.ugc.aweme.video.simkit.picker.portrait.parser.VideoWidthParser;
import com.ss.android.ugc.playerkit.model.MetaInfo;
import com.ss.android.ugc.playerkit.model.meta.GearVQMInfo;
import com.ss.android.ugc.playerkit.peak.DetailPeakInfoHolder;
import com.ss.android.ugc.playerkit.session.Session;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.13NE, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13NE {
    public static final C13OU[] LIZ = {new C13OU() { // from class: X.091G
        public static final IAwemeService LIZ = AwemeService.LJIJI();

        @Override // X.C13OU
        public final String key() {
            return "video_format";
        }

        @Override // X.C13OU
        public final String parseAndNormalize(String str) {
            Aweme awemeById;
            IAwemeService iAwemeService = LIZ;
            if (iAwemeService == null || (awemeById = iAwemeService.getAwemeById(str)) == null || awemeById.getVideo() == null) {
                return GeckoXAdapter.INVALID_BUCKET_ID;
            }
            if (awemeById.getVideo().hasValidDash()) {
                return ProfileManager.VERSION;
            }
            return "0";
        }
    }, new C13OU() { // from class: X.13NK
        @Override // X.C13OU
        public final String key() {
            return "user_choose_quality_mode";
        }

        @Override // X.C13OU
        public final String parseAndNormalize(String str) {
            return String.valueOf(C01VX.LIZ().getBitrateQuality());
        }
    }, new C13OU() { // from class: X.1IVJ
        @Override // X.C13OU
        public final String key() {
            return "ad_play";
        }

        @Override // X.C13OU
        public final String parseAndNormalize(String str) {
            boolean z;
            C1IVK c1ivk = C1IVL.LIZ;
            c1ivk.getClass();
            Aweme awemeById = C433101fa.LIZ.getAwemeById(str);
            if (awemeById != null && awemeById.isAd()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                C1IVH c1ivh = c1ivk.LIZ;
                if (c1ivh.LIZIZ > c1ivh.LIZJ.LIZIZ() && c1ivh.LIZ >= c1ivh.LIZJ.LIZ()) {
                    return ProfileManager.VERSION;
                }
                return "0";
            }
            return "0";
        }
    }, new C13OU() { // from class: X.13NM
        @Override // X.C13OU
        public final String key() {
            return "landscape_play";
        }

        @Override // X.C13OU
        public final String parseAndNormalize(String str) {
            return "0";
        }
    }, new C13OU() { // from class: X.01fZ
        @Override // X.C13OU
        public final String key() {
            return "tag_play";
        }

        @Override // X.C13OU
        public final String parseAndNormalize(String str) {
            Aweme awemeById;
            C432801fX c432801fX = C432901fY.LIZ;
            List<String> list = c432801fX.LIZ;
            if (list != null && list.size() != 0 && (awemeById = C433101fa.LIZ.getAwemeById(str)) != null && awemeById.getTextExtra() != null && awemeById.getTextExtra().size() != 0) {
                if (c432801fX.LIZ.contains(awemeById.getTextExtra().get(0).getHashTagName())) {
                    return ProfileManager.VERSION;
                }
                return "0";
            }
            return "0";
        }
    }, new C20060713Uk(), new C13OU() { // from class: X.12vf
        @Override // X.C13OU
        public final String key() {
            return "har_type";
        }

        @Override // X.C13OU
        public final String parseAndNormalize(String str) {
            if (SmartHARService.instance().enable()) {
                return String.valueOf(SmartHARService.instance().getLastStatus());
            }
            return GeckoXAdapter.INVALID_BUCKET_ID;
        }
    }, new C13OU() { // from class: X.13NL
        @Override // X.C13OU
        public final String key() {
            return "ttnet_network_level";
        }

        @Override // X.C13OU
        public final String parseAndNormalize(String str) {
            return String.valueOf(TTNetInit.getEffectiveConnectionType());
        }
    }, new C13OU() { // from class: X.01fd
        @Override // X.C13OU
        public final String key() {
            return "horizontal_play";
        }

        @Override // X.C13OU
        public final String parseAndNormalize(String str) {
            Aweme awemeById;
            IAwemeService iAwemeService = C433101fa.LIZ;
            if (iAwemeService != null && !TextUtils.isEmpty(str) && (awemeById = iAwemeService.getAwemeById(str)) != null && awemeById.isHorizontal()) {
                return ProfileManager.VERSION;
            }
            return "0";
        }
    }, new C13OU() { // from class: X.13NF
        @Override // X.C13OU
        public final String key() {
            return "fake_horizontal_play";
        }

        @Override // X.C13OU
        public final String parseAndNormalize(String str) {
            Aweme awemeById;
            IAwemeService iAwemeService = C433101fa.LIZ;
            if (iAwemeService != null && !TextUtils.isEmpty(str) && (awemeById = iAwemeService.getAwemeById(str)) != null && awemeById.fakeHorizontalInfo != null) {
                return ProfileManager.VERSION;
            }
            return "0";
        }
    }, new C13OU() { // from class: X.08E0
        public static final IAwemeService LIZ = AwemeService.LJIJI();

        @Override // X.C13OU
        public final String key() {
            return "video_duration_seconds";
        }

        @Override // X.C13OU
        public final String parseAndNormalize(String str) {
            Aweme awemeById;
            IAwemeService iAwemeService = LIZ;
            if (iAwemeService == null || (awemeById = iAwemeService.getAwemeById(str)) == null || awemeById.getVideo() == null) {
                return GeckoXAdapter.INVALID_BUCKET_ID;
            }
            return String.valueOf(awemeById.getVideo().getDuration() / 1000.0f);
        }
    }, new C13OU() { // from class: X.01gn
        public static final IAwemeService LIZ = AwemeService.LJIJI();

        @Override // X.C13OU
        public final String key() {
            return "qprf";
        }

        @Override // X.C13OU
        public final String parseAndNormalize(String str) throws NumberFormatException {
            Video video;
            IAwemeService iAwemeService = LIZ;
            if (iAwemeService == null) {
                return GeckoXAdapter.INVALID_BUCKET_ID;
            }
            Aweme awemeById = iAwemeService.getAwemeById(str);
            StringBuilder sb = StringBuilderCache.get();
            float f = 1.0f;
            if (awemeById != null && (video = awemeById.getVideo()) != null) {
                String meta = video.getMeta();
                if (!TextUtils.isEmpty(meta)) {
                    try {
                        String strOptString = new JSONObject(meta).optString("qprf", "1.0");
                        if (!TextUtils.isEmpty(strOptString)) {
                            f = Float.parseFloat(strOptString);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim2.pic.por.par.qpr", "paqprffac1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
            sb.append(f);
            sb.append("");
            return StringBuilderCache.release(sb);
        }
    }, new C13OU() { // from class: X.0jir
        @Override // X.C13OU
        public final String key() {
            return "peak_time_type";
        }

        @Override // X.C13OU
        public final String parseAndNormalize(String str) {
            if (DetailPeakInfoHolder.getInstance().LIZ()) {
                return ProfileManager.VERSION;
            }
            if (DetailPeakInfoHolder.getInstance().isInValleyPeriod()) {
                return "2";
            }
            return "0";
        }
    }, new C13OU() { // from class: X.12vg
        @Override // X.C13OU
        public final String key() {
            return "block_type";
        }

        @Override // X.C13OU
        public final String parseAndNormalize(String str) {
            SmartOutputData smartOutputDataLJII;
            String label;
            SmartService service = SmartServiceManager.LIZJ().getService("smart_block_prediction");
            if (service != null && service.enable() && (smartOutputDataLJII = service.LJII()) != null && smartOutputDataLJII.success() && (label = smartOutputDataLJII.getLabel()) != null && !label.isEmpty()) {
                return label;
            }
            return GeckoXAdapter.INVALID_BUCKET_ID;
        }
    }, new C13OU() { // from class: X.13NG
        @Override // X.C13OU
        public final String key() {
            return "video_sub_tag";
        }

        @Override // X.C13OU
        public final String parseAndNormalize(String str) {
            Session sessionLJFF;
            String subTag;
            if (str == null || (sessionLJFF = SessionManager.LJJIIZ.LJFF(str)) == null || sessionLJFF.urlModel == null || (subTag = sessionLJFF.urlModel.getSubTag()) == null) {
                return "";
            }
            return subTag;
        }
    }, AwemeTypeParser.LIZ, VideoWidthParser.LIZ, new C13OU() { // from class: X.137m
        @Override // X.C13OU
        public final String key() {
            return "play_order";
        }

        @Override // X.C13OU
        public final String parseAndNormalize(String str) {
            return String.valueOf(C20058113Tk.LIZLLL);
        }
    }, new C13OU() { // from class: X.1381
        @Override // X.C13OU
        public final String key() {
            return "power";
        }

        @Override // X.C13OU
        public final String parseAndNormalize(String str) {
            return String.valueOf(C13KH.LJIILIIL().LIZIZ);
        }
    }, new C13OU() { // from class: X.138L
        @Override // X.C13OU
        public final String key() {
            return "thermal";
        }

        @Override // X.C13OU
        public final String parseAndNormalize(String str) {
            return String.valueOf(C13KH.LJIILIIL().LIZ);
        }
    }, new C13LD() { // from class: X.13NH
        @Override // X.C13OU
        public final String key() {
            return "gear_vqm_1080_720";
        }

        @Override // X.C13OU
        public final String parseAndNormalize(String str) {
            GearVQMInfo gearVQMInfo;
            String string;
            MetaInfo metaInfoLIZ = LIZ(str);
            if (metaInfoLIZ == null || (gearVQMInfo = metaInfoLIZ.getGearVQMInfo()) == null || (string = Integer.valueOf(gearVQMInfo.getVqm1080And720()).toString()) == null) {
                return "";
            }
            return string;
        }
    }, new C13LD() { // from class: X.13NJ
        @Override // X.C13OU
        public final String key() {
            return "gear_vqm_720_540";
        }

        @Override // X.C13OU
        public final String parseAndNormalize(String str) {
            GearVQMInfo gearVQMInfo;
            String string;
            MetaInfo metaInfoLIZ = LIZ(str);
            if (metaInfoLIZ == null || (gearVQMInfo = metaInfoLIZ.getGearVQMInfo()) == null || (string = Integer.valueOf(gearVQMInfo.getVqm720And540()).toString()) == null) {
                return "";
            }
            return string;
        }
    }, new C13LD() { // from class: X.13NI
        @Override // X.C13OU
        public final String key() {
            return "avg_vqm_quality_diff";
        }

        @Override // X.C13OU
        public final String parseAndNormalize(String str) {
            Object objValueOf;
            MetaInfo metaInfoLIZ = LIZ(str);
            if (metaInfoLIZ.getGearVQMInfo() == null) {
                objValueOf = "";
            } else if (metaInfoLIZ.getGearVQMInfo().getVqm1080And720() < 0) {
                objValueOf = Integer.valueOf(metaInfoLIZ.getGearVQMInfo().getVqm720And540());
            } else if (metaInfoLIZ.getGearVQMInfo().getVqm720And540() < 0) {
                objValueOf = Integer.valueOf(metaInfoLIZ.getGearVQMInfo().getVqm1080And720());
            } else {
                objValueOf = Double.valueOf((metaInfoLIZ.getGearVQMInfo().getVqm1080And720() + metaInfoLIZ.getGearVQMInfo().getVqm720And540()) / 2.0d);
            }
            return objValueOf.toString();
        }
    }, MyAwemeParser.INSTANCE};
}
