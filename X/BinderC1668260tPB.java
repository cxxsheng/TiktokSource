package X;

import android.os.Binder;
import com.ss.android.ugc.aweme.pinch.bgplay.service.PinchBgPlayService;
import com.ss.android.ugc.aweme.pinch.bgplay.service.notification.MediaSessionController;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tPB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class BinderC1668260tPB extends Binder {
    public final /* synthetic */ PinchBgPlayService a;

    public BinderC1668260tPB(PinchBgPlayService pinchBgPlayService) {
        this.a = pinchBgPlayService;
    }

    public final void LIZIZ(boolean z) {
        C2201491AzA c2201491AzA = this.a.c;
        if (c2201491AzA != null && c2201491AzA.LIZ.e) {
            c2201491AzA.LIZLLL.LJII = z;
            c2201491AzA.LIZIZ();
        }
    }

    public final void LIZ(InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        C2201491AzA c2201491AzA = this.a.c;
        if (c2201491AzA != null) {
            c2201491AzA.LJII = feedContext;
        }
        MediaSessionController mediaSessionController = this.a.d;
        if (mediaSessionController != null) {
            mediaSessionController.LJI = feedContext;
        }
        this.a.LIZIZ(feedContext.feedDataContext().getCurrentItem());
    }
}
