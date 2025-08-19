package com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.search;

import X.AbstractC1472880oK3;
import X.AbstractC1472900oK5;
import X.AbstractC1473190oKY;
import X.C04YA;
import X.C0E5W;
import X.C1302904wa;
import X.C1468990oDm;
import X.C1473170oKW;
import X.C1473220oKb;
import X.C1473780oLV;
import X.C268930AZc;
import X.C285300B0b;
import X.InterfaceC1428300nA9;
import X.InterfaceC1469010oDo;
import X.InterfaceC1473810oLY;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS53S0100000_16;
import Y.ACListenerS67S0100000_30;
import Y.AConsumerS117S0100000_30;
import Y.AObjectS167S0100000_30;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model.MiniAppEntranceCell;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.search.MiniAppChooseSearchViewModel;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.search.respository.MiniAppChooseSearchRepository;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.scope.MiniAppChooseScope;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.utils.MutableMember;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS155S1100000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public final class MiniAppChooseSearchFragment extends C04YA implements InterfaceC1469010oDo {
    public static final /* synthetic */ int j = 0;
    public MiniAppChooseScope d;
    public MiniAppChooseSearchViewModel e;
    public C1473780oLV<MiniAppEntranceCell> h;
    public Map<Integer, View> c = new LinkedHashMap();
    public final Lazy f = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 585));
    public final Lazy g = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 586));

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/openplatform/impl/miniappanchor/choose/page/search/MiniAppChooseSearchFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MiniAppChooseSearchFragment";
    }

    public final void hideLoading() {
        ((LiveDoubleColorBallAnimationView) _$_findCachedViewById(R.id.loading_view)).setVisibility(8);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        InterfaceC1428300nA9 container;
        super.onDestroy();
        MiniAppChooseScope miniAppChooseScope = this.d;
        if (miniAppChooseScope != null && (container = miniAppChooseScope.getContainer()) != null) {
            container.Ds(this);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        C1302904wa.LIZ(getContext(), _$_findCachedViewById(R.id.w8e));
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        MiniAppChooseSearchRepository miniAppChooseSearchRepository;
        LinkedList<String> linkedList;
        super.onDestroyView();
        MiniAppChooseSearchViewModel miniAppChooseSearchViewModel = this.e;
        if (miniAppChooseSearchViewModel != null && (miniAppChooseSearchRepository = miniAppChooseSearchViewModel.c) != null && (linkedList = miniAppChooseSearchRepository.b.LIZ) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("save history list: ");
            sb.append(Arrays.toString(linkedList.toArray()));
            C268930AZc.LIZJ("choose_search", StringBuilderCache.release(sb));
            C285300B0b c285300B0b = miniAppChooseSearchRepository.a;
            c285300B0b.getClass();
            c285300B0b.LIZ.LJIIJ(GsonProtectorUtils.toJson(C0E5W.LIZJ, linkedList), c285300B0b.LIZIZ);
        }
        ((LinkedHashMap) this.c).clear();
    }

    public final void uV() {
        MiniAppChooseSearchViewModel miniAppChooseSearchViewModel;
        long j2;
        Disposable disposableSubscribe;
        String keyword = StringsKt__StringsKt.trim((CharSequence) ((EditText) _$_findCachedViewById(R.id.w8e)).getText().toString()).toString();
        if (!TextUtils.isEmpty(keyword) && (miniAppChooseSearchViewModel = this.e) != null) {
            Intrinsics.checkNotNullParameter(keyword, "keyword");
            miniAppChooseSearchViewModel.e.setValue(new C1473170oKW<>(C1473220oKb.LIZ));
            MiniAppChooseSearchRepository miniAppChooseSearchRepository = miniAppChooseSearchViewModel.c;
            if (miniAppChooseSearchRepository != null) {
                if (C1468990oDm.LIZLLL(miniAppChooseSearchViewModel.b)) {
                    j2 = 2;
                } else {
                    j2 = 1;
                }
                Observable<List<MiniAppEntranceCell>> observableLJI = miniAppChooseSearchRepository.LJI(j2, miniAppChooseSearchViewModel.getRoomId(), keyword);
                if (observableLJI != null && (disposableSubscribe = observableLJI.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS155S1100000_30(miniAppChooseSearchViewModel, keyword, 8), 385), new AConsumerS117S0100000_30((Function1) new ALambdaS155S1100000_30(keyword, miniAppChooseSearchViewModel, 9), 385))) != null) {
                    miniAppChooseSearchViewModel.a.LIZ(disposableSubscribe);
                }
            }
        }
    }

    @Override // X.InterfaceC1469010oDo
    public final void O(int i) {
        if (i != 0) {
            C1302904wa.LIZ(getContext(), _$_findCachedViewById(R.id.w8e));
        }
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
    public final void onCreate(Bundle bundle) {
        InterfaceC1428300nA9 container;
        super.onCreate(bundle);
        MiniAppChooseScope miniAppChooseScope = this.d;
        AbstractC1472900oK5 abstractC1472900oK5 = (AbstractC1472900oK5) ViewModelProviders.of(this).get(MiniAppChooseSearchViewModel.class);
        abstractC1472900oK5.b = miniAppChooseScope;
        if (miniAppChooseScope != null) {
            abstractC1472900oK5.Yk1();
        }
        this.e = (MiniAppChooseSearchViewModel) abstractC1472900oK5;
        MiniAppChooseScope miniAppChooseScope2 = this.d;
        if (miniAppChooseScope2 != null && (container = miniAppChooseScope2.getContainer()) != null) {
            container.oG(this);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        MiniAppChooseSearchRepository miniAppChooseSearchRepository;
        LinkedList<String> linkedList;
        MutableLiveData<C1473170oKW<AbstractC1473190oKY>> mutableLiveData;
        MutableLiveData<LinkedList<String>> mutableLiveData2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        hideLoading();
        ((AbstractC1472880oK3) _$_findCachedViewById(R.id.error_view)).D1();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.xfy), new ACListenerS40S0100000_2(this, 453));
        ((TextView) _$_findCachedViewById(R.id.w8e)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0oKX
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (i == 3) {
                    this.a.uV();
                }
                return true;
            }
        });
        ((TextView) _$_findCachedViewById(R.id.w8e)).addTextChangedListener(new TextWatcher() { // from class: X.0oKU
            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable s) {
                boolean z;
                Intrinsics.checkNotNullParameter(s, "s");
                if (s.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ((ImageView) this.a._$_findCachedViewById(R.id.du__res_0x7f0a1d2c)).setVisibility(4);
                } else {
                    ((ImageView) this.a._$_findCachedViewById(R.id.du__res_0x7f0a1d2c)).setVisibility(0);
                }
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                int size;
                MiniAppChooseSearchRepository miniAppChooseSearchRepository2;
                LinkedList<String> linkedList2;
                Intrinsics.checkNotNullParameter(s, "s");
                ((AbstractC1472880oK3) this.a._$_findCachedViewById(R.id.error_view)).D1();
                this.a.hideLoading();
                this.a._$_findCachedViewById(R.id.xfe).setVisibility(8);
                this.a._$_findCachedViewById(R.id.w9__res_0x7f0a97d8).setVisibility(0);
                MiniAppChooseSearchViewModel miniAppChooseSearchViewModel = this.a.e;
                if (miniAppChooseSearchViewModel != null && (miniAppChooseSearchRepository2 = miniAppChooseSearchViewModel.c) != null && (linkedList2 = miniAppChooseSearchRepository2.b.LIZ) != null) {
                    size = linkedList2.size();
                } else {
                    size = 0;
                }
                if (size >= 1) {
                    this.a._$_findCachedViewById(R.id.dux).setVisibility(0);
                } else {
                    this.a._$_findCachedViewById(R.id.dux).setVisibility(8);
                }
            }
        });
        _$_findCachedViewById(R.id.w8e).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.055Y
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                if (z) {
                    Editable text = ((EditText) this.a._$_findCachedViewById(R.id.w8e)).getText();
                    Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                    if (text.length() == 0) {
                        ((ImageView) this.a._$_findCachedViewById(R.id.du__res_0x7f0a1d2c)).setVisibility(4);
                        return;
                    } else {
                        ((ImageView) this.a._$_findCachedViewById(R.id.du__res_0x7f0a1d2c)).setVisibility(0);
                        return;
                    }
                }
                ((ImageView) this.a._$_findCachedViewById(R.id.du__res_0x7f0a1d2c)).setVisibility(4);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.du__res_0x7f0a1d2c), new ACListenerS40S0100000_2(this, 454));
        ((ImageView) _$_findCachedViewById(R.id.du__res_0x7f0a1d2c)).setVisibility(4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.c2o), new ACListenerS53S0100000_16(this, 10));
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.w9__res_0x7f0a97d8);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setStackFromEnd(true);
        linearLayoutManager.setReverseLayout(true);
        recyclerView.setLayoutManager(linearLayoutManager);
        ((RecyclerView) _$_findCachedViewById(R.id.w9__res_0x7f0a97d8)).setAdapter((RecyclerView.Adapter) this.f.getValue());
        _$_findCachedViewById(R.id.w9__res_0x7f0a97d8).setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.dux), new ACListenerS67S0100000_30(this, 26));
        _$_findCachedViewById(R.id.xfe).setOverScrollMode(2);
        ((RecyclerView) _$_findCachedViewById(R.id.xfe)).setLayoutManager(new LinearLayoutManager(getContext()));
        ((RecyclerView) _$_findCachedViewById(R.id.xfe)).setAdapter((RecyclerView.Adapter) this.g.getValue());
        _$_findCachedViewById(R.id.xfe).setVisibility(8);
        this.h = new C1473780oLV<>((RecyclerView) _$_findCachedViewById(R.id.xfe), 1, 1, new InterfaceC1473810oLY<MiniAppEntranceCell>() { // from class: X.0oJx
            @Override // X.InterfaceC1473810oLY
            public final boolean LIZIZ(MiniAppEntranceCell miniAppEntranceCell, MiniAppEntranceCell miniAppEntranceCell2) {
                MiniAppEntranceCell newVisibleData = miniAppEntranceCell;
                MiniAppEntranceCell oldVisibleData = miniAppEntranceCell2;
                Intrinsics.checkNotNullParameter(newVisibleData, "newVisibleData");
                Intrinsics.checkNotNullParameter(oldVisibleData, "oldVisibleData");
                return Intrinsics.areEqual(newVisibleData.e, oldVisibleData.e);
            }

            @Override // X.InterfaceC1473810oLY
            public final void LIZ(int i, Object obj) {
                MiniAppEntranceCell data = (MiniAppEntranceCell) obj;
                Intrinsics.checkNotNullParameter(data, "data");
                if (C1468990oDm.LIZ(this.LIZ.d) != null) {
                    String str = data.e;
                    if (str == null) {
                        str = "";
                    }
                    C1469180oE5.LIZJ(str, C1472850oK0.LIZ(data.d), C1468990oDm.LIZLLL(this.LIZ.d), Integer.valueOf(i), data.getRecommendReason());
                }
            }
        });
        _$_findCachedViewById(R.id.w8e).setFocusable(true);
        _$_findCachedViewById(R.id.w8e).setFocusableInTouchMode(true);
        _$_findCachedViewById(R.id.w8e).requestFocus();
        Context context = getContext();
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.w8e);
        if (context != null && view_$_findCachedViewById != null) {
            try {
                view_$_findCachedViewById.requestFocus();
                Object systemService = context.getSystemService("input_method");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                ((InputMethodManager) systemService).showSoftInput(view_$_findCachedViewById, 2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.ba.ut.KeyboardUtils", "skey", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        MiniAppChooseSearchViewModel miniAppChooseSearchViewModel = this.e;
        if (miniAppChooseSearchViewModel != null && (mutableLiveData2 = miniAppChooseSearchViewModel.d) != null) {
            mutableLiveData2.observe(getViewLifecycleOwner(), new AObjectS167S0100000_30(this, 54));
        }
        MiniAppChooseSearchViewModel miniAppChooseSearchViewModel2 = this.e;
        if (miniAppChooseSearchViewModel2 != null && (mutableLiveData = miniAppChooseSearchViewModel2.e) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new AObjectS167S0100000_30(this, 55));
        }
        MiniAppChooseSearchViewModel miniAppChooseSearchViewModel3 = this.e;
        if (miniAppChooseSearchViewModel3 != null && (miniAppChooseSearchRepository = miniAppChooseSearchViewModel3.c) != null) {
            MutableMember<LinkedList<String>> mutableMember = miniAppChooseSearchRepository.b;
            C285300B0b c285300B0b = miniAppChooseSearchRepository.a;
            c285300B0b.getClass();
            try {
                String strLJII = c285300B0b.LIZ.LJII(c285300B0b.LIZIZ, "");
                if (strLJII != null && !StringsKt__StringsKt.isBlank(strLJII)) {
                    Object objFromJson = GsonProtectorUtils.fromJson(C0E5W.LIZJ, strLJII, new TypeToken<LinkedList<String>>() { // from class: X.089D
                    }.getType());
                    Intrinsics.checkNotNull(objFromJson);
                    linkedList = (LinkedList) objFromJson;
                } else {
                    linkedList = new LinkedList<>();
                }
            } catch (JsonSyntaxException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.o.im.min6.cho1.pag.sea.min166", "lohisli", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                C268930AZc.LIZIZ("choose_search", "load local history list error", e2);
                linkedList = new LinkedList<>();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load history list success: ");
            sb.append(Arrays.toString(linkedList.toArray()));
            C268930AZc.LIZJ("choose_search", StringBuilderCache.release(sb));
            mutableMember.LIZ(linkedList);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3f6d, viewGroup, false);
    }
}
