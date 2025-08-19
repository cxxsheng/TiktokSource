package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17kd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC21160417kd extends LiveRecyclableWidget {
    public final C21157217k7 a;
    public String b;
    public String c;
    public long d;
    public final CompositeDisposable e;
    public final C21156417jz f;
    public int g;
    public C21155217jn h;

    public abstract void Jg(InterfaceC21156717k2 interfaceC21156717k2);

    public abstract void Kg(long j);

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int Ig() {
        return ((Boolean) this.a.f.LJJI.c).booleanValue() ? 1 : 0;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        super.onDestroy();
        this.e.clear();
        C20878116gC.LIZJ("FirstRechargeSendLogFilter");
    }

    public AbstractC21160417kd(C21157217k7 dialogContext) {
        Intrinsics.checkNotNullParameter(dialogContext, "dialogContext");
        this.a = dialogContext;
        this.e = new CompositeDisposable();
        this.f = dialogContext.f;
        C21155217jn c21155217jn = C21155217jn.LJIILL;
        this.h = C21155217jn.LJIILL;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onLoad(Object[] objArr) {
        int i;
        C21157217k7 c21157217k7 = this.a;
        C21155217jn c21155217jn = c21157217k7.n;
        this.h = c21155217jn;
        this.d = c21155217jn.LIZLLL;
        this.b = c21155217jn.LIZIZ;
        this.c = c21155217jn.LJII;
        C21181417o1 c21181417o1 = c21155217jn.LJIIJ;
        if (c21181417o1 != null) {
            i = c21181417o1.LIZJ;
        } else {
            i = 0;
        }
        this.g = i;
        Observable<T> observableObserveOn = c21157217k7.f.LJJIIZ.observeOn(AndroidSchedulers.mainThread());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableObserveOn.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 279), 545)), this.e);
        RxUtilKt.LIZIZ(this.a.f.LJJIIZI.observeOn(AndroidSchedulers.mainThread()).compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 283), 549)), this.e);
        C20878116gC.LIZ("FirstRechargeSendLogFilter", new InterfaceC2359281HGx() { // from class: X.17ke
            @Override // X.InterfaceC2359281HGx
            public final void A1() {
            }

            @Override // X.InterfaceC2359281HGx
            public final void LJJJLIIL() {
            }

            @Override // X.InterfaceC2359281HGx
            public final void f9(String eventName, Map<String, String> params) {
                String str;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                switch (eventName.hashCode()) {
                    case -509835515:
                        if (!eventName.equals("livesdk_recharge_fail")) {
                            return;
                        }
                        break;
                    case 538882462:
                        if (!eventName.equals("livesdk_check_out_leave")) {
                            return;
                        }
                        break;
                    case 1125973814:
                        if (!eventName.equals("livesdk_check_out_show")) {
                            return;
                        }
                        break;
                    case 1380621232:
                        if (!eventName.equals("livesdk_recharge_leave")) {
                            return;
                        }
                        break;
                    case 1507583969:
                        if (!eventName.equals("livesdk_recharge_pay")) {
                            return;
                        }
                        break;
                    case 2009019068:
                        if (!eventName.equals("livesdk_recharge_success")) {
                            return;
                        }
                        break;
                    default:
                        return;
                }
                params.put("is_first_recharge", String.valueOf(this.a.Ig()));
                if (this.a.f.LIZJ()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                params.put("is_include_discount_package", str);
            }
        });
    }
}
