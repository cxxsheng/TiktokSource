package X;

import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.13Do, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20016913Do {
    public static final C20016913Do LIZ = new C20016913Do();
    public static boolean LIZIZ;

    public static AdLynxContainerModel LIZ(List list) {
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((AdLynxContainerModel) next).getLynxType() == 14) {
                obj = next;
                break;
            }
        }
        return (AdLynxContainerModel) obj;
    }

    public static void LIZIZ(Aweme aweme) {
        List<AdLynxContainerModel> adLynxContainerModel;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        List<AdLynxContainerModel> adLynxContainerModel2 = null;
        if (awemeRawAdLIZIZ != null) {
            adLynxContainerModel = awemeRawAdLIZIZ.getAdLynxContainerModel();
        } else {
            adLynxContainerModel = null;
        }
        AdLynxContainerModel adLynxContainerModelLIZ = LIZ(adLynxContainerModel);
        if (adLynxContainerModelLIZ != null && adLynxContainerModelLIZ.getQuickSlide()) {
            return;
        }
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ2 != null) {
            adLynxContainerModel2 = awemeRawAdLIZIZ2.getAdLynxContainerModel();
        }
        AdLynxContainerModel adLynxContainerModelLIZ2 = C1567550qmk.LIZ(adLynxContainerModel2);
        if (adLynxContainerModelLIZ2 == null) {
            return;
        }
        adLynxContainerModelLIZ2.setFastSlideBind(false);
    }

    public static void LIZJ(String str, String str2, Map map) {
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("status", str), TuplesKt.to("message", str2));
        if (map != null) {
            mapHashMapOf.putAll(map);
        }
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Map("ad_quick_slide_style_trace", mapHashMapOf);
        }
    }
}
