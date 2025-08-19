package X;

import X.C091V;
import X.C0GHO;
import X.C0GJ5;
import X.C0GJP;
import X.C0GSH;
import X.C0GSI;
import X.C676260QXt;
import X.C677850Qbc;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS46S0100000_9;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.im.infra.view.MaxHeightRecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct;
import com.ss.android.ugc.aweme.property.LoraMultiPortraitConfig;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.tools.view.widget.ViewPagerBottomSheetBehavior;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0GSI, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GSI extends UIScene<C0GSH, C1244104n6> {
    public final boolean a;
    public final boolean b;
    public final String c;
    public ViewGroup d;
    public ViewGroup e;
    public View f;
    public View g;
    public TextView h;
    public MaxHeightRecyclerView i;
    public GridLayoutManager j;
    public View k;
    public C0GSJ l;

    /* renamed from: m, reason: collision with root package name */
    public String f1571m;
    public String n;
    public ViewPagerBottomSheetBehavior<?> o;

    public C0GSI() {
        this(false, false, null);
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        String str = this.n;
        if (str != null) {
            C091V.LIZJ(str);
        }
    }

    public final void LLJJIJIIJIL() {
        View view = this.k;
        ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehavior = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dismissButton");
            view = null;
        }
        view.setAlpha(0.0f);
        ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehavior2 = this.o;
        if (viewPagerBottomSheetBehavior2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelBehavior");
        } else {
            viewPagerBottomSheetBehavior = viewPagerBottomSheetBehavior2;
        }
        viewPagerBottomSheetBehavior.setState(5);
        getUiActions().LIZ.invoke();
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [com.ss.android.ugc.aweme.servicimpl.aicreation.lora.switch.LoraMultiPortraitSwitchPanelScene$getMultiPortraitSwitchPanelAdapter$1] */
    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        int i;
        AiPortraitModelListResponse aiPortraitModelListResponse;
        AiPortraitUserModelStruct modelInfoImpl;
        List<AiPortraitModelStruct> modelListImpl;
        super.onActivityCreated(bundle);
        View viewRequireViewById = requireViewById(R.id.roc);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.k = viewRequireViewById;
        ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehavior = null;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById, new ACListenerS16S0200000_2(viewRequireViewById, this, 976));
        View viewRequireViewById2 = requireViewById(R.id.rob);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewRequireViewById2;
        this.d = viewGroup;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            viewGroup = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS40S0100000_2(viewGroup, 3744));
        View viewRequireViewById3 = requireViewById(R.id.ilh);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.g = viewRequireViewById3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById3, new ACListenerS40S0100000_2(this, 3745));
        View viewRequireViewById4 = requireViewById(R.id._2r8_res_0x7f0abae8);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        TextView textView = (TextView) viewRequireViewById4;
        this.h = textView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextBtn");
            textView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0200000_2(textView, this, 977));
        String str = this.c;
        if (str != null) {
            TextView textView2 = this.h;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nextBtn");
                textView2 = null;
            }
            textView2.setText(str);
        }
        View viewRequireViewById5 = requireViewById(R.id.qg7);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        this.f = viewRequireViewById5;
        if (this.a) {
            viewRequireViewById5.setVisibility(8);
        } else {
            viewRequireViewById5.setVisibility(0);
            View view = this.f;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("portraitManagerBtn");
                view = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS46S0100000_9(this, 20));
        }
        View viewRequireViewById6 = requireViewById(R.id.uc_);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById6, "requireViewById(...)");
        this.i = (MaxHeightRecyclerView) viewRequireViewById6;
        this.l = new C0GSJ(UGFileUtilsKt.getContext(), this.b, new InterfaceC1365705Ga() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.lora.switch.LoraMultiPortraitSwitchPanelScene$getMultiPortraitSwitchPanelAdapter$1
            @Override // X.InterfaceC1365705Ga
            public final boolean LIZJ() {
                int iLJFF;
                AiPortraitModelListResponse aiPortraitModelListResponse2 = this.LIZ.getUiStates().getState().LIZIZ;
                int iLIZ = -1;
                if (aiPortraitModelListResponse2 != null) {
                    iLJFF = C0GHO.LJFF(aiPortraitModelListResponse2);
                    iLIZ = C0GHO.LIZ(aiPortraitModelListResponse2);
                } else {
                    iLJFF = -1;
                }
                if (iLJFF <= 0 || Math.min(iLJFF, iLIZ) <= 0) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1365705Ga
            public final void LIZIZ() {
                int iLJFF;
                AiPortraitModelListResponse aiPortraitModelListResponse2 = this.LIZ.getUiStates().getState().LIZIZ;
                int iLIZ = -1;
                if (aiPortraitModelListResponse2 != null) {
                    iLJFF = C0GHO.LJFF(aiPortraitModelListResponse2);
                    iLIZ = C0GHO.LIZ(aiPortraitModelListResponse2);
                } else {
                    iLJFF = -1;
                }
                if (iLJFF <= 0) {
                    Activity activityRequireActivity = this.LIZ.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
                    C677850Qbc c677850Qbc = new C677850Qbc();
                    c677850Qbc.LIZ.LIZ = this.LIZ.getString(R.string.__res_0x7f1103e4);
                    c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
                    CreativeStyleToastFactory.LIZ(activityRequireActivity, c677850Qbc).show();
                    return;
                }
                int iMin = Math.min(iLJFF, iLIZ);
                if (iMin > 0) {
                    if (iMin < LoraMultiPortraitConfig.LIZ().LIZ()) {
                        Activity activityRequireActivity2 = this.LIZ.requireActivity();
                        Intrinsics.checkNotNullExpressionValue(activityRequireActivity2, "requireActivity(...)");
                        C677850Qbc c677850Qbc2 = new C677850Qbc();
                        c677850Qbc2.LIZ.LIZ = this.LIZ.getString(R.string.__res_0x7f1103e2, Integer.valueOf(iMin));
                        c677850Qbc2.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
                        CreativeStyleToastFactory.LIZ(activityRequireActivity2, c677850Qbc2).show();
                    }
                    String str2 = this.LIZ.n;
                    if (str2 != null) {
                        C091V.LIZJ(str2);
                    }
                    C0GSI c0gsi = this.LIZ;
                    IAIGCLoraService iAIGCLoraServiceAigcLoraService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aigcLoraService();
                    Activity activityRequireActivity3 = this.LIZ.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(activityRequireActivity3, "requireActivity(...)");
                    IAIGCLoraService.Business business = IAIGCLoraService.Business.Camera;
                    IAIGCLoraService.ICreateModelCallback iCreateModelCallback = new IAIGCLoraService.ICreateModelCallback() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.lora.switch.LoraMultiPortraitSwitchPanelScene$getMultiPortraitSwitchPanelAdapter$1$onClickAddModel$2
                        @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService.ICreateModelCallback
                        public void onFailed(Integer num) {
                        }

                        @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService.ICreateModelCallback
                        public void onSuccess(String str3, AiPortraitModelListResponse aiPortraitModelListResponse3) {
                            C0GJP.LJIIIIZZ(str3);
                        }

                        @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService.ICreateModelCallback
                        public boolean onPause(String str3, Function0<Unit> continuation) {
                            Intrinsics.checkNotNullParameter(continuation, "continuation");
                            continuation.invoke();
                            return false;
                        }
                    };
                    String str3 = this.LIZ.getUiStates().getState().LIZLLL;
                    String str4 = "";
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str5 = this.LIZ.getUiStates().getState().LIZJ;
                    if (str5 != null) {
                        str4 = str5;
                    }
                    c0gsi.n = iAIGCLoraServiceAigcLoraService.createModel(activityRequireActivity3, business, false, iCreateModelCallback, "开始制作形象", new IAIGCLoraService.MultiPortraitMobParam(str3, str4, "", C0GJ5.LIZ.intValue(), null, ""), this.LIZ.getUiStates().getState().LJFF);
                    return;
                }
                Activity activityRequireActivity4 = this.LIZ.requireActivity();
                Intrinsics.checkNotNullExpressionValue(activityRequireActivity4, "requireActivity(...)");
                C677850Qbc c677850Qbc3 = new C677850Qbc();
                c677850Qbc3.LIZ.LIZ = this.LIZ.getString(R.string.__res_0x7f1103e3);
                c677850Qbc3.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
                CreativeStyleToastFactory.LIZ(activityRequireActivity4, c677850Qbc3).show();
            }

            @Override // X.InterfaceC1365705Ga
            public final void LIZ(String str2) {
                C0GSI c0gsi = this.LIZ;
                c0gsi.f1571m = str2;
                c0gsi.getUiActions().LIZJ.invoke(str2);
            }
        });
        MaxHeightRecyclerView maxHeightRecyclerView = this.i;
        if (maxHeightRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            maxHeightRecyclerView = null;
        }
        maxHeightRecyclerView.setAdapter(this.l);
        if (!this.b && (aiPortraitModelListResponse = getUiStates().getState().LIZIZ) != null && (modelInfoImpl = aiPortraitModelListResponse.getModelInfoImpl()) != null && (modelListImpl = modelInfoImpl.getModelListImpl()) != null && modelListImpl.size() == 1) {
            i = 1;
        } else {
            i = 2;
        }
        this.j = new GridLayoutManager(requireSceneContext(), i);
        MaxHeightRecyclerView maxHeightRecyclerView2 = this.i;
        if (maxHeightRecyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            maxHeightRecyclerView2 = null;
        }
        GridLayoutManager gridLayoutManager = this.j;
        if (gridLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerViewLayoutManager");
            gridLayoutManager = null;
        }
        maxHeightRecyclerView2.setLayoutManager(gridLayoutManager);
        MaxHeightRecyclerView maxHeightRecyclerView3 = this.i;
        if (maxHeightRecyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            maxHeightRecyclerView3 = null;
        }
        maxHeightRecyclerView3.setMaxHeight((int) C04AB.LIZ(getActivity(), 510.0f));
        C0GSJ c0gsj = this.l;
        if (c0gsj != null) {
            MaxHeightRecyclerView maxHeightRecyclerView4 = this.i;
            if (maxHeightRecyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                maxHeightRecyclerView4 = null;
            }
            c0gsj.i = maxHeightRecyclerView4;
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.lora.switch.LoraMultiPortraitSwitchPanelScene$initObservers$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0GSH) obj).LIZIZ;
            }
        }, null, new ALambdaS893S0100000_9(this, 402), 2, null);
        ViewGroup viewGroup2 = this.d;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            viewGroup2 = null;
        }
        ViewGroup.LayoutParams layoutParams = viewGroup2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        ((CoordinatorLayout.LayoutParams) layoutParams).setBehavior(new ViewPagerBottomSheetBehavior(requireActivity()));
        ViewGroup viewGroup3 = this.d;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            viewGroup3 = null;
        }
        ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehaviorFrom = ViewPagerBottomSheetBehavior.from(viewGroup3);
        Intrinsics.checkNotNullExpressionValue(viewPagerBottomSheetBehaviorFrom, "from(...)");
        this.o = viewPagerBottomSheetBehaviorFrom;
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = -1.0f;
        ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehavior2 = this.o;
        if (viewPagerBottomSheetBehavior2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelBehavior");
        } else {
            viewPagerBottomSheetBehavior = viewPagerBottomSheetBehavior2;
        }
        viewPagerBottomSheetBehavior.setBottomSheetCallback(new AbstractC2260801DUd() { // from class: X.0GSM
            @Override // X.AbstractC2260801DUd
            public final void LIZJ(View bottomSheet, int i2) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (i2 != 4) {
                    if (i2 == 5) {
                        this.LIZ.LLJJIJIIJIL();
                        return;
                    }
                    return;
                }
                this.LIZ.LLJJIJIIJIL();
            }

            @Override // X.AbstractC2260801DUd
            public final void LIZIZ(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                Ref.FloatRef floatRef2 = floatRef;
                if (floatRef2.element == -1.0f) {
                    floatRef2.element = f;
                    return;
                }
                ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehavior3 = this.LIZ.o;
                if (viewPagerBottomSheetBehavior3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("panelBehavior");
                    viewPagerBottomSheetBehavior3 = null;
                }
                if (viewPagerBottomSheetBehavior3.getState() != 2 || f >= floatRef.element) {
                    return;
                }
                this.LIZ.LLJJIJIIJIL();
            }
        });
        viewPagerBottomSheetBehavior.setHideable(true);
        viewPagerBottomSheetBehavior.setState(5);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
    }

    public C0GSI(boolean z, boolean z2, String str) {
        this.a = z;
        this.b = z2;
        this.c = str;
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e4d, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.e = viewGroup;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            return null;
        }
        return viewGroup;
    }
}
