package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.debug;

import X.C1888507Lc;
import X.InterfaceC1953607eF;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.ContainerContextEnv;
import com.bytedance.android.livesdkapi.api.IUtilsCommonService;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class NewToolbarDebugDialogFragment extends DialogFragment implements SceneInterface {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public ContainerContextEnv env;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/container/debug/NewToolbarDebugDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "NewToolbarDebugDialogFragment";
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        refreshButtonLists();
    }

    public final void refreshButtonLists() {
        InterfaceC1953607eF<C1888507Lc> interfaceC1953607eF;
        List<C1888507Lc> listLIZIZ;
        InterfaceC1953607eF<C1888507Lc> interfaceC1953607eF2;
        List<C1888507Lc> listLIZIZ2;
        ContainerContextEnv containerContextEnv = this.env;
        if (containerContextEnv != null && (interfaceC1953607eF2 = containerContextEnv.e) != null && (listLIZIZ2 = interfaceC1953607eF2.LIZIZ("showing")) != null) {
            ((TextView) _$_findCachedViewById(R.id._2_8_res_0x7f0abe10)).setText(buttonsString(listLIZIZ2));
        }
        ContainerContextEnv containerContextEnv2 = this.env;
        if (containerContextEnv2 != null && (interfaceC1953607eF = containerContextEnv2.e) != null && (listLIZIZ = interfaceC1953607eF.LIZIZ("ready")) != null) {
            ((TextView) _$_findCachedViewById(R.id._3kr_res_0x7f0ac00e)).setText(buttonsString(listLIZIZ));
        }
        ((IUtilsCommonService) ServiceManager.LJIIJ(IUtilsCommonService.class)).showCenterToast("Bingo！");
    }

    public final void injectEnv(ContainerContextEnv env) {
        Intrinsics.checkNotNullParameter(env, "env");
        this.env = env;
    }

    private final String buttonsString(List<C1888507Lc> list) {
        return CollectionsKt___CollectionsKt.joinToString$default(list, null, "[", "]", 0, null, AFLambdaS355S0000000_3.get$arr$(393), 25, null);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.cp1), new ACListenerS40S0100000_2(this, 641));
        TextView textView = (TextView) _$_findCachedViewById(R.id._0d__res_0x7f0aac0f);
        String tag = getTag();
        if (tag == null) {
            tag = "{nil}";
        }
        textView.setText(tag);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3bb8, viewGroup, false);
    }
}
