package X;

import android.app.Application;
import android.content.Context;
import com.bytedance.helios.api.config.RuleInfo;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iSz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1247780iSz implements InterfaceC1248100iTV, InterfaceC1248070iTS {
    public static final Application LIZJ;
    public static final C1247780iSz LIZLLL = new C1247780iSz();
    public static final ConcurrentHashMap<String, RuleInfo> LIZ = new ConcurrentHashMap<>();
    public static String LIZIZ = "";

    static {
        HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
        LIZJ = heliosEnvImpl.LJIIJ;
    }

    public static void LJ() {
        Context baseContext;
        Application application = LIZJ;
        if (application != null && (baseContext = application.getBaseContext()) != null && C713302jg.LIZ(baseContext)) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, RuleInfo> entry : LIZ.entrySet()) {
                if ((!entry.getValue().LIZ().isEmpty()) || (true ^ entry.getValue().LJ().isEmpty())) {
                    sb.append(entry.getKey());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            if (sb.length() > 0) {
                sb.deleteCharAt(sb.length() - 1);
            }
            InterfaceC1247890iTA interfaceC1247890iTA = C1248000iTL.LIZ;
            String string = sb.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
            InterfaceC1247890iTA interfaceC1247890iTA2 = C1248000iTL.LIZ;
            if (interfaceC1247890iTA2 != null) {
                interfaceC1247890iTA2.putString("sky_eye_rule_update", string);
            }
        }
    }

    @Override // X.InterfaceC1248070iTS
    public final void onNewSettings(C1248410iU0 c1248410iU0) {
        Iterator<Map.Entry<String, RuleInfo>> it = LIZ.entrySet().iterator();
        while (it.hasNext()) {
            LIZLLL.LIZLLL(it.next().getKey(), true);
        }
    }

    @Override // X.InterfaceC1248100iTV
    public final void LIZ(RuleInfo ruleInfo) {
        LIZ.put(ruleInfo.LIZIZ(), ruleInfo);
        LJ();
        LIZLLL(ruleInfo.LIZIZ(), true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RulesManager.update name=");
        sb.append(ruleInfo.LIZIZ());
        sb.append(" apiIds=");
        sb.append(ruleInfo.LIZ());
        sb.append(" resourceIds=");
        sb.append(ruleInfo.LJ());
        C1247770iSy.LJ("Helios-Common-Env", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0044 A[PHI: r0
      0x0044: PHI (r0v10 com.bytedance.helios.api.config.RuleInfo) = (r0v9 com.bytedance.helios.api.config.RuleInfo), (r0v14 com.bytedance.helios.api.config.RuleInfo) binds: [B:9:0x002f, B:13:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC1248100iTV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.String r5, boolean r6) {
        /*
            r4 = this;
            if (r6 == 0) goto L6a
            com.bytedance.helios.sdk.HeliosEnvImpl r0 = com.bytedance.helios.sdk.HeliosEnvImpl.get()
            java.lang.String r3 = "HeliosEnvImpl.get()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r3)
            X.0iU0 r0 = r0.LJIIL
            java.util.List r0 = r0.LJJI()
            java.util.Iterator r2 = r0.iterator()
        L15:
            boolean r1 = r2.hasNext()
            r0 = 0
            if (r1 == 0) goto L2d
            java.lang.Object r0 = r2.next()
            r1 = r0
            com.bytedance.helios.api.config.RuleInfo r1 = (com.bytedance.helios.api.config.RuleInfo) r1
            java.lang.String r1 = r1.LIZIZ()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r1 == 0) goto L15
        L2d:
            com.bytedance.helios.api.config.RuleInfo r0 = (com.bytedance.helios.api.config.RuleInfo) r0
            if (r0 != 0) goto L44
            com.bytedance.helios.sdk.HeliosEnvImpl r0 = com.bytedance.helios.sdk.HeliosEnvImpl.get()
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r3)
            androidx.collection.RenamedArrayMap r0 = r0.LJIILL
            if (r0 == 0) goto L49
            java.lang.Object r0 = r0.get(r5)
            com.bytedance.helios.api.config.RuleInfo r0 = (com.bytedance.helios.api.config.RuleInfo) r0
            if (r0 == 0) goto L49
        L44:
            X.0iSz r1 = X.C1247780iSz.LIZLLL
            r1.LIZ(r0)
        L49:
            r4.LIZLLL(r5, r6)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "RulesManager.update name="
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = " isEnable="
            r1.append(r0)
            r1.append(r6)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "Helios-Common-Env"
            X.C1247770iSy.LJ(r0, r1)
            return
        L6a:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.helios.api.config.RuleInfo> r0 = X.C1247780iSz.LIZ
            r0.remove(r5)
            LJ()
            goto L49
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1247780iSz.LIZJ(java.lang.String, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0178 A[PHI: r10
      0x0178: PHI (r10v4 java.util.List<java.lang.Integer>) = (r10v1 java.util.List<java.lang.Integer>), (r10v5 java.util.List<java.lang.Integer>) binds: [B:77:0x01a4, B:71:0x0176] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01a7 A[PHI: r10
      0x01a7: PHI (r10v2 java.util.List<java.lang.Integer>) = (r10v1 java.util.List<java.lang.Integer>), (r10v4 java.util.List<java.lang.Integer>) binds: [B:77:0x01a4, B:73:0x017c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.lang.String r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1247780iSz.LIZLLL(java.lang.String, boolean):void");
    }
}
