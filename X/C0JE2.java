package X;

import Y.ARunnableS36S0201000_11;
import com.byted.mgl.merge.service.api.privacy.permission.PermitResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.minigame.merge.appbase.media.BdpChooseImageCallback;
import com.bytedance.minigame.merge.appbase.media.BdpMediaEntity;
import com.tt.miniapphost.AppBrandLogger;
import java.util.List;
import org.json.JSONException;

/* renamed from: X.0JE2, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JE2 implements BdpChooseImageCallback {
    public final /* synthetic */ int LIZ;
    public final /* synthetic */ C492720JDv LIZIZ;

    @Override // com.bytedance.minigame.merge.appbase.media.BdpChooseImageCallback
    public final /* synthetic */ void onGranted() {
        BdpChooseImageCallback.CC.$default$onGranted(this);
    }

    @Override // com.bytedance.minigame.merge.appbase.media.BdpChooseImageCallback
    public final /* synthetic */ void onGranted(AppPermissionResult appPermissionResult) {
        BdpChooseImageCallback.CC.$default$onGranted(this, appPermissionResult);
    }

    @Override // com.bytedance.minigame.merge.appbase.media.BdpChooseImageCallback
    public final void onCancel() throws JSONException {
        BdpLogger.e("tmg_ReportWebViewJsBridge", "onCancel");
        this.LIZIZ.LIZ(false, "chooseImage:fail cancel", this.LIZ, 10502, null);
    }

    @Override // com.bytedance.minigame.merge.appbase.media.BdpChooseImageCallback
    public final void onDenied(AppPermissionResult appPermissionResult) throws JSONException {
        this.LIZIZ.LIZ(false, "chooseImage:fail auth deny", this.LIZ, 10200, null);
    }

    @Override // com.bytedance.minigame.merge.appbase.media.BdpChooseImageCallback
    public final void onFail(String str) throws JSONException {
        BdpLogger.e("tmg_ReportWebViewJsBridge", "onFail", str);
        this.LIZIZ.LIZ(false, "chooseImage:internal error", this.LIZ, 10401, null);
    }

    @Override // com.bytedance.minigame.merge.appbase.media.BdpChooseImageCallback
    public final void onDenied(List<PermitResult> list) throws JSONException {
        if (list.isEmpty()) {
            this.LIZIZ.LIZ(false, "chooseImage:internal auth error", this.LIZ, 10401, null);
        } else {
            this.LIZIZ.LIZ(false, "chooseImage:fail auth deny", this.LIZ, 10200, null);
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.media.BdpChooseImageCallback
    public final void onSuccess(List<BdpMediaEntity> list) throws JSONException {
        AppBrandLogger.i("tmg_ReportWebViewJsBridge", "onSuccess");
        if (list != null && list.size() > 0) {
            BdpPool.execute(BdpTask.TaskType.IO, new ARunnableS36S0201000_11(this, list, this.LIZ, 2));
        } else {
            this.LIZIZ.LIZ(false, "chooseImage:fail cancel", this.LIZ, 10502, null);
        }
    }

    public C0JE2(C492720JDv c492720JDv, int i) {
        this.LIZIZ = c492720JDv;
        this.LIZ = i;
    }
}
