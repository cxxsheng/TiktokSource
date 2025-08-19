package X;

import android.content.ContentResolver;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ug.sdk.luckycat.container.jsb.xbridge.calendar.model.CalendarErrorCode;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.18KY, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18KY implements InterfaceC1550930qLw {
    public final /* synthetic */ C18KT LIZ;
    public final /* synthetic */ C21307718Ka LIZIZ;
    public final /* synthetic */ InterfaceC21308118Ke LIZJ;
    public final /* synthetic */ ContentResolver LIZLLL;

    @Override // X.InterfaceC1550930qLw
    public final void onGranted() {
        RunnableC436420GxB.LIZ(new Runnable() { // from class: X.18Kb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                C18KY c18ky = this.a;
                C18KT c18kt = c18ky.LIZ;
                C21307718Ka c21307718Ka = c18ky.LIZIZ;
                InterfaceC21308118Ke interfaceC21308118Ke = c18ky.LIZJ;
                ContentResolver contentResolver = c18ky.LIZLLL;
                c18kt.getClass();
                C18KT.LJFF(c21307718Ka, interfaceC21308118Ke, contentResolver);
            }
        });
    }

    @Override // X.InterfaceC1550930qLw
    public final void onDenied(String str) {
        this.LIZJ.onFailure(CalendarErrorCode.UnauthorizedAccess.getValue(), "no permissions");
    }

    public C18KY(C18KT c18kt, C21307718Ka c21307718Ka, C18KU c18ku, XBridgePlatformType xBridgePlatformType, ContentResolver contentResolver) {
        this.LIZ = c18kt;
        this.LIZIZ = c21307718Ka;
        this.LIZJ = c18ku;
        this.LIZLLL = contentResolver;
    }
}
