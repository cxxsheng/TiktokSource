package X;

import Y.AObjectS296S0100000_3;
import android.content.Context;
import android.net.Uri;
import android.view.Window;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.anniex.web.AnnieXWebKit;
import com.bytedance.android.live.lynx.api.Jsb2MethodFinder;
import com.bytedance.android.livesdkapi.depend.model.live.IBannerInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.07Yk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC1923107Yk {
    void LIZ(Object obj, Object obj2, String str);

    AnnieXWebKit LIZIZ(Context context, Uri uri, Object obj, Map map, Function1 function1, Function2 function2);

    SSWebView LIZJ(Object obj);

    AbstractC1625090sHY LIZLLL(boolean z, DataCenter dataCenter, Function0 function0, Function0 function02);

    void LJFF(AObjectS296S0100000_3 aObjectS296S0100000_3);

    InterfaceC1162204Zt<Boolean> LJII(DataCenter dataCenter);

    boolean LJIIIIZZ();

    void LJIIIZ(Object obj, Object obj2);

    void LJIIJ(DataCenter dataCenter, CompositeDisposable compositeDisposable, Function0<Unit> function0);

    InterfaceC1162204Zt<Boolean> LJIIJJI(DataCenter dataCenter);

    Jsb2MethodFinder LJIILIIL();

    Uri LJIILJJIL(Uri uri, DataCenter dataCenter);

    void LJIILL();

    void LJIILLIIL(BaseStatelessMethod baseStatelessMethod, Object obj, String str);

    void LJIIZILJ(DataCenter dataCenter);

    boolean LJIJ();

    void LJIJI(Object obj);

    void LJIJJ(Window window);

    Disposable LJIL(Function1<? super String, Unit> function1);

    Map<String, String> LJJ(DataCenter dataCenter);

    void LJJI(DataCenter dataCenter, IRoom iRoom, C1615840s2d c1615840s2d, LifecycleOwner lifecycleOwner, Function1<? super IBannerInfo, Unit> function1, Function1<? super Throwable, Unit> function12, Function0<Unit> function0);

    void dataMapping(String str, String str2, Map<String, String> map);

    HybridCard getHybridCard(Context context, Uri uri, CommonLifecycle commonLifecycle);

    MutableLiveData<String> getSeiUpdate();
}
