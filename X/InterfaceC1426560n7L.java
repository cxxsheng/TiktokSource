package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.annie.api.bridge.FragmentStateFulProvider;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.bridge.RegisterPolicy;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.AbstractBridge;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import io.reactivex.Observable;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Unit;

/* renamed from: X.0n7L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1426560n7L {
    InterfaceC1426920n7v LIZ(String str, JSBridgeManager jSBridgeManager);

    Observable LIZIZ(C1421400mz1 c1421400mz1);

    C1421150myc LIZJ(HybridDialog hybridDialog);

    C1421140myb LIZLLL(HybridDialog hybridDialog);

    InterfaceC945780abt createJsBridgeManager(Activity activity, AbstractBridge abstractBridge);

    Collection<AbstractC1419370mvk> getFactoryCollection();

    List<String> getSafeHostList();

    InterfaceC1426180n6j getStorageProcessor(Context context);

    void initPermissionCheck();

    void initTTLiveSdkJsb();

    <T extends LiveRecyclableWidget> Class<T> provideBridgeSupportWidgetClass();

    BaseStatefulMethod<?, ?> provideClipMethod(View view);

    Map<String, BaseStatefulMethod.Provider> provideDefaultStatefulMethods(JsBridge2 jsBridge2, RegisterPolicy registerPolicy);

    Map<String, BaseStatelessMethod<?, ?>> provideDefaultStatelessMethods(JsBridge2 jsBridge2, RegisterPolicy registerPolicy);

    C0QFR provideGetLiveNtpTimeMethod(DataCenter dataCenter);

    BaseStatefulMethod<?, ?> provideRegisterMessageLatchMethod(DataCenter dataCenter);

    Map<String, BaseStatefulMethod.Provider> provideRegisterMessageMethodInFeed(MessageHub messageHub);

    BaseStatefulMethod<?, ?> provideRegisterWRDSMethod(DataCenter dataCenter);

    Map<String, FragmentStateFulProvider<? extends BaseStatefulMethod<?, ?>>> provideStateFulFragmentMethods(Fragment fragment);

    void registerDataShare();

    Observable<Unit> registerExternalMethodFactory(AbstractC1419370mvk abstractC1419370mvk);

    Observable<C18485075s> registerJsEventSubscriber(String str);

    void registerXBridgeMethods(IJSBridgeManager iJSBridgeManager, String str);

    <T> void sendEventToAllJsBridges(String str, T t2);
}
