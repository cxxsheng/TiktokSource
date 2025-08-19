package com.bytedance.android.ecom.arch.slice.render.util;

import X.C0DZ4;
import X.C0XNL;
import X.ViewOnTouchListenerC325380CiT;
import android.view.View;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS838S0100000_7;

/* loaded from: classes53.dex */
public final class SlcViewExtensionsKt$setSlcClickAction$1 implements View.OnClickListener {
    public final /* synthetic */ BaseSlcViewManager a;
    public final /* synthetic */ IAction b;

    public SlcViewExtensionsKt$setSlcClickAction$1(BaseSlcViewManager baseSlcViewManager, IAction iAction) {
        this.a = baseSlcViewManager;
        this.b = iAction;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, SlcViewExtensionsKt$setSlcClickAction$1.class.getName());
            LIZ(this, view);
        }
    }

    public static void LIZ(SlcViewExtensionsKt$setSlcClickAction$1 slcViewExtensionsKt$setSlcClickAction$1, View view) {
        Function0<Map<String, ? extends Object>> function0;
        Object obj = slcViewExtensionsKt$setSlcClickAction$1.a.P1;
        String simpleName = null;
        if (obj != null && C0DZ4.LIZ(obj)) {
            function0 = new Function0<Map<String, ? extends Object>>() { // from class: com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt$setSlcClickAction$1.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke() {
                    Boolean boolValueOf;
                    Integer numValueOf;
                    Pair[] pairArr = new Pair[3];
                    ViewOnTouchListenerC325380CiT viewOnTouchListenerC325380CiT = SlcViewExtensionsKt$setSlcClickAction$1.this.a.T1;
                    String str = null;
                    if (viewOnTouchListenerC325380CiT != null) {
                        boolValueOf = Boolean.valueOf(viewOnTouchListenerC325380CiT.a);
                    } else {
                        boolValueOf = null;
                    }
                    pairArr[0] = TuplesKt.to("is_virtual_click", boolValueOf);
                    ViewOnTouchListenerC325380CiT viewOnTouchListenerC325380CiT2 = SlcViewExtensionsKt$setSlcClickAction$1.this.a.T1;
                    if (viewOnTouchListenerC325380CiT2 != null) {
                        numValueOf = Integer.valueOf(viewOnTouchListenerC325380CiT2.b);
                    } else {
                        numValueOf = null;
                    }
                    pairArr[1] = TuplesKt.to("input_device_id", numValueOf);
                    ViewOnTouchListenerC325380CiT viewOnTouchListenerC325380CiT3 = SlcViewExtensionsKt$setSlcClickAction$1.this.a.T1;
                    if (viewOnTouchListenerC325380CiT3 != null) {
                        str = viewOnTouchListenerC325380CiT3.c;
                    }
                    pairArr[2] = TuplesKt.to("input_device_name", str);
                    return MapsKt__MapsKt.mapOf(pairArr);
                }
            };
        } else {
            function0 = null;
        }
        BaseSlcViewManager baseSlcViewManager = slcViewExtensionsKt$setSlcClickAction$1.a;
        SlcViewExtensionsKt.LJ(baseSlcViewManager, slcViewExtensionsKt$setSlcClickAction$1.b, view, baseSlcViewManager.getParent(), new ALambdaS838S0100000_7(slcViewExtensionsKt$setSlcClickAction$1, 126), function0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(slcViewExtensionsKt$setSlcClickAction$1.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.uti.SlcViewExtensionsKt$setSlcClickAction$1", "com_bytedance_android_ecom_arch_slice_render_util_SlcViewExtensionsKt$setSlcClickAction$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
