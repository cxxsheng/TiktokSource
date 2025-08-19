package X;

import android.text.TextUtils;
import androidx.collection.RenamedLruCache;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.audio.AudioUtils;
import com.ss.android.ugc.aweme.commercialize.util.UnDisplayAdHelp;
import com.ss.android.ugc.aweme.commercialize.utils.TrackMacUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.FeedParamsDelayComposeHelper;
import com.ss.android.ugc.aweme.feed.experiment.FeedRequestExceptionOpt;
import com.ss.android.ugc.aweme.feed.helper.ReportNewUserBehavior;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0jeK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1293250jeK {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public double LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public int LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public int LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;

    public final void LIZ(int i, C0M5B c0m5b, final int i2) {
        String str;
        String strLIZIZ;
        double volume;
        String str2;
        int iLIZLLL;
        C1259950imc c1259950imc = C997103oM.LIZ;
        int iLIZJ = 0;
        if (c1259950imc.LJ) {
            c1259950imc.LIZLLL("feed_params_mac_address", false);
        }
        TrackMacUtils trackMacUtils = TrackMacUtils.LIZ;
        this.LIZ = TrackMacUtils.LIZ();
        C1232620i4X.LIZ("feed_params_mac_address", "feed_params_preloaded_live_id");
        String strLIZ = null;
        if (FeedParamsDelayComposeHelper.LIZIZ(i2)) {
            str = "";
        } else {
            str = null;
        }
        this.LIZIZ = str;
        C1232620i4X.LIZ("feed_params_preloaded_live_id", "feed_params_get_new_user_behavior");
        RenamedLruCache<String, C1987207jf> renamedLruCache = ReportNewUserBehavior.LIZ;
        if (ABManager.getInstance().getIntValue(false, "real_time_report_of_new_user", 31744, 0) == 1) {
            strLIZIZ = ReportNewUserBehavior.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        this.LIZJ = strLIZIZ;
        C1232620i4X.LIZ("feed_params_get_new_user_behavior", "feed_params_get_volume");
        int i3 = i2 & 2;
        if (i3 > 0) {
            volume = 0.0d;
        } else {
            volume = AudioUtils.getVolume();
        }
        this.LIZLLL = volume;
        C1232620i4X.LIZ("feed_params_get_volume", "feed_params_content_filter");
        this.LJ = ComplianceServiceProvider.teenModeService().getContentFilterFlag();
        C1232620i4X.LIZ("feed_params_content_filter", "feed_params_contact_permission");
        this.LJFF = C19343610fH.LIZIZ.LIZIZ().LIZIZ();
        C1232620i4X.LIZ("feed_params_contact_permission", "feed_params_location_permission");
        this.LJI = C1294110jfi.LIZIZ();
        C1232620i4X.LIZ("feed_params_location_permission", "feed_params_discard_cids");
        Lazy lazy = UnDisplayAdHelp.LIZ;
        if (i == 2) {
            str2 = null;
        } else {
            if (UnDisplayAdHelp.LIZIZ) {
                Lazy lazy2 = UnDisplayAdHelp.LIZ;
                Intrinsics.checkNotNullExpressionValue(lazy2.getValue(), "getValue(...)");
                Object value = lazy2.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                UnDisplayAdHelp.LIZJ = ((Keva) value).getString("discard_cid_list_key", null);
                UnDisplayAdHelp.LIZIZ = false;
            }
            String str3 = UnDisplayAdHelp.LIZJ;
            if (str3 == null || str3.length() == 0) {
                UnDisplayAdHelp.LIZJ = null;
            }
            str2 = UnDisplayAdHelp.LIZJ;
        }
        this.LJII = str2;
        C1232620i4X.LIZ("feed_params_discard_cids", "feed_params_local_cache");
        if (!FeedParamsDelayComposeHelper.LIZIZ(i2) && c0m5b != null) {
            strLIZ = ((C1241690iJA) c0m5b).LIZ();
            if (!TextUtils.isEmpty(strLIZ)) {
                C1269840j2Z.LJFF = true;
            }
        }
        this.LJIIIIZZ = strLIZ;
        C1232620i4X.LIZ("feed_params_local_cache", "feed_params_download_info");
        this.LJIIIZ = (String) FeedRequestExceptionOpt.LIZLLL(new Function0() { // from class: X.0kFJ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                JSONObject downloadModelInfo;
                int i4 = i2;
                Lazy lazy3 = FeedParamsDelayComposeHelper.LIZ;
                if ((i4 & 3) <= 0 && (downloadModelInfo = AppDownloadServiceDelegate.LJIIL().getTTDownloader().getDownloadModelInfo()) != null) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(downloadModelInfo);
                }
                return "";
            }
        });
        C1232620i4X.LIZ("feed_params_download_info", "feed_params_request_params");
        C1232620i4X.LIZ("feed_params_request_params", "feed_params_action_mask");
        C215293197g c215293197g = C215293197g.LIZIZ;
        this.LJIIJ = c215293197g.LJJIIJ().O2();
        C1232620i4X.LIZ("feed_params_action_mask", "feed_params_action_mask_detail");
        this.LJIIJJI = c215293197g.LJJIIJ().LJJJLL();
        C1232620i4X.LIZ("feed_params_action_mask_detail", "feed_params_action_mask_info");
        this.LJIIL = c215293197g.LJJIIJ().LLLILZLLLI();
        C1232620i4X.LIZ("feed_params_action_mask_info", "feed_params_client_extra");
        this.LJIILIIL = c215293197g.LIZLLL().LIZ(i);
        C1232620i4X.LIZ("feed_params_client_extra", "feed_params_teens_count");
        if (i3 > 0) {
            iLIZLLL = 0;
        } else {
            iLIZLLL = C1225390hss.LIZLLL();
        }
        this.LJIILJJIL = iLIZLLL;
        C1232620i4X.LIZ("feed_params_teens_count", "feed_params_teens_interval");
        if (i3 <= 0) {
            iLIZJ = C1225390hss.LIZJ();
        }
        this.LJIILL = iLIZJ;
        C1232620i4X.LIZ("feed_params_teens_interval", "feed_params_average_speed");
        this.LJIILLIIL = C20049013Px.LIZLLL();
        C1232620i4X.LIZ("feed_params_average_speed", "feed_params_before_create_retrofit");
    }
}
