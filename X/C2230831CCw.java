package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import com.minigame.merge.miniapp.ad.context.AdContextService;
import com.ss.android.excitingvideo.ExcitingVideoListener;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: X.1CCw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2230831CCw implements ExcitingVideoListener {
    public final BdpAppContext LIZ;
    public final AtomicBoolean LIZIZ;
    public final GameAdModel LIZJ;
    public boolean LIZLLL = true;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;

    @Override // com.ss.android.excitingvideo.ExcitingVideoListener
    public void onSuccess() {
        boolean z;
        String str;
        BdpLogger.d("G_Ad.Video.Listener", "onVideoAdStateChange: loaded");
        this.LIZJ.onAdStateChanged("loaded", new JSONObject());
        BdpAppContext bdpAppContext = this.LIZ;
        GameAdModel gameAdModel = this.LIZJ;
        String str2 = gameAdModel.adUnitId;
        if (gameAdModel.multiMode && gameAdModel.rewardAgainTimes > 0) {
            z = true;
        } else {
            z = false;
        }
        if (Boolean.valueOf(z).booleanValue()) {
            str = "reward";
        } else {
            str = LiveAudienceAvatarConfig.DEFAULT;
        }
        C1805400wyN c1805400wyN = new C1805400wyN(bdpAppContext);
        c1805400wyN.LIZIZ = "mp_video_ad_request_result";
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        c1805400wyN.LIZIZ(str2, "ad_unit_id");
        c1805400wyN.LIZIZ("success", "result_type");
        c1805400wyN.LIZIZ(str, "ad_type");
        c1805400wyN.LIZ();
        if (!this.LIZIZ.getAndSet(true)) {
            BdpAppContext bdpAppContext2 = this.LIZ;
            String str4 = this.LIZJ.adUnitId;
            C1805400wyN c1805400wyN2 = new C1805400wyN(bdpAppContext2);
            c1805400wyN2.LIZIZ = "mp_video_ad_create_result";
            if (str4 != null) {
                str3 = str4;
            }
            c1805400wyN2.LIZIZ(str3, "ad_unit_id");
            c1805400wyN2.LIZIZ("success", "result_type");
            c1805400wyN2.LIZ();
        }
        C19IB.LIZ(this.LIZ, 0, false);
    }

    @Override // com.ss.android.excitingvideo.ExcitingVideoListener
    public void onError(int i, String str) {
        boolean z;
        String str2;
        BdpLogger.d("G_Ad.Video.Listener", "onVideoAdStateChange: error");
        C1CDW c1cdwLIZIZ = C21556219Hp.LIZIZ(i, str);
        this.LIZJ.onAdError(c1cdwLIZIZ.LIZIZ, c1cdwLIZIZ.LIZJ, c1cdwLIZIZ.LIZLLL, c1cdwLIZIZ.LJ);
        BdpAppContext bdpAppContext = this.LIZ;
        GameAdModel gameAdModel = this.LIZJ;
        String str3 = gameAdModel.adUnitId;
        int i2 = c1cdwLIZIZ.LIZIZ;
        String str4 = c1cdwLIZIZ.LJ;
        if (gameAdModel.multiMode && gameAdModel.rewardAgainTimes > 0) {
            z = true;
        } else {
            z = false;
        }
        if (Boolean.valueOf(z).booleanValue()) {
            str2 = "reward";
        } else {
            str2 = LiveAudienceAvatarConfig.DEFAULT;
        }
        C1805400wyN c1805400wyN = new C1805400wyN(bdpAppContext);
        c1805400wyN.LIZIZ = "mp_video_ad_request_result";
        if (str3 == null) {
            str3 = "";
        }
        c1805400wyN.LIZIZ(str3, "ad_unit_id");
        c1805400wyN.LIZIZ("fail", "result_type");
        c1805400wyN.LIZIZ(Integer.valueOf(i2), "err_code");
        if (str4 == null) {
            str4 = "";
        }
        c1805400wyN.LIZIZ(str4, "err_msg");
        c1805400wyN.LIZIZ(str2, "ad_type");
        c1805400wyN.LIZ();
        if (!this.LIZIZ.getAndSet(true)) {
            C1808370x3A.LJI(this.LIZ, c1cdwLIZIZ.LIZIZ, this.LIZJ.adUnitId, c1cdwLIZIZ.LJ);
        }
        BdpAppContext bdpAppContext2 = this.LIZ;
        if (!C21556219Hp.LIZLLL()) {
            i = -2;
        }
        C19IB.LIZ(bdpAppContext2, i, false);
    }

    public C2230831CCw(BdpAppContext bdpAppContext, AtomicBoolean atomicBoolean, GameAdModel gameAdModel) {
        this.LIZ = bdpAppContext;
        this.LIZIZ = atomicBoolean;
        this.LIZJ = gameAdModel;
    }

    @Override // com.ss.android.excitingvideo.ExcitingVideoListener
    public final void onComplete(int i, int i2, int i3) {
        BdpLogger.d("G_Ad.Video.Listener", "onVideoAdStateChange: close");
        this.LJI = i;
        this.LJII = i2;
        this.LJIIIIZZ = i3;
        this.LJ++;
        if (this.LIZLLL) {
            this.LIZLLL = false;
        } else {
            ((AdContextService) this.LIZ.getService(AdContextService.class)).increaseVideoAdPlayCount();
        }
        if (i >= i2) {
            this.LJFF++;
        }
    }
}
