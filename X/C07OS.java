package X;

import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.ITabView;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.07OS, reason: invalid class name */
/* loaded from: classes34.dex */
public interface C07OS {
    Function0<Unit> LJIIIZ();

    void LLIZ(VSCameraInfo vSCameraInfo, int i);

    DataCenter getDataCenter();

    ITabView.Scene getScene();
}
