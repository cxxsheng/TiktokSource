package X;

import android.app.Activity;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.cube.api.model.PublishEventKt;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.162s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207531162s {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ(Map map) {
        if (!PublishEventKt.getBoolean(map, "collect_guide_new", false) || !(!TiktokSkinHelper.isNightMode())) {
            return false;
        }
        return true;
    }

    public static List LIZ(DitoViewModel viewModel) {
        Aweme awemeLIZ;
        C207526162n c207526162n;
        Aweme awemeLIZ2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = DitoExtUtilsKt.LJFF(viewModel).iterator();
        while (it.hasNext()) {
            BaseDitoModel baseDitoModel = (BaseDitoModel) it.next();
            if (baseDitoModel instanceof C929003dN) {
                C207527162o c207527162o = (C207527162o) baseDitoModel.LIZJ();
                if (c207527162o != null && (awemeLIZ = c207527162o.LIZ()) != null) {
                    arrayList.add(awemeLIZ);
                }
            } else if ((baseDitoModel instanceof C943803fl) && (c207526162n = (C207526162n) baseDitoModel.LIZJ()) != null && (awemeLIZ2 = c207526162n.LIZ()) != null) {
                arrayList.add(awemeLIZ2);
            }
        }
        return arrayList;
    }

    public static void LIZIZ(Aweme aweme, BaseDitoView ditoView, PoiBundle poiBundle) {
        Object obj;
        DitoNode ditoNode;
        Map<String, Object> btmParams;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(ditoView, "ditoView");
        BaseDitoModel model = ditoView.getModel();
        if (model == null) {
            return;
        }
        DitoViewModel ditoViewModel = ditoView.getDitoViewModel();
        C166Q.LIZJ(ditoViewModel.e, model);
        Bundle bundle = new Bundle();
        bundle.putString("id", aweme.getAid());
        bundle.putString("refer", "life_personal_favourite_page");
        bundle.putString("enter_method", "click_like_video");
        bundle.putString("video_from", "poi_page");
        bundle.putInt("profile_enterprise_type", aweme.getEnterpriseType());
        bundle.putInt("page_type", 10);
        if (poiBundle != null) {
            String str = poiBundle.from;
            if (str != null) {
                bundle.putString("previous_page", str);
            }
            String str2 = poiBundle.awemeid;
            if (str2 != null) {
                bundle.putString("related_gid", str2);
            }
        }
        bundle.putString("life_enter_method", "click_like_video_label");
        bundle.putString("previous_enter_from", C163C.LJ(ditoViewModel));
        bundle.putString("previous_enter_method", C163C.LJFF(ditoViewModel));
        JSONObject jSONObject = new JSONObject();
        C163C.LIZ(jSONObject, ditoViewModel);
        bundle.putString("life_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        String str3 = ditoViewModel.y.get("life_track_params");
        if (str3 != null) {
            bundle.putString("life_track_params", str3);
        }
        Activity activityLIZ = C2320308wI.LIZ(ditoView);
        BaseDitoModel model2 = ditoView.getModel();
        if (model2 == null || (ditoNode = model2.LIZIZ.LIZ) == null || (btmParams = ditoNode.getBtmParams()) == null || (obj = btmParams.get("btm")) == null) {
            obj = "";
        }
        AnonymousClass1662.LIZ(activityLIZ, bundle, null, C1008860cFd.LIZLLL(ditoView, obj.toString(), null, null, false, false, 60));
    }
}
