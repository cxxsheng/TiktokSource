package X;

import Y.AObjectS164S0100000_26;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.inputmethod.InputMethodManager;
import androidx.core.view.KeyEventDispatcher;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.common.live_data.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.discover.viewmodel.SearchKeyboardViewModel;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAutoKeyboardExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchKeyboardAnimSpeedBizScopeExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchKeyboardAnimSpeedExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchKeyboardAutoHideExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchKeyboardBackScopeExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchKeyboardBackStrategyExp;
import com.ss.android.ugc.aweme.search.component.SearchComponentContext;
import com.ss.android.ugc.aweme.search.component.keyboard.KeyboardAnimState;
import com.ss.android.ugc.aweme.search.component.keyboard.KeyboardComponentCompat;
import com.ss.android.ugc.aweme.search.component.keyboard.KeyboardRequestType;
import com.ss.android.ugc.aweme.search.component.keyboard.KeyboardState;
import com.ss.android.ugc.aweme.search.component.keyboard.monitor.SearchKeyboardInfoMobEvent;
import com.ss.android.ugc.aweme.search.component.keyboard.monitor.SearchKeyboardTracker;
import com.ss.android.ugc.aweme.search.component.keyboard.strategy.AutoHideKeyboardStrategy;
import com.ss.android.ugc.aweme.search.component.keyboard.strategy.AutoShowKeyboardStrategy;
import com.ss.android.ugc.aweme.search.component.keyboard.strategy.KeyboardBackStrategy;
import com.ss.android.ugc.aweme.search.component.keyboard.strategy.KeyboardModeStrategy;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gGc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1163230gGc extends AbstractC1163300gGj {
    public final SearchKeyboardTracker d;
    public final C1163240gGd e;
    public final List<InterfaceC1162390gFG> f;
    public final C1163160gGV g;

    public final void LIZ() {
        final KeyboardComponentCompat.KeyboardCompatImpl keyboardCompatImpl = this.c.LIZ;
        if (Build.VERSION.SDK_INT >= 30) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(keyboardCompatImpl.a.getWindow()).setWindowInsetsAnimationCallback(new WindowInsetsAnimation.Callback() { // from class: X.0gRo
                {
                    super(0);
                }

                @Override // android.view.WindowInsetsAnimation.Callback
                public final void onEnd(WindowInsetsAnimation animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    LIZ(animation, KeyboardAnimState.END);
                }

                @Override // android.view.WindowInsetsAnimation.Callback
                public final void onPrepare(WindowInsetsAnimation animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onPrepare(animation);
                    keyboardCompatImpl.d = true;
                }

                @Override // android.view.WindowInsetsAnimation.Callback
                public final WindowInsets onProgress(WindowInsets insets, List<WindowInsetsAnimation> runningAnimations) {
                    Intrinsics.checkNotNullParameter(insets, "insets");
                    Intrinsics.checkNotNullParameter(runningAnimations, "runningAnimations");
                    keyboardCompatImpl.f.setValue(Integer.valueOf(insets.getInsets(WindowInsets.Type.ime()).bottom));
                    return insets;
                }

                @Override // android.view.WindowInsetsAnimation.Callback
                public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation animation, WindowInsetsAnimation.Bounds bounds) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Intrinsics.checkNotNullParameter(bounds, "bounds");
                    KeyboardComponentCompat.KeyboardCompatImpl keyboardCompatImpl2 = keyboardCompatImpl;
                    keyboardCompatImpl2.d = false;
                    QmiHandler.removeMessages2(keyboardCompatImpl2.q, keyboardCompatImpl2.r);
                    LIZ(animation, KeyboardAnimState.START);
                    WindowInsetsAnimation.Bounds boundsOnStart = super.onStart(animation, bounds);
                    Intrinsics.checkNotNullExpressionValue(boundsOnStart, "onStart(...)");
                    return boundsOnStart;
                }

                public final void LIZ(WindowInsetsAnimation windowInsetsAnimation, KeyboardAnimState keyboardAnimState) {
                    KeyboardAnimState keyboardAnimState2;
                    WindowInsetsCompat rootWindowInsets;
                    if (windowInsetsAnimation.getTypeMask() == WindowInsets.Type.ime()) {
                        KeyboardComponentCompat.KeyboardCompatImpl keyboardCompatImpl2 = keyboardCompatImpl;
                        if (keyboardCompatImpl2.c) {
                            KeyboardState value = keyboardCompatImpl2.i.getValue();
                            KeyboardState keyboardState = KeyboardState.SHOW;
                            if (value != keyboardState) {
                                keyboardCompatImpl.i.setValue(keyboardState);
                            }
                        } else {
                            KeyboardState value2 = keyboardCompatImpl2.i.getValue();
                            KeyboardState keyboardState2 = KeyboardState.HIDE;
                            if (value2 != keyboardState2) {
                                keyboardCompatImpl.i.setValue(keyboardState2);
                            }
                        }
                        KeyboardComponentCompat.KeyboardCompatImpl keyboardCompatImpl3 = keyboardCompatImpl;
                        NextLiveData<C1163320gGl> nextLiveData = keyboardCompatImpl3.h;
                        KeyboardState value3 = keyboardCompatImpl3.i.getValue();
                        Intrinsics.checkNotNull(value3);
                        nextLiveData.setValue(new C1163320gGl(value3, keyboardAnimState));
                        KeyboardComponentCompat.KeyboardCompatImpl keyboardCompatImpl4 = keyboardCompatImpl;
                        if (!keyboardCompatImpl4.b) {
                            C1163320gGl value4 = keyboardCompatImpl4.h.getValue();
                            KeyboardState keyboardState3 = null;
                            if (value4 != null) {
                                keyboardAnimState2 = value4.LIZIZ;
                            } else {
                                keyboardAnimState2 = null;
                            }
                            if (keyboardAnimState2 == KeyboardAnimState.END) {
                                C1163320gGl value5 = keyboardCompatImpl.h.getValue();
                                if (value5 != null) {
                                    keyboardState3 = value5.LIZ;
                                }
                                if (keyboardState3 == KeyboardState.SHOW || ((rootWindowInsets = ViewCompat.getRootWindowInsets(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(keyboardCompatImpl.a.getWindow()))) != null && rootWindowInsets.isVisible(WindowInsetsCompat.Type.ime()))) {
                                    keyboardCompatImpl.b = true;
                                }
                            }
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("keyboardFullState: state: ");
                        sb.append(keyboardCompatImpl.i.getValue());
                        sb.append(", animState: ");
                        sb.append(keyboardAnimState);
                        String msg = StringBuilderCache.release(sb);
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C1181120gjT.LIZ("search_keyboard", msg);
                    }
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(keyboardCompatImpl.a.getWindow()).getViewTreeObserver(), keyboardCompatImpl);
        this.d.getClass();
        Iterator it = ((ArrayList) this.f).iterator();
        while (it.hasNext()) {
            ((InterfaceC1162390gFG) it.next()).onBind();
        }
        KeyEventDispatcher.Component component = this.a.LIZ;
        Intrinsics.checkNotNull(component, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.component.ISearchComponentActivity");
        ((InterfaceC1162440gFL) component).LLJJIJIL(this.g);
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity fragmentActivity = this.a.LIZ;
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC1163310gGk.class, this, fragmentActivity);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            r10 = this;
            com.ss.android.ugc.aweme.search.component.keyboard.monitor.SearchKeyboardTracker r5 = r10.d
            r5.getClass()
            long r8 = java.lang.System.currentTimeMillis()
            com.ss.android.ugc.aweme.search.component.SearchComponentContext r0 = r5.LIZ
            kotlin.Lazy r0 = r0.LJ
            java.lang.Object r0 = r0.getValue()
            X.0gGe r0 = (X.C1163250gGe) r0
            r5.getClass()
            long r6 = X.C1168440gP1.LJI
            r1 = 0
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 <= 0) goto L69
            long r3 = r8 - r6
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L69
            com.ss.android.ugc.aweme.search.mob.SearchKeyboardShowMobEvent r2 = new com.ss.android.ugc.aweme.search.mob.SearchKeyboardShowMobEvent
            r2.<init>()
            com.ss.android.ugc.aweme.search.component.SearchComponentContext r0 = r5.LIZ
            java.lang.String r1 = r0.LJ()
            java.lang.String r0 = "search_style"
            r2.LJJI(r0, r1)
            java.lang.String r1 = "show_keyboard_duration"
            java.lang.String r0 = java.lang.String.valueOf(r3)
            r2.LJJI(r1, r0)
            java.lang.String r1 = "startTime"
            java.lang.String r0 = java.lang.String.valueOf(r8)
            r2.LJJI(r1, r0)
            java.lang.String r1 = "routerTime"
            java.lang.String r0 = java.lang.String.valueOf(r6)
            r2.LJJI(r1, r0)
            java.lang.String r0 = "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            com.ss.android.ugc.aweme.search.component.SearchComponentContext r1 = r5.LIZ
            r1.getClass()
            java.util.Map<java.lang.String, X.0ZDI> r0 = X.C1163810gHY.LIZ
            androidx.fragment.app.FragmentActivity r0 = r1.LIZ
            java.lang.String r1 = X.C1162890gG4.LIZIZ(r0)
            java.lang.String r0 = "search_middle_tab"
            r2.LJJI(r0, r1)
            r2.post()
        L69:
            X.0gGd r3 = r10.e
            com.ss.android.ugc.aweme.search.component.SearchComponentContext r0 = r3.LIZ
            com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel r0 = r0.LIZJ()
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData r0 = r0.yl1()
            java.lang.Object r2 = r0.getValue()
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto Lcb
            int r1 = r2.intValue()
            r0 = 1
            if (r1 != r0) goto Lb8
            java.lang.String r2 = "mid"
        L86:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "first showKeyboard on page: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = " scene: "
            r1.append(r0)
            com.ss.android.ugc.aweme.search.component.SearchComponentContext r0 = r3.LIZ
            com.ss.android.ugc.aweme.discover.viewmodel.SearchKeyboardViewModel r0 = r0.LIZLLL()
            java.lang.String r0 = r0.b
            r1.append(r0)
            java.lang.String r0 = " with mode: "
            r1.append(r0)
            X.0gGk r0 = r3.LIZIZ
            int r0 = r0.getSoftInputMode()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1163270gGg.LIZ(r0)
            return
        Lb8:
            int r1 = r2.intValue()
            r0 = 2
            if (r1 != r0) goto Lc2
            java.lang.String r2 = "sug"
            goto L86
        Lc2:
            int r0 = r2.intValue()
            if (r0 != 0) goto Lcb
            java.lang.String r2 = "result"
            goto L86
        Lcb:
            java.lang.String r2 = "unknown"
            goto L86
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1163230gGc.LIZIZ():void");
    }

    @Override // X.InterfaceC1163310gGk
    public final void E60(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a.LIZLLL().Yk1().setValue(Boolean.TRUE);
        View viewIA0 = iA0();
        if (viewIA0 != null) {
            this.e.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(viewIA0.getClass().getSimpleName());
            sb.append(" request skipAutoShowOnce on ");
            sb.append(scene);
            C1163270gGg.LIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1163310gGk
    public final void ot0(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        ((LiveData) this.a.LIZLLL().i.getValue()).setValue(Boolean.TRUE);
        View viewIA0 = iA0();
        if (viewIA0 != null) {
            this.e.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(viewIA0.getClass().getSimpleName());
            sb.append(" request autoShow on ");
            sb.append(scene);
            C1163270gGg.LIZ(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0gGV] */
    public C1163230gGc(SearchComponentContext componentContext) {
        List list;
        super(componentContext);
        Intrinsics.checkNotNullParameter(componentContext, "componentContext");
        this.d = new SearchKeyboardTracker(componentContext, this);
        this.e = new C1163240gGd(componentContext, this);
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = new InterfaceC1178520gfH() { // from class: X.0gGV
            @Override // X.InterfaceC1178520gfH
            public final void onWindowFocusChanged(boolean z) {
                C1163230gGc c1163230gGc = this.LIZ;
                c1163230gGc.e.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("hasWindowFocus: ");
                sb.append(z);
                C1163270gGg.LIZ(StringBuilderCache.release(sb));
                ((LiveData) c1163230gGc.a.LIZLLL().g.getValue()).setValue(Boolean.valueOf(z));
            }
        };
        SearchComponentContext context = this.a;
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = SearchAutoKeyboardExperiment.LIZ;
        if (SearchAutoKeyboardExperiment.LIZ(context.LIZ)) {
            arrayList.add(new AutoShowKeyboardStrategy(this.a, this));
        }
        Intrinsics.checkNotNullParameter(this.a, "context");
        if (SearchKeyboardAutoHideExp.LIZ()) {
            arrayList.add(new AutoHideKeyboardStrategy(this.a, this));
        }
        Intrinsics.checkNotNullParameter(this.a, "context");
        arrayList.add(new KeyboardModeStrategy(this.a, this));
        SearchComponentContext context2 = this.a;
        Intrinsics.checkNotNullParameter(context2, "context");
        if (((Boolean) SearchKeyboardBackStrategyExp.LIZJ.getValue()).booleanValue() && (((Number) SearchKeyboardBackScopeExp.LIZ.getValue()).intValue() != 0 || C1168140gOX.LJIIJ(context2.LIZ))) {
            arrayList.add(new KeyboardBackStrategy(this.a, this));
        }
        SearchComponentContext context3 = this.a;
        Intrinsics.checkNotNullParameter(context3, "context");
        int i = Build.VERSION.SDK_INT;
        if (i >= 30 && ((Boolean) SearchKeyboardAnimSpeedExp.LIZ.getValue()).booleanValue() && (list = (List) SearchKeyboardAnimSpeedBizScopeExp.LIZIZ.getValue()) != null && CollectionsKt___CollectionsKt.contains(list, context3.LJ())) {
            arrayList.add(new C1163330gGm(this.a, this));
        }
        Intrinsics.checkNotNullParameter(this.a, "context");
        arrayList.add(new C1163220gGb(this.a, this));
        if (i >= 30) {
            Xf0(this.a.LIZ, new AObjectS164S0100000_26(this, 214));
        } else {
            N41(this.a.LIZ, new AObjectS164S0100000_26(this, 215));
        }
    }

    @Override // X.AbstractC1163300gGj, X.InterfaceC1163310gGk
    public final void RH0(View focusView, String scene) {
        Intrinsics.checkNotNullParameter(focusView, "focusView");
        Intrinsics.checkNotNullParameter(scene, "scene");
        KeyboardComponentCompat keyboardComponentCompat = this.c;
        keyboardComponentCompat.getClass();
        KeyboardComponentCompat.KeyboardCompatImpl keyboardCompatImpl = keyboardComponentCompat.LIZ;
        keyboardCompatImpl.getClass();
        ((InputMethodManager) keyboardCompatImpl.j.getValue()).hideSoftInputFromWindow(focusView.getWindowToken(), 0);
        NextLiveData<C777570UVk> nextLiveData = this.b;
        C777570UVk c777570UVk = new C777570UVk(KeyboardRequestType.HIDE, scene);
        if (SearchTool.LJIIJ()) {
            nextLiveData.setValue(c777570UVk);
        } else {
            nextLiveData.postValue(c777570UVk);
        }
        SearchKeyboardViewModel searchKeyboardViewModelLIZLLL = this.a.LIZLLL();
        searchKeyboardViewModelLIZLLL.getClass();
        searchKeyboardViewModelLIZLLL.c = scene;
        C1163240gGd c1163240gGd = this.e;
        c1163240gGd.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(focusView.getClass().getSimpleName());
        sb.append(" request hideKeyboard on ");
        sb.append(scene);
        sb.append(" with mode: ");
        sb.append(c1163240gGd.LIZIZ.getSoftInputMode());
        C1163270gGg.LIZ(StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC1163300gGj, X.InterfaceC1163310gGk
    public final void KT(View focusView, String scene) {
        Intrinsics.checkNotNullParameter(focusView, "focusView");
        Intrinsics.checkNotNullParameter(scene, "scene");
        KeyboardComponentCompat keyboardComponentCompat = this.c;
        keyboardComponentCompat.getClass();
        KeyboardComponentCompat.KeyboardCompatImpl keyboardCompatImpl = keyboardComponentCompat.LIZ;
        keyboardCompatImpl.getClass();
        focusView.requestFocus();
        ((InputMethodManager) keyboardCompatImpl.j.getValue()).showSoftInput(focusView, 1);
        NextLiveData<C777570UVk> nextLiveData = this.b;
        C777570UVk c777570UVk = new C777570UVk(KeyboardRequestType.SHOW, scene);
        if (SearchTool.LJIIJ()) {
            nextLiveData.setValue(c777570UVk);
        } else {
            nextLiveData.postValue(c777570UVk);
        }
        SearchKeyboardViewModel searchKeyboardViewModelLIZLLL = this.a.LIZLLL();
        searchKeyboardViewModelLIZLLL.getClass();
        searchKeyboardViewModelLIZLLL.b = scene;
        SearchKeyboardTracker searchKeyboardTracker = this.d;
        searchKeyboardTracker.getClass();
        if (!searchKeyboardTracker.LIZIZ.jI0()) {
            SearchKeyboardInfoMobEvent searchKeyboardInfoMobEventLIZ = searchKeyboardTracker.LIZ();
            searchKeyboardInfoMobEventLIZ.getClass();
            searchKeyboardInfoMobEventLIZ.LJJI("keyboard_show_scene", scene);
            SearchKeyboardInfoMobEvent searchKeyboardInfoMobEventLIZ2 = searchKeyboardTracker.LIZ();
            long jCurrentTimeMillis = System.currentTimeMillis();
            searchKeyboardInfoMobEventLIZ2.LJJIIJ = jCurrentTimeMillis;
            searchKeyboardInfoMobEventLIZ2.LJJI("startTime", String.valueOf(jCurrentTimeMillis));
        }
        C1163240gGd c1163240gGd = this.e;
        c1163240gGd.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(focusView.getClass().getSimpleName());
        sb.append(" request showKeyboard on ");
        sb.append(scene);
        sb.append(" with mode: ");
        sb.append(c1163240gGd.LIZIZ.getSoftInputMode());
        C1163270gGg.LIZ(StringBuilderCache.release(sb));
    }
}
