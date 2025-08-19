package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.gamecp.host_api.service.hybrid.GamecpSubscriberJsEvent;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* renamed from: X.11m9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public interface InterfaceC19641011m9 extends C0PEI {
    void cancelPreloadHybridCard(long j, String str, String str2);

    void clearHybridCard(String str, String str2, String str3);

    AnnieXLynxView createAnnieXLynxView(Context context, String str, Map<String, ? extends Object> map, Map<String, ? extends BaseStatefulMethod.Provider> map2, Map<String, ? extends BaseStatelessMethod<?, ?>> map3, String str2, Function1<? super Triple<Boolean, String, ? extends Object>, Unit> function1, AbstractC2323601Fqd abstractC2323601Fqd);

    List<Object> getBehaviorList();

    void getHybridCard(Context context, Map<String, ? extends Object> map, String str, String str2, Function3<? super View, ? super Boolean, ? super Triple<Boolean, String, ? extends Object>, Unit> function3);

    Triple<Boolean, String, Object> hookImageInterceptor(View view, String str);

    void initAnnieX(Context context, InterfaceC19717211yR interfaceC19717211yR);

    void initJsBridge();

    void onJSBridgeCreated(IJSBridgeManager iJSBridgeManager);

    void openMobileGame(Context context, String str, String str2, List<String> list, boolean z, String str3, String str4, Function1<? super Boolean, Unit> function1);

    void preloadHybridCard(Context context, long j, String str, String str2);

    Observable<GamecpSubscriberJsEvent> registerJsEventSubscriber(String str);

    void resetHybridCardStatus(String str, String str2, String str3);

    <T> void sendEventToAllJsBridges(String str, T t2);

    void sendJsEventToEventCenter(String str, Map<String, ? extends Object> map);

    void updateData(View view, Map<String, ? extends Object> map);
}
