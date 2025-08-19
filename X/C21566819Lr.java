package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomArticleAnchorPresenter;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19Lr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21566819Lr {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0089 A[Catch: Exception -> 0x00bc, TryCatch #0 {Exception -> 0x00bc, blocks: (B:7:0x0016, B:9:0x001b, B:10:0x001d, B:12:0x0028, B:14:0x002c, B:21:0x0040, B:23:0x0044, B:25:0x0048, B:30:0x0054, B:35:0x0077, B:38:0x007e, B:40:0x0082, B:41:0x0086, B:34:0x006d, B:42:0x0089, B:44:0x0091, B:49:0x00aa, B:52:0x00b1, B:54:0x00b5, B:55:0x00b9, B:48:0x00a0, B:32:0x0064, B:46:0x0097), top: B:60:0x0016, inners: #1, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r14) {
        /*
            java.lang.String r6 = "1"
            java.lang.String r5 = "gdivtyv2"
            java.lang.String r4 = "c.s.a.u.aw.f.q.h.rea6"
            java.lang.String r10 = "http://"
            if (r14 != 0) goto Ld
            java.lang.String r0 = ""
            return r0
        Ld:
            kotlin.jvm.internal.Ref$ObjectRef r3 = new kotlin.jvm.internal.Ref$ObjectRef
            r3.<init>()
            java.lang.String r0 = "unknown"
            r3.element = r0
            com.ss.ugc.aweme.ReadingBarStruct r0 = r14.toutiaoReadingBar     // Catch: java.lang.Exception -> Lbc
            r2 = 0
            if (r0 == 0) goto L33
            java.lang.String r0 = r0.openUrl     // Catch: java.lang.Exception -> Lbc
        L1d:
            android.net.Uri r9 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> Lbc
            com.ss.ugc.aweme.ReadingBarStruct r0 = r14.toutiaoReadingBar     // Catch: java.lang.Exception -> Lbc
            r12 = 1
            r13 = 2
            r11 = 0
            if (r0 == 0) goto L35
            java.lang.String r1 = r0.openUrl     // Catch: java.lang.Exception -> Lbc
            if (r1 == 0) goto L35
            java.lang.String r0 = "aweme://lynxview"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r1, r0, r11, r13, r2)     // Catch: java.lang.Exception -> Lbc
            goto L37
        L33:
            r0 = r2
            goto L1d
        L35:
            r0 = 0
            goto L3a
        L37:
            if (r0 != r12) goto L35
            r0 = 1
        L3a:
            java.lang.String r7 = "java/lang/Throwable"
            java.lang.String r1 = "diversion_type_v2"
            if (r0 != 0) goto L89
            com.ss.ugc.aweme.ReadingBarStruct r0 = r14.toutiaoReadingBar     // Catch: java.lang.Exception -> Lbc
            if (r0 == 0) goto L51
            java.lang.String r8 = r0.openUrl     // Catch: java.lang.Exception -> Lbc
            if (r8 == 0) goto L51
            java.lang.String r0 = "aweme://webview"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r8, r0, r11, r13, r2)     // Catch: java.lang.Exception -> Lbc
            if (r0 != r12) goto L51
            goto L52
        L51:
            r12 = 0
        L52:
            if (r12 != 0) goto L89
            java.lang.String r0 = "start_page"
            java.lang.String r0 = r9.getQueryParameter(r0)     // Catch: java.lang.Exception -> Lbc
            java.lang.String r0 = O.O.C(r10, r0)     // Catch: java.lang.Exception -> Lbc
            android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> Lbc
            if (r0 == 0) goto Lc2
            java.lang.String r1 = r0.getQueryParameter(r1)     // Catch: java.lang.Throwable -> L6c
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L6c
            goto L77
        L6c:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r7, r6)     // Catch: java.lang.Exception -> Lbc
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r0)     // Catch: java.lang.Exception -> Lbc
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Exception -> Lbc
        L77:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)     // Catch: java.lang.Exception -> Lbc
            if (r0 != 0) goto L7e
            r2 = r1
        L7e:
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> Lbc
            if (r2 != 0) goto L86
            T r2 = r3.element     // Catch: java.lang.Exception -> Lbc
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> Lbc
        L86:
            r3.element = r2     // Catch: java.lang.Exception -> Lbc
            goto Lc2
        L89:
            java.lang.String r0 = "url"
            java.lang.String r0 = r9.getQueryParameter(r0)     // Catch: java.lang.Exception -> Lbc
            if (r0 == 0) goto Lc2
            android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> Lbc
            if (r0 == 0) goto Lc2
            java.lang.String r1 = r0.getQueryParameter(r1)     // Catch: java.lang.Throwable -> L9f
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L9f
            goto Laa
        L9f:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r7, r6)     // Catch: java.lang.Exception -> Lbc
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r0)     // Catch: java.lang.Exception -> Lbc
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Exception -> Lbc
        Laa:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)     // Catch: java.lang.Exception -> Lbc
            if (r0 != 0) goto Lb1
            r2 = r1
        Lb1:
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> Lbc
            if (r2 != 0) goto Lb9
            T r2 = r3.element     // Catch: java.lang.Exception -> Lbc
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> Lbc
        Lb9:
            r3.element = r2     // Catch: java.lang.Exception -> Lbc
            goto Lc2
        Lbc:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)
        Lc2:
            T r0 = r3.element
            java.lang.String r0 = (java.lang.String) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21566819Lr.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r11) {
        /*
            java.lang.String r6 = "http://"
            java.lang.String r10 = ""
            if (r11 != 0) goto L7
            return r10
        L7:
            com.ss.ugc.aweme.ReadingBarStruct r0 = r11.toutiaoReadingBar
            if (r0 != 0) goto Lc
            return r10
        Lc:
            java.lang.String r0 = r0.openUrl     // Catch: java.lang.Exception -> La3
            android.net.Uri r7 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> La3
            java.lang.String r0 = "url"
            java.lang.String r1 = r7.getQueryParameter(r0)     // Catch: java.lang.Exception -> La3
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> La3
            r8 = 1
            r9 = 2
            r5 = 0
            r3 = 0
            java.lang.String r4 = "liandong_extra"
            if (r0 != 0) goto L3e
            if (r1 == 0) goto L2f
            java.lang.String r0 = "http"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r1, r0, r5, r9, r3)     // Catch: java.lang.Exception -> La3
            if (r0 != r8) goto L2f
            goto L31
        L2f:
            r0 = 0
            goto L32
        L31:
            r0 = 1
        L32:
            if (r0 == 0) goto L3e
            if (r1 == 0) goto L40
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r4, r5, r9, r3)     // Catch: java.lang.Exception -> La3
            if (r0 != r8) goto L40
            r0 = 1
            goto L41
        L3e:
            r0 = 0
            goto L44
        L40:
            r0 = 0
        L41:
            if (r0 == 0) goto L3e
            r0 = 1
        L44:
            java.lang.String r2 = "group_type"
            if (r0 == 0) goto L5a
            android.net.Uri r0 = android.net.Uri.parse(r1)     // Catch: java.lang.Exception -> La3
            java.lang.String r1 = r0.getQueryParameter(r4)     // Catch: java.lang.Exception -> La3
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> La3
            r0.<init>(r1)     // Catch: java.lang.Exception -> La3
            java.lang.String r3 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r0, r2)     // Catch: java.lang.Exception -> La3
            goto L9f
        L5a:
            com.ss.ugc.aweme.ReadingBarStruct r0 = r11.toutiaoReadingBar     // Catch: java.lang.Exception -> La3
            if (r0 == 0) goto L6b
            java.lang.String r1 = r0.openUrl     // Catch: java.lang.Exception -> La3
            if (r1 == 0) goto L6b
            java.lang.String r0 = "sslocal://microapp"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r1, r0, r5, r9, r3)     // Catch: java.lang.Exception -> La3
            if (r0 != r8) goto L6b
            goto L6c
        L6b:
            r8 = 0
        L6c:
            if (r8 == 0) goto L92
            java.lang.String r0 = "start_page"
            java.lang.String r0 = r7.getQueryParameter(r0)     // Catch: java.lang.Exception -> La3
            java.lang.String r0 = O.O.C(r6, r0)     // Catch: java.lang.Exception -> La3
            if (r0 == 0) goto L9f
            android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> La3
            java.lang.String r1 = r0.getQueryParameter(r4)     // Catch: java.lang.Exception -> La3
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> La3
            if (r0 != 0) goto L9f
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> La3
            r0.<init>(r1)     // Catch: java.lang.Exception -> La3
            java.lang.String r3 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r0, r2)     // Catch: java.lang.Exception -> La3
            goto L9f
        L92:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> La3
            java.lang.String r0 = LIZJ(r11)     // Catch: java.lang.Exception -> La3
            r1.<init>(r0)     // Catch: java.lang.Exception -> La3
            java.lang.String r3 = r1.optString(r2)     // Catch: java.lang.Exception -> La3
        L9f:
            if (r3 == 0) goto La2
            return r3
        La2:
            return r10
        La3:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.f.q.h.rea6"
            java.lang.String r2 = "ggrty"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21566819Lr.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x006b A[Catch: Exception -> 0x007c, TryCatch #0 {Exception -> 0x007c, blocks: (B:6:0x0008, B:8:0x0016, B:10:0x001a, B:17:0x002a, B:19:0x002e, B:21:0x0032, B:27:0x0040, B:29:0x0044, B:31:0x0048, B:36:0x0054, B:38:0x0064, B:41:0x006b), top: B:48:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme r9) {
        /*
            java.lang.String r5 = "http://"
            if (r9 == 0) goto L88
            com.ss.ugc.aweme.ReadingBarStruct r0 = r9.toutiaoReadingBar
            if (r0 == 0) goto L88
            java.lang.String r0 = r0.openUrl     // Catch: java.lang.Exception -> L7c
            android.net.Uri r4 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> L7c
            com.ss.ugc.aweme.ReadingBarStruct r0 = r9.toutiaoReadingBar     // Catch: java.lang.Exception -> L7c
            r7 = 1
            r8 = 2
            r6 = 0
            r3 = 0
            if (r0 == 0) goto L23
            java.lang.String r1 = r0.openUrl     // Catch: java.lang.Exception -> L7c
            if (r1 == 0) goto L23
            java.lang.String r0 = "aweme://lynxview"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r1, r0, r3, r8, r6)     // Catch: java.lang.Exception -> L7c
            if (r0 != r7) goto L23
            goto L25
        L23:
            r0 = 0
            goto L26
        L25:
            r0 = 1
        L26:
            java.lang.String r2 = "log_data"
            if (r0 != 0) goto L6b
            com.ss.ugc.aweme.ReadingBarStruct r0 = r9.toutiaoReadingBar     // Catch: java.lang.Exception -> L7c
            if (r0 == 0) goto L3b
            java.lang.String r1 = r0.openUrl     // Catch: java.lang.Exception -> L7c
            if (r1 == 0) goto L3b
            java.lang.String r0 = "aweme://webview"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r1, r0, r3, r8, r6)     // Catch: java.lang.Exception -> L7c
            if (r0 != r7) goto L3b
            goto L3d
        L3b:
            r0 = 0
            goto L3e
        L3d:
            r0 = 1
        L3e:
            if (r0 != 0) goto L6b
            com.ss.ugc.aweme.ReadingBarStruct r0 = r9.toutiaoReadingBar     // Catch: java.lang.Exception -> L7c
            if (r0 == 0) goto L51
            java.lang.String r1 = r0.openUrl     // Catch: java.lang.Exception -> L7c
            if (r1 == 0) goto L51
            java.lang.String r0 = "sslocal://microapp"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r1, r0, r3, r8, r6)     // Catch: java.lang.Exception -> L7c
            if (r0 != r7) goto L51
            goto L52
        L51:
            r7 = 0
        L52:
            if (r7 == 0) goto L88
            java.lang.String r0 = "start_page"
            java.lang.String r0 = r4.getQueryParameter(r0)     // Catch: java.lang.Exception -> L7c
            java.lang.String r0 = O.O.C(r5, r0)     // Catch: java.lang.Exception -> L7c
            android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> L7c
            if (r0 == 0) goto L88
            java.lang.String r0 = r0.getQueryParameter(r2)     // Catch: java.lang.Exception -> L7c
            if (r0 != 0) goto L8a
            goto L88
        L6b:
            java.lang.String r0 = "url"
            java.lang.String r0 = r4.getQueryParameter(r0)     // Catch: java.lang.Exception -> L7c
            android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> L7c
            java.lang.String r0 = r0.getQueryParameter(r2)     // Catch: java.lang.Exception -> L7c
            if (r0 != 0) goto L8a
            goto L88
        L7c:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.f.q.h.rea6"
            java.lang.String r2 = "gld"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L88:
            java.lang.String r0 = ""
        L8a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21566819Lr.LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.String");
    }

    public static String LJ(Context context, String url) throws JSONException, UnsupportedEncodingException {
        Uri uri;
        String queryParameter;
        Uri uri2;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            uri = Uri.parse(url);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.h.rea6", "uex", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (uri == null || (uri2 = Uri.parse((queryParameter = uri.getQueryParameter("url")))) == null) {
            return url;
        }
        String queryParameter2 = uri2.getQueryParameter("liandong_extra");
        if (TextUtils.isEmpty(queryParameter2)) {
            return url;
        }
        JSONObject jSONObject = new JSONObject(queryParameter2);
        FeedBottomArticleAnchorPresenter.F.getClass();
        jSONObject.put("installed", C21566919Ls.LJFF(context));
        jSONObject.put("enter_micro_pattern_result", "general_daoliu");
        if (Intrinsics.areEqual("com.ss.android.ugc.aweme", context.getPackageName())) {
            jSONObject.put("from_app_name", "aweme");
        } else if (Intrinsics.areEqual("com.ss.android.ugc.aweme.lite", context.getPackageName())) {
            jSONObject.put("from_app_name", "douyin_lite");
        } else {
            jSONObject.put("from_app_name", "");
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        if (!TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
            Intrinsics.checkNotNull(queryParameter, "null cannot be cast to non-null type kotlin.String");
            String strEncode = URLEncoder.encode(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "UTF-8");
            Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
            String strEncode2 = URLEncoder.encode(LIZLLL(queryParameter, "liandong_extra", strEncode), "UTF-8");
            Intrinsics.checkNotNullExpressionValue(strEncode2, "encode(...)");
            url = LIZLLL(url, "url", strEncode2);
            return url;
        }
        return url;
    }

    public static String LIZLLL(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('(');
            sb.append(str2);
            sb.append("=[^&]*)");
            Regex regex = new Regex(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str2);
            sb2.append('=');
            sb2.append(str3);
            return regex.replace(str, StringBuilderCache.release(sb2));
        }
        return str;
    }
}
