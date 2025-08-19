package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.token.AuthTokenMultiProcessSharedProvider;
import com.ss.android.token.TTTokenMonitor;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HCD, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HCD {
    public static C0HCD LJI;
    public int LIZIZ;
    public final Context LIZLLL;
    public final C0HCA LJ;
    public final boolean LJFF;
    public final ConcurrentHashMap<String, String> LIZ = new ConcurrentHashMap<>();
    public final AtomicBoolean LIZJ = new AtomicBoolean(false);

    public final void LIZIZ() {
        C443410HKe.LIZ();
        for (String name : C443410HKe.LIZJ.LIZJ) {
            String value = this.LJ.LIZIZ(name);
            Intrinsics.checkExpressionValueIsNotNull(value, "value");
            if (value.length() > 0) {
                ConcurrentHashMap<String, String> concurrentHashMap = this.LIZ;
                Intrinsics.checkExpressionValueIsNotNull(name, "name");
                concurrentHashMap.put(name, value);
            }
        }
    }

    public final void LJ() {
        if (this.LIZJ.get()) {
            return;
        }
        synchronized (this.LIZJ) {
            if (this.LIZJ.get()) {
                return;
            }
            C443410HKe.LIZ();
            C444940HQb c444940HQb = C443410HKe.LIZJ;
            HashSet hashSet = new HashSet();
            hashSet.add("x-tt-token-supplement");
            c444940HQb.LIZ(hashSet);
            C443410HKe.LIZ();
            C444940HQb c444940HQb2 = C443410HKe.LJ;
            HashSet hashSet2 = new HashSet();
            hashSet2.add("x-tt-token-supplement");
            c444940HQb2.LIZ(hashSet2);
            if (this.LJFF) {
                LIZJ();
            } else {
                LIZLLL();
            }
            this.LIZJ.set(true);
        }
    }

    public final void LIZJ() {
        int intValue;
        C0HCA c0hca = this.LJ;
        c0hca.getClass();
        boolean z = false;
        try {
            if (c0hca.LIZIZ) {
                intValue = c0hca.LIZJ.getInt("passport_extra_header_modify_flag", 0);
            } else {
                intValue = AuthTokenMultiProcessSharedProvider.getIntValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(c0hca.LIZ.getContentResolver(), AuthTokenMultiProcessSharedProvider.getContentUri(c0hca.LIZ, "passport_extra_header_modify_flag", "integer"), null, null, null, null), 0);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.tok2.AuthTokenMultiProcessSharedProvider$MultiProcessShared", "gint3", "java/lang/Throwable", ProfileManager.VERSION);
            TTTokenMonitor.LIZLLL(th);
            intValue = 0;
        }
        this.LIZIZ = intValue;
        LIZIZ();
        if (this.LJFF) {
            C0HC9 c0hc9LIZ = this.LJ.LIZ();
            C443410HKe.LIZ();
            for (String str : C443410HKe.LIZLLL.LIZJ) {
                if (this.LIZ.containsKey(str)) {
                    this.LIZ.remove(str);
                    c0hc9LIZ.LIZIZ.putNull(str);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("clear deprecate header ");
                    sb.append(str);
                    C0VYC.LIZ("PassportExtraHeaderMana", StringBuilderCache.release(sb));
                    z = true;
                }
            }
            if (z) {
                int i = this.LIZIZ + 1;
                this.LIZIZ = i;
                c0hc9LIZ.LIZIZ.put("passport_extra_header_modify_flag", Integer.valueOf(i));
                c0hc9LIZ.LIZ();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            r12 = this;
            android.content.Context r1 = r12.LIZLLL
            java.lang.Class<com.ss.android.token.AuthTokenMultiProcessSharedProvider> r0 = com.ss.android.token.AuthTokenMultiProcessSharedProvider.class
            java.lang.String r0 = r0.getName()
            java.lang.String r2 = com.ss.android.token.AuthTokenMultiProcessSharedProvider.getProviderAuthority(r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "content://"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = "/passport_extra_header_modify_flag/integer"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            android.net.Uri r3 = android.net.Uri.parse(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "PassportExtraHeaderManager.registerContentResolver: uri="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "PassportExtraHeaderMana"
            X.C0VYC.LIZ(r0, r1)
            android.content.Context r0 = r12.LIZLLL
            android.content.ContentResolver r8 = r0.getContentResolver()
            X.0HCE r2 = new X.0HCE
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            r1.<init>(r0)
            java.lang.String r0 = "PassportExtraHeaderManager_registerContentResolver"
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r1, r0)
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = (com.ss.android.ugc.bytex.async.stack.TransmitHandler) r1
            r2.<init>(r1)
            com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier.captureAndSet(r2)
            r5 = 100600(0x188f8, float:1.4097E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r8)
            r1 = 0
            if (r0 != 0) goto La2
            r0 = 3
            java.lang.Object[] r9 = new java.lang.Object[r0]
            r9[r1] = r3
            r4 = 1
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r9[r4] = r0
            r0 = 2
            r9[r0] = r2
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r8, r9)
            if (r0 != 0) goto La2
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V"
            r11.<init>(r1, r0)
            r0 = 1968747367(0x7558b367, float:2.7470089E32)
            r11.setHashTokenValue(r0)
            r11.psm = r1
            r5 = 100600(0x188f8, float:1.4097E-40)
            java.lang.String r6 = "android/content/ContentResolver"
            java.lang.String r7 = "registerContentObserver"
            java.lang.String r10 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto La2
        L9e:
            r12.LIZIZ()
            return
        La2:
            r8.registerContentObserver(r3, r1, r2)
            goto L9e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HCD.LIZLLL():void");
    }

    public C0HCD(Context context, C0HCA c0hca, boolean z) {
        this.LIZLLL = context;
        this.LJ = c0hca;
        this.LJFF = z;
    }

    @JvmStatic
    public static final C0HCD LIZ(Context context, C0HCA c0hca, boolean z) {
        if (LJI == null) {
            synchronized (C0HCD.class) {
                if (LJI == null) {
                    LJI = new C0HCD(context, c0hca, z);
                }
            }
        }
        C0HCD c0hcd = LJI;
        if (c0hcd == null) {
            Intrinsics.throwNpe();
        }
        return c0hcd;
    }
}
