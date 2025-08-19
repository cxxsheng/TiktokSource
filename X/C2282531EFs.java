package X;

import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.blender.base.core.ECBlenderActivity;
import com.bytedance.android.blender.base.core.util.Logger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EFs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2282531EFs {
    public static final /* synthetic */ int LJFF = 0;
    public final Uri LIZ;
    public final Class<?> LIZIZ;
    public final String LIZJ;
    public final C1EGS LIZLLL;
    public final String LJ;

    static {
        new C0O88();
    }

    public final void LIZ(Context context, Map<String, String> map) {
        Bundle bundle;
        Intrinsics.checkNotNullParameter(context, "context");
        String str = Logger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[framework] open start, sessionId: ");
        sb.append(this.LJ);
        Logger.LJ(StringBuilderCache.release(sb), "OpenStart");
        Class cls = this.LIZIZ;
        if (cls == null) {
            cls = ECBlenderActivity.class;
        }
        Intent intent = new Intent(context, (Class<?>) cls);
        intent.putExtra("sessionId", this.LJ);
        intent.putExtra("sceneKey", this.LIZJ);
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        for (String str2 : linkedHashMap.keySet()) {
            intent.putExtra(str2, (String) linkedHashMap.get(str2));
        }
        intent.setData(this.LIZ);
        try {
            ActivityOptions activityOptionsMakeCustomAnimation = ActivityOptions.makeCustomAnimation(context, R.anim.slide_in_right, R.anim.slide_out_left);
            if (activityOptionsMakeCustomAnimation != null) {
                bundle = activityOptionsMakeCustomAnimation.toBundle();
            } else {
                bundle = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent, bundle);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.bas1.ecb13", "opdir3", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZIZ("[engine] openDirectly error", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0060 A[PHI: r2
      0x0060: PHI (r2v3 java.lang.Object) = (r2v7 java.lang.Object), (r2v8 java.lang.Object) binds: [B:13:0x005e, B:11:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006e A[PHI: r2
      0x006e: PHI (r2v1 java.lang.Object) = (r2v11 java.lang.Object), (r2v12 java.lang.Object), (r2v13 java.lang.Object) binds: [B:13:0x005e, B:15:0x0064, B:17:0x006c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C2282531EFs(android.content.Context r10, android.net.Uri r11, java.lang.Class<?> r12, X.C2282551EFu r13, java.lang.String r14, X.C0CZV r15, X.C1EGS r16) {
        /*
            r9 = this;
            r7 = r15
            r5 = r13
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "uri"
            r4 = r11
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "abilityProvider"
            r8 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r9.<init>()
            r9.LIZ = r4
            r9.LIZIZ = r12
            r9.LIZJ = r14
            r9.LIZLLL = r8
            java.lang.String r0 = ""
            r9.LJ = r0
            java.util.UUID r0 = java.util.UUID.randomUUID()
            java.lang.String r6 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            r9.LJ = r6
            X.02Gb r3 = X.C601302Ga.LIZ
            if (r7 == 0) goto L9d
            java.util.Map<java.lang.String, java.lang.String> r2 = r7.LIZ
            if (r2 == 0) goto L47
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "container_init_start"
            r2.put(r0, r1)
        L47:
            if (r3 == 0) goto L57
            java.util.Map r0 = r3.LIZIZ()
            if (r0 == 0) goto L57
            java.lang.Object r2 = r0.get(r14)
            X.1EFv r2 = (X.C2282561EFv) r2
            if (r2 != 0) goto L60
        L57:
            X.1EFv r2 = new X.1EFv
            r1 = 1
            r0 = 0
            r2.<init>(r1, r1, r0, r0)
            if (r3 == 0) goto L6e
        L60:
            java.util.Map r0 = r3.LIZ()
            if (r0 == 0) goto L6e
            java.lang.Object r1 = r0.get(r14)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            if (r1 != 0) goto L73
        L6e:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L73:
            if (r5 != 0) goto L94
            X.1EFu r5 = new X.1EFu
            r5.<init>()
            boolean r0 = r2.LIZ()
            r5.LIZ = r0
            boolean r0 = r2.LIZIZ()
            r5.LIZJ = r0
            boolean r0 = r2.LIZLLL()
            r5.LIZLLL = r0
            boolean r0 = r2.LIZJ()
            r5.LIZIZ = r0
            r5.LJFF = r1
        L94:
            com.bytedance.android.blender.base.core.basic.ECBlender r3 = new com.bytedance.android.blender.base.core.basic.ECBlender
            r3.<init>(r4, r5, r6, r7, r8)
            r3.LIZIZ(r10)
            return
        L9d:
            r7 = 0
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2282531EFs.<init>(android.content.Context, android.net.Uri, java.lang.Class, X.1EFu, java.lang.String, X.0CZV, X.1EGS):void");
    }
}
