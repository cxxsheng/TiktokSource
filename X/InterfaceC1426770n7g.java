package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.annie.api.bridge.FragmentStateFulProvider;
import com.bytedance.android.annie.api.bridge.RegisterPolicy;
import com.bytedance.android.annie.api.bridge.ShareInfo;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.IDataConverter;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0n7g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1426770n7g extends InterfaceC646602Xl {
    BaseStatefulMethod.Provider LJIJ(View view);

    Map LJJIII(RegisterPolicy registerPolicy);

    InterfaceC1539260q37 LJJIJ(FragmentActivity fragmentActivity, Fragment fragment);

    InterfaceC406220FpZ LJJJIL(JSBridgeManager jSBridgeManager, String str);

    void LJJJJIZL(ShareInfo shareInfo, FragmentActivity fragmentActivity);

    void LJJLIIIJJI(JsBridge2 jsBridge2);

    IDataConverter LJJLIIIJJIZ();

    InterfaceC1539430q3O LJJLL(IContainer iContainer, FragmentActivity fragmentActivity);

    List<Disposable> LJLJJI(Function2<? super String, Object, Unit> function2);

    InterfaceC1539430q3O LLIIJLIL(FragmentActivity fragmentActivity, HybridFragment hybridFragment);

    Map<String, BaseStatefulMethod.Provider> provideDefaultStatefulMethods(JsBridge2 jsBridge2, RegisterPolicy registerPolicy);

    Map<String, BaseStatelessMethod<?, ?>> provideDefaultStatelessMethods(JsBridge2 jsBridge2, RegisterPolicy registerPolicy);

    Map<String, FragmentStateFulProvider<? extends BaseStatefulMethod<?, ?>>> provideStateFulFragmentMethods(Fragment fragment);
}
