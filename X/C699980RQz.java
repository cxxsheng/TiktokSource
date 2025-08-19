package X;

import com.bytedance.ies.abmock.SettingsManager;

/* renamed from: X.0RQz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public class C699980RQz extends C705430Rf0 {
    @Override // X.C705430Rf0, com.ss.android.ugc.asve.context.IASCameraContext
    public final boolean LIZLLL() {
        return true;
    }

    @Override // X.C705430Rf0, com.ss.android.ugc.asve.context.IASCameraContext
    public final int LJFF() {
        return SettingsManager.getInstance().getIntValue("start_preview_retry_count", 10);
    }

    @Override // X.C705430Rf0, com.ss.android.ugc.asve.context.IASCameraContext
    public final int LJII() {
        return SettingsManager.getInstance().getIntValue("open_camera_retry_count", 50);
    }
}
