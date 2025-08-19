package X;

import android.content.Context;
import android.provider.Settings;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HRt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2362101HRt {
    public static final /* synthetic */ int LJII = 0;
    public final Context LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public final WeakContainer<InterfaceC2362121HRv> LIZLLL = new WeakContainer<>();
    public C2362091HRs LJ;
    public final TransmitHandler LJFF;
    public final RunnableC2362111HRu LJI;

    public final boolean LIZ() {
        Context context = this.LIZ;
        if (context == null) {
            return false;
        }
        try {
            if (Settings.System.getInt(context.getContentResolver(), "accelerometer_rotation", 0) != 1) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.pl.ful5.scr34", "isSystemAutoRotateEnabled", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1HRu] */
    public C2362101HRt(Context context) {
        this.LIZ = context;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ScreenOrientationHelper_<init>_mainHandler");
        this.LJFF = transmitHandler;
        this.LJI = new Runnable() { // from class: X.1HRu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2362101HRt c2362101HRt = this.a;
                c2362101HRt.LIZJ = false;
                C2362091HRs c2362091HRs = c2362101HRt.LJ;
                if (c2362091HRs != null) {
                    Intrinsics.checkNotNull(c2362091HRs);
                    c2362091HRs.disable();
                    c2362101HRt.LIZIZ = false;
                }
            }
        };
    }
}
