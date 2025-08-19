package X;

import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.jump.api.ReturnType;
import com.bytedance.squirtle.security.jump.arbiter.CheckUrlSafetyProxy;
import com.bytedance.squirtle.security.jump.arbiter.ReconfirmArbiter;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;

/* renamed from: X.0iBI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1236810iBI extends ReconfirmArbiter {
    public final TransmitHandler LIZIZ;

    @Override // com.bytedance.squirtle.security.jump.arbiter.ReconfirmArbiter, X.InterfaceC1236460iAj
    public final String name() {
        return "seclink";
    }

    public C1236810iBI() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SeclinkArbiter_<init>_handler");
        this.LIZIZ = transmitHandler;
    }

    public final void LJ(Context context, C1236380iAb c1236380iAb) {
        String str;
        int i;
        C1236200iAJ c1236200iAJ;
        if (!LIZLLL(context, c1236380iAb)) {
            c1236380iAb.LJJ = "repeat";
            C1236830iBK c1236830iBK = c1236380iAb.LJII;
            if (c1236830iBK == null || (str = c1236830iBK.LIZ) == null) {
                str = "";
            }
            ReturnType returnType = ReturnType.BLOCK;
            if (c1236830iBK != null) {
                i = c1236830iBK.LIZJ;
                c1236200iAJ = c1236830iBK.LIZLLL;
            } else {
                i = 0;
                c1236200iAJ = null;
            }
            c1236380iAb.LJII = new C1236830iBK(str, returnType, i, c1236200iAJ, 16);
            C1236620iAz.LIZIZ.LIZ(c1236380iAb, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0iBT, java.lang.Runnable] */
    @Override // com.bytedance.squirtle.security.jump.arbiter.ReconfirmArbiter, X.AbstractC1236570iAu, X.InterfaceC1236460iAj
    public final C1236830iBK LIZIZ(Context context, C1236200iAJ c1236200iAJ, C1236380iAb c1236380iAb) {
        Object objCreateFailure;
        boolean zLIZJ = this.LIZ.LIZJ();
        Uri uri = c1236380iAb.LJIILL;
        if (uri != null) {
            WeakReference weakReference = new WeakReference(context);
            TransmitHandler transmitHandler = this.LIZIZ;
            C1236820iBJ c1236820iBJ = new C1236820iBJ(this, c1236380iAb, weakReference, context, zLIZJ, c1236200iAJ);
            final CheckUrlSafetyProxy checkUrlSafetyProxy = new CheckUrlSafetyProxy(uri, c1236820iBJ, transmitHandler);
            c1236820iBJ.LIZLLL();
            try {
                try {
                    C1571470qt4.LIZJ(uri.toString(), "", "appjump", 0, null, "", checkUrlSafetyProxy, false);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    th = th;
                    CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.ju.arbiter.CheckUrlSafetyProxy", "st", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    if (!Result.m1872isFailureimpl(objCreateFailure)) {
                        ?? r3 = new Runnable() { // from class: X.0iBT
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1235250i8m.LIZIZ("SeclinkArbiter", "Seclink inspect timeout");
                                CheckUrlSafetyProxy checkUrlSafetyProxy2 = checkUrlSafetyProxy;
                                if (!checkUrlSafetyProxy2.LIZJ && !checkUrlSafetyProxy2.LIZIZ) {
                                    checkUrlSafetyProxy2.LIZIZ = true;
                                    checkUrlSafetyProxy2.LJ.onError(-1000);
                                    checkUrlSafetyProxy.LIZIZ();
                                    return;
                                }
                                C1235250i8m.LIZIZ("SeclinkArbiter", "Seclink inspect timeout，expired");
                            }
                        };
                        checkUrlSafetyProxy.LIZLLL = r3;
                        checkUrlSafetyProxy.LJFF.postDelayed(r3, 2000L);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(System.currentTimeMillis());
                    sb.append('_');
                    sb.append(System.identityHashCode(new Object()));
                    return new C1236830iBK("seclink", ReturnType.PENDING, this.LIZ.LIZIZ(), c1236200iAJ, (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("pending_traffic_session", StringBuilderCache.release(sb))));
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (!Result.m1872isFailureimpl(objCreateFailure) && objCreateFailure != null) {
                ?? r32 = new Runnable() { // from class: X.0iBT
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1235250i8m.LIZIZ("SeclinkArbiter", "Seclink inspect timeout");
                        CheckUrlSafetyProxy checkUrlSafetyProxy2 = checkUrlSafetyProxy;
                        if (!checkUrlSafetyProxy2.LIZJ && !checkUrlSafetyProxy2.LIZIZ) {
                            checkUrlSafetyProxy2.LIZIZ = true;
                            checkUrlSafetyProxy2.LJ.onError(-1000);
                            checkUrlSafetyProxy.LIZIZ();
                            return;
                        }
                        C1235250i8m.LIZIZ("SeclinkArbiter", "Seclink inspect timeout，expired");
                    }
                };
                checkUrlSafetyProxy.LIZLLL = r32;
                checkUrlSafetyProxy.LJFF.postDelayed(r32, 2000L);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(System.currentTimeMillis());
            sb2.append('_');
            sb2.append(System.identityHashCode(new Object()));
            return new C1236830iBK("seclink", ReturnType.PENDING, this.LIZ.LIZIZ(), c1236200iAJ, (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("pending_traffic_session", StringBuilderCache.release(sb2))));
        }
        return super.LIZIZ(context, c1236200iAJ, c1236380iAb);
    }
}
