package X;

import Y.AObjectS189S0200000_17;
import Y.AObjectS308S0100000_17;
import Y.ARunnableS353S0100000_17;
import Y.ARunnableS44S1100000_17;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.service.CommonFeedService;
import com.ss.android.ugc.aweme.feed.service.ICommonFeedService;
import com.ss.android.ugc.aweme.shortvideo.edit.AiMusicUriFrameViewModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.cover.AICoverManager;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCheck;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.tools.clientai.ClientAiPredictResult;
import java.util.ArrayList;
import java.util.Map;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS193S1100000_17;
import t.TimonTransmit;

/* renamed from: X.0SHz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C723120SHz implements C097A {
    public final /* synthetic */ int LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ VEVideoPublishEditActivity LIZJ;

    @Override // X.C097A
    public final void LIZIZ(String str) {
    }

    @Override // X.C097A
    public final void LIZJ(C428700Gkj c428700Gkj) {
    }

    @Override // X.C097A
    public final void LIZ(C731250SfY c731250SfY) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = this.LIZJ;
        int i = this.LIZ;
        if (c731250SfY == null) {
            AiMusicUriFrameViewModel aiMusicUriFrameViewModel = vEVideoPublishEditActivity.f12407O;
            aiMusicUriFrameViewModel.getClass();
            C620802Nn.LIZ(new ALambdaS193S1100000_17(aiMusicUriFrameViewModel, "", 0));
        } else {
            vEVideoPublishEditActivity.getClass();
            String str = c731250SfY.LIZ;
            String str2 = c731250SfY.LIZIZ;
            if (str != null && vEVideoPublishEditActivity.r.getEditContextModel().getCreationId() != null) {
                PublishCheck.LJI(vEVideoPublishEditActivity.r.getEditContextModel().getCreationId(), str);
                PublishCheck.LIZJ(str, vEVideoPublishEditActivity.r.getEditContextModel().getCreationId(), i / 1000.0f, null);
                PublishCheck.LIZLLL = str;
            }
            if (TextUtils.isEmpty(str)) {
                AiMusicUriFrameViewModel aiMusicUriFrameViewModel2 = vEVideoPublishEditActivity.f12407O;
                aiMusicUriFrameViewModel2.getClass();
                C620802Nn.LIZ(new ALambdaS193S1100000_17(aiMusicUriFrameViewModel2, "", 0));
            }
            if (!TextUtils.isEmpty(str)) {
                vEVideoPublishEditActivity.r.getEditMusicModel().setUploadPath(str);
                AiMusicUriFrameViewModel aiMusicUriFrameViewModel3 = vEVideoPublishEditActivity.f12407O;
                aiMusicUriFrameViewModel3.getClass();
                C620802Nn.LIZ(new ALambdaS193S1100000_17(aiMusicUriFrameViewModel3, str, 0));
                if (C2268221DjV.LIZ().getCommerceService().checkNoCommerceData(vEVideoPublishEditActivity.r.getCommerceModel()) && vEVideoPublishEditActivity.r.microAppModel == null) {
                    TimonTransmit.android_app_Activity_runOnUiThread(vEVideoPublishEditActivity, new ARunnableS353S0100000_17(vEVideoPublishEditActivity, 6));
                }
                String creationId = vEVideoPublishEditActivity.r.getEditContextModel().getCreationId();
                if (TextUtils.isEmpty(creationId)) {
                    creationId = UUID.randomUUID().toString();
                }
                CommonFeedService.LIZ().LJFF(new ICommonFeedService.ItemSignature(creationId, ICommonFeedService.ItemTypeForAnchor.VIDEO), str, null);
                Map<String, String> map = C738390Sr4.LIZ;
                map.put("server_zip_uri", str);
                C16YV.LIZ(new C731210SfU(vEVideoPublishEditActivity), str, vEVideoPublishEditActivity.r.getEditContextModel().getCreationId());
                map.put(vEVideoPublishEditActivity.r.getEditContextModel().getCreationId(), str);
                TimonTransmit.android_app_Activity_runOnUiThread(vEVideoPublishEditActivity, new ARunnableS353S0100000_17(vEVideoPublishEditActivity, 7));
                TimonTransmit.android_app_Activity_runOnUiThread(vEVideoPublishEditActivity, new ARunnableS44S1100000_17(vEVideoPublishEditActivity, str, 0));
                if (!C410370FwG.LIZ(c731250SfY.LIZLLL) && !"lv_sync".equals(vEVideoPublishEditActivity.r.getEditReportModel().getShootWay()) && vEVideoPublishEditActivity.r.aigcStickerModel == null) {
                    ArrayList<String> arrayList = AICoverManager.LIZ;
                    AICoverManager.LIZIZ(c731250SfY.LIZLLL.size(), str, new AObjectS189S0200000_17(vEVideoPublishEditActivity, c731250SfY, 15));
                }
            } else if (!TextUtils.isEmpty(str2)) {
                vEVideoPublishEditActivity.r.mBachUploadPath = str2;
                C738390Sr4.LIZ.put("embedding_uri", str2);
                TimonTransmit.android_app_Activity_runOnUiThread(vEVideoPublishEditActivity, new ARunnableS353S0100000_17(vEVideoPublishEditActivity, 8));
                TimonTransmit.android_app_Activity_runOnUiThread(vEVideoPublishEditActivity, new ARunnableS44S1100000_17(vEVideoPublishEditActivity, str, 1));
                TimonTransmit.android_app_Activity_runOnUiThread(vEVideoPublishEditActivity, new ARunnableS44S1100000_17(vEVideoPublishEditActivity, str2, 2));
            }
        }
        final IEditPageEventsDelegate iEditPageEventsDelegateJy = this.LIZJ.N.Bg1().jy();
        if (this.LIZIZ != null && C703630Rc6.LIZ()) {
            C0TIU.LIZIZ("VEVideoPublishEditActivity", this.LIZIZ, this.LIZJ.r.getEditReportModel().getShootWay(), new Function2() { // from class: X.0Ror
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    C723120SHz c723120SHz = this.a;
                    IEditPageEventsDelegate iEditPageEventsDelegate = iEditPageEventsDelegateJy;
                    ClientAiPredictResult clientAiPredictResult = (ClientAiPredictResult) obj2;
                    c723120SHz.getClass();
                    if (((Boolean) obj).booleanValue()) {
                        c723120SHz.LIZJ.P.al1();
                        CreativeMonitorExperiment.LJII("tool_performance_edit_page_preload_music_list", new AObjectS308S0100000_17(c723120SHz, 1));
                    }
                    if (clientAiPredictResult != null) {
                        iEditPageEventsDelegate.LJ().Ha(clientAiPredictResult);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public C723120SHz(VEVideoPublishEditActivity vEVideoPublishEditActivity, int i, String str) {
        this.LIZJ = vEVideoPublishEditActivity;
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
