package X;

import com.bytedance.android.livesdk.vscore_api.multicamera.IMultiCameraView;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;

/* renamed from: X.06pP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC1768006pP {
    void U6();

    void changeCameraStream(VSCameraInfo vSCameraInfo, boolean z);

    void changeCameraStreamWithAnim(VSCameraInfo vSCameraInfo, boolean z, boolean z2, boolean z3);

    void hideWidget(boolean z, boolean z2, IMultiCameraView.Source source);

    boolean isPortraitView();

    void reloadWidget(boolean z, boolean z2, IMultiCameraView.Source source);
}
