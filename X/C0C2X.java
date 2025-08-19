package X;

import com.bytedance.android.live.liveinteract.videotalk.dialog.InteractBeautyPreviewDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C2X, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C2X {
    @JvmStatic
    public static InteractBeautyPreviewDialog LIZ(C0C77 c0c77, String eventPage) {
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        InteractBeautyPreviewDialog interactBeautyPreviewDialog = new InteractBeautyPreviewDialog();
        interactBeautyPreviewDialog.eventPage = eventPage;
        interactBeautyPreviewDialog.mCallback = c0c77;
        return interactBeautyPreviewDialog;
    }
}
