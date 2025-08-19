package X;

import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0hDc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1199810hDc {
    public static void LIZ() throws JSONException {
        C1199820hDd.LIZJ = NetworkStateManager.getInstance().getNetworkType();
        long j = C1199820hDd.LJIILJJIL;
        long j2 = C1199820hDd.LIZLLL;
        C1199820hDd.LJIILL = (int) (j - j2);
        long j3 = C1199820hDd.LJ;
        C1199820hDd.LJIILLIIL = (int) (j3 - j2);
        long j4 = C1199820hDd.LJIIJ;
        C1199820hDd.LJIIZILJ = (int) (j4 - j3);
        C1199820hDd.LJIJ = (int) (j - j4);
        long j5 = C1199820hDd.LJFF;
        C1199820hDd.LJIJI = (int) (j5 - j3);
        if (C1199820hDd.LIZ) {
            long j6 = C1199820hDd.LJIIIIZZ;
            C1199820hDd.LJIJJ = (int) (j6 - j5);
            long j7 = C1199820hDd.LJII;
            C1199820hDd.LJIJJLI = (int) (j7 - j5);
            C1199820hDd.LJIL = (int) (j6 - j7);
            C1199820hDd.LJJ = (int) (C1199820hDd.LJIIIZ - j6);
            C1199820hDd.LJJI = (int) (j4 - j7);
        } else {
            long j8 = C1199820hDd.LJI;
            C1199820hDd.LJIJJ = (int) (j8 - j5);
            long j9 = C1199820hDd.LJIIIZ;
            C1199820hDd.LJJ = (int) (j9 - j8);
            C1199820hDd.LJJI = (int) (j4 - j9);
        }
        long j10 = C1199820hDd.LJIIJJI;
        C1199820hDd.LJJIFFI = (int) (j10 - j4);
        long j11 = C1199820hDd.LJIIL;
        C1199820hDd.LJJII = (int) (j11 - j10);
        long j12 = C1199820hDd.LJIILIIL;
        C1199820hDd.LJJIII = (int) (j12 - j11);
        C1199820hDd.LJJIIJ = (int) (j - j12);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("itemCount", C1199820hDd.LIZIZ);
        jSONObject.put("network_type", C1199820hDd.LIZJ);
        jSONObject.put("photo_search_duration", C1199820hDd.LJIILL);
        jSONObject.put("prepare_photo_duration", C1199820hDd.LJIILLIIL);
        jSONObject.put("loading_duration", C1199820hDd.LJIIZILJ);
        jSONObject.put("search_anim_duration", C1199820hDd.LJIJ);
        jSONObject.put("build_request_cost", C1199820hDd.LJIJI);
        jSONObject.put("network_finish_cost", C1199820hDd.LJIJJ);
        jSONObject.put("data_parse_cost", C1199820hDd.LJJ);
        jSONObject.put("loading_end_cost", C1199820hDd.LJJI);
        jSONObject.put("loading_crop_gap_cost", C1199820hDd.LJJIFFI);
        jSONObject.put("crop_window_cost", C1199820hDd.LJJII);
        jSONObject.put("crop_result_gap_cost", C1199820hDd.LJJIII);
        jSONObject.put("result_show_cost", C1199820hDd.LJJIIJ);
        jSONObject.put("enter_from", C1199820hDd.LJJIIJZLJL);
        jSONObject.put("search_source", C1199820hDd.LJJIIZ);
        jSONObject.put("search_type", C1199820hDd.LJJIIZI);
        jSONObject.put("search_channel", C1199820hDd.LJJIJ);
        jSONObject.put("search_type_detail", C1199820hDd.LJJIJIIJI);
        if (C1199820hDd.LIZ) {
            jSONObject.put("get_chunk1_cost", C1199820hDd.LJIJJLI);
            jSONObject.put("chunk1_chunk2_gap_cost", C1199820hDd.LJIL);
        }
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("photo_search_interact_monitor", jSONObject, "com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchEventTracker", "com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchEventTracker", "sendLogPhotoSearchInteract", "()V", "0");
    }
}
