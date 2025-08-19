package X;

import android.graphics.Bitmap;
import com.bytedance.android.live.liveinteract.model.LinkScreenCastType;

/* renamed from: X.0C3L, reason: invalid class name */
/* loaded from: classes52.dex */
public interface C0C3L {
    void Mc(C1394005Qx c1394005Qx);

    C0POG N4();

    void W6(boolean z);

    void b3(LinkScreenCastType linkScreenCastType, String str, String str2, boolean z);

    C639220OvV h5();

    boolean isLinkCasting();

    boolean isSupportLinkCastMiniApp();

    void logMiniAppShareIconClick(String str, String str2, boolean z);

    void logMiniAppShareIconShow(String str, String str2, boolean z);

    boolean o8();

    void onProgramFrameErr();

    void onProgramHide();

    void onProgramShow();

    void onProgramStop();

    void p5(LinkScreenCastType linkScreenCastType, String str, int i, int i2, Bitmap bitmap, String str2, String str3);
}
