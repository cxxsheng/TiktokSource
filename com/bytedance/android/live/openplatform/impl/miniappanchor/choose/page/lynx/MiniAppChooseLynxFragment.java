package com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.lynx;

import X.AbstractC1472990oKE;
import X.C1461930o2O;
import X.C1462200o2p;
import X.C1470080oFX;
import X.C1473370oKq;
import X.InterfaceC1162704Zy;
import X.InterfaceC1428300nA9;
import X.InterfaceC1469010oDo;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.broadcastgame.api.model.response.MiniAppEntrancePermissionResponse;
import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.scope.MiniAppChooseScope;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class MiniAppChooseLynxFragment extends AbstractC1472990oKE implements InterfaceC1469010oDo {
    public static final /* synthetic */ int j = 0;
    public MiniAppChooseScope e;
    public ViewGroup f;
    public HybridCard g;
    public String h = "";

    @Override // X.AbstractC1472990oKE, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/openplatform/impl/miniappanchor/choose/page/lynx/MiniAppChooseLynxFragment";
    }

    @Override // X.AbstractC1472990oKE, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MiniAppChooseLynxFragment";
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        HybridCard hybridCard = this.g;
        if (hybridCard != null) {
            hybridCard.sendJsEvent("onShow", "{}");
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        InterfaceC1428300nA9 container;
        super.onDestroy();
        MiniAppChooseScope miniAppChooseScope = this.e;
        if (miniAppChooseScope != null && (container = miniAppChooseScope.getContainer()) != null) {
            container.Ds(this);
        }
        ViewGroup viewGroup = this.f;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        HybridCard hybridCard = this.g;
        if (hybridCard != null) {
            hybridCard.release();
        }
    }

    @Override // X.AbstractC1472990oKE
    public final void loadData() {
        C1470080oFX c1470080oFXLIZIZ = C1473370oKq.LIZIZ(PerformanceScene.CHOOSE_PAGE_LYNX);
        ALambdaS861S0100000_30 aLambdaS861S0100000_30 = new ALambdaS861S0100000_30(this, 584);
        synchronized (c1470080oFXLIZIZ) {
            c1470080oFXLIZIZ.LJIIL(null, "list_request_data_begin");
            aLambdaS861S0100000_30.invoke();
            c1470080oFXLIZIZ.LJIIL(null, "list_request_data_end");
        }
    }

    @Override // X.InterfaceC1469010oDo
    public final void O(int i) {
        HybridCard hybridCard;
        if (i != 0 && (hybridCard = this.g) != null) {
            hybridCard.sendJsEvent("onTalentTabChange", "{}");
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String str;
        InterfaceC1428300nA9 container;
        InterfaceC1162704Zy<MiniAppEntrancePermissionResponse> interfaceC1162704ZyAl1;
        MiniAppEntrancePermissionResponse value;
        Map<String, String> map;
        super.onCreate(bundle);
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        if (c1462200o2pLIZ == null || (interfaceC1162704ZyAl1 = c1462200o2pLIZ.al1()) == null || (value = interfaceC1162704ZyAl1.getValue()) == null || (map = value.url_list) == null || (str = map.get("talent_h5_url")) == null) {
            str = "";
        }
        this.h = str;
        MiniAppChooseScope miniAppChooseScope = this.e;
        if (miniAppChooseScope != null && (container = miniAppChooseScope.getContainer()) != null) {
            container.oG(this);
        }
        if (bundle == null) {
            C1473370oKq.LIZIZ(PerformanceScene.CHOOSE_PAGE_LYNX).LJIILL();
        } else {
            C1473370oKq.LIZIZ(PerformanceScene.CHOOSE_PAGE_LYNX).LJIILJJIL();
        }
    }

    @Override // X.AbstractC1472990oKE, X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qba);
        super.onViewCreated(view, bundle);
        C1473370oKq.LIZIZ(PerformanceScene.CHOOSE_PAGE_LYNX).LJIIL(null, "view_created");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3f6b, viewGroup, false);
    }
}
