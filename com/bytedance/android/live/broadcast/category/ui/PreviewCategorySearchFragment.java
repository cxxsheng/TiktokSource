package com.bytedance.android.live.broadcast.category.ui;

import X.C04YA;
import X.C1303204wd;
import X.C849740XEz;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.CategoryNode;
import com.bytedance.android.live.broadcast.api.model.CategoryScene;
import com.bytedance.android.live.broadcast.category.ui.PreviewCategorySearchFragment;
import com.bytedance.android.live.broadcast.category.viewmodel.PreviewCategoryViewModel;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.utils.DialogUIHelper;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS527S0200000_2;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes23.dex */
public final class PreviewCategorySearchFragment extends C04YA {
    public Map<Integer, View> c = new LinkedHashMap();
    public final Lazy d = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS328S0000000_30.get$arr$(116));
    public final Lazy e = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS833S0100000_2(this, 32));
    public final Lazy f = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS833S0100000_2(this, 33));
    public final Lazy g = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS833S0100000_2(this, 31));
    public boolean h;

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/broadcast/category/ui/PreviewCategorySearchFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PreviewCategorySearchFragment";
    }

    public final PreviewCategoryViewModel getMCategoryViewModel() {
        return (PreviewCategoryViewModel) this.f.getValue();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        C1303204wd.LIZ(getContext(), (EditText) _$_findCachedViewById(R.id.w8e));
        super.onDestroyView();
        ((LinkedHashMap) this.c).clear();
    }

    public final void onSearchEvent() {
        List<CategoryNode> list;
        ArrayList arrayList = new ArrayList();
        String string = ((EditText) _$_findCachedViewById(R.id.w8e)).getText().toString();
        HashMap<CategoryScene, List<CategoryNode>> value = getMCategoryViewModel().Yk1().getValue();
        if (value != null) {
            list = value.get(this.e.getValue());
        } else {
            list = null;
        }
        uV(string, arrayList, list);
        if (arrayList.isEmpty() && string.length() > 0) {
            uV("其他", arrayList, list);
        }
        ((C849740XEz) this.g.getValue()).setItems(arrayList);
        ((RecyclerView.Adapter) this.g.getValue()).notifyDataSetChanged();
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.swp), new ACListenerS40S0100000_2(this, 168));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.w_x_res_0x7f0a986a), new ACListenerS40S0100000_2(this, 169));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.w_3_res_0x7f0a9870), new ACListenerS40S0100000_2(this, 170));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.w8e), new ACListenerS40S0100000_2(this, 171));
        _$_findCachedViewById(R.id.xe_).setOverScrollMode(2);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 2);
        ((RecyclerView) _$_findCachedViewById(R.id.xe_)).setLayoutManager(gridLayoutManager);
        ((RecyclerView) _$_findCachedViewById(R.id.xe_)).setAdapter((RecyclerView.Adapter) this.g.getValue());
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.05VA
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i) {
                return 1;
            }
        });
        DialogUIHelper.INSTANCE.updateUI(true, new ALambdaS527S0200000_2(view, this, 2));
        ((TextView) _$_findCachedViewById(R.id.w8e)).addTextChangedListener(new TextWatcher() { // from class: X.05V8
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                LiveMode value;
                String str;
                InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl1;
                this.a.onSearchEvent();
                if (!TextUtils.isEmpty(((EditText) this.a._$_findCachedViewById(R.id.w8e)).getText())) {
                    ((ImageView) this.a._$_findCachedViewById(R.id.w_x_res_0x7f0a986a)).setVisibility(0);
                    PreviewCategorySearchFragment previewCategorySearchFragment = this.a;
                    if (!previewCategorySearchFragment.h) {
                        previewCategorySearchFragment.h = true;
                        PreviewWidgetContext previewWidgetContext = (PreviewWidgetContext) previewCategorySearchFragment.d.getValue();
                        if (previewWidgetContext == null || (interfaceC1162204ZtGl1 = previewWidgetContext.gl1()) == null || (value = interfaceC1162204ZtGl1.getValue()) == null) {
                            LiveData liveData = (LiveData) previewCategorySearchFragment.getMCategoryViewModel().f5595m.getValue();
                            if (liveData != null) {
                                value = (LiveMode) liveData.getValue();
                            } else {
                                value = null;
                            }
                        }
                        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
                        if (Intrinsics.areEqual(((LiveData) previewCategorySearchFragment.getMCategoryViewModel().n.getValue()).getValue(), Boolean.TRUE)) {
                            str = "live_room";
                        } else {
                            str = "live_start";
                        }
                        C2359291HGy.LIZLLL().sendLog("livesdk_search_input_panel_show", MapsKt__MapsKt.hashMapOf(TuplesKt.to("anchor_id", currentUserIdStr), TuplesKt.to("live_type", C0C7G.LIZ(value)), TuplesKt.to("request_page", str)), new Object[0]);
                        return;
                    }
                    return;
                }
                ((ImageView) this.a._$_findCachedViewById(R.id.w_x_res_0x7f0a986a)).setVisibility(8);
            }
        });
        _$_findCachedViewById(R.id.w8e).requestFocus();
        C1303204wd.LIZIZ(getContext(), (EditText) _$_findCachedViewById(R.id.w8e));
        this.h = false;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3858, viewGroup, false);
    }

    public static void uV(String str, ArrayList arrayList, List list) {
        if (!TextUtils.isEmpty(str) && list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                CategoryNode categoryNode = (CategoryNode) it.next();
                if (categoryNode.subCategories != null && (!r0.isEmpty())) {
                    uV(str, arrayList, categoryNode.subCategories);
                } else {
                    String str2 = categoryNode.title;
                    if (str2 != null && StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) str, false, 2, (Object) null)) {
                        arrayList.add(categoryNode);
                    }
                }
            }
        }
    }
}
