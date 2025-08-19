package X;

import X.C763850Tr2;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsNewNavigationBar;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import t.TimonTransmit;

/* renamed from: X.0m4q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1386570m4q extends UIScene<C763850Tr2, C0TSF> {
    public View a;
    public View b;
    public TextView c;
    public View d;

    public final void LLJJIJIIJIL(String str) {
        InterfaceC1386410m4a interfaceC1386410m4aLJ = C763150Tpu.LIZIZ.LJ();
        if (interfaceC1386410m4aLJ != null) {
            interfaceC1386410m4aLJ.LIZLLL("edit", str, getUiStates().getState().LJI);
        }
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) throws Resources.NotFoundException {
        super.onActivityCreated(bundle);
        View viewRequireViewById = requireViewById(R.id.lr1);
        this.b = viewRequireViewById;
        if (viewRequireViewById != null && viewRequireViewById.getVisibility() == 0) {
            viewRequireViewById.setAccessibilityTraversalAfter(R.id.vqr);
        }
        View view = this.b;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0m4s
                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final boolean LIZIZ() {
                    return true;
                }

                {
                    super(PageSessionHandleDelay.DEFAULT);
                }

                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final void LIZ(View view2) {
                    this.d.LLJJIJIIJIL("publish_click");
                    this.d.getUiActions().LIZ.invoke();
                }
            });
        }
        C05U6.LIZ(this.b);
        if (C015Y.LIZ()) {
            if (this.b == null) {
                EnsureManager.ensureNotReachHere("edit error view is null");
            }
            View view2 = this.b;
            if (view2 != null) {
                TimonTransmit.android_view_View_postDelayed(view2, new Runnable() { // from class: X.0m4r
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View view3;
                        boolean z;
                        boolean z2;
                        String str;
                        if (this.a.getUiStates().getState().LIZIZ || (view3 = this.a.b) == null) {
                            return;
                        }
                        int[] iArr = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view3, iArr);
                        int i = iArr[0];
                        if (i > 0 && i < C706770RhA.LJIIIZ(view3.getContext())) {
                            z = false;
                        } else {
                            z = true;
                        }
                        int i2 = iArr[1];
                        if (i2 > 0 && i2 < C706770RhA.LJI(view3.getContext())) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (z || z2) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("edit error location is ");
                            sb.append(iArr[0]);
                            sb.append(' ');
                            sb.append(iArr[1]);
                            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
                        }
                        if (view3.getMeasuredWidth() <= 0 || view3.getMeasuredHeight() <= 0) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("edit error size is ");
                            sb2.append(view3.getMeasuredWidth());
                            sb2.append(' ');
                            sb2.append(view3.getMeasuredHeight());
                            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb2));
                        }
                        if (view3.getVisibility() != 0) {
                            if (view3.getVisibility() == 4) {
                                str = "INVISIBLE";
                            } else {
                                str = "GONE";
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("edit error visibility is ");
                            sb3.append(str);
                            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb3));
                        }
                    }
                }, 500L);
            }
        }
        TextView textView = (TextView) requireViewById(R.id._22t_res_0x7f0abc95);
        this.c = textView;
        if (textView != null) {
            ViewCompat.setAccessibilityDelegate(textView, new AccessibilityDelegateCompat() { // from class: X.0Lx9
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setClassName(Button.class.getName());
                }
            });
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            C1473905j4.LIZIZ(textView2);
        }
        this.d = requireViewById(R.id.ll_);
        getUiActions().LIZIZ.invoke(this.d);
        C1386210m4G.LIZ(requireActivity(), getSceneContext(), this.b);
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.social.camera.component.InfiniBottomBarPublishQuickStoryScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C763850Tr2) obj).LIZIZ);
            }
        }), new ALambdaS913S0100000_29(this, 550));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.social.camera.component.InfiniBottomBarPublishQuickStoryScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C763850Tr2) obj).LIZJ;
            }
        }), new ALambdaS913S0100000_29(this, 551));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.social.camera.component.InfiniBottomBarPublishQuickStoryScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C763850Tr2) obj).LIZLLL;
            }
        }), new ALambdaS913S0100000_29(this, 552));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.social.camera.component.InfiniBottomBarPublishQuickStoryScene$initObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C763850Tr2) obj).LJ);
            }
        }), new ALambdaS913S0100000_29(this, 553));
        Context sceneContext = getSceneContext();
        if (sceneContext != null && StudioCreateCameraSpecificationsRecord.LIZ()) {
            int i = C2276541Dwv.LIZ;
            if (StudioCreateCameraSpecificationsNewNavigationBar.LIZ()) {
                sceneContext = C2268221DjV.LIZIZ();
            }
            if (!C2276541Dwv.LIZLLL(sceneContext)) {
                ViewExtensionFunctionsKt.setMargin(getView(), -1, -1, -1, 0);
            }
        }
        if (C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera() && !StudioCreateCameraSpecificationsRecord.LIZ()) {
            C0RSX c0rsxLJJLIIIJLJLI = C2268221DjV.LIZ().LJJLIIIJLJLI();
            View view3 = getView();
            Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type android.view.ViewGroup");
            c0rsxLJJLIIIJLJLI.zoomView(view3, false);
            ViewGroup.LayoutParams layoutParams = getView().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = DuxUnitExtensionKt.dp2px(1);
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        container.setVisibility(0);
        this.a = container;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d354c, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        LLJJIJIIJIL("child_scene_create");
        return viewGroup;
    }
}
