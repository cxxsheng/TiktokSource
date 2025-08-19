package X;

import Y.AConsumerS111S0100000_24;
import android.content.Context;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d86, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1042630d86 {
    public static final C1042630d86 LIZ = new C1042630d86();

    public static void LIZJ(long j) {
        try {
            HashMap mapLIZIZ = C1030220co5.LIZIZ();
            mapLIZIZ.put(C1030220co5.LIZ(j), Boolean.FALSE);
            InterfaceC1042510d7u interfaceC1042510d7uLIZ = C1067750dmc.LIZ(AppContextManager.INSTANCE.getApplicationContext());
            if (interfaceC1042510d7uLIZ != null) {
                String json = new Gson().toJson(mapLIZIZ);
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                interfaceC1042510d7uLIZ.LIZ(json);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ver.sho29", "seshoslawhin", "java/lang/Exception", ProfileManager.VERSION);
            ExceptionMonitor.ensureNotReachHere("LawPermissionPreHelper" + e);
        }
    }

    public static boolean LIZIZ(long j, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZ = C1030220co5.LIZ(j);
        if (Intrinsics.areEqual(strLIZ, "unknown_type")) {
            return false;
        }
        Boolean bool = (Boolean) C1030220co5.LIZIZ().get(strLIZ);
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    @JvmStatic
    public static final void LIZLLL(Context context, InterfaceC1042690d8C interfaceC1042690d8C) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullExpressionValue(C1047060dFF.LIZ.acquireCommerceProfile().observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS111S0100000_24(new ALambdaS497S0200000_24(context, interfaceC1042690d8C, 72), 33), new AConsumerS111S0100000_24(AFLambdaS356S0000000_4.get$arr$(211), 33)), "subscribe(...)");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005b A[PHI: r8 r15
      0x005b: PHI (r8v8 java.lang.String) = (r8v5 java.lang.String), (r8v9 java.lang.String) binds: [B:23:0x0059, B:21:0x0053] A[DONT_GENERATE, DONT_INLINE]
      0x005b: PHI (r15v6 X.0d89) = (r15v2 X.0d89), (r15v7 X.0d89) binds: [B:23:0x0059, B:21:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0061 A[PHI: r8 r15
      0x0061: PHI (r8v7 java.lang.String) = (r8v5 java.lang.String), (r8v8 java.lang.String) binds: [B:23:0x0059, B:25:0x005f] A[DONT_GENERATE, DONT_INLINE]
      0x0061: PHI (r15v5 X.0d89) = (r15v2 X.0d89), (r15v6 X.0d89) binds: [B:23:0x0059, B:25:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0211 A[PHI: r5 r8
      0x0211: PHI (r5v3 X.0d89) = (r5v1 X.0d89), (r5v4 X.0d89) binds: [B:94:0x020f, B:92:0x0209] A[DONT_GENERATE, DONT_INLINE]
      0x0211: PHI (r8v3 java.lang.String) = (r8v0 java.lang.String), (r8v4 java.lang.String) binds: [B:94:0x020f, B:92:0x0209] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0217 A[PHI: r8
      0x0217: PHI (r8v2 java.lang.String) = (r8v0 java.lang.String), (r8v3 java.lang.String) binds: [B:94:0x020f, B:96:0x0215] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r6v5, types: [X.0d88, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6, types: [X.0d88, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.content.Context r15, long r16, kotlin.jvm.functions.Function2 r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1042630d86.LIZ(android.content.Context, long, kotlin.jvm.functions.Function2):void");
    }
}
