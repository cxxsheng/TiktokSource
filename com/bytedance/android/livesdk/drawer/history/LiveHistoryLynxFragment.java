package com.bytedance.android.livesdk.drawer.history;

import X.AbstractC1411000miF;
import X.C04YA;
import X.C1418650mua;
import X.C1418680mud;
import X.InterfaceC1418980mv7;
import X.InterfaceC285760B1v;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.drawer.history.LiveHistoryLynxFragment;
import com.bytedance.android.livesdkapi.jsb.IExternalBrowserService;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class LiveHistoryLynxFragment extends C04YA {
    public static boolean j;
    public static int k;
    public InterfaceC285760B1v c;
    public boolean d;
    public boolean e = true;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(389));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 685));
    public final C1418680mud h = new AbstractC1411000miF<C1418650mua, Object>() { // from class: X.0mud
        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
        public final void invoke(Object obj, CallContext context) {
            InterfaceC285760B1v interfaceC285760B1v;
            C1418650mua params = (C1418650mua) obj;
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(context, "context");
            if ("avatar".equals(params.LIZ())) {
                LiveHistoryLynxFragment liveHistoryLynxFragment = this.b;
                if (liveHistoryLynxFragment.d && (interfaceC285760B1v = liveHistoryLynxFragment.c) != null) {
                    interfaceC285760B1v.closeDialog();
                    return;
                }
                return;
            }
            LiveHistoryLynxFragment liveHistoryLynxFragment2 = this.b;
            if (!liveHistoryLynxFragment2.d) {
                return;
            }
            InterfaceC285760B1v interfaceC285760B1v2 = liveHistoryLynxFragment2.c;
            if (interfaceC285760B1v2 != null) {
                interfaceC285760B1v2.LIZ(false);
            }
            liveHistoryLynxFragment2.e = false;
        }
    };

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/drawer/history/LiveHistoryLynxFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveHistoryLynxFragment";
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        HybridCard hybridCardUV = uV();
        if (hybridCardUV != null) {
            hybridCardUV.release();
        }
        this.e = true;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        HybridCard hybridCardUV = uV();
        if (hybridCardUV != null) {
            hybridCardUV.visibleChange(false, "page");
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        HybridCard hybridCardUV = uV();
        if (hybridCardUV != null) {
            hybridCardUV.visibleChange(true, "page");
        }
    }

    public final HybridCard uV() {
        return (HybridCard) this.g.getValue();
    }

    public final void enterHistory() {
        if (this.d) {
            return;
        }
        InterfaceC285760B1v interfaceC285760B1v = this.c;
        if (interfaceC285760B1v != null) {
            interfaceC285760B1v.LIZ(true);
        }
        if (!this.e) {
            ((IExternalBrowserService) ServiceManager.LJIIJ(IExternalBrowserService.class)).enqueueEvent("webcast.history.refresh", new JSONObject());
            ALogger.i("LiveHistoryLynxFragment", "send webcast.history.refresh event");
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        int iHashCode;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            iHashCode = activity.hashCode();
        } else {
            iHashCode = 0;
        }
        k = iHashCode;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        HybridCard hybridCardUV = uV();
        if (hybridCardUV != null) {
            hybridCardUV.setJSBridgeListener(new InterfaceC1418980mv7() { // from class: X.0mv2
                @Override // X.InterfaceC1418980mv7
                public final void onJSBridgeCreated(IJSBridgeManager manager) {
                    Intrinsics.checkNotNullParameter(manager, "manager");
                    final LiveHistoryLynxFragment liveHistoryLynxFragment = this.a;
                    manager.registerMethod(liveHistoryLynxFragment.h.a, new BaseStatefulMethod.Provider() { // from class: X.0mv3
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            return liveHistoryLynxFragment.h;
                        }
                    });
                }
            });
        }
        HybridCard hybridCardUV2 = uV();
        if (hybridCardUV2 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("entrance", "drawer_hot");
            hybridCardUV2.load(null, linkedHashMap);
        }
        return uV();
    }
}
