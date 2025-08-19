package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jgv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C502780Jgv {
    public static final C502780Jgv LIZ = new C502780Jgv();
    public static final List<WeakReference<InterfaceC502750Jgs>> LIZIZ = new ArrayList();

    public final void onLogAdEvent(final String str, final String str2) {
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0Jgt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Unit unit;
                List<WeakReference<InterfaceC502750Jgs>> list = C502780Jgv.LIZIZ;
                String str3 = str;
                String str4 = str2;
                Iterator<WeakReference<InterfaceC502750Jgs>> it = list.iterator();
                while (it.hasNext()) {
                    try {
                        InterfaceC502750Jgs interfaceC502750Jgs = it.next().get();
                        if (interfaceC502750Jgs != null) {
                            interfaceC502750Jgs.onLogAdEvent(str3, str4);
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        Result.m1866constructorimpl(unit);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ut.adr.AdRouterEventMonitor$onLogAdEvent$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
        });
    }

    public final void onSendAdEvent(final String creativeId, final String label) {
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        Intrinsics.checkNotNullParameter(label, "label");
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0Jgu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Unit unit;
                List<WeakReference<InterfaceC502750Jgs>> list = C502780Jgv.LIZIZ;
                String str = creativeId;
                String str2 = label;
                Iterator<WeakReference<InterfaceC502750Jgs>> it = list.iterator();
                while (it.hasNext()) {
                    try {
                        InterfaceC502750Jgs interfaceC502750Jgs = it.next().get();
                        if (interfaceC502750Jgs != null) {
                            interfaceC502750Jgs.onSendAdEvent(str, str2);
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        Result.m1866constructorimpl(unit);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ut.adr.AdRouterEventMonitor$onSendAdEvent$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
        });
    }
}
