package Y;

import X.C1106260emj;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.prefetchv2.INetworkExecutor;
import com.bytedance.ies.bullet.prefetchv2.PrefetchProcessor;
import com.bytedance.ies.bullet.prefetchv2.PrefetchV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class ACallableS10S1000000_25 implements Callable {
    public final int $t;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$2(ACallableS10S1000000_25 aCallableS10S1000000_25) {
        Context context = UGFileUtilsKt.getContext();
        if (context != null) {
            String str = aCallableS10S1000000_25.s0;
            C1106260emj c1106260emj = new C1106260emj();
            c1106260emj.LIZ = str;
            return c1106260emj.LIZ(context);
        }
        return null;
    }

    public static final Object call$0(ACallableS10S1000000_25 aCallableS10S1000000_25) {
        BulletSdk.INSTANCE.ensureDefaultBidReady(AppContextManager.INSTANCE.getApplicationContext());
        Uri uri = Uri.parse(aCallableS10S1000000_25.s0);
        PrefetchV2 prefetchV2 = PrefetchV2.INSTANCE;
        prefetchV2.registerPrefetchProcessor("lucky_page", new PrefetchProcessor() { // from class: X.0fdU
            @Override // com.bytedance.ies.bullet.prefetchv2.PrefetchProcessor
            public final INetworkExecutor provideNetworkExecutor() {
                return new INetworkExecutor() { // from class: X.0I7v
                    @Override // com.bytedance.ies.bullet.prefetchv2.INetworkExecutor
                    public final void get(String url, Map<String, String> headers, boolean z, Map<String, String> map, INetworkExecutor.Callback callback) {
                        Intrinsics.checkNotNullParameter(url, "url");
                        Intrinsics.checkNotNullParameter(headers, "headers");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        C465640I7r c465640I7r = C465640I7r.LIZ;
                        String strAddCommonParams = C1157360g79.LIZ().addCommonParams(url);
                        Intrinsics.checkNotNullExpressionValue(strAddCommonParams, "addCommonParams(...)");
                        c465640I7r.get(strAddCommonParams, headers, z, map, callback);
                    }

                    @Override // com.bytedance.ies.bullet.prefetchv2.INetworkExecutor
                    public final void post(String url, Map<String, String> headers, String mimeType, JSONObject body, boolean z, Map<String, String> map, INetworkExecutor.Callback callback) {
                        Intrinsics.checkNotNullParameter(url, "url");
                        Intrinsics.checkNotNullParameter(headers, "headers");
                        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
                        Intrinsics.checkNotNullParameter(body, "body");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        C465640I7r c465640I7r = C465640I7r.LIZ;
                        String strAddCommonParams = C1157360g79.LIZ().addCommonParams(url);
                        Intrinsics.checkNotNullExpressionValue(strAddCommonParams, "addCommonParams(...)");
                        c465640I7r.post(strAddCommonParams, headers, mimeType, body, z, map, callback);
                    }
                };
            }
        });
        Intrinsics.checkNotNull(uri);
        prefetchV2.prefetchBySchemaUri(uri, null, "default_bid");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$1(Y.ACallableS10S1000000_25 r11) {
        /*
            boolean r5 = X.C1138960fdT.LIZ
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "doPrefetchInternal() 后台线程执行; fromPay = "
            r1.<init>(r0)
            r1.append(r5)
            java.lang.String r0 = r1.toString()
            java.lang.String r3 = "TaskPagePrefetch"
            com.ss.android.agilelogger.ALog.i(r3, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.prefetch.TaskPagePrefetch.a
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.prefetch.TaskPagePrefetch.a
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.keva.Keva r1 = (com.bytedance.keva.Keva) r1
            java.lang.String r0 = "task_boot_prefetch"
            r6 = 0
            int r0 = r1.getInt(r0, r6)
            r4 = 1
            if (r0 == r4) goto Le5
            r2 = 1
        L2f:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "shouldPrefetchForNewUser() isNewUser = "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.i(r3, r0)
            if (r2 == 0) goto Lb1
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "shouldPrefetchForNewUser() res = "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.i(r3, r0)
            if (r5 != 0) goto Lb3
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = X.C1139270fdy.LIZLLL(r6, r6, r6)
            r5.<init>(r0)
            com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService r0 = com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl.LIZ()
            java.lang.String r2 = r0.getLaunchMethod()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "&launch_method="
            r1.<init>(r0)
            r1.append(r2)
            java.lang.String r0 = "&first_launch_prefetch=1&enable_prefetch=1&_req_from="
            r1.append(r0)
            java.lang.String r0 = r11.s0
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            com.ss.android.ugc.aweme.prefetch.TaskPagePrefetch.c = r0
            r5.append(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "doPrefetchInternal() start do boot prefetch, req_from: "
            r1.<init>(r0)
            java.lang.String r0 = r11.s0
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            com.ss.android.agilelogger.ALog.i(r3, r0)
            java.lang.String r2 = r5.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            Y.ACallableS10S1000000_25 r1 = new Y.ACallableS10S1000000_25
            r0 = 0
            r1.<init>(r2, r0)
            bolts.Task.callInBackground(r1)
            com.ss.android.ugc.aweme.prefetch.TaskPagePrefetch.b = r4
        Lae:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lb1:
            if (r5 == 0) goto Lae
        Lb3:
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = r11.s0
            java.lang.String r0 = "scene"
            r2.appendParam(r0, r1)
            java.lang.String r4 = "evade_from_pay_outer_side"
            java.util.Map r5 = r2.builder()
            java.lang.String r6 = "com.ss.android.ugc.aweme.prefetch.TaskPagePrefetch"
            java.lang.String r7 = "com.ss.android.ugc.aweme.prefetch.TaskPagePrefetch$doPrefetchInternal$1"
            java.lang.String r8 = "call"
            java.lang.String r9 = "()V"
            java.lang.String r10 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r4, r5, r6, r7, r8, r9, r10)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "doPrefetchInternal() evade from pay outer side: "
            r1.<init>(r0)
            java.lang.String r0 = r11.s0
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            com.ss.android.agilelogger.ALog.i(r3, r0)
            goto Lae
        Le5:
            r2 = 0
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS10S1000000_25.call$1(Y.ACallableS10S1000000_25):java.lang.Object");
    }

    public ACallableS10S1000000_25(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }
}
