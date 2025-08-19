package X;

import X.C461020Hvl;
import X.C461080Hvr;
import X.C461110Hvu;
import X.C461510HwY;
import X.InterfaceC461100Hvt;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.tokenunion.dataunion.model.DataUnionStrategy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0Hvr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C461080Hvr {
    public static volatile Map<String, String> LIZ = new HashMap();

    /* JADX WARN: Removed duplicated region for block: B:13:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(android.content.Context r12, android.content.Intent r13) {
        /*
            android.content.pm.PackageManager r9 = r12.getPackageManager()
            r1 = 101311(0x18bbf, float:1.41967E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r9)
            r2 = 0
            r4 = 1
            r3 = 65536(0x10000, float:9.18355E-41)
            if (r0 != 0) goto L59
            r0 = 2
            java.lang.Object[] r10 = new java.lang.Object[r0]
            r10[r2] = r13
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r10[r4] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r9, r10)
            if (r0 != 0) goto L59
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/content/Intent;I)Ljava/util/List;"
            r12.<init>(r2, r0)
            r0 = -299615290(0xffffffffee243bc6, float:-1.2706951E28)
            r12.setHashTokenValue(r0)
            r12.psm = r2
            r6 = 101311(0x18bbf, float:1.41967E-40)
            java.lang.String r7 = "android/content/pm/PackageManager"
            java.lang.String r8 = "queryIntentActivities"
            java.lang.String r11 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r1 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L59
            java.lang.Object r0 = r1.getReturnValue()
            java.util.List r0 = (java.util.List) r0
        L50:
            if (r0 == 0) goto L5e
            int r0 = r0.size()
            if (r0 <= 0) goto L5e
            return r4
        L59:
            java.util.List r0 = r9.queryIntentActivities(r13, r3)
            goto L50
        L5e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C461080Hvr.LIZIZ(android.content.Context, android.content.Intent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x00e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized void LIZ(android.content.Context r17, boolean r18, java.lang.String r19, X.C461150Hvy r20) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C461080Hvr.LIZ(android.content.Context, boolean, java.lang.String, X.0Hvy):void");
    }

    public static synchronized void LIZJ(Context context, List list, final String str, final C461150Hvy c461150Hvy) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryDataUnionByActivity() on call; key = ");
        sb.append(str);
        C461510HwY.LIZIZ("DataUnionProviderUtils", StringBuilderCache.release(sb));
        if (!((ArrayList) list).isEmpty() && !TextUtils.isEmpty(str)) {
            final ArrayList arrayList = new ArrayList();
            try {
                Thread.sleep(100L);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.tokenunion.dataunion.ut.DataUnionProviderUtils", "queryDataUnionByActivity", "java/lang/Throwable", ProfileManager.VERSION);
                C461510HwY.LIZ("DataUnionProviderUtils", th.getMessage());
            }
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                final String str2 = (String) it.next();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str2);
                sb2.append(".luckydog.DataUnionActivity");
                Intent intent = new Intent(StringBuilderCache.release(sb2));
                try {
                    try {
                        intent.putExtra("key_result_receiver", new ResultReceiver(str2, str, c461150Hvy, countDownLatch, arrayList) { // from class: com.bytedance.ug.sdk.luckydog.tokenunion.dataunion.utils.DataUnionProviderUtils$1
                            public final String a;
                            public final /* synthetic */ String b;
                            public final /* synthetic */ InterfaceC461100Hvt c;
                            public final /* synthetic */ CountDownLatch d;
                            public final /* synthetic */ List e;

                            @Override // android.os.ResultReceiver
                            public final void onReceiveResult(int i, Bundle bundle) {
                                super.onReceiveResult(i, bundle);
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("queryDataUnionByActivity() onReceiveResult() 收到activity回调了， curPckName = ");
                                sb3.append(this.a);
                                sb3.append("; resultData = ");
                                sb3.append(bundle.toString());
                                C461510HwY.LIZIZ("DataUnionProviderUtils", StringBuilderCache.release(sb3));
                                if (((HashMap) C461080Hvr.LIZ).containsKey(this.b)) {
                                    return;
                                }
                                if (i == -1) {
                                    String string = bundle.getString("key_union_value_key");
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("queryDataUnionByActivity() onReceiveResult() unionValue = ");
                                    sb4.append(string);
                                    C461510HwY.LIZIZ("DataUnionProviderUtils", StringBuilderCache.release(sb4));
                                    if (!TextUtils.isEmpty(string)) {
                                        String strLIZ = C461020Hvl.LIZ(string.getBytes());
                                        if (!TextUtils.isEmpty(strLIZ)) {
                                            ((HashMap) C461080Hvr.LIZ).put(this.b, strLIZ);
                                            this.c.LIZ(this.b, strLIZ);
                                            C461110Hvu.onDataUnionEvent(this.b, strLIZ, this.a, DataUnionStrategy.UNION_ACTIVITY);
                                            this.d.countDown();
                                        }
                                    }
                                }
                                this.e.remove(this.a);
                                if (this.e.isEmpty()) {
                                    this.d.countDown();
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(null);
                                this.b = str;
                                this.c = c461150Hvy;
                                this.d = countDownLatch;
                                this.e = arrayList;
                                this.a = str2;
                            }
                        });
                        intent.putExtra("key_union_value_key", str);
                        intent.addFlags(268435456);
                        if (LIZIZ(context, intent)) {
                            try {
                                Thread.sleep(100L);
                                if (((HashMap) LIZ).containsKey(str)) {
                                    C461510HwY.LIZIZ("DataUnionProviderUtils", "queryDataUnionByActivity() contains(key) return;");
                                    return;
                                } else {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                                    arrayList.add(str2);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.tokenunion.dataunion.ut.DataUnionProviderUtils", "queryDataUnionByActivity", "java/lang/Throwable", ProfileManager.VERSION);
                                C461510HwY.LIZ("DataUnionProviderUtils", th.getMessage());
                            }
                        } else {
                            continue;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C461510HwY.LIZIZ("DataUnionProviderUtils", "开始等待");
                countDownLatch.await(4000L, TimeUnit.MILLISECONDS);
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("等待结束 耗时： ");
                sb3.append(jCurrentTimeMillis2);
                C461510HwY.LIZIZ("DataUnionProviderUtils", StringBuilderCache.release(sb3));
                if (!((HashMap) LIZ).containsKey(str)) {
                    ((HashMap) LIZ).put(str, "");
                    C461510HwY.LIZIZ("DataUnionProviderUtils", "queryDataUnionByActivity() latch.await() finish; 执行回调onDataUnion(null)");
                    c461150Hvy.LIZ(str, "");
                } else {
                    C461510HwY.LIZIZ("DataUnionProviderUtils", "开始回调时 已经包含key，不再回调");
                }
            } catch (Throwable th5) {
                CatcherTrace.reportThrowable(th5, "c.b.ug.sd.luc.tokenunion.dataunion.ut.DataUnionProviderUtils", "queryDataUnionByActivity", "java/lang/Throwable", ProfileManager.VERSION);
                C461510HwY.LIZIZ("DataUnionProviderUtils", th5.getMessage());
            }
            return;
        }
        c461150Hvy.LIZ(str, null);
        C461510HwY.LIZIZ("DataUnionProviderUtils", "queryDataUnionByActivity() isBad is true; return; ");
    }
}
