package com.bytedance.android.ecom.arch.slice.slices.template;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewGroupKt;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.ISlcActionHandler;
import com.bytedance.android.ecom.arch.slice.render.ISlcElement;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.widget.SlcRootView;
import com.bytedance.android.ecom.arch.slice.render.widget.roundcorner.SlcRoundFrameLayout;
import com.bytedance.android.ecom.arch.slice.slices.ISlcRootView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* loaded from: classes53.dex */
public final class SlcTemplateView extends SlcRoundFrameLayout implements ISlcRootView {
    public SlcTemplateViewInfo c;
    public boolean d;
    public final View e;

    public final boolean isInit() {
        return this.d;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-1, -2);
    }

    public final SlcTemplateContext getTemplateContext() {
        SlcTemplateViewInfo slcTemplateViewInfo = this.c;
        if (slcTemplateViewInfo != null) {
            return slcTemplateViewInfo.getTemplateContext();
        }
        return null;
    }

    @Override // com.bytedance.android.ecom.arch.slice.slices.ISlcRootView
    public View getSlcRootView() {
        for (View view : ViewGroupKt.getChildren(this)) {
            if (view instanceof SlcRootView) {
                return view;
            }
        }
        SlcDebug.assertNotPossible(null, (AnonymousClass1) new Function0<String>() { // from class: com.bytedance.android.ecom.arch.slice.slices.template.SlcTemplateView.getSlcRootView.1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                return "getSlcRootView: SlcTemplateView:cannot find SlcRootView";
            }
        });
        return null;
    }

    public final void setActionHandler(ISlcActionHandler iSlcActionHandler) {
        SlcTemplateViewInfo slcTemplateViewInfo = this.c;
        if (slcTemplateViewInfo != null) {
            slcTemplateViewInfo.setActionHandler(iSlcActionHandler);
        }
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.widget.roundcorner.SlcRoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.slices.tem.SlcTemplateView", "com_bytedance_android_ecom_arch_slice_slices_template_SlcTemplateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void bindData(Map<String, ? extends Object> map, String str) {
        SlcTemplateViewInfo slcTemplateViewInfo = this.c;
        if (slcTemplateViewInfo != null) {
            slcTemplateViewInfo.bindData(map, str);
        }
    }

    public final void initTemplateViewInfo(SlcRenderContext slcRenderContext, SlcTemplateViewInfo slcTemplateViewInfo) {
        ViewGroup.LayoutParams layoutParams;
        Map<String, Object> style;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, this.e);
        addView(slcTemplateViewInfo.getView());
        ISlcElement slcElement = slcTemplateViewInfo.getSlcElement();
        if ((slcElement == null || (style = slcElement.getStyle()) == null || style.get("width") == null) && (layoutParams = slcTemplateViewInfo.getView().getLayoutParams()) != null) {
            layoutParams.width = -1;
        }
        this.c = slcTemplateViewInfo;
        this.d = true;
    }

    public SlcTemplateView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View view = new View(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, 1));
        this.e = view;
        addView(view);
        setImportantForAccessibility(2);
    }
}
