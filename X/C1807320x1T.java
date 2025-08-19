package X;

import android.os.Bundle;
import com.byted.mgl.merge.service.api.share.BdpShareCallback;
import com.ss.android.ugc.aweme.minigame_api.merge.model.event.VideoPublishResponseExtra;
import com.tt.miniapphost.process.callback.IpcCallback;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x1T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1807320x1T extends IpcCallback {
    public final /* synthetic */ BdpShareCallback LIZ;

    @Override // com.tt.miniapphost.process.callback.IpcCallback
    public final void onIpcConnectError() {
        BdpShareCallback bdpShareCallback = this.LIZ;
        if (bdpShareCallback != null) {
            bdpShareCallback.onFail("ipc fail", null);
        }
    }

    public C1807320x1T(BdpShareCallback bdpShareCallback) {
        this.LIZ = bdpShareCallback;
    }

    @Override // com.tt.miniapphost.process.callback.IpcCallback
    public final void onIpcCallback(Bundle bundle) {
        BdpShareCallback bdpShareCallback = this.LIZ;
        if (bdpShareCallback != null) {
            if (bundle == null) {
                bdpShareCallback.onFail(null, null);
                return;
            }
            if (bundle.getBoolean("proxy_publish_response_result")) {
                Serializable serializable = bundle.getSerializable("extra_publish_response_data");
                Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.minigame_api.merge.model.event.VideoPublishResponseExtra");
                VideoPublishResponseExtra videoPublishResponseExtra = (VideoPublishResponseExtra) serializable;
                this.LIZ.onPublishResponseFinish(videoPublishResponseExtra.isSuccess(), videoPublishResponseExtra.getErrorMsg(), videoPublishResponseExtra.isPrivateShare(), videoPublishResponseExtra.getGroupId(), videoPublishResponseExtra.isFastShoot(), bundle.getString("extra_data"));
                return;
            }
            if (bundle.getBoolean("proxy_result")) {
                this.LIZ.onSuccess(bundle.getString("extra_data"), null);
            } else if (bundle.getInt("proxy_type") == 23) {
                this.LIZ.onFail(null, null);
            } else {
                this.LIZ.onCancel(null);
            }
        }
    }
}
