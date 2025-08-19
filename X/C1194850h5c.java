package X;

import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.search.visualsearch.network.api.VisualSearchApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0h5c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1194850h5c {
    public static Task LIZ(C1194840h5b request) throws JSONException {
        String strOptString;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strLJJJJIZL;
        String string;
        Intrinsics.checkNotNullParameter(request, "request");
        int i = C176500fI.LIZ;
        String strLJJJI = request.LJJJI();
        if (Intrinsics.areEqual(request.LJIILIIL(), "multi_query") && (strLJJJJIZL = request.LJJJJIZL()) != null) {
            try {
                JSONObject jSONObject = new JSONObject(strLJJJJIZL);
                Object objOpt = jSONObject.opt("bbox");
                if (objOpt != null && (string = objOpt.toString()) != null) {
                    strLJJJI = C1195720h71.LIZLLL((C1195710h70) C898070Z4w.LIZ.fromJson(string, C1195710h70.class));
                }
                strOptString = jSONObject.optString("target_channel");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.n.rep3.vis17", "lomixd", "java/lang/Exception", ProfileManager.VERSION);
                SearchTool.LIZLLL(e);
                SearchTool.LJIIL("SearchCommonCustomCrash", e);
                strOptString = null;
            }
        } else {
            strOptString = null;
        }
        Object value = VisualSearchApi.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        VisualSearchApi.RealApi realApi = (VisualSearchApi.RealApi) value;
        TypedOutput typedOutputLJJJJI = request.LJJJJI();
        C1183910gny c1183910gny = request.LJ;
        KProperty<?>[] kPropertyArr = C1194840h5b.LJJIZ;
        String str = (String) c1183910gny.getValue(request, kPropertyArr[1]);
        Integer numLJJJIL = request.LJJJIL();
        String strLJIIJJI = request.LJIIJJI();
        String strLJIILIIL = request.LJIILIIL();
        String strLJFF = request.LJFF();
        int iLJJIL = request.LJJIL();
        String str2 = (String) request.LJII.getValue(request, kPropertyArr[4]);
        String strLJIIJ = request.LJIIJ();
        int iIntValue = ((Number) request.LJIIIIZZ.getValue(request, kPropertyArr[5])).intValue();
        String str3 = (String) request.LJIIIZ.getValue(request, kPropertyArr[6]);
        String strLJJJJIZL2 = request.LJJJJIZL();
        String strLJJJ = request.LJJJ();
        Integer num = (Integer) request.LJIIL.getValue(request, kPropertyArr[9]);
        String strLJJJJ = request.LJJJJ();
        String str4 = (String) request.LJIILL.getValue(request, kPropertyArr[12]);
        String str5 = (String) request.LJIJI.getValue(request, kPropertyArr[16]);
        String str6 = (String) request.LJIJ.getValue(request, kPropertyArr[15]);
        String str7 = (String) request.LJIJJ.getValue(request, kPropertyArr[17]);
        String str8 = (String) request.LJIILLIIL.getValue(request, kPropertyArr[13]);
        String str9 = (String) request.LJIIZILJ.getValue(request, kPropertyArr[14]);
        String str10 = (String) request.LJIJJLI.getValue(request, kPropertyArr[18]);
        String str11 = (String) request.LJIL.getValue(request, kPropertyArr[19]);
        Integer num2 = (Integer) request.LJJ.getValue(request, kPropertyArr[20]);
        String str12 = (String) request.LJJI.getValue(request, kPropertyArr[21]);
        String str13 = (String) request.LJJIFFI.getValue(request, kPropertyArr[22]);
        String strLJIIIZ = request.LJIIIZ();
        String str14 = (String) request.LJJIII.getValue(request, kPropertyArr[24]);
        String str15 = (String) request.LJJII.getValue(request, kPropertyArr[23]);
        Integer num3 = (Integer) request.LJJIIJ.getValue(request, kPropertyArr[25]);
        Integer num4 = (Integer) request.LJJIIJZLJL.getValue(request, kPropertyArr[26]);
        Integer num5 = (Integer) request.LJJIIZ.getValue(request, kPropertyArr[27]);
        String str16 = (String) request.LJJIIZI.getValue(request, kPropertyArr[28]);
        Integer num6 = (Integer) request.LJJIJ.getValue(request, kPropertyArr[29]);
        Integer num7 = (Integer) request.LJJIJIIJI.getValue(request, kPropertyArr[30]);
        Integer num8 = (Integer) request.LJJIJIIJIL.getValue(request, kPropertyArr[31]);
        Integer num9 = (Integer) request.LJJIJIL.getValue(request, kPropertyArr[32]);
        Integer num10 = (Integer) request.LJJIJL.getValue(request, kPropertyArr[33]);
        Integer num11 = (Integer) request.LJJIJLIJ.getValue(request, kPropertyArr[34]);
        String str17 = (String) request.LJJIL.getValue(request, kPropertyArr[35]);
        String str18 = (String) request.LJIILJJIL.getValue(request, kPropertyArr[11]);
        if (NewHubbleHomePageSearchPlan.LIZ()) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("new_search_framework_page", "vertical_result_page");
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        return realApi.loadMixData(typedOutputLJJJJI, str, strLJJJI, numLJJJIL, strLJIIJJI, strLJIILIIL, strLJFF, iLJJIL, i, str2, strLJIIJ, strOptString, iIntValue, str3, strLJJJJIZL2, strLJJJ, num, strLJJJJ, str4, str5, str6, str7, str8, str9, str10, str11, num2, str12, str13, strLJIIIZ, str14, str15, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, num3, num4, num5, str16, num6, num7, num8, num9, num10, num11, str17, str18);
    }
}
