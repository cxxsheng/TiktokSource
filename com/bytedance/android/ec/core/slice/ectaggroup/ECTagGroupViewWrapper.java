package com.bytedance.android.ec.core.slice.ectaggroup;

import X.C0XNL;
import X.C1896600zLT;
import X.C818160VwR;
import X.InterfaceC1896590zLS;
import android.content.Context;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.slice.ectag.ECTagViewWrapper;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.ISlcActionHandler;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateInfo;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplatePreloadInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ECTagGroupViewWrapper extends FrameLayout {
    public static final Lazy<SlcElement> d = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(21));
    public final SlcRenderContext a;
    public final SlcTemplateViewInfo b;
    public InterfaceC1896590zLS c;

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public final void setServerTime(long j) {
        SlcRenderContext slcRenderContext = this.a;
        if (slcRenderContext != null) {
            slcRenderContext.setServerTime(j);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.sl.ectaggroup.ECTagGroupViewWrapper", "com_bytedance_android_ec_core_slice_ectaggroup_ECTagGroupViewWrapper_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        SlcTemplateViewInfo slcTemplateViewInfo;
        View view;
        if (layoutParams != null && (slcTemplateViewInfo = this.b) != null && (view = slcTemplateViewInfo.getView()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(layoutParams.width, layoutParams.height));
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            synchronized (C818160VwR.g) {
                super.setLayoutParams(layoutParams);
            }
        } else {
            super.setLayoutParams(layoutParams);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECTagGroupViewWrapper(Context context, SlcDisplayMetrics slcDisplayMetrics) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<SlcTemplatePreloadInfo> lazy = ECTagViewWrapper.d;
        SlcRenderContext slcRenderContextLIZ = C1896600zLT.LIZ(context, slcDisplayMetrics);
        this.a = slcRenderContextLIZ;
        if (slcRenderContextLIZ == null) {
            SlcDebug.assertNotPossible(null, AFLambdaS335S0000000_37.get$arr$(20));
            return;
        }
        SliceRender sliceRender = SliceRender.INSTANCE;
        SlcRenderContext slcRenderContext = this.a;
        SlcElement slcElementDeepClone = d.getValue().deepClone();
        SlcTemplateInfo slcTemplateInfo = new SlcTemplateInfo("native_ectag_group_url", "native_ectag_group", null, null, null, 124);
        sliceRender.getClass();
        SlcTemplateViewInfo slcTemplateViewInfoLIZIZ = SliceRender.LIZIZ(slcRenderContext, slcElementDeepClone, slcTemplateInfo);
        addView(slcTemplateViewInfoLIZIZ.getView(), 0);
        slcTemplateViewInfoLIZIZ.setActionHandler(new ISlcActionHandler() { // from class: X.0zLP
            @Override // com.bytedance.android.ecom.arch.slice.render.ISlcActionHandler
            public final void handleAction(IAction action, View targetView) {
                Object obj;
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(targetView, "targetView");
                if (Intrinsics.areEqual(action.getType(), "ectagCouponExpire")) {
                    Map<String, Object> params = action.getParams();
                    if (params != null) {
                        obj = params.get("tag_info");
                    } else {
                        obj = null;
                    }
                    boolean z = obj instanceof Map;
                    InterfaceC1896590zLS interfaceC1896590zLS = this.a.c;
                    if (interfaceC1896590zLS != null) {
                        interfaceC1896590zLS.LIZ();
                    }
                }
            }
        });
        this.b = slcTemplateViewInfoLIZIZ;
    }
}
