package X;

import android.util.Log;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.pdp.net.GoodsDetailRequestApi;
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

/* renamed from: X.16PX, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16PX extends ViewModel {
    public Function3<? super String, ? super Map<String, String>, ? super String, Unit> f;
    public final C1915930zqe<Boolean> a = new C1915930zqe<>();
    public final C1915930zqe<C16R9> b = new C1915930zqe<>();
    public final C1915930zqe<C408290Fsu> c = new C1915930zqe<>();
    public final CompositeDisposable d = new CompositeDisposable();
    public final Map<String, Object> e = new LinkedHashMap();
    public final MutableLiveData<Boolean> g = new MutableLiveData<>(Boolean.FALSE);

    public final void Yk1(String str, String str2, Map map, final boolean z) {
        String uid;
        GoodsDetailRequestApi goodsDetailRequestApiLIZ = GoodsDetailRequestApi.LIZ.LIZ();
        C166J c166jLJI = HostServiceUtilsKt.LJI();
        if (c166jLJI != null) {
            uid = c166jLJI.getUid();
        } else {
            uid = null;
        }
        goodsDetailRequestApiLIZ.collect(new C16R1(str, uid, Boolean.valueOf(z), map, str2)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C16RB>() { // from class: X.16Pe
            public final /* synthetic */ int c = 0;

            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                this.a.d.add(d);
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.b.setValue(new C16R9(false, z, this.c, null));
                Function3<? super String, ? super Map<String, String>, ? super String, Unit> function3 = this.a.f;
                if (function3 != null) {
                    function3.invoke("request_common_error", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("api_path", "/aweme/v2/saiyan/coupon/activity/want/")), Log.getStackTraceString(e));
                }
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(C16RB c16rb) {
                boolean z2;
                Function3<? super String, ? super Map<String, String>, ? super String, Unit> function3;
                C16RB t2 = c16rb;
                Intrinsics.checkNotNullParameter(t2, "t");
                C1915930zqe<C16R9> c1915930zqe = this.a.b;
                if (t2.LJ() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c1915930zqe.setValue(new C16R9(z2, z, this.c, t2));
                if (t2.LJ() != 0 && (function3 = this.a.f) != null) {
                    function3.invoke("request_biz_error", MapsKt__MapsKt.mapOf(TuplesKt.to("api_path", "/aweme/v2/saiyan/coupon/activity/want/"), TuplesKt.to("status_code", String.valueOf(t2.LJ())), TuplesKt.to("status_msg", t2.LJFF())), null);
                }
            }
        });
    }
}
