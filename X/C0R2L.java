package X;

import X.C0R2L;
import X.C0XNL;
import X.C13384055n;
import X.C20342614c1;
import X.C2273811DsW;
import X.C682710QjS;
import X.FragmentC2273241Drb;
import X.InterfaceC697870RIw;
import X.InterfaceC697880RIx;
import Y.ACListenerS46S0100000_9;
import Y.AObjectS286S0100000_16;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.dylite.theme.ThemeMobHelper;
import com.ss.android.ugc.aweme.shortvideo.dylite.theme.adapter.CenterLinearLayoutManager;
import com.ss.android.ugc.aweme.shortvideo.dylite.theme.adapter.ThemeListAdapter;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordPermissionActivity;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS18S1101000_16;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS953S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;

/* renamed from: X.0R2L, reason: invalid class name */
/* loaded from: classes9.dex */
public class C0R2L extends AbstractC2274651Dts implements BaseJediView, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] r;
    public final InterfaceC2276231DwQ a;
    public final ObjectContainer b;
    public TextView c;
    public RecyclerView d;
    public ThemeListAdapter e;
    public LinearLayout f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680150QfK i;
    public final C680150QfK j;
    public C0R2P k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public C703340Rbd f2056m;
    public final CompositeDisposable n;
    public final C680150QfK o;
    public final C680510Qfu p;
    public final C428400GkF q;

    public int LLJJIJIL() {
        return R.layout.__res_0x7f0d4452;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    public final C0R2M LLJJIJIIJIL() {
        return (C0R2M) this.l.getValue(this, r[4]);
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.o.getValue(this, r[5]);
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        ((InterfaceC690730QwO) this.i.getValue(this, r[2])).h9(false);
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        C0GX3 c0gx3;
        C0GX3 c0gx32;
        super.onDestroyView();
        this.n.clear();
        if (requireActivity() instanceof C0GX3) {
            ComponentCallbacks2 componentCallbacks2RequireActivity = requireActivity();
            if ((componentCallbacks2RequireActivity instanceof C0GX3) && (c0gx32 = (C0GX3) componentCallbacks2RequireActivity) != null) {
                c0gx32.LJJIJIIJIL(this.q);
                return;
            }
            return;
        }
        Object objLJII = this.b.LJII(null, InterfaceC688550Qss.class);
        if (!(objLJII instanceof C0GX3) || (c0gx3 = (C0GX3) objLJII) == null) {
            return;
        }
        c0gx3.LJJIJIIJIL(this.q);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0R2L.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0R2L.class, "newBottomRootApi", "getNewBottomRootApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/NewBottomTabRootApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C0R2L.class, "recordControlProgressRootApi", "getRecordControlProgressRootApi()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C0R2L.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C0R2L.class, "themeTabApiComponent", "getThemeTabApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/dylite/theme/ThemeTabApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C0R2L.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C0R2L.class, "backToRecordApiComponent", "getBackToRecordApiComponent()Lcom/ss/android/ugc/gamora/recorder/backtorecord/BackToRecordApiComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        r = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LLJJJIL(List<? extends Object> list) {
        ThemeListAdapter themeListAdapter = this.e;
        if (themeListAdapter != null) {
            themeListAdapter.d = list;
            themeListAdapter.notifyDataSetChanged();
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        C0GX3 c0gx3;
        C0GX3 c0gx32;
        super.onActivityCreated(bundle);
        if (requireActivity() instanceof C0GX3) {
            ComponentCallbacks2 componentCallbacks2RequireActivity = requireActivity();
            if ((componentCallbacks2RequireActivity instanceof C0GX3) && (c0gx32 = (C0GX3) componentCallbacks2RequireActivity) != null) {
                c0gx32.LJJLIL(this.q);
                return;
            }
            return;
        }
        Object objLJII = this.b.LJII(null, InterfaceC688550Qss.class);
        if (!(objLJII instanceof C0GX3) || (c0gx3 = (C0GX3) objLJII) == null) {
            return;
        }
        c0gx3.LJJLIL(this.q);
    }

    public void LLJJJ(ViewGroup view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.d = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0f9_res_0x7f0aac5e);
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.e = new ThemeListAdapter((FragmentActivity) activity, this.b, 0);
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new CenterLinearLayoutManager(getActivity()));
        }
        RecyclerView recyclerView2 = this.d;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.e);
        }
        C0R2T c0r2t = new C0R2T();
        RecyclerView recyclerView3 = this.d;
        if (recyclerView3 != null) {
            recyclerView3.addOnScrollListener(c0r2t.LIZLLL);
        }
        c0r2t.LIZJ = new C0R2U() { // from class: X.0R2R
            @Override // X.C0R2U
            public final void LIZ() {
            }

            @Override // X.C0R2U
            public final void LIZIZ(int i) {
                C0R2S c0r2s;
                List<C0R2S> list;
                ThemeListAdapter themeListAdapter = this.LIZ.e;
                String str = null;
                if (themeListAdapter != null && (list = themeListAdapter.d) != null) {
                    c0r2s = list.get(i);
                } else {
                    c0r2s = null;
                }
                ShortVideoContext shortVideoContext = this.LIZ.getShortVideoContext();
                if (c0r2s != null) {
                    str = c0r2s.LJII;
                }
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                CreativeMonitorExperiment.LJII("show_concept", new ALambdaS18S1101000_16(shortVideoContext, i, str, 6));
                if (ABManager.getInstance().getIntValue(true, "rapid_tool_theme_version", 31744, 0) == 0) {
                    ThemeMobHelper.LJ(this.LIZ.getShortVideoContext(), c0r2s);
                }
            }
        };
    }

    public final void LLJJL(CommonUiState uiState) {
        CharSequence text;
        CharSequence text2;
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        C703340Rbd c703340Rbd = this.f2056m;
        LinearLayout linearLayout = null;
        if (c703340Rbd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageStateView");
            c703340Rbd = null;
        }
        c703340Rbd.setState((Enum) uiState);
        int i = C0MAF.LIZ[uiState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                LinearLayout linearLayout2 = this.f;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("duetLL");
                } else {
                    linearLayout = linearLayout2;
                }
                linearLayout.setVisibility(0);
                RecyclerView recyclerView = this.d;
                if (recyclerView != null) {
                    recyclerView.setVisibility(0);
                    return;
                }
                return;
            }
            TextView textView = this.c;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("themeTitleTv");
                textView = null;
            }
            textView.setBackground(null);
            TextView textView2 = this.c;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("themeTitleTv");
                textView2 = null;
            }
            if (C0R2J.LIZ()) {
                text2 = getString(R.string.__res_0x7f118b12);
            } else {
                text2 = getText(R.string.__res_0x7f118b0f);
            }
            textView2.setText(text2);
            LinearLayout linearLayout3 = this.f;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("duetLL");
            } else {
                linearLayout = linearLayout3;
            }
            linearLayout.setVisibility(8);
            RecyclerView recyclerView2 = this.d;
            if (recyclerView2 == null) {
                return;
            }
            recyclerView2.setVisibility(8);
            return;
        }
        TextView textView3 = this.c;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("themeTitleTv");
            textView3 = null;
        }
        textView3.setBackground(null);
        TextView textView4 = this.c;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("themeTitleTv");
            textView4 = null;
        }
        if (C0R2J.LIZ()) {
            text = getString(R.string.__res_0x7f118b12);
        } else {
            text = getText(R.string.__res_0x7f118b0f);
        }
        textView4.setText(text);
        LinearLayout linearLayout4 = this.f;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("duetLL");
        } else {
            linearLayout = linearLayout4;
        }
        linearLayout.setVisibility(8);
        RecyclerView recyclerView3 = this.d;
        if (recyclerView3 == null) {
            return;
        }
        recyclerView3.setVisibility(8);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0GkF] */
    public C0R2L(InterfaceC2276231DwQ backPressedListener, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(backPressedListener, "backPressedListener");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = backPressedListener;
        this.b = diContainer;
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC685800QoR.class);
        this.i = C680170QfM.LIZ(diContainer, InterfaceC690730QwO.class);
        this.j = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.l = C680170QfM.LIZ(diContainer, C0R2M.class);
        this.n = new CompositeDisposable();
        this.o = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.p = new C680510Qfu(diContainer);
        this.q = new C0GR3() { // from class: X.0GkF
            @Override // X.C0GR3
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                if (i == 4 && this.a.isVisible()) {
                    C0R2L c0r2l = this.a;
                    C0GRP c0grp = (C0GRP) c0r2l.p.getValue(c0r2l, C0R2L.r[6]);
                    if (c0grp != null) {
                        ToolsLogUtil.d(C418110GKw.LIZIZ, "MvChoosePhotoBottomTabScene back to record invoked");
                        c0grp.fr();
                        return true;
                    }
                    return true;
                }
                return false;
            }
        };
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Scene parentScene;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, LLJJIJIL(), container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        final ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._0fv_res_0x7f0aac50);
        imageView.setImageResource(R.drawable.__res_0x7f08266f);
        imageView.setContentDescription(imageView.getResources().getString(R.string.__res_0x7f1108d8));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS46S0100000_9(this, 24));
        Scene parentScene2 = getParentScene();
        if (parentScene2 != null && (parentScene = parentScene2.getParentScene()) != null) {
            C0GY5.LIZIZ(this).LLJJJ(parentScene, this.a);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._0f1_res_0x7f0aac56);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.f = linearLayout;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("duetLL");
            linearLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.shortvideo.dylite.theme.ThemeContentChildScene$initView$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ThemeContentChildScene$initView$3.class.getName());
                    LIZ(this, view);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r8v0, types: [X.0RIv, X.0RIx] */
            public static void LIZ(ThemeContentChildScene$initView$3 themeContentChildScene$initView$3, View view) {
                String simpleName;
                boolean zLIZJ;
                Activity activity;
                if (!C13384055n.LIZ(viewGroup)) {
                    if (C682710QjS.LIZ) {
                        zLIZJ = CreativePermissionManager.LJIILIIL(26, this.getActivity());
                    } else {
                        zLIZJ = CreativePermissionManager.LIZJ(26, this.getActivity());
                    }
                    if (!zLIZJ && (activity = this.getActivity()) != null && !activity.isFinishing()) {
                        final Intent intent = new Intent(this.getActivity(), (Class<?>) VideoRecordPermissionActivity.class);
                        intent.putExtra("request_permission_from", "theme");
                        final C0R2L c0r2l = this;
                        final ALambdaS953S0100000_16 aLambdaS953S0100000_16 = new ALambdaS953S0100000_16(c0r2l, 30);
                        Lazy lazy = SceneExtensionsKt.LIZ;
                        Intrinsics.checkNotNullParameter(c0r2l, "<this>");
                        final Activity activity2 = c0r2l.getActivity();
                        if (activity2 != null) {
                            final ?? r8 = new InterfaceC697880RIx() { // from class: X.0RIv
                                @Override // X.InterfaceC697880RIx
                                public final void LIZ(int i, Intent intent2) {
                                    Function2 resultCallback = aLambdaS953S0100000_16;
                                    Intrinsics.checkNotNullParameter(resultCallback, "$resultCallback");
                                    resultCallback.invoke(Integer.valueOf(i), intent2);
                                }
                            };
                            C20342614c1.LIZ();
                            if (C2273811DsW.LJ(activity2) && c0r2l.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
                                FragmentC2273241Drb fragmentC2273241Drb = (FragmentC2273241Drb) activity2.getFragmentManager().findFragmentByTag(FragmentC2273241Drb.class.getName());
                                FragmentC2273241Drb fragmentC2273241Drb2 = fragmentC2273241Drb;
                                if (fragmentC2273241Drb == null) {
                                    FragmentC2273241Drb fragmentC2273241Drb3 = new FragmentC2273241Drb();
                                    C2273811DsW.LIZ(activity2.getFragmentManager(), GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_add(activity2.getFragmentManager().beginTransaction(), fragmentC2273241Drb3, FragmentC2273241Drb.class.getName()), false);
                                    fragmentC2273241Drb2 = fragmentC2273241Drb3;
                                }
                                if (fragmentC2273241Drb2.isAdded()) {
                                    fragmentC2273241Drb2.LIZ(c0r2l, intent, 10011, null, r8);
                                } else {
                                    final FragmentC2273241Drb fragmentC2273241Drb4 = fragmentC2273241Drb2;
                                    ((HashSet) fragmentC2273241Drb2.d).add(new InterfaceC697870RIw() { // from class: X.0RIu
                                        public final /* synthetic */ int LJ = 10011;
                                        public final /* synthetic */ Bundle LJFF = null;

                                        @Override // X.InterfaceC697870RIw
                                        public final void onActivityCreated() {
                                            ((HashSet) fragmentC2273241Drb4.d).remove(this);
                                            Activity activity3 = activity2;
                                            LifecycleOwner lifecycleOwner = c0r2l;
                                            if (C2273811DsW.LJ(activity3) && lifecycleOwner.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
                                                fragmentC2273241Drb4.LIZ(c0r2l, intent, this.LJ, this.LJFF, r8);
                                            }
                                        }
                                    });
                                }
                            }
                        }
                    } else {
                        this.LLJJIJIIJIL().wx0();
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(themeContentChildScene$initView$3.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.dyl1.the.ThemeContentChildScene$initView$3", "com_ss_android_ugc_aweme_shortvideo_dylite_theme_ThemeContentChildScene$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._0gi_res_0x7f0aac6b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._0gc_res_0x7f0aac65);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(CommonUiState.LOADING, AFLambdaS371S0000000_16.get$arr$(197)), TuplesKt.to(CommonUiState.ERROR, new ALambdaS888S0100000_4(this, 690)));
        Context context = viewGroup2.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C703340Rbd c703340Rbd = new C703340Rbd(context, mapMapOf, CommonUiState.NONE);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c703340Rbd, new FrameLayout.LayoutParams(-1, -1));
        viewGroup2.addView(c703340Rbd);
        this.f2056m = c703340Rbd;
        LLJJJ(viewGroup);
        Object objLJII = this.b.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 459));
        SceneExtensionsKt.LIZJ(this, new Runnable() { // from class: X.0R2K
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0R2L c0r2l = this.a;
                C694510R5y c694510R5yEb1 = ((C0R1H) c0r2l.j.getValue(c0r2l, C0R2L.r[3])).Eb1();
                C0R2L c0r2l2 = this.a;
                ObjectContainer objectContainer = c0r2l2.b;
                Activity activity = c0r2l2.getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                c694510R5yEb1.observe(C0R66.LJIIIIZZ(objectContainer, (ComponentActivity) activity), new AObjectS286S0100000_16(this.a, 188));
            }
        });
        Object objLJII2 = this.b.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII2).IE0(C0R2M.class, new ALambdaS900S0100000_16(this, 460));
        C2274291DtI.LIZIZ(this, false, AFLambdaS371S0000000_16.get$arr$(198), 3);
        AlsDSLKt.LIZIZ(this, new ALambdaS900S0100000_16(this, 461));
        return viewGroup;
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
