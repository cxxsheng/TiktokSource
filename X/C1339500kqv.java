package X;

import Y.AObjectS14S1400000_28;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticContextModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticEnterFrom;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticExtra;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticPerformanceMob;
import java.util.HashMap;

/* renamed from: X.0kqv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1339500kqv implements InterfaceC1339520kqx {
    public final Activity LIZ;
    public final Aweme LIZIZ;
    public final FeedParam LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final int LJIIIIZZ;
    public final boolean LJIIIZ;
    public final String LJIIJ;

    /* JADX WARN: Removed duplicated region for block: B:61:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x020f  */
    @Override // X.InterfaceC1339520kqx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C1332050keu r21) {
        /*
            Method dump skipped, instructions count: 530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1339500kqv.LIZ(X.0keu):void");
    }

    public C1339500kqv(Activity activity, Aweme aweme, FeedParam feedParam, Bundle bundle) {
        this.LIZLLL = "";
        this.LJ = "";
        this.LJFF = "";
        this.LJI = "";
        this.LJII = "";
        this.LJIIJ = "";
        this.LIZ = activity;
        this.LIZIZ = aweme;
        this.LIZJ = feedParam;
        if (bundle != null) {
            this.LIZLLL = bundle.getString("id", "");
            this.LJ = bundle.getString("feed_data_movie_group_id", "");
            this.LJFF = bundle.getString("track_params");
            this.LJI = bundle.getString("mv_id");
            this.LJII = bundle.getString("mv_loki_id");
            this.LJIIIIZZ = bundle.getInt("mv_type");
            this.LJIIIZ = bundle.getBoolean("extra_is_note", false);
            this.LJIIJ = bundle.getString("extra_features_json");
        }
    }

    public final void LIZIZ(String str, String str2, String str3, String str4, HashMap<String, String> map) {
        int i;
        String strValueOf;
        String str5 = str4;
        HashMap map2 = new HashMap();
        map2.put("pass_through_mob_params", map);
        map2.put("tracking_params", this.LJFF);
        String str6 = "";
        if (TextUtils.isEmpty(str5)) {
            str5 = "";
        }
        HashMap map3 = new HashMap();
        map3.put("extra_features_json", this.LJIIJ);
        Aweme aweme = this.LIZIZ;
        if (aweme != null) {
            if (aweme.getMusic() != null && this.LIZIZ.getMusic().getId() != 0) {
                strValueOf = String.valueOf(this.LIZIZ.getMusic().getId());
            } else {
                strValueOf = null;
            }
            Aweme aweme2 = this.LIZIZ;
            i = aweme2.isDynamicTemplate;
            str6 = aweme2.dynamicTemplateTransitionPath;
        } else {
            i = 0;
            strValueOf = null;
        }
        PixelPlasticEnterFrom.InnerFeedVideo innerFeedVideo = PixelPlasticEnterFrom.InnerFeedVideo.INSTANCE;
        PixelPlasticContextModel pixelPlasticContextModel = new PixelPlasticContextModel(str, str2, innerFeedVideo.getName(), innerFeedVideo, innerFeedVideo.getName(), null, new PixelPlasticPerformanceMob(System.currentTimeMillis(), 0L, 0L, 0L, false, 0L, false, 0, 0L, false, false, "", 0L, false, 0L, 0L, "", 0L, false, "", 0L, 0L, 0L, -1L), new PixelPlasticExtra(str5, null, null), innerFeedVideo, null, null, null, strValueOf, i, str6);
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi();
        asyncServiceAsyncSpi.withDialog(this.LIZ);
        asyncServiceAsyncSpi.execute(new AObjectS14S1400000_28(pixelPlasticContextModel, map3, map2, this, str3, 1));
    }
}
