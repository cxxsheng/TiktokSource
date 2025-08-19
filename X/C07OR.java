package X;

import android.widget.TextView;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07OR, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07OR {
    public static final void LIZIZ(TextView textView, boolean z) {
        textView.getPaint().setFakeBoldText(z);
        textView.invalidate();
    }

    public static final String LIZ(VSCameraInfo vSCameraInfo, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(vSCameraInfo, "<this>");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return C1704906fE.LJI().LJIJ(vSCameraInfo.cameraId, DataCenterExtensionsKt.LJ(dataCenter));
    }
}
