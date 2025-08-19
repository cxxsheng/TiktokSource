package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.IBinder;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tabs.DuxTabLayout;
import com.bytedance.ies.dmt.ui.widget.NoScrollViewPager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ui.ScenePageAdapter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.CoverTextEditorOptimizeExperiment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.FeatureTabScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.BaseTextScene$observeSelectedEditLayer$1$1;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextManager;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.TextInputDialog;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import t.TimonTransmit;

/* renamed from: X.0U1o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractViewOnClickListenerC769810U1o extends AbstractC765870TuI implements View.OnClickListener, ViewTreeObserver.OnGlobalLayoutListener, InterfaceC1363420lTV {
    public static final /* synthetic */ KProperty<Object>[] s;
    public View b;
    public NoScrollViewPager c;
    public TextView d;
    public EditText e;
    public DuxTabLayout.Tab f;
    public DuxTabLayout g;
    public TextInputDialog h;
    public View i;
    public InputMethodManager j;
    public final C680150QfK k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f2306m;
    public EffectTextManager n;
    public int o;
    public boolean p;
    public C1363400lTT q;
    public final C769860U1t r;

    public abstract int LLJJIJIL();

    public abstract void LLJJJ(DuxTabLayout duxTabLayout);

    public abstract int LLJLLL();

    public void LLJZIJLIL(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
    }

    public void LLL() {
    }

    public abstract ScenePageAdapter LLLIIL(AbstractC2274651Dts abstractC2274651Dts, ICoverEditData iCoverEditData, NewCoverMob newCoverMob, EffectTextManager effectTextManager, C765800TuB c765800TuB);

    @Override // X.InterfaceC1363420lTV
    public final void keyBoardModify(int i) {
    }

    public final View LLJJJIL() {
        View view = this.i;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dialogContentView");
        return null;
    }

    public final C765800TuB LLJJL() {
        return (C765800TuB) this.f2306m.getValue(this, s[2]);
    }

    public final NewCoverMob LLJLIL() {
        return (NewCoverMob) this.l.getValue(this, s[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AbstractViewOnClickListenerC769810U1o.class, "publishEditModel", "getPublishEditModel()Lcom/ss/android/ugc/aweme/shortvideo/newcover/ICoverEditData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AbstractViewOnClickListenerC769810U1o.class, "newCoverMob", "getNewCoverMob()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/utils/NewCoverMob;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AbstractViewOnClickListenerC769810U1o.class, "newCoverEditContext", "getNewCoverEditContext()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/NewCoverEditContext;", 0);
        Reflection.property1(propertyReference1Impl3);
        s = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public void LLJLLIL() {
        IBinder windowToken;
        EffectTextViewModel effectTextViewModel;
        MutableStateFlow<Boolean> mutableStateFlow;
        EffectTextManager effectTextManager = this.n;
        if (effectTextManager != null && (effectTextViewModel = effectTextManager.c) != null && (mutableStateFlow = effectTextViewModel.q) != null) {
            mutableStateFlow.setValue(Boolean.FALSE);
        }
        this.p = false;
        InputMethodManager inputMethodManager = this.j;
        if (inputMethodManager != null) {
            View viewLLJJJIL = LLJJJIL();
            if (viewLLJJJIL != null) {
                windowToken = viewLLJJJIL.getWindowToken();
            } else {
                windowToken = null;
            }
            inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
        }
        TextInputDialog textInputDialog = this.h;
        if (textInputDialog != null) {
            textInputDialog.dismiss();
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        Rect rect = new Rect();
        View viewLLJJJIL = LLJJJIL();
        if (viewLLJJJIL != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(viewLLJJJIL, rect);
        }
        if (rect.bottom == this.o + rect.top) {
            if (this.p) {
                LLJLLIL();
                return;
            }
            return;
        }
        this.p = true;
    }

    public void LLLFF(DuxTabLayout.Tab tab) {
        this.f = tab;
    }

    @Override // X.InterfaceC1363420lTV
    public final void keyBoardHide(int i) {
        if (this.p) {
            LLJLLIL();
        }
    }

    public final void LLLIIIIL(DuxTabLayout.Tab tab) {
        if (!Intrinsics.areEqual(this.f, tab) && tab != null) {
            tab.LIZ();
        }
    }

    public void LLLII(String str) {
        if (TextUtils.isEmpty(str)) {
            TextView textView = this.d;
            if (textView != null) {
                textView.setText(getString(R.string.__res_0x7f11719a));
                return;
            }
            return;
        }
        TextView textView2 = this.d;
        if (textView2 == null) {
            return;
        }
        textView2.setText(str);
    }

    @Override // X.InterfaceC1363420lTV
    public final void keyBoardShow(int i) {
        this.p = true;
        View viewLLJJJIL = LLJJJIL();
        if (viewLLJJJIL != null) {
            TimonTransmit.android_view_View_postDelayed(viewLLJJJIL, new Runnable() { // from class: X.0U1q
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int length;
                    EditText editText = this.a.e;
                    if (editText != null) {
                        editText.requestFocus();
                    }
                    EditText editText2 = this.a.e;
                    if (editText2 != null) {
                        editText2.setCursorVisible(true);
                    }
                    EditText editText3 = this.a.e;
                    if (editText3 != null) {
                        Editable text = editText3.getText();
                        if (text != null) {
                            length = text.length();
                        } else {
                            length = 0;
                        }
                        editText3.setSelection(length);
                    }
                }
            }, 300L);
        }
    }

    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (view != null && view.getId() == R.id._0b3_res_0x7f0aabb5) {
            LLJJIJIIJIL(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractViewOnClickListenerC769810U1o(ObjectContainer objectContainer) {
        super(objectContainer);
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        this.k = C680170QfM.LIZ(this.a, ICoverEditData.class);
        this.l = C680170QfM.LIZ(this.a, NewCoverMob.class);
        this.f2306m = C680170QfM.LIZ(this.a, C765800TuB.class);
        this.r = new C769860U1t();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJIJIIJIL(boolean r6) {
        /*
            r5 = this;
            r0 = 2131849626(0x7f11719a, float:1.9332791E38)
            java.lang.String r1 = r5.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            android.widget.TextView r0 = r5.d
            r3 = 0
            if (r0 == 0) goto L4a
            java.lang.CharSequence r0 = r0.getText()
            if (r0 == 0) goto L4a
            java.lang.String r0 = r0.toString()
        L1b:
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 != 0) goto L67
            android.widget.TextView r0 = r5.d
            r2 = 0
            if (r0 == 0) goto L67
            java.lang.CharSequence r0 = r0.getText()
            if (r0 == 0) goto L67
            int r0 = r0.length()
            if (r0 <= 0) goto L67
            android.widget.EditText r1 = r5.e
            if (r1 == 0) goto L4c
            android.widget.TextView r0 = r5.d
            if (r0 == 0) goto L48
            java.lang.CharSequence r0 = r0.getText()
            if (r0 == 0) goto L48
            java.lang.String r0 = r0.toString()
        L44:
            r1.setText(r0)
            goto L4c
        L48:
            r0 = r3
            goto L44
        L4a:
            r0 = r3
            goto L1b
        L4c:
            android.widget.EditText r1 = r5.e     // Catch: java.lang.Throwable -> L7c
            if (r1 == 0) goto L63
            android.widget.TextView r0 = r5.d     // Catch: java.lang.Throwable -> L7c
            if (r0 == 0) goto L5e
            java.lang.CharSequence r0 = r0.getText()     // Catch: java.lang.Throwable -> L7c
            if (r0 == 0) goto L5e
            int r2 = r0.length()     // Catch: java.lang.Throwable -> L7c
        L5e:
            r1.setSelection(r2)     // Catch: java.lang.Throwable -> L7c
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L7c
        L63:
            kotlin.Result.m1866constructorimpl(r3)     // Catch: java.lang.Throwable -> L7c
            goto L8f
        L67:
            android.widget.EditText r0 = r5.e
            if (r0 == 0) goto L74
            android.text.Editable r0 = r0.getText()
            if (r0 == 0) goto L74
            r0.clear()
        L74:
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextManager r0 = r5.n
            if (r0 == 0) goto L92
            r0.LJIIIZ(r1)
            goto L92
        L7c:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sho.edi.new4.fea.tex.bas232"
            java.lang.String r2 = "aandsdi"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r3)
        L8f:
            kotlin.Result.m1865boximpl(r3)
        L92:
            if (r6 == 0) goto Lc4
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextManager r0 = r5.n
            if (r0 == 0) goto La5
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel r0 = r0.c
            if (r0 == 0) goto La5
            kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> r1 = r0.q
            if (r1 == 0) goto La5
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setValue(r0)
        La5:
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.TextInputDialog r0 = r5.h
            if (r0 == 0) goto Lac
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(r0)
        Lac:
            android.widget.EditText r0 = r5.e
            r1 = 1
            if (r0 == 0) goto Lb4
            r0.setFocusable(r1)
        Lb4:
            android.widget.EditText r0 = r5.e
            if (r0 == 0) goto Lbb
            r0.setFocusableInTouchMode(r1)
        Lbb:
            android.widget.EditText r0 = r5.e
            if (r0 == 0) goto Lc2
            r0.requestFocus()
        Lc2:
            r5.p = r1
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractViewOnClickListenerC769810U1o.LLJJIJIIJIL(boolean):void");
    }

    @Override // com.bytedance.scene.Scene
    public void onViewCreated(View view, Bundle bundle) {
        EffectTextViewModel effectTextViewModel;
        EditText editText;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.o = UIUtils.getScreenHeight(view.getContext());
        Activity activity = getActivity();
        if (activity != null) {
            this.q = C0S3X.LIZ(activity);
            C1363400lTT c1363400lTT = this.q;
            if (c1363400lTT != null) {
                c1363400lTT.LIZIZ(this);
            }
        }
        Object systemService = view.getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        this.j = (InputMethodManager) systemService;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0b3_res_0x7f0aabb5);
        this.d = textView;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        }
        View viewInflate = LayoutInflater.from(view.getContext()).inflate(LLJJIJIL(), (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.i = viewInflate;
        this.e = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LLJJJIL(), R.id._0b2_res_0x7f0aabb4);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.h = new TextInputDialog(context, LLJJJIL(), new ALambdaS849S0100000_18(this, 51));
        if (CoverTextEditorOptimizeExperiment.LIZ() && (editText = this.e) != null) {
            editText.setFilters(new C769860U1t[]{this.r});
        }
        EditText editText2 = this.e;
        if (editText2 != null) {
            editText2.addTextChangedListener(new TextWatcher() { // from class: X.0U1p
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    String strValueOf = String.valueOf(editable);
                    this.a.LLJZIJLIL(strValueOf);
                    this.a.LLLII(strValueOf);
                    AbstractViewOnClickListenerC769810U1o abstractViewOnClickListenerC769810U1o = this.a;
                    EffectTextManager effectTextManager = abstractViewOnClickListenerC769810U1o.n;
                    if (effectTextManager != null) {
                        if (strValueOf.length() == 0) {
                            strValueOf = abstractViewOnClickListenerC769810U1o.getString(R.string.__res_0x7f11719a);
                            Intrinsics.checkNotNullExpressionValue(strValueOf, "getString(...)");
                        }
                        effectTextManager.LJIIIZ(strValueOf);
                    }
                }
            });
        }
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0dd_res_0x7f0aabed);
        this.c = (NoScrollViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0ct_res_0x7f0aabd4);
        DuxTabLayout duxTabLayout = (DuxTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0d__res_0x7f0aac0e);
        if (duxTabLayout != null) {
            LLJJJ(duxTabLayout);
            duxTabLayout.setOnTabClickListener(new InterfaceC1229990i0I() { // from class: X.0U1s
                @Override // X.InterfaceC1229990i0I
                public final void LIZ(DuxTabLayout.Tab tab) {
                    this.LIZ.LLLIIIIL(tab);
                }
            });
            duxTabLayout.LIZIZ(new C1CUO() { // from class: X.0U1r
                @Override // X.C1CUO
                public final void LIZ(DuxTabLayout.Tab tab) {
                    Intrinsics.checkNotNullParameter(tab, "tab");
                }

                @Override // X.C1CUO
                public final void LIZIZ(DuxTabLayout.Tab tab) {
                    Intrinsics.checkNotNullParameter(tab, "tab");
                }

                @Override // X.C1CUO
                public final void LIZJ(DuxTabLayout.Tab tab) {
                    Intrinsics.checkNotNullParameter(tab, "tab");
                    this.LIZ.LLLFF(tab);
                }
            });
        }
        View view2 = this.b;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new View.OnClickListener() { // from class: X.04jv
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ViewEventTracker.onViewClick(view3);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view3);
                    } else {
                        OperateMonitor.onClick(view3, ViewOnClickListenerC1224404jv.class.getName());
                        LIZ(this, view3);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1224404jv viewOnClickListenerC1224404jv, View view3) {
                    String simpleName;
                    viewOnClickListenerC1224404jv.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1224404jv.toString());
                            sb.append(',');
                            if (view3 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.fea.tex.BaseTextScene$onViewCreated$3", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_feature_text_BaseTextScene$onViewCreated$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        NoScrollViewPager noScrollViewPager = this.c;
        if (noScrollViewPager != null) {
            noScrollViewPager.setOffscreenPageLimit(2);
            noScrollViewPager.setAdapter(LLLIIL(this, (ICoverEditData) this.k.getValue(this, s[0]), LLJLIL(), this.n, LLJJL()));
        }
        EffectTextManager effectTextManager = this.n;
        if (effectTextManager != null && (effectTextViewModel = effectTextManager.c) != null) {
            FlowKt.launchIn(FlowKt.onEach(effectTextViewModel.p, new BaseTextScene$observeSelectedEditLayer$1$1(this, null)), LifecycleOwnerKt.getLifecycleScope(this));
            MutableLiveData<AbstractC1371610lgi> mutableLiveData = effectTextViewModel.j;
            Context context2 = getView().getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            mutableLiveData.observe((ComponentActivity) context2, new C515320K2t(new ALambdaS902S0100000_18(this, 112)));
            MutableLiveData<String> mutableLiveData2 = effectTextViewModel.c;
            Context context3 = getView().getContext();
            Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            mutableLiveData2.observe((ComponentActivity) context3, new C515320K2t(new ALambdaS902S0100000_18(this, 113)));
        }
    }

    @Override // X.AbstractC765870TuI, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        FeatureTabScene featureTabScene;
        C0U0X c0u0x;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        Scene parentScene = getParentScene();
        EffectTextManager effectTextManagerMx = null;
        if ((parentScene instanceof FeatureTabScene) && (featureTabScene = (FeatureTabScene) parentScene) != null && (c0u0x = (C0U0X) featureTabScene.l.getValue(featureTabScene, FeatureTabScene.s[1])) != null) {
            effectTextManagerMx = c0u0x.Mx();
        }
        this.n = effectTextManagerMx;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, LLJLLL(), container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
