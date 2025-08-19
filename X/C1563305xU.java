package X;

import Y.AConsumerS91S0100000_3;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import org.json.JSONObject;

/* renamed from: X.05xU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1563305xU {
    public static void LIZ(final String str, InterfaceC1126604Mb interfaceC1126604Mb) {
        if (!C1559105wo.LIZ.getValue().booleanValue()) {
            return;
        }
        Observable map = Observable.just(str).map(new Function() { // from class: X.05xV
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return new JSONObject(str);
            }
        });
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        map.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3(interfaceC1126604Mb, 347), new C694602gf());
    }
}
