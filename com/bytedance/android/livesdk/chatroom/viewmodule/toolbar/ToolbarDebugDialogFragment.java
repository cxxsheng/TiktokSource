package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import X.InterfaceC18534077p;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SimpleAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.api.IUtilsCommonService;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ToolbarDebugDialogFragment extends DialogFragment implements SceneInterface {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public InterfaceC18534077p mutexHelper;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarDebugDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ToolbarDebugDialogFragment";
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
        InterfaceC18534077p interfaceC18534077p = this.mutexHelper;
        InterfaceC18534077p interfaceC18534077p2 = null;
        if (interfaceC18534077p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mutexHelper");
            interfaceC18534077p = null;
        }
        Set<ExtendedToolbarButton> setKeySet = interfaceC18534077p.LIZIZ().keySet();
        ((TextView) _$_findCachedViewById(R.id._2_8_res_0x7f0abe10)).setText(buttonsString(setKeySet));
        TextView textView = (TextView) _$_findCachedViewById(R.id._3kr_res_0x7f0ac00e);
        InterfaceC18534077p interfaceC18534077p3 = this.mutexHelper;
        if (interfaceC18534077p3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mutexHelper");
        } else {
            interfaceC18534077p2 = interfaceC18534077p3;
        }
        textView.setText(buttonsString(CollectionsKt___CollectionsKt.subtract(interfaceC18534077p2.LJII().keySet(), setKeySet)));
        ((IUtilsCommonService) ServiceManager.LJIIJ(IUtilsCommonService.class)).showCenterToast("Bingo！");
    }

    public final void injectMutexHelper(InterfaceC18534077p mutexHelper) {
        Intrinsics.checkNotNullParameter(mutexHelper, "mutexHelper");
        this.mutexHelper = mutexHelper;
    }

    private final String buttonsString(Collection<? extends ExtendedToolbarButton> collection) {
        return CollectionsKt___CollectionsKt.joinToString$default(collection, null, "[", "]", 0, null, AFLambdaS355S0000000_3.get$arr$(386), 25, null);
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

    private final SimpleAdapter createSimpleAdapter(Collection<String> collection) {
        Context contextRequireContext = requireContext();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("item", it.next())));
        }
        return new SimpleAdapter(contextRequireContext, arrayList, android.R.layout.simple_list_item_1, new String[]{"item"}, new int[]{android.R.id.text1});
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.cp1), new ACListenerS40S0100000_2(this, 639));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.cp0), new ACListenerS41S0100000_3(this, 153));
        Spinner spinner = (Spinner) _$_findCachedViewById(R.id.ysl);
        InterfaceC18534077p interfaceC18534077p = this.mutexHelper;
        if (interfaceC18534077p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mutexHelper");
            interfaceC18534077p = null;
        }
        spinner.setAdapter((SpinnerAdapter) createSimpleAdapter(((LinkedHashMap) interfaceC18534077p.LIZJ().LIZIZ).keySet()));
        ((Spinner) _$_findCachedViewById(R.id.ysn)).setAdapter((SpinnerAdapter) createSimpleAdapter(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"VISIBLE", "GONE"})));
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
        if (this.mutexHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mutexHelper");
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3bb7, viewGroup, false);
    }
}
