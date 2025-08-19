package X;

import android.content.ContentResolver;
import android.content.Context;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ug.sdk.luckycat.container.jsb.xbridge.calendar.model.CalendarErrorCode;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.18KP, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18KP implements InterfaceC1550930qLw {
    public final /* synthetic */ C18KE LIZ;
    public final /* synthetic */ C18KF LIZIZ;
    public final /* synthetic */ C18KG LIZJ;
    public final /* synthetic */ ContentResolver LIZLLL;
    public final /* synthetic */ Context LJ;

    @Override // X.InterfaceC1550930qLw
    public final void onGranted() {
        RunnableC436420GxB.LIZ(new Runnable() { // from class: X.18KQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                C18KP c18kp = this.a;
                C18KE c18ke = c18kp.LIZ;
                C18KF c18kf = c18kp.LIZIZ;
                C18KG c18kg = c18kp.LIZJ;
                ContentResolver contentResolver = c18kp.LIZLLL;
                Context context = c18kp.LJ;
                c18ke.getClass();
                C18KE.LJ(c18kf, c18kg, contentResolver, context);
            }
        });
    }

    @Override // X.InterfaceC1550930qLw
    public final void onDenied(String str) {
        this.LIZJ.onFailure(CalendarErrorCode.UnauthorizedAccess.getValue(), "no permissions");
    }

    public C18KP(C18KE c18ke, C18KF c18kf, C18KL c18kl, XBridgePlatformType xBridgePlatformType, ContentResolver contentResolver, Context context) {
        this.LIZ = c18ke;
        this.LIZIZ = c18kf;
        this.LIZJ = c18kl;
        this.LIZLLL = contentResolver;
        this.LJ = context;
    }
}
