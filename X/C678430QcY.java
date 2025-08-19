package X;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.io.Serializable;
import kotlin.jvm.internal.ALambdaS86S0110000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QcY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C678430QcY extends AbstractC678440QcZ implements InterfaceC678460Qcb {
    public final Activity c;
    public final ShortVideoContext d;
    public String e;

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final String getActionTag() {
        return "POIAlbumCameraFlowConfig";
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final FlowPage getFlowPage() {
        return FlowPage.CAMERA;
    }

    @Override // X.InterfaceC678460Qcb
    public final void setVideoPath(String str) {
        this.e = str;
    }

    public C678430QcY(FragmentActivity activity, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.c = activity;
        this.d = shortVideoContext;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final boolean processFlow(Serializable serializable, IFlowResultCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        String str = this.e;
        if (StringExtKt.isNotNullOrEmpty(str)) {
            Bundle bundle = new Bundle();
            bundle.putInt("extra_request_code", RequestToken.IMAGE_GROUP_ADD_MEDIAS.getUniqueCode());
            bundle.putString("album_camera_media_path", str);
            bundle.putInt("album_camera_media_type", InfiniResourceMode.VIDEO.ordinal());
            C765560Ttn.LIZIZ(this.c, bundle, null, 12);
            CreativeMonitorExperiment.LJII("acc_creation_finish", new ALambdaS86S0110000_16(this, true, 17));
            this.e = null;
        } else if (this.a.length() > 0) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("extra_request_code", RequestToken.IMAGE_GROUP_ADD_MEDIAS.getUniqueCode());
            bundle2.putString("album_camera_media_path", this.a);
            bundle2.putInt("album_camera_media_type", InfiniResourceMode.IMAGE.ordinal());
            C765560Ttn.LIZIZ(this.c, bundle2, null, 12);
            CreativeMonitorExperiment.LJII("acc_creation_finish", new ALambdaS86S0110000_16(this, true, 17));
            this.a = "";
        } else {
            CreativeMonitorExperiment.LJII("acc_creation_finish", new ALambdaS86S0110000_16(this, false, 17));
        }
        this.b = "";
        return true;
    }
}
