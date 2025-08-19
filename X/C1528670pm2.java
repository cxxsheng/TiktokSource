package X;

import android.net.Uri;
import com.bytedance.ies.bullet.preloadv2.PreloadV2;
import com.bytedance.ies.bullet.preloadv2.cache.PreloadItem;
import com.bytedance.ies.bullet.preloadv2.cache.TemplatePreloadItem;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pm2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1528670pm2 {
    public static void LIZJ(String str) throws JSONException {
        final C1530230poY c1530230poY = new C1530230poY();
        c1530230poY.LIZJ = false;
        c1530230poY.LIZLLL = true;
        c1530230poY.LJ = true;
        List<PreloadItem> list = c1530230poY.LIZIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "template");
        jSONObject.put("url", str);
        ((ArrayList) list).add(new TemplatePreloadItem(jSONObject));
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0fGj
            public CallbackRunnable _d_p;
            public final /* synthetic */ String b = "default_bid";

            @Override // java.lang.Runnable
            public final void run() {
                PreloadV2 preloadV2 = PreloadV2.LIZ;
                C1530230poY c1530230poY2 = c1530230poY;
                String str2 = this.b;
                preloadV2.getClass();
                PreloadV2.LJ(c1530230poY2, str2);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(java.lang.String r6) throws java.lang.Throwable {
        /*
            r5 = 0
            if (r6 == 0) goto Lb
            boolean r0 = kotlin.text.StringsKt.isBlank(r6)     // Catch: java.lang.Throwable -> L41
            if (r0 != 0) goto Lb
            r0 = 0
            goto Lc
        Lb:
            r0 = 1
        Lc:
            if (r0 == 0) goto Lf
            return r5
        Lf:
            android.net.Uri r3 = android.net.Uri.parse(r6)     // Catch: java.lang.Throwable -> L41
            java.lang.String r0 = "bid"
            java.lang.String r1 = r3.getQueryParameter(r0)     // Catch: java.lang.Throwable -> L41
            if (r1 != 0) goto L1d
            java.lang.String r1 = "default_bid"
        L1d:
            com.bytedance.ies.bullet.service.sdk.SchemaService$Companion r0 = com.bytedance.ies.bullet.service.sdk.SchemaService.Companion     // Catch: java.lang.Throwable -> L41
            com.bytedance.ies.bullet.service.sdk.SchemaService r0 = r0.getInstance()     // Catch: java.lang.Throwable -> L41
            com.bytedance.ies.bullet.service.schema.ISchemaData r2 = r0.generateSchemaData(r1, r3)     // Catch: java.lang.Throwable -> L41
            com.bytedance.ies.bullet.service.sdk.param.UrlParam r1 = new com.bytedance.ies.bullet.service.sdk.param.UrlParam     // Catch: java.lang.Throwable -> L41
            java.lang.String r0 = "url"
            r1.<init>(r2, r0)     // Catch: java.lang.Throwable -> L41
            java.lang.Object r0 = r1.getValue()     // Catch: java.lang.Throwable -> L41
            android.net.Uri r0 = (android.net.Uri) r0     // Catch: java.lang.Throwable -> L41
            if (r0 == 0) goto L37
            r3 = r0
        L37:
            X.0hsD r0 = new X.0hsD     // Catch: java.lang.Throwable -> L41
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L41
            java.lang.String r0 = r0.LIZIZ()     // Catch: java.lang.Throwable -> L41
            return r0
        L41:
            r4 = move-exception
            java.lang.String r3 = "c.b.lo.l.uti.liv281"
            java.lang.String r2 = "gecodcak"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            java.lang.Throwable r1 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r1 == 0) goto L6a
            kotlin.Lazy r0 = com.bytedance.locallife.live.util.LiveLifeSaaSUtil.LIZJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L69
            return r5
        L69:
            throw r1
        L6a:
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1528670pm2.LIZ(java.lang.String):java.lang.String");
    }

    public static String LIZIZ(Uri uri) {
        String cdn = ExtKt.getCDN(uri, "default_bid");
        if (cdn == null) {
            cdn = "";
        }
        if (cdn.length() == 0) {
            String strSafeGetQueryParameter = ExtKt.safeGetQueryParameter(uri, "channel");
            String strSafeGetQueryParameter2 = ExtKt.safeGetQueryParameter(uri, "bundle");
            if (strSafeGetQueryParameter != null && strSafeGetQueryParameter.length() != 0 && strSafeGetQueryParameter2 != null && strSafeGetQueryParameter2.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strSafeGetQueryParameter);
                sb.append('_');
                sb.append(strSafeGetQueryParameter2);
                return StringBuilderCache.release(sb);
            }
            if (cdn.length() == 0) {
                String string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "this.toString()");
                return string;
            }
            return cdn;
        }
        String string2 = Uri.parse(cdn).buildUpon().clearQuery().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "parse(result).buildUpon().clearQuery().toString()");
        return string2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008b A[Catch: Exception -> 0x00f0, TryCatch #0 {Exception -> 0x00f0, blocks: (B:3:0x0011, B:5:0x003c, B:6:0x0048, B:8:0x005c, B:10:0x0066, B:12:0x006c, B:20:0x008b, B:21:0x009a, B:23:0x00a0, B:25:0x00b7, B:27:0x00bb, B:28:0x00c5, B:30:0x00d2, B:31:0x00d5, B:14:0x0075, B:16:0x007f, B:18:0x0085, B:13:0x0071), top: B:37:0x0011 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(final java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1528670pm2.LIZLLL(java.lang.String):void");
    }
}
