package X;

import android.app.Activity;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.minigame.merge.miniapp.feedback.FeedbackLogHandler;
import com.minigame.merge.miniapp.feedback.FeedbackUploadHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import org.json.JSONException;

/* renamed from: X.0JFu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class RunnableC493230JFu implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Activity a;
    public final /* synthetic */ FeedbackUploadHandler b;

    @Override // java.lang.Runnable
    public final void run() {
        BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
        builder.setParams(null);
        builder.setTitle("");
        builder.setContent(this.a.getString(R.string.__res_0x7f115984));
        builder.showCancel(false);
        builder.setCancelText(this.a.getString(R.string.__res_0x7f115a1c));
        builder.setCancelColor("");
        builder.setConfirmText(this.a.getString(R.string.__res_0x7f115982));
        builder.setConfirmColor("");
        ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).showModal(this.a, builder.build(), new BdpShowModalCallback() { // from class: X.0JFv
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public final /* synthetic */ void onConfirmClickWithContent(String str) {
                BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str);
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public final /* synthetic */ void onShow() {
                BdpShowModalCallback.CC.$default$onShow(this);
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public final void onCancelClick() throws JSONException {
                LIZ(false);
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public final void onConfirmClick() throws JSONException {
                LIZ(true);
            }

            public final void LIZ(boolean z) throws JSONException {
                SchemaInfo schemeInfo = this.LIZ.b.getAppContext().getAppInfo().getSchemeInfo();
                if (schemeInfo != null && schemeInfo.isLocalTest()) {
                    ((FeedbackLogHandler) this.LIZ.b.getAppContext().getService(FeedbackLogHandler.class)).setFeedbackSwitchOn(this.LIZ.b.getAppContext().getApplicationContext(), false);
                }
                ((BasicUiService) this.LIZ.b.getAppContext().getService(BasicUiService.class)).hideToast();
                if (z) {
                    this.LIZ.b.startUpload();
                    return;
                }
                FeedbackUploadHandler feedbackUploadHandler = this.LIZ.b;
                feedbackUploadHandler.getClass();
                feedbackUploadHandler.LIZ(new File(FeedbackUploadHandler.PATH));
            }
        });
    }

    public RunnableC493230JFu(FeedbackUploadHandler feedbackUploadHandler, Activity activity) {
        this.b = feedbackUploadHandler;
        this.a = activity;
    }
}
