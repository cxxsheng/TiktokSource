package X;

import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.model.live.ECPromotionListTopData;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.1Gkp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public interface InterfaceC2345481Gkp {
    Observable<C2345451Gkm> LIZ(C2345431Gkk c2345431Gkk, int i, int i2, int i3, boolean z, boolean z2);

    Observable<ECPromotionListTopData> LIZIZ(String str, String str2, String str3, String str4);

    Observable<C0OQA> LIZJ(String str, C2345431Gkk c2345431Gkk, List<C1490130ols> list, Map<String, String> map);

    void LIZLLL(C2345431Gkk c2345431Gkk, int i, int i2, boolean z, IDisposableScope iDisposableScope, Function2 function2, Function0 function0);

    @Deprecated(message = "尽量不要直接调用此方法, 可以直接使用包含了向下重试能力的标准能力", replaceWith = @ReplaceWith(expression = "requestFirstPageDataWithProductBlockingCheck", imports = {}))
    void LJ(C2345431Gkk c2345431Gkk, int i, int i2, int i3, IDisposableScope iDisposableScope, Function3<? super Boolean, ? super Integer, ? super C2345451Gkm, Unit> function3);
}
