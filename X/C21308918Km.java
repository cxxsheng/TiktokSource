package X;

import android.content.ContentResolver;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ug.sdk.luckycat.container.jsb.xbridge.calendar.model.CalendarErrorCode;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.18Km, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21308918Km implements InterfaceC1550930qLw {
    public final /* synthetic */ C21308818Kl LIZ;
    public final /* synthetic */ C21309118Ko LIZIZ;
    public final /* synthetic */ InterfaceC21309418Kr LIZJ;
    public final /* synthetic */ ContentResolver LIZLLL;

    @Override // X.InterfaceC1550930qLw
    public final void onGranted() {
        RunnableC436420GxB.LIZ(new Runnable() { // from class: X.18Kp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                C21308918Km c21308918Km = this.a;
                c21308918Km.LIZ.LJ(c21308918Km.LIZIZ, c21308918Km.LIZJ, c21308918Km.LIZLLL);
            }
        });
    }

    @Override // X.InterfaceC1550930qLw
    public final void onDenied(String str) {
        this.LIZJ.onFailure(CalendarErrorCode.UnauthorizedAccess.getValue(), "no permissions");
    }

    public C21308918Km(C21308818Kl c21308818Kl, C21309118Ko c21309118Ko, C21309018Kn c21309018Kn, XBridgePlatformType xBridgePlatformType, ContentResolver contentResolver) {
        this.LIZ = c21308818Kl;
        this.LIZIZ = c21309118Ko;
        this.LIZJ = c21309018Kn;
        this.LIZLLL = contentResolver;
    }
}
