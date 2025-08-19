package X;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.agilelogger.utils.FormatUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;

/* renamed from: X.0iyQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1267270iyQ {
    public static boolean LIZ;
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final C1267300iyT LIZJ = new InterfaceC1267330iyW() { // from class: X.0iyT
        @Override // X.InterfaceC1267330iyW
        public final void LIZ(Throwable th) {
            String strRelease = "<init> failed";
            if (th != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("<init> failed");
                sb.append("\n");
                sb.append(Log.getStackTraceString(th));
                strRelease = StringBuilderCache.release(sb);
            }
            ALog.println(6, "DiskMigWrap", strRelease, FormatUtils.TYPE.MSG);
        }
    };

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0iyT] */
    static {
        new AtomicBoolean(false);
    }

    public static void LIZIZ(Context context) {
        AtomicBoolean atomicBoolean = LIZIZ;
        if (!atomicBoolean.get()) {
            synchronized (C1267270iyQ.class) {
                if (atomicBoolean.get()) {
                    return;
                }
                C1267280iyR.LIZIZ(context);
                C1267280iyR c1267280iyRLIZ = C1267280iyR.LIZ();
                int versionCode = (int) AppContextManager.INSTANCE.getVersionCode();
                Object obj = LIZJ;
                C626402Pr<Void> c626402Pr = C1267280iyR.LJI;
                InterfaceC1267110iyA interfaceC1267110iyA = c1267280iyRLIZ.LIZ;
                Object[] objArr = new Object[3];
                objArr[0] = Integer.valueOf(versionCode);
                objArr[1] = 1128;
                Object obj2 = C1267280iyR.LIZJ;
                if (obj2 != null) {
                    obj = obj2;
                }
                objArr[2] = obj;
                c626402Pr.LIZ(interfaceC1267110iyA, objArr);
                C1267280iyR.LJII.LIZ(c1267280iyRLIZ.LIZ, new Object[0]);
                atomicBoolean.set(true);
            }
        }
    }

    public static void LIZ(final Context context, final boolean z) {
        if (LIZ) {
            return;
        }
        C1267300iyT c1267300iyT = LIZJ;
        C1267280iyR.LIZLLL = context;
        C1267280iyR.LIZJ = c1267300iyT;
        C1267290iyS c1267290iyS = C1267320iyV.LIZ;
        InterfaceC1267250iyO interfaceC1267250iyO = new InterfaceC1267250iyO(context, z) { // from class: X.0iyL
            public final Context LIZ;
            public final boolean LIZIZ;

            @Override // X.InterfaceC1267250iyO
            public final C1267240iyN LIZ(C1267260iyP c1267260iyP) throws JSONException {
                String str;
                String strLIZ;
                if (this.LIZIZ && !C1267270iyQ.LIZIZ.get()) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C443860HLx.LJIIIIZZ(this.LIZ);
                    C1267270iyQ.LIZIZ(this.LIZ);
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (jCurrentTimeMillis2 > 100) {
                        C1267230iyM c1267230iyM = new C1267230iyM();
                        try {
                            c1267230iyM.LIZ.put("stage", 0L);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto12.tok", "a", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        try {
                            c1267230iyM.LIZ.put("cost", jCurrentTimeMillis2);
                        } catch (JSONException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sto12.tok", "a", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                        if (c1267230iyM.LIZ.length() > 0) {
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("diskmigrate", c1267230iyM.LIZ, "com.ss.android.ugc.aweme.storagemanager.TokenResolverInit", "com.ss.android.ugc.aweme.storagemanager.TokenResolverInit$MonitorHelper", "commit", "()V", "0");
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("DMS init cost ");
                        sb.append(jCurrentTimeMillis2);
                        sb.append("ms");
                        ALog.println(5, "TokenResolver", StringBuilderCache.release(sb), FormatUtils.TYPE.MSG);
                    }
                }
                C1267240iyN c1267240iyN = c1267260iyP.LIZJ;
                String str2 = c1267240iyN.LIZIZ;
                if (!TextUtils.isEmpty(str2)) {
                    str = new C0HM3(str2, c1267240iyN.LIZJ).LIZ;
                } else {
                    str = new C0HM3(c1267240iyN.LIZ).LIZ;
                }
                if (this.LIZIZ) {
                    C1267280iyR c1267280iyRLIZ = C1267280iyR.LIZ();
                    InterfaceC1267110iyA interfaceC1267110iyA = c1267280iyRLIZ.LIZ;
                    if (interfaceC1267110iyA != null) {
                        interfaceC1267110iyA.LIZIZ();
                    }
                    InterfaceC1267110iyA interfaceC1267110iyA2 = c1267280iyRLIZ.LIZ;
                    if (interfaceC1267110iyA2 == null) {
                        strLIZ = str;
                    } else {
                        strLIZ = interfaceC1267110iyA2.LIZ();
                    }
                    if (!TextUtils.isEmpty(strLIZ)) {
                        str = strLIZ;
                    }
                }
                c1267240iyN.LIZ = str;
                return c1267260iyP.LIZ(c1267240iyN);
            }

            {
                this.LIZ = context;
                this.LIZIZ = z;
            }
        };
        if (!((LinkedList) c1267290iyS.LIZ).contains(interfaceC1267250iyO)) {
            ((LinkedList) c1267290iyS.LIZ).add(0, interfaceC1267250iyO);
        }
        LIZ = true;
    }
}
