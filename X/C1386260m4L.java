package X;

import X.C1386290m4O;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import t.TimonTransmit;

/* renamed from: X.0m4L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1386260m4L extends UIScene<C1386290m4O, C1386280m4N> {
    public View a;
    public View b;
    public ImageView c;
    public TextView d;
    public InterfaceC1386040m3z e;

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.b = requireViewById(R.id.jlr);
        this.c = (ImageView) findViewById(R.id.lkn);
        this.d = (TextView) findViewById(R.id._2a0_res_0x7f0ab831);
        C05U6.LIZ(this.b);
        View view = this.b;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0m4M
                {
                    super(1000L);
                }

                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final void LIZ(View view2) {
                    C1386260m4L c1386260m4L = this.d;
                    c1386260m4L.getClass();
                    InterfaceC1386410m4a interfaceC1386410m4aLJ = C763150Tpu.LIZIZ.LJ();
                    if (interfaceC1386410m4aLJ != null) {
                        interfaceC1386410m4aLJ.LIZLLL("publish", "publish_click", c1386260m4L.getUiStates().getState().LIZJ);
                    }
                    this.d.getUiActions().LIZ.invoke();
                }
            });
        }
        if (C015Y.LIZ()) {
            if (this.b == null) {
                EnsureManager.ensureNotReachHere("publish error view is null");
            }
            View view2 = this.b;
            if (view2 != null) {
                TimonTransmit.android_view_View_postDelayed(view2, new Runnable() { // from class: X.0m4K
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z;
                        boolean z2;
                        String str;
                        View view3 = this.a.b;
                        if (view3 == null) {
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
                            sb.append("publish error location is ");
                            sb.append(iArr[0]);
                            sb.append(' ');
                            sb.append(iArr[1]);
                            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
                        }
                        if (view3.getMeasuredWidth() <= 0 || view3.getMeasuredHeight() <= 0) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("publish error size is ");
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
                            sb3.append("publish error visibility is ");
                            sb3.append(str);
                            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb3));
                        }
                    }
                }, 500L);
            }
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.social.camera.component.PublishQuickStoryScene$initViews$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1386290m4O) obj).LIZ;
            }
        }, null, new ALambdaS913S0100000_29(this, 555), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.social.camera.component.PublishQuickStoryScene$initViews$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1386290m4O) obj).LIZIZ);
            }
        }, null, new ALambdaS913S0100000_29(this, 556), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        this.a = container;
        container.setVisibility(0);
        InterfaceC1386410m4a interfaceC1386410m4aLJ = C763150Tpu.LIZIZ.LJ();
        if (interfaceC1386410m4aLJ != null) {
            interfaceC1386410m4aLJ.LIZLLL("publish", "child_scene_create", getUiStates().getState().LIZJ);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d354d, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
