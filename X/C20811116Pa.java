package X;

import android.util.Log;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.trade.goods.net.GoodsDetailRequestApi;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Pa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20811116Pa extends ViewModel {
    public Function3<? super String, ? super Map<String, String>, ? super String, Unit> f;
    public final C1915920zqd<Boolean> a = new C1915920zqd<>();
    public final C1915920zqd<C16RA> b = new C1915920zqd<>();
    public final C1915920zqd<C408300Fsv> c = new C1915920zqd<>();
    public final CompositeDisposable d = new CompositeDisposable();
    public final Map<String, Object> e = new LinkedHashMap();
    public final MutableLiveData<Boolean> g = new MutableLiveData<>(Boolean.FALSE);

    public final void Yk1(String str, String str2, Map map, final boolean z) {
        GoodsDetailRequestApi.LIZ.LIZ().collect(new C16R2(str, AccountProxyService.userService().getCurUserId(), Boolean.valueOf(z), map, str2)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C16RC>() { // from class: X.16Pf
            public final /* synthetic */ int c = 0;

            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                this.a.d.add(d);
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.b.setValue(new C16RA(false, z, this.c, null));
                Function3<? super String, ? super Map<String, String>, ? super String, Unit> function3 = this.a.f;
                if (function3 != null) {
                    function3.invoke("request_common_error", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("api_path", "/aweme/v2/saiyan/coupon/activity/want/")), Log.getStackTraceString(e));
                }
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(C16RC c16rc) {
                boolean z2;
                Function3<? super String, ? super Map<String, String>, ? super String, Unit> function3;
                C16RC t2 = c16rc;
                Intrinsics.checkNotNullParameter(t2, "t");
                C1915920zqd<C16RA> c1915920zqd = this.a.b;
                if (t2.LJ() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c1915920zqd.setValue(new C16RA(z2, z, this.c, t2));
                if (t2.LJ() != 0 && (function3 = this.a.f) != null) {
                    function3.invoke("request_biz_error", MapsKt__MapsKt.mapOf(TuplesKt.to("api_path", "/aweme/v2/saiyan/coupon/activity/want/"), TuplesKt.to("status_code", String.valueOf(t2.LJ())), TuplesKt.to("status_msg", t2.LJFF())), null);
                }
            }
        });
    }
}
