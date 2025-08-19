package X;

import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordNewActivity;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0hpJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1223180hpJ {
    public static final /* synthetic */ C1223180hpJ LIZ = new C1223180hpJ();

    public final void LIZ(VideoRecordNewActivity activity) {
        JSONObject jSONObjectLJJJJJ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
        Intrinsics.checkNotNullExpressionValue(iPoiServiceLLJJJJLIIL, "getService(...)");
        Intent intent = activity.getIntent();
        if (intent != null && (jSONObjectLJJJJJ = iPoiServiceLLJJJJLIIL.LJJJJJ(intent)) != null) {
            BcmParams bcmParams = new BcmParams();
            try {
                bcmParams.put("life_alliance_task_id", jSONObjectLJJJJJ.optString("life_task_id"));
                bcmParams.put("life_alliance_task_order_id", jSONObjectLJJJJJ.optString("life_task_order_id"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ada1.singlecreation.del.IRecordPageAbilityDelegate$Companion", "alifbcp", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            BcmSDK bcmSDK = BcmSDK.LIZIZ;
            PageFinder pageFinderVia = PageFinder.via(this);
            bcmSDK.getClass();
            BcmSDK.LIZIZ(pageFinderVia, bcmParams, false);
            iPoiServiceLLJJJJLIIL.LLFF(jSONObjectLJJJJJ);
        }
    }
}
