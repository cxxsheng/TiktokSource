package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j1x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1269460j1x {
    public final Context LIZ;
    public volatile boolean LIZIZ;
    public final Function0<Integer> LIZJ;
    public final Function0<Boolean> LIZLLL;
    public static final C1269450j1w LJII = new Object() { // from class: X.0j1w
    };
    public static final List<String> LJ = new ArrayList();
    public static final List<String> LJFF = new ArrayList();
    public static final List<String> LJI = new ArrayList();

    public final File LIZ() {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(this.LIZ, "liko");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("leakcanary-");
        sb.append(this.LIZ.getPackageName());
        return new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir, StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ() {
        /*
            r14 = this;
            boolean r0 = r14.LIZIZ
            r2 = 1
            if (r0 == 0) goto L6
            return r2
        L6:
            android.content.Context r10 = r14.LIZ
            r1 = 102608(0x190d0, float:1.43784E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r10)
            r5 = 0
            java.lang.String r3 = "android.permission.WRITE_EXTERNAL_STORAGE"
            if (r0 != 0) goto L63
            java.lang.Object[] r11 = new java.lang.Object[r2]
            r11[r5] = r3
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r10, r11)
            if (r0 != 0) goto L63
            com.bytedance.helios.statichook.api.HeliosApiHook r6 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r6.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r13 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)I"
            r13.<init>(r5, r0)
            r4 = -1444188698(0xffffffffa9eb6de6, float:-1.0455161E-13)
            java.lang.String r1 = java.lang.String.valueOf(r4)
            java.lang.String r0 = "auto_cert_"
            java.lang.String r0 = r0.concat(r1)
            r13.proxyCallerToken = r0
            r13.setHashTokenValue(r4)
            r13.psm = r5
            r7 = 102608(0x190d0, float:1.43784E-40)
            java.lang.String r8 = "android/content/Context"
            java.lang.String r9 = "checkSelfPermission"
            java.lang.String r12 = "int"
            com.bytedance.helios.statichook.api.Result r1 = r6.preInvoke(r7, r8, r9, r10, r11, r12, r13)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L63
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
        L5b:
            if (r0 == 0) goto L5e
            r2 = 0
        L5e:
            r14.LIZIZ = r2
            boolean r0 = r14.LIZIZ
            return r0
        L63:
            int r0 = r10.checkSelfPermission(r3)
            goto L5b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1269460j1x.LIZIZ():boolean");
    }

    public C1269460j1x(Context context, Function0<Integer> function0, Function0<Boolean> function02) {
        this.LIZJ = function0;
        this.LIZLLL = function02;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkExpressionValueIsNotNull(applicationContext, "context.applicationContext");
        this.LIZ = applicationContext;
    }
}
