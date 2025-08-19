package X;

import X.C649902Ys;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.playlet.cinema.api.PlayletCinemaApi;
import com.ss.android.ugc.aweme.playlet.uimodule.preload.PlayletCategoryPageDataPreloadSetting;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Ys, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C649902Ys {
    public static final PlayletCinemaApi LIZ;
    public static final Set<String> LIZIZ;
    public static final ConcurrentHashMap<String, C528301uw> LIZJ;

    static {
        PlayletCinemaApi.LIZ.getClass();
        LIZ = C1488205lN.LIZ();
        LIZIZ = new LinkedHashSet();
        LIZJ = new ConcurrentHashMap<>();
    }

    public static void LIZ(int i, String uniqueId, String seriesId, String loadUrl) {
        boolean z;
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(seriesId, "seriesId");
        Intrinsics.checkNotNullParameter(loadUrl, "loadUrl");
        if (!((C649802Yr) PlayletCategoryPageDataPreloadSetting.LIZIZ.getValue()).LIZIZ()) {
            ALog.i("PlayletCategoryDataPreloadViewModel", "preload, not enable");
            return;
        }
        final String strLIZ = C649702Yq.LIZ(i, uniqueId, seriesId);
        if (loadUrl.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preload, preloadDataId: ");
            sb.append(strLIZ);
            sb.append(", loadUrl is empty");
            ALog.i("PlayletCategoryDataPreloadViewModel", StringBuilderCache.release(sb));
            return;
        }
        C528301uw c528301uw = LIZJ.get(strLIZ);
        if (c528301uw != null && (c528301uw.LIZIZ > System.currentTimeMillis() || c528301uw.LIZIZ == -1)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("preload, preloadDataId: ");
            sb2.append(strLIZ);
            sb2.append(", data is valid");
            ALog.i("PlayletCategoryDataPreloadViewModel", StringBuilderCache.release(sb2));
            return;
        }
        Set<String> set = LIZIZ;
        if (set.contains(strLIZ)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("preload, preloadDataId: ");
            sb3.append(strLIZ);
            sb3.append(", is preloading");
            ALog.i("PlayletCategoryDataPreloadViewModel", StringBuilderCache.release(sb3));
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("preload: ");
        sb4.append(strLIZ);
        sb4.append(", start");
        ALog.i("PlayletCategoryDataPreloadViewModel", StringBuilderCache.release(sb4));
        set.add(strLIZ);
        HashMap<String, String> map = new HashMap<>();
        map.put("offset", "0");
        map.put("count", "10");
        map.put("req_type", ProfileManager.VERSION);
        try {
            Uri uri = Uri.parse(loadUrl);
            String queryParameter = uri.getQueryParameter("series_content_type");
            if (queryParameter != null && queryParameter.length() > 0) {
                map.put("content_type", queryParameter);
            }
            String queryParameter2 = uri.getQueryParameter("author");
            if (queryParameter2 != null && queryParameter2.length() > 0) {
                map.put("author", queryParameter2);
            }
            String queryParameter3 = uri.getQueryParameter("actors");
            if (queryParameter3 != null && queryParameter3.length() > 0) {
                map.put("actors", queryParameter3);
            }
            String queryParameter4 = uri.getQueryParameter("conditions");
            if (queryParameter4 != null && queryParameter4.length() > 0) {
                map.put("conditions", queryParameter4);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.uim.pre1.pla77", "pre", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        Observable<JsonObject> observableObserveOn = LIZ.getPlayletCinemaCardFeed(map).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<JsonObject, Unit> function1 = new Function1<JsonObject, Unit>() { // from class: com.ss.android.ugc.aweme.playlet.uimodule.preload.PlayletCategoryDataPreloadManager$preload$disposable$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x00d6  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.google.gson.JsonObject r12) {
                /*
                    r11 = this;
                    com.google.gson.JsonObject r12 = (com.google.gson.JsonObject) r12
                    java.lang.String r6 = "preload: "
                    java.lang.String r5 = "PlayletCategoryDataPreloadViewModel"
                    java.lang.String r9 = r2
                    java.lang.String r0 = "status_code"
                    com.google.gson.JsonElement r0 = r12.get(r0)     // Catch: java.lang.Throwable -> Lbb
                    if (r0 == 0) goto L87
                    int r2 = r0.getAsInt()     // Catch: java.lang.Throwable -> Lbb
                    if (r2 != 0) goto L88
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lbb
                    r1.append(r6)     // Catch: java.lang.Throwable -> Lbb
                    r1.append(r9)     // Catch: java.lang.Throwable -> Lbb
                    java.lang.String r0 = ", success"
                    r1.append(r0)     // Catch: java.lang.Throwable -> Lbb
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lbb
                    com.ss.android.agilelogger.ALog.i(r5, r0)     // Catch: java.lang.Throwable -> Lbb
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r12)     // Catch: java.lang.Throwable -> Lbb
                    com.ss.android.ugc.aweme.playlet.uimodule.utils.JsbGsonMap r0 = new com.ss.android.ugc.aweme.playlet.uimodule.utils.JsbGsonMap     // Catch: java.lang.Throwable -> Lbb
                    r0.<init>(r12)     // Catch: java.lang.Throwable -> Lbb
                    java.util.Map r10 = X.C649702Yq.LIZIZ(r0)     // Catch: java.lang.Throwable -> Lbb
                    kotlin.Lazy r7 = com.ss.android.ugc.aweme.playlet.uimodule.preload.PlayletCategoryPageDataPreloadSetting.LIZIZ     // Catch: java.lang.Throwable -> Lbb
                    java.lang.Object r0 = r7.getValue()     // Catch: java.lang.Throwable -> Lbb
                    X.02Yr r0 = (X.C649802Yr) r0     // Catch: java.lang.Throwable -> Lbb
                    long r3 = r0.LIZ()     // Catch: java.lang.Throwable -> Lbb
                    r1 = 0
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r0 <= 0) goto L84
                    long r1 = X.C1114080ezL.LIZ()     // Catch: java.lang.Throwable -> Lbb
                    java.lang.Object r0 = r7.getValue()     // Catch: java.lang.Throwable -> Lbb
                    X.02Yr r0 = (X.C649802Yr) r0     // Catch: java.lang.Throwable -> Lbb
                    long r7 = r0.LIZ()     // Catch: java.lang.Throwable -> Lbb
                    r3 = 1000(0x3e8, double:4.94E-321)
                    long r7 = r7 * r3
                    long r1 = r1 + r7
                L5e:
                    java.util.concurrent.ConcurrentHashMap<java.lang.String, X.01uw> r3 = X.C649902Ys.LIZJ     // Catch: java.lang.Throwable -> Lbb
                    X.01uw r0 = new X.01uw     // Catch: java.lang.Throwable -> Lbb
                    r0.<init>(r10, r1)     // Catch: java.lang.Throwable -> Lbb
                    r3.put(r9, r0)     // Catch: java.lang.Throwable -> Lbb
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lbb
                    r1.append(r6)     // Catch: java.lang.Throwable -> Lbb
                    r1.append(r9)     // Catch: java.lang.Throwable -> Lbb
                    java.lang.String r0 = ", data.toMap success"
                    r1.append(r0)     // Catch: java.lang.Throwable -> Lbb
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lbb
                    com.ss.android.agilelogger.ALog.i(r5, r0)     // Catch: java.lang.Throwable -> Lbb
                L7e:
                    kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lbb
                    kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> Lbb
                    goto Lce
                L84:
                    r1 = -1
                    goto L5e
                L87:
                    r2 = -1
                L88:
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lbb
                    r1.append(r6)     // Catch: java.lang.Throwable -> Lbb
                    r1.append(r9)     // Catch: java.lang.Throwable -> Lbb
                    java.lang.String r0 = ", failed, statusCode: "
                    r1.append(r0)     // Catch: java.lang.Throwable -> Lbb
                    r1.append(r2)     // Catch: java.lang.Throwable -> Lbb
                    java.lang.String r0 = ", statusMsg: "
                    r1.append(r0)     // Catch: java.lang.Throwable -> Lbb
                    java.lang.String r0 = "status_msg"
                    com.google.gson.JsonElement r0 = r12.get(r0)     // Catch: java.lang.Throwable -> Lbb
                    if (r0 == 0) goto Lae
                    java.lang.String r0 = r0.getAsString()     // Catch: java.lang.Throwable -> Lbb
                    if (r0 != 0) goto Lb0
                Lae:
                    java.lang.String r0 = ""
                Lb0:
                    r1.append(r0)     // Catch: java.lang.Throwable -> Lbb
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lbb
                    com.ss.android.agilelogger.ALog.e(r5, r0)     // Catch: java.lang.Throwable -> Lbb
                    goto L7e
                Lbb:
                    r4 = move-exception
                    java.lang.String r3 = "c.s.a.u.aw.pla2.uim.pre1.PlayletCategoryDataPreloadManager$preload$disposable$1"
                    java.lang.String r2 = "inv1"
                    java.lang.String r1 = "java/lang/Throwable"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
                    kotlin.Result.m1866constructorimpl(r1)
                Lce:
                    java.lang.String r0 = r2
                    java.lang.Throwable r2 = kotlin.Result.m1869exceptionOrNullimpl(r1)
                    if (r2 == 0) goto Lf3
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    r1.append(r6)
                    r1.append(r0)
                    java.lang.String r0 = ", failed, errorMsg: "
                    r1.append(r0)
                    java.lang.String r0 = r2.getMessage()
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    com.ss.android.agilelogger.ALog.e(r5, r0)
                Lf3:
                    java.util.Set<java.lang.String> r1 = X.C649902Ys.LIZIZ
                    java.lang.String r0 = r2
                    r1.remove(r0)
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.uimodule.preload.PlayletCategoryDataPreloadManager$preload$disposable$1.invoke(java.lang.Object):java.lang.Object");
            }
        };
        Consumer<? super JsonObject> consumer = new Consumer(function1) { // from class: X.02Yt
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(function1, "function");
                this.a = function1;
            }

            @Override // io.reactivex.functions.Consumer
            public final /* synthetic */ void accept(Object obj) {
                this.a.invoke(obj);
            }
        };
        final Function1<Throwable, Unit> function12 = new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.playlet.uimodule.preload.PlayletCategoryDataPreloadManager$preload$disposable$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                C649902Ys.LIZIZ.remove(strLIZ);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("preload: ");
                sb5.append(strLIZ);
                sb5.append(", failed, errorMsg: ");
                sb5.append(th2.getMessage());
                ALog.i("PlayletCategoryDataPreloadViewModel", StringBuilderCache.release(sb5));
                return Unit.INSTANCE;
            }
        };
        observableObserveOn.subscribe(consumer, new Consumer(function12) { // from class: X.02Yt
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(function12, "function");
                this.a = function12;
            }

            @Override // io.reactivex.functions.Consumer
            public final /* synthetic */ void accept(Object obj) {
                this.a.invoke(obj);
            }
        });
    }
}
