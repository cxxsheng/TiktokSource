package X;

import Y.AConsumerS1S0310100_28;
import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.search.api.TeenSearchApi;
import com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchRequestParam;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0k7M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1311250k7M extends ViewModel {
    public static final /* synthetic */ int i = 0;
    public int a;
    public Disposable b;
    public String d;
    public boolean h;
    public boolean c = true;
    public final MutableLiveData<Integer> e = new MutableLiveData<>();
    public final MutableLiveData<Integer> f = new MutableLiveData<>();
    public final MutableLiveData<List<User>> g = new MutableLiveData<>();

    public final void Zk1(boolean z, TeenSearchRequestParam teenSearchRequestParam, HashMap<String, String> map) {
        String strRelease;
        int i2;
        Disposable disposable;
        Integer value;
        if (teenSearchRequestParam == null) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (!z && (((value = this.e.getValue()) != null && value.intValue() == 0) || !this.c)) {
            return;
        }
        Disposable disposable2 = this.b;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.b) != null) {
            disposable.dispose();
        }
        if (z) {
            this.a = 0;
            this.d = null;
            this.f.setValue(0);
        } else {
            this.e.setValue(0);
        }
        AConsumerS1S0310100_28 aConsumerS1S0310100_28 = new AConsumerS1S0310100_28(jElapsedRealtime, teenSearchRequestParam, this, map, z, 0);
        AConsumerS1S0310100_28 aConsumerS1S0310100_282 = new AConsumerS1S0310100_28(jElapsedRealtime, teenSearchRequestParam, this, map, z, 1);
        if (StringsKt__StringsJVMKt.endsWith$default(teenSearchRequestParam.getEnterMethod(), "teenager", false, 2, null)) {
            strRelease = teenSearchRequestParam.getEnterMethod();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(teenSearchRequestParam.getEnterMethod());
            sb.append("_teenager");
            strRelease = StringBuilderCache.release(sb);
        }
        TeenSearchApi.ITeenSearchApi iTeenSearchApiLIZ = TeenSearchApi.LIZ();
        String keyword = teenSearchRequestParam.getKeyword();
        int i3 = this.a;
        String str = this.d;
        if (str == null) {
            str = "";
        }
        if (this.h) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        this.b = iTeenSearchApiLIZ.requestSearchUserList(keyword, i3, 20, str, strRelease, 0, "aweme_user", TeenSearchApi.LIZJ, i2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(aConsumerS1S0310100_28, aConsumerS1S0310100_282);
        this.h = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:9:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void Yk1(com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchRequestParam r9, com.ss.android.ugc.aweme.teen.search.model.TeenSearchUserResponse r10, java.lang.Throwable r11, long r12, java.util.HashMap r14) {
        /*
            r4 = 1
            if (r11 != 0) goto L9
            r5 = 1
        L4:
            java.lang.String r3 = "1"
            if (r10 == 0) goto Lb
            goto Ld
        L9:
            r5 = 0
            goto L4
        Lb:
            r0 = 1
            goto L17
        Ld:
            java.util.List r0 = r10.getUserList()     // Catch: java.lang.Exception -> L92
            if (r0 == 0) goto Lb
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Exception -> L92
        L17:
            r4 = r4 ^ r0
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()     // Catch: java.lang.Exception -> L92
            java.lang.String r7 = "log_pb"
            com.google.gson.Gson r1 = new com.google.gson.Gson     // Catch: java.lang.Exception -> L92
            r1.<init>()     // Catch: java.lang.Exception -> L92
            r6 = 0
            if (r10 == 0) goto L27
            goto L29
        L27:
            r0 = r6
            goto L2d
        L29:
            com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r10.getLogPb()     // Catch: java.lang.Exception -> L92
        L2d:
            java.lang.String r0 = r1.toJson(r0)     // Catch: java.lang.Exception -> L92
            r2.appendParam(r7, r0)     // Catch: java.lang.Exception -> L92
            java.lang.String r1 = "impr_id"
            if (r10 == 0) goto L42
            com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r10.getLogPb()     // Catch: java.lang.Exception -> L92
            if (r0 == 0) goto L42
            java.lang.String r6 = r0.getImprId()     // Catch: java.lang.Exception -> L92
        L42:
            r2.appendParam(r1, r6)     // Catch: java.lang.Exception -> L92
            java.lang.String r1 = "search_keyword"
            java.lang.String r0 = r9.getKeyword()     // Catch: java.lang.Exception -> L92
            r2.appendParam(r1, r0)     // Catch: java.lang.Exception -> L92
            java.lang.String r1 = "enter_method"
            java.lang.String r0 = r9.getEnterMethod()     // Catch: java.lang.Exception -> L92
            r2.appendParam(r1, r0)     // Catch: java.lang.Exception -> L92
            java.lang.String r1 = "search_type"
            java.lang.String r0 = "user"
            r2.appendParam(r1, r0)     // Catch: java.lang.Exception -> L92
            java.lang.String r0 = "duration"
            r2.appendParam(r0, r12)     // Catch: java.lang.Exception -> L92
            java.lang.String r0 = "is_success"
            r2.appendParam(r0, r5)     // Catch: java.lang.Exception -> L92
            java.lang.String r0 = "if_any_search_result"
            r2.appendParam(r0, r4)     // Catch: java.lang.Exception -> L92
            r2.appendParam(r14)     // Catch: java.lang.Exception -> L92
            java.lang.String r0 = "is_teen_mode"
            r2.appendParam(r0, r3)     // Catch: java.lang.Exception -> L92
            java.util.Map r5 = r2.builder()     // Catch: java.lang.Exception -> L92
            java.lang.String r4 = "search"
            java.lang.String r6 = "com.ss.android.ugc.aweme.teen.search.viewmodel.TeenSearchUserViewModel"
            java.lang.String r7 = "com.ss.android.ugc.aweme.teen.search.viewmodel.TeenSearchUserViewModel"
            java.lang.String r8 = "mobSearch"
            java.lang.String r9 = "(Lcom/ss/android/ugc/aweme/teen/search/api/model/TeenSearchRequestParam;Lcom/ss/android/ugc/aweme/teen/search/model/TeenSearchUserResponse;Ljava/lang/Throwable;JLjava/util/HashMap;)V"
            java.lang.String r10 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Exception -> L92
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.base.api.exceptions.ApiException     // Catch: java.lang.Exception -> L92
            if (r0 == 0) goto L9c
            com.ss.android.ugc.aweme.base.api.exceptions.ApiException r11 = (com.ss.android.ugc.aweme.base.api.exceptions.ApiException) r11     // Catch: java.lang.Exception -> L92
            r11.getErrorCode()     // Catch: java.lang.Exception -> L92
            return
        L92:
            r4 = move-exception
            java.lang.String r2 = "java/lang/Exception"
            java.lang.String r1 = "c.s.a.u.aw.te.sea.vie1.tee47"
            java.lang.String r0 = "msea"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r2, r3)
        L9c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1311250k7M.Yk1(com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchRequestParam, com.ss.android.ugc.aweme.teen.search.model.TeenSearchUserResponse, java.lang.Throwable, long, java.util.HashMap):void");
    }
}
