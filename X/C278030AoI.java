package X;

import android.text.TextUtils;
import androidx.drawerlayout.widget.DrawerLayout;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.config.LIVE_DRAWER_ENTRANCE_KEY;
import com.bytedance.android.livesdk.config.LIVE_DRAWER_NEED_REPLACE_FEED;
import com.bytedance.android.livesdk.config.VS_DRAWER_SOURCE_KEY;
import com.bytedance.android.livesdk.live.model.LiveDrawerUrl;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.0AoI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C278030AoI {
    public final String LIZ;
    public LiveDrawerUrl LIZIZ;
    public final LiveDrawerUrl LIZJ;
    public final Map<Long, Integer> LIZLLL;
    public final /* synthetic */ C278020AoH LJ;

    public final void LIZ() {
        if (this.LIZIZ == null) {
            LiveDrawerUrl liveDrawerUrl = new LiveDrawerUrl();
            UrlBuilder urlBuilder = new UrlBuilder("/webcast/feed/");
            urlBuilder.addParam("need_map", 1);
            urlBuilder.addParam("source_key", "drawer_hot_drawer_cover");
            liveDrawerUrl.setUrl(urlBuilder.build());
            UrlBuilder urlBuilder2 = new UrlBuilder("/webcast/feed/");
            urlBuilder2.addParam("need_map", 1);
            urlBuilder2.addParam("source_key", "drawer_hot_drawer_cover");
            urlBuilder2.addParam("inner_from_drawer", 1);
            liveDrawerUrl.setInnerUrl(urlBuilder2.build());
            C278020AoH c278020AoH = this.LJ;
            liveDrawerUrl.setEnableReplaceRecommend(Boolean.valueOf(C274900AjF.LIZIZ(c278020AoH.LIZLLL, c278020AoH.LJ, LIVE_DRAWER_NEED_REPLACE_FEED.INSTANCE.getValue())));
            this.LIZIZ = liveDrawerUrl;
        }
    }

    public C278030AoI(C278020AoH c278020AoH, LiveDrawerUrl liveDrawerUrl) {
        this.LJ = c278020AoH;
        if (!TextUtils.isEmpty(c278020AoH.LIZLLL) && !TextUtils.isEmpty(c278020AoH.LJ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c278020AoH.LIZLLL);
            sb.append("_");
            sb.append(c278020AoH.LJ);
            this.LIZ = StringBuilderCache.release(sb);
        }
        this.LIZLLL = new HashMap();
        this.LIZIZ = liveDrawerUrl;
    }

    public C278030AoI(C278020AoH c278020AoH, boolean z) {
        this.LJ = c278020AoH;
        if (!TextUtils.isEmpty(c278020AoH.LIZLLL) && !TextUtils.isEmpty(c278020AoH.LJ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c278020AoH.LIZLLL);
            sb.append("_");
            sb.append(c278020AoH.LJ);
            this.LIZ = StringBuilderCache.release(sb);
        }
        this.LIZLLL = new HashMap();
        String str = this.LIZ;
        LiveDrawerUrl liveDrawerUrl = new LiveDrawerUrl();
        LiveDrawerUrl liveDrawerUrl2 = null;
        String strLIZ = (C274900AjF.LIZIZ(c278020AoH.LIZLLL, c278020AoH.LJ, C285200Azr.LIZ) || C285200Azr.LIZIZ.contains(c278020AoH.LIZLLL)) ? "drawer_hot_drawer_cover" : C274900AjF.LIZ(c278020AoH.LIZLLL, c278020AoH.LJ, LIVE_DRAWER_ENTRANCE_KEY.INSTANCE.getValue(), null);
        if (!TextUtils.isEmpty(strLIZ)) {
            UrlBuilder urlBuilder = new UrlBuilder("/webcast/feed/");
            urlBuilder.addParam("need_map", 1);
            urlBuilder.addParam("source_key", strLIZ);
            liveDrawerUrl.setUrl(urlBuilder.build());
            UrlBuilder urlBuilder2 = new UrlBuilder("/webcast/feed/");
            urlBuilder2.addParam("need_map", 1);
            urlBuilder2.addParam("source_key", strLIZ);
            urlBuilder2.addParam("inner_from_drawer", 1);
            liveDrawerUrl.setInnerUrl(urlBuilder2.build());
            liveDrawerUrl.setEnableReplaceRecommend(Boolean.valueOf(C274900AjF.LIZIZ(c278020AoH.LIZLLL, c278020AoH.LJ, LIVE_DRAWER_NEED_REPLACE_FEED.INSTANCE.getValue())));
        } else {
            List<? extends LiveDrawerUrl> value = C278050AoK.LIZ.getValue();
            if (value != null && !TextUtils.isEmpty(str)) {
                Iterator<? extends LiveDrawerUrl> it = value.iterator();
                liveDrawerUrl = null;
                while (true) {
                    if (it.hasNext()) {
                        LiveDrawerUrl next = it.next();
                        if (next != null && next.getKey() != null) {
                            if (TextUtils.equals(next.getKey(), str)) {
                                liveDrawerUrl = next;
                                break;
                            } else if ((next.getKey().startsWith("*") && str.endsWith(next.getKey().replace("*", ""))) || (next.getKey().endsWith("*") && str.startsWith(next.getKey().replace("*", "")))) {
                                liveDrawerUrl = next;
                            }
                        }
                    } else if (liveDrawerUrl != null && LiveFlavorUtils.isDouyin) {
                        List<DrawerLayout.DrawerListener> list = C0B3B.LIZ;
                        if (C0B3B.LIZLLL(this.LJ.LIZLLL)) {
                            C278020AoH c278020AoH2 = this.LJ;
                            String innerUrl = liveDrawerUrl.getInnerUrl();
                            c278020AoH2.getClass();
                            liveDrawerUrl.setInnerUrl(C278020AoH.LJIILIIL(innerUrl));
                            C278020AoH c278020AoH3 = this.LJ;
                            String url = liveDrawerUrl.getUrl();
                            c278020AoH3.getClass();
                            liveDrawerUrl.setUrl(C278020AoH.LJIILIIL(url));
                        }
                    }
                }
            } else {
                liveDrawerUrl = null;
            }
        }
        this.LIZIZ = liveDrawerUrl;
        LiveDrawerUrl liveDrawerUrl3 = new LiveDrawerUrl();
        C278020AoH c278020AoH4 = this.LJ;
        String strLIZ2 = C274900AjF.LIZ(c278020AoH4.LIZLLL, c278020AoH4.LJ, VS_DRAWER_SOURCE_KEY.INSTANCE.getValue(), null);
        if (!TextUtils.isEmpty(strLIZ2)) {
            UrlBuilder urlBuilder3 = new UrlBuilder("/webcast/feed/?content_type=7");
            urlBuilder3.addParam("need_map", 1);
            urlBuilder3.addParam("source_key", strLIZ2);
            liveDrawerUrl3.setUrl(urlBuilder3.build());
            UrlBuilder urlBuilder4 = new UrlBuilder("/webcast/feed/?content_type=7");
            urlBuilder4.addParam("source_key", strLIZ2);
            urlBuilder4.addParam("inner_from_drawer", 1);
            urlBuilder4.addParam("is_draw", 1);
            urlBuilder4.addParam("need_map", 1);
            liveDrawerUrl3.setInnerUrl(urlBuilder4.build());
            C278020AoH c278020AoH5 = this.LJ;
            liveDrawerUrl3.setEnableReplaceRecommend(Boolean.valueOf(C274900AjF.LIZIZ(c278020AoH5.LIZLLL, c278020AoH5.LJ, LIVE_DRAWER_NEED_REPLACE_FEED.INSTANCE.getValue())));
            liveDrawerUrl2 = liveDrawerUrl3;
        }
        this.LIZJ = liveDrawerUrl2;
        if (z) {
            LIZ();
        }
    }
}
