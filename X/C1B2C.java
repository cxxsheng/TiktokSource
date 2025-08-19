package X;

import Y.AConsumerS131S0100000_44;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.homepage.land.router.IRouteListener;
import com.ss.android.ugc.aweme.playlet.tab.ug.PlayletWidgetUgTaskApi;
import com.ss.android.ugc.aweme.playlet.tab.ug.PlayletWidgetUgTaskResponse;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B2C, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B2C implements IRouteListener {
    public boolean a;
    public String b;

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
    public final void onSuccess(String tabId, IRouteListener.SuccessType type) {
        Observable<PlayletWidgetUgTaskResponse> observableObserveOn;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(type, "type");
        if (!TextUtils.equals(tabId, "homepage_playlet_stream") && !TextUtils.equals(tabId, "homepage_playlet_cinema")) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSuccess: ");
        sb.append(tabId);
        sb.append("  ");
        sb.append(type);
        sb.append("  ");
        ALog.i("PlayletTabLandingRouterListener", StringBuilderCache.release(sb));
        if (this.a && StringExtKt.isNotNullOrEmpty(this.b)) {
            if (Intrinsics.areEqual(this.b, "600869")) {
                PlayletWidgetUgTaskApi.LIZ.getClass();
                observableObserveOn = C412300FzN.LIZ().installReward().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            } else {
                if (!Intrinsics.areEqual(this.b, "600870")) {
                    return;
                }
                PlayletWidgetUgTaskApi.LIZ.getClass();
                observableObserveOn = C412300FzN.LIZ().desktopReward().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            }
            if (observableObserveOn != null) {
                observableObserveOn.subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(this, 171), 66), new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(this, 172), 66));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
    public final void onFailed(String tabId, String url, IRouteListener.FailType type) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(type, "type");
        if (!TextUtils.equals(tabId, "homepage_playlet_stream") && !TextUtils.equals(tabId, "homepage_playlet_cinema")) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFailed: ");
        sb.append(tabId);
        sb.append("  ");
        sb.append(url);
        sb.append("  ");
        sb.append(type);
        ALog.e("PlayletTabLandingRouterListener", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x018f  */
    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Lx(android.os.Bundle r29, java.lang.String r30, java.lang.String r31) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1162
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1B2C.Lx(android.os.Bundle, java.lang.String, java.lang.String):void");
    }
}
