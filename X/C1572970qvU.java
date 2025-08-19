package X;

import android.graphics.Rect;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0qvU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1572970qvU<T> implements Observer {
    public static final C1572970qvU<T> a = new C1572970qvU<>();

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Map<String, Rect> mapEmptyMap;
        Object obj2 = ((C1573140qvl) obj).LIZ;
        if (!(obj2 instanceof Map) || (mapEmptyMap = (Map) obj2) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        SplashAdLogger.SHOW.i("EcGoodsCardsPresenter", "LynxView Params received");
        SplashAdServices.LJI().LIZIZ(mapEmptyMap);
    }
}
