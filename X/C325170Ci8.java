package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.ec.core.utils.SecKillCountDownTimer;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ci8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C325170Ci8 extends BaseSlcViewManager<C325180Ci9> implements SecKillCountDownTimer.CountDownTimerListener {
    public final SlcTemplateContext H4;
    public long I4;

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onStart() {
    }

    static {
        new Object() { // from class: X.0CRL
        };
    }

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onFinish() {
        Object service = this.H4.getRenderContext().getService(AnchorV4VM.class);
        if (!(service instanceof AnchorV4VM)) {
            service = null;
        }
        AnchorV4VM anchorV4VM = (AnchorV4VM) service;
        if (anchorV4VM != null) {
            anchorV4VM.Zl1(false);
        }
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final View onCreateView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C325180Ci9(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C325170Ci8(SlcTemplateContext slcContext) {
        super(slcContext);
        Intrinsics.checkNotNullParameter(slcContext, "slcContext");
        this.H4 = slcContext;
        this.I4 = System.currentTimeMillis();
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final C1885230z38 LIZIZ(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (getView().dispatchHoverEvent(event)) {
            return new C1885230z38(this, true);
        }
        return null;
    }

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onTick(long j) {
        getView().LIZIZ(this.I4 - System.currentTimeMillis());
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onAfterCreateView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onAfterCreateView(view);
        Object service = this.H4.getRenderContext().getService(AnchorV4VM.class);
        if (!(service instanceof AnchorV4VM)) {
            service = null;
        }
        AnchorV4VM anchorV4VM = (AnchorV4VM) service;
        if (anchorV4VM != null) {
            anchorV4VM.Hl1(this);
        }
        view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0CiA
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                Object service2 = this.a.H4.getRenderContext().getService(AnchorV4VM.class);
                if (!(service2 instanceof AnchorV4VM)) {
                    service2 = null;
                }
                AnchorV4VM anchorV4VM2 = (AnchorV4VM) service2;
                if (anchorV4VM2 != null) {
                    C325170Ci8 tickWatch = this.a;
                    Intrinsics.checkNotNullParameter(tickWatch, "tickWatch");
                    if (!((ArrayList) anchorV4VM2.f7052J).contains(tickWatch) && !anchorV4VM2.w) {
                        ((ArrayList) anchorV4VM2.f7052J).add(tickWatch);
                    }
                }
            }
        });
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onUpdateProp(Map<String, ? extends Object> props) {
        String str;
        Float f;
        float fFloatValue;
        float fFloatValue2;
        Intrinsics.checkNotNullParameter(props, "props");
        Object service = this.H4.getRenderContext().getService(AnchorV4VM.class);
        Float f2 = null;
        if (!(service instanceof AnchorV4VM)) {
            service = null;
        }
        AnchorV4VM anchorV4VM = (AnchorV4VM) service;
        if (anchorV4VM != null && !((ArrayList) anchorV4VM.f7052J).contains(this) && !anchorV4VM.w) {
            ((ArrayList) anchorV4VM.f7052J).add(this);
        }
        this.I4 = C0DZ4.LJIIJ(System.currentTimeMillis() / 1000, props.get("expire")) * 1000;
        getView().LIZIZ(this.I4 - System.currentTimeMillis());
        Object obj = props.get("prefix");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        Object obj2 = props.get("prefix_size");
        if (obj2 instanceof Float) {
            f = (Float) obj2;
        } else {
            f = null;
        }
        Object obj3 = props.get("timer_size");
        if (obj3 instanceof Float) {
            f2 = (Float) obj3;
        }
        C325180Ci9 view = getView();
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 12.0f;
        }
        if (f2 != null) {
            fFloatValue2 = f2.floatValue();
        } else {
            fFloatValue2 = 13.0f;
        }
        view.a.setText(str);
        view.a.setTextSize(fFloatValue);
        view.b.setTextSize(fFloatValue2);
        view.c.setTextSize(fFloatValue);
        view.d.setTextSize(fFloatValue2);
        view.e.setTextSize(fFloatValue2);
        view.f.setTextSize(fFloatValue2);
        view.g.setTextSize(fFloatValue2);
        view.h.setTextSize(fFloatValue2);
    }
}
