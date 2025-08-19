package X;

import O.O;
import android.net.Uri;
import com.bytedance.ies.bullet.prefetchv2.PrefetchV2;
import com.bytedance.scene.Scene;
import com.ss.alog.middleware.ALogService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.helper.IArticleHalfScreenPanelCallback;
import com.ss.ugc.aweme.ReadingBarStruct;
import java.net.URLDecoder;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19MS, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19MS {
    public static C1EW5 LIZ;
    public static Aweme LIZIZ;
    public static long LIZJ;
    public static IArticleHalfScreenPanelCallback LIZLLL;

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(android.net.Uri.parse(java.net.URLDecoder.decode(android.net.Uri.parse(r0).getQueryParameter("url"))).getQueryParameter("has_wtt_imgs"), "false") == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C19MT LIZLLL() {
        /*
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = X.C19MS.LIZIZ
            java.lang.String r0 = "weitoutiao"
            boolean r0 = LIZIZ(r1, r0)
            if (r0 == 0) goto L4a
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C19MS.LIZIZ     // Catch: java.lang.Exception -> L35
            if (r0 == 0) goto L33
            com.ss.ugc.aweme.ReadingBarStruct r0 = r0.toutiaoReadingBar     // Catch: java.lang.Exception -> L35
            if (r0 == 0) goto L33
            java.lang.String r0 = r0.openUrl     // Catch: java.lang.Exception -> L35
        L14:
            android.net.Uri r1 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> L35
            java.lang.String r0 = "url"
            java.lang.String r0 = r1.getQueryParameter(r0)     // Catch: java.lang.Exception -> L35
            java.lang.String r0 = java.net.URLDecoder.decode(r0)     // Catch: java.lang.Exception -> L35
            android.net.Uri r1 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> L35
            java.lang.String r0 = "has_wtt_imgs"
            java.lang.String r1 = r1.getQueryParameter(r0)     // Catch: java.lang.Exception -> L35
            java.lang.String r0 = "false"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Exception -> L35
            goto L42
        L33:
            r0 = 0
            goto L14
        L35:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.f.q.pre.fee38"
            java.lang.String r0 = "iswei2witpic"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            goto L44
        L42:
            if (r0 != 0) goto L4a
        L44:
            X.19MU r0 = new X.19MU
            r0.<init>()
            return r0
        L4a:
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = X.C19MS.LIZIZ
            java.lang.String r0 = "search"
            boolean r0 = LIZIZ(r1, r0)
            if (r0 == 0) goto L5a
            X.19MV r0 = new X.19MV
            r0.<init>()
            return r0
        L5a:
            X.19MW r0 = new X.19MW
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19MS.LIZLLL():X.19MT");
    }

    public static String LIZ(String str, String str2) {
        Uri uri = Uri.parse(URLDecoder.decode(str));
        new StringBuilder();
        String strC = O.C(str2, "?", uri.getQuery());
        Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
        return strC;
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0003  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r3, java.lang.String r4) {
        /*
            if (r3 == 0) goto L3
            goto L5
        L3:
            r0 = 0
            goto Lb
        L5:
            com.ss.ugc.aweme.ReadingBarStruct r0 = r3.toutiaoReadingBar     // Catch: java.lang.Exception -> L28
            if (r0 == 0) goto L3
            java.lang.String r0 = r0.openUrl     // Catch: java.lang.Exception -> L28
        Lb:
            android.net.Uri r1 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> L28
            java.lang.String r0 = "url"
            java.lang.String r0 = r1.getQueryParameter(r0)     // Catch: java.lang.Exception -> L28
            java.lang.String r0 = java.net.URLDecoder.decode(r0)     // Catch: java.lang.Exception -> L28
            android.net.Uri r1 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> L28
            java.lang.String r0 = "content_type"
            java.lang.String r0 = r1.getQueryParameter(r0)     // Catch: java.lang.Exception -> L28
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)     // Catch: java.lang.Exception -> L28
            return r0
        L28:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.f.q.pre.fee38"
            java.lang.String r2 = "chcon2ty"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "checkContentType exception: "
            r1.<init>(r0)
            r1.append(r4)
            java.lang.String r0 = ", "
            r1.append(r0)
            java.lang.String r0 = r4.getMessage()
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "FeedBottomArticleAnchorDialogHelper"
            com.ss.alog.middleware.ALogService.LIZLLL(r0, r1)
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19MS.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):boolean");
    }

    public static void LJ(Aweme aweme, String scene) {
        String str;
        ReadingBarStruct readingBarStruct;
        ReadingBarStruct readingBarStruct2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        LIZIZ = aweme;
        if (LIZIZ(aweme, "search")) {
            String str2 = null;
            if (aweme != null && (readingBarStruct2 = aweme.toutiaoReadingBar) != null) {
                str = readingBarStruct2.openUrl;
            } else {
                str = null;
            }
            String strLIZJ = LIZJ(aweme, str);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("prefetch_url", strLIZJ);
            jSONObject.put(Scene.SCENE_SERVICE, scene);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("toutiao_related_article_search_prefetch", jSONObject, "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomArticleHalfScreenHelper", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomArticleHalfScreenHelper", "prefetch", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
            if (aweme != null && (readingBarStruct = aweme.toutiaoReadingBar) != null) {
                str2 = readingBarStruct.title;
            }
            ALogService.LIZLLL("FeedBottomArticleAnchorDialogHelper", O.C("prefetchBySchemaUri, ", str2));
            PrefetchV2 prefetchV2 = PrefetchV2.INSTANCE;
            Uri uri = Uri.parse(strLIZJ);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            prefetchV2.prefetchBySchemaUri(uri, null, "default_bid");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0062 A[Catch: Exception -> 0x0086, TryCatch #0 {Exception -> 0x0086, blocks: (B:3:0x0008, B:5:0x0018, B:7:0x003a, B:13:0x004e, B:21:0x0062, B:23:0x006a, B:24:0x006f), top: B:30:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme r8, java.lang.String r9) {
        /*
            java.lang.String r7 = "article_bottom_search_bar_prefetch"
            java.lang.String r5 = "url"
            java.lang.String r4 = "1"
            java.lang.String r3 = "convertToContentUri， "
            android.net.Uri r2 = android.net.Uri.parse(r9)     // Catch: java.lang.Exception -> L86
            java.lang.String r1 = r2.getAuthority()     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = "toutiao_panel"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Exception -> L86
            if (r0 == 0) goto L90
            java.lang.String r1 = r2.getQueryParameter(r5)     // Catch: java.lang.Exception -> L86
            android.net.Uri$Builder r6 = new android.net.Uri$Builder     // Catch: java.lang.Exception -> L86
            r6.<init>()     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = "aweme"
            r6.scheme(r0)     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = "lynxview"
            r6.authority(r0)     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = java.net.URLDecoder.decode(r1)     // Catch: java.lang.Exception -> L86
            r6.appendQueryParameter(r5, r0)     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = "search"
            boolean r0 = LIZIZ(r8, r0)     // Catch: java.lang.Exception -> L86
            if (r0 == 0) goto L6f
            com.bytedance.ies.abmock.ABManager r0 = com.bytedance.ies.abmock.ABManager.getInstance()     // Catch: java.lang.Exception -> L86
            r5 = 31744(0x7c00, float:4.4483E-41)
            r2 = 0
            r1 = 1
            int r0 = r0.getIntValue(r1, r7, r5, r2)     // Catch: java.lang.Exception -> L86
            if (r0 != r1) goto L49
            goto L4b
        L49:
            r0 = 0
            goto L4c
        L4b:
            r0 = 1
        L4c:
            if (r0 != 0) goto L5f
            com.bytedance.ies.abmock.ABManager r0 = com.bytedance.ies.abmock.ABManager.getInstance()     // Catch: java.lang.Exception -> L86
            int r1 = r0.getIntValue(r1, r7, r5, r2)     // Catch: java.lang.Exception -> L86
            r0 = 2
            if (r1 != r0) goto L5a
            goto L5c
        L5a:
            r0 = 0
            goto L5d
        L5c:
            r0 = 1
        L5d:
            if (r0 == 0) goto L60
        L5f:
            r2 = 1
        L60:
            if (r2 == 0) goto L6f
            com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper r0 = com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper.LIZ     // Catch: java.lang.Exception -> L86
            boolean r0 = com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper.LJIIIIZZ(r8)     // Catch: java.lang.Exception -> L86
            if (r0 == 0) goto L6f
            java.lang.String r0 = "enable_prefetch"
            r6.appendQueryParameter(r0, r4)     // Catch: java.lang.Exception -> L86
        L6f:
            android.net.Uri r0 = r6.build()     // Catch: java.lang.Exception -> L86
            java.lang.String r2 = r0.toString()     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)     // Catch: java.lang.Exception -> L86
            java.lang.String r1 = "FeedBottomArticleAnchorDialogHelper"
            java.lang.String r0 = O.O.C(r3, r2)     // Catch: java.lang.Exception -> L86
            com.ss.alog.middleware.ALogService.LIZLLL(r1, r0)     // Catch: java.lang.Exception -> L86
            return r2
        L86:
            r3 = move-exception
            java.lang.String r2 = "java/lang/Exception"
            java.lang.String r1 = "c.s.a.u.aw.f.q.pre.fee38"
            java.lang.String r0 = "con1tcon2ur"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r4)
        L90:
            java.lang.String r2 = ""
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19MS.LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):java.lang.String");
    }
}
