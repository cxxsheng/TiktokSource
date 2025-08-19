package X;

import android.graphics.Point;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IMonitorDepend;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.service.AdComponentMonitorLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemePlayFunModel;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18kj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21415818kj implements InterfaceC19913312oy {
    public static final C21415818kj LIZ = new C21415818kj();

    @Override // X.InterfaceC19913312oy
    public final void LIZ(List<? extends Aweme> list) {
        String creativeIdStr;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                Aweme aweme = (Aweme) obj;
                C193J.LIZIZ.getClass();
                if (aweme != null && aweme.isAd()) {
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                    Intrinsics.checkNotNull(awemeRawAdLIZIZ);
                    if (awemeRawAdLIZIZ.getPlayFunModel() != null) {
                        arrayList.add(obj);
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Aweme aweme2 = (Aweme) it.next();
                C21415718ki c21415718ki = new C21415718ki("playfun", "data_received", -1);
                c21415718ki.LIZLLL = aweme2.getAid();
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2);
                String logExtra = null;
                if (awemeRawAdLIZIZ2 != null) {
                    creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr();
                } else {
                    creativeIdStr = null;
                }
                c21415718ki.LJ = creativeIdStr;
                AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme2);
                if (awemeRawAdLIZIZ3 != null) {
                    logExtra = awemeRawAdLIZIZ3.getLogExtra();
                }
                c21415718ki.LJFF = logExtra;
                AdComponentMonitorLogService.LJ().LIZIZ(c21415718ki);
            }
        }
    }

    public static void LIZIZ(final Aweme aweme, final String str, final boolean z) {
        final AwemeRawAd awemeRawAdLIZIZ;
        final AwemePlayFunModel playFunModel;
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (playFunModel = awemeRawAdLIZIZ.getPlayFunModel()) == null) {
            return;
        }
        Task.call(new Callable() { // from class: X.0pNs
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                int i;
                List<String> urlList;
                try {
                    if (z) {
                        i = 0;
                    } else {
                        i = 1;
                    }
                    JSONObject jSONObject = new JSONObject();
                    UrlModel imageInfo = playFunModel.getImageInfo();
                    if (imageInfo != null && (urlList = imageInfo.getUrlList()) != null && !urlList.isEmpty()) {
                        jSONObject.put("material_url", urlList.get(0));
                    }
                    jSONObject.put("creative_id", awemeRawAdLIZIZ.getCreativeId());
                    jSONObject.put("log_extra", awemeRawAdLIZIZ.getLogExtra());
                    jSONObject.put("aweme_id", aweme.getAid());
                    IMonitorDepend iMonitorDepend = C1544500qBZ.LIZJ;
                    if (iMonitorDepend == null) {
                        return null;
                    }
                    iMonitorDepend.monitorStatusRate(str, i, jSONObject);
                    return Unit.INSTANCE;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.playfun.log.AdPlayFunMonitorLog$monitorStatusRate$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    return Unit.INSTANCE;
                }
            }
        }, C1295400jhn.LIZIZ.LIZ());
    }

    public static void LIZJ(Aweme aweme, String str, boolean z) {
        AwemeRawAd awemeRawAdLIZIZ;
        int i;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            if (z) {
                i = 0;
            } else {
                i = 1;
            }
            C21415718ki c21415718ki = new C21415718ki("playfun", "preload_result", i);
            c21415718ki.LIZLLL = aweme.getAid();
            c21415718ki.LJ = awemeRawAdLIZIZ.getCreativeIdStr();
            c21415718ki.LJFF = awemeRawAdLIZIZ.getLogExtra();
            c21415718ki.LJI = str;
            AdComponentMonitorLogService.LJ().LIZIZ(c21415718ki);
            LIZIZ(aweme, "aweme_ad_play_fun_preload_error_rate", z);
        }
    }

    public static void LIZLLL(Aweme aweme, boolean z, String state, Point point, Point point2) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(state, "state");
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            int i = !z ? 1 : 0;
            HashMap<String, String> map = new HashMap<>();
            map.put("state", state);
            if (point != null) {
                map.put("egg_coordinate_x", String.valueOf(point.x));
                map.put("egg_coordinate_y", String.valueOf(point.y));
            }
            if (point2 != null) {
                map.put("text_coordinate_x", String.valueOf(point2.x));
                map.put("text_coordinate_y", String.valueOf(point2.y));
            }
            C21415718ki c21415718ki = new C21415718ki("playfun", "show_result", i);
            c21415718ki.LIZLLL = aweme.getAid();
            c21415718ki.LJ = awemeRawAdLIZIZ.getCreativeIdStr();
            c21415718ki.LJFF = awemeRawAdLIZIZ.getLogExtra();
            c21415718ki.LJIIIZ = map;
            AdComponentMonitorLogService.LJ().LIZIZ(c21415718ki);
            if (Intrinsics.areEqual(state, "display")) {
                LIZIZ(aweme, "aweme_ad_play_fun_show_error_rate", z);
            }
        }
    }
}
