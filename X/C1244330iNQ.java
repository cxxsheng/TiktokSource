package X;

import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.core.event.EventLevel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iNQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244330iNQ {
    public static Application LIZ;
    public static final C1244160iN9 LIZIZ = new InterfaceC1244280iNL() { // from class: X.0iN9
        @Override // X.InterfaceC1244280iNL
        public void onEvent(C1244290iNM c1244290iNM) {
            Object objCreateFailure;
            String strCertToken;
            Cert cert;
            try {
                if (Intrinsics.areEqual(c1244290iNM.LIZIZ, "MainCheck")) {
                    StringBuilder sb = new StringBuilder("bpea_end_check_cert|");
                    CertContext certContext = c1244290iNM.LIZ;
                    String entryToken = null;
                    if (certContext != null && (cert = certContext.getCert()) != null) {
                        strCertToken = cert.certToken();
                    } else {
                        strCertToken = null;
                    }
                    sb.append(strCertToken);
                    sb.append('|');
                    CertContext certContext2 = c1244290iNM.LIZ;
                    if (certContext2 != null) {
                        entryToken = certContext2.getEntryToken();
                    }
                    sb.append(entryToken);
                    sb.append("|timeAnchor:");
                    sb.append(c1244290iNM.LJ);
                    C1243490iM4.LIZLLL().d("TimonBPEAService", sb.toString());
                    if (c1244290iNM.LJFF == EventLevel.WARN) {
                        C1244330iNQ.LIZIZ(c1244290iNM);
                    }
                } else {
                    EventLevel eventLevel = c1244290iNM.LJFF;
                    if (eventLevel == EventLevel.WARN || eventLevel == EventLevel.ERROR) {
                        C1244330iNQ.LIZIZ(c1244290iNM);
                    }
                }
                C1244330iNQ.LIZ(c1244290iNM);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.tim.bp.im.lis2.GlobalEventListener$globalEventListener$1", "oe", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
            }
        }
    };

    /* JADX WARN: Removed duplicated region for block: B:95:0x0216  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.C1244290iNM r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 547
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1244330iNQ.LIZ(X.0iNM):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(final X.C1244290iNM r27) {
        /*
            Method dump skipped, instructions count: 628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1244330iNQ.LIZIZ(X.0iNM):void");
    }
}
