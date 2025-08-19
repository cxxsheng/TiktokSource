package X;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;

/* renamed from: X.0HYz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C447260HYz {
    public String LIZ;
    public String LIZIZ;
    public long LIZJ;
    public String LIZLLL;
    public long LJ;
    public volatile WeakReference<Activity> LJFF;
    public WeakReference<Activity> LJI;
    public long LJII;
    public long LJIIIIZZ;
    public Object[] LJIIIZ;
    public final /* synthetic */ C447250HYy LJIIJ;

    public final void LIZ() {
        this.LIZLLL = null;
        this.LIZIZ = null;
        this.LIZJ = 0L;
        this.LJIIIZ = null;
        this.LIZ = null;
    }

    public C447260HYz(C447250HYy c447250HYy) {
        this.LJIIJ = c447250HYy;
    }

    public final void LIZIZ(Object[] objArr) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onMethodInvokeException]originArgs:");
        sb.append(this.LJIIIZ);
        sb.append(" args:");
        sb.append(objArr);
        C0HTH.LIZ("AllianceHookerForOptActivityLifeCycle", StringBuilderCache.release(sb));
        if (this.LJIIIZ == objArr) {
            C0HTH.LIZ("AllianceHookerForOptActivityLifeCycle", "[onMethodInvokeException]clear self because exception");
            LIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.Object[] r13) {
        /*
            r12 = this;
            int r4 = r13.length
            r2 = 0
            r1 = 0
        L3:
            if (r1 >= r4) goto L79
            r3 = r13[r1]
            boolean r0 = r3 instanceof android.content.Intent
            if (r0 == 0) goto La7
            android.content.Intent r3 = (android.content.Intent) r3
            android.content.ComponentName r7 = r3.getComponent()
            X.0HYy r1 = r12.LJIIJ
            java.lang.String r0 = "start_id"
            java.lang.String r0 = r3.getStringExtra(r0)
            r1.f = r0
            if (r7 == 0) goto L8c
            java.lang.String r0 = r7.getClassName()
            r12.LIZIZ = r0
            r1 = 101322(0x18bca, float:1.41982E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r7)
            if (r0 != 0) goto L87
            java.lang.Object[] r8 = new java.lang.Object[r2]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r7, r8)
            if (r0 != 0) goto L87
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()Ljava/lang/String;"
            r10.<init>(r2, r0)
            r0 = 205111836(0xc39c21c, float:1.4310294E-31)
            r10.setHashTokenValue(r0)
            r0 = 1
            r10.psm = r0
            r4 = 101322(0x18bca, float:1.41982E-40)
            java.lang.String r5 = "android/content/ComponentName"
            java.lang.String r6 = "getPackageName"
            java.lang.String r9 = "java.lang.String"
            com.bytedance.helios.statichook.api.Result r1 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L7a
            java.lang.String r5 = "android/content/ComponentName"
            java.lang.String r6 = "getPackageName"
            java.lang.Object r9 = r1.getReturnValue()
            r11 = 0
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r9 = r1.getReturnValue()
            java.lang.String r9 = (java.lang.String) r9
        L6f:
            r12.LIZLLL = r9
        L71:
            long r0 = java.lang.System.currentTimeMillis()
            r12.LIZJ = r0
            r12.LJIIIZ = r13
        L79:
            return
        L7a:
            java.lang.String r9 = r7.getPackageName()
            java.lang.String r5 = "android/content/ComponentName"
            java.lang.String r6 = "getPackageName"
            r11 = 1
            r3.postInvoke(r4, r5, r6, r7, r8, r9, r10, r11)
            goto L6f
        L87:
            java.lang.String r9 = r7.getPackageName()
            goto L6f
        L8c:
            org.json.JSONObject r0 = X.C0HGJ.LIZ(r3)
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
            r12.LIZIZ = r0
            java.lang.String r0 = r3.getPackage()
            r12.LIZLLL = r0
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L71
            java.lang.String r0 = r12.LIZIZ
            r12.LIZLLL = r0
            goto L71
        La7:
            int r1 = r1 + 1
            goto L3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C447260HYz.LIZJ(java.lang.Object[]):void");
    }
}
