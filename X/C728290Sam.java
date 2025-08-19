package X;

import android.content.Context;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nleimage.jni.Layer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.graphics.ScaleRectF;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import defpackage.v2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Sam, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C728290Sam extends FrameLayout implements InterfaceC734820SlJ, C1IGP {
    public final Function0<ScaleRectF> a;
    public final View b;
    public final View c;
    public final View d;
    public final View e;
    public int f;
    public ScaleRectF g;

    public C728290Sam() {
        throw null;
    }

    @Override // X.C1IGP
    public final void LIZ(Layer layer) {
        Intrinsics.checkNotNullParameter(layer, "layer");
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJ(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.C1IGP
    public final void LJIIJ(Layer layer) {
        Intrinsics.checkNotNullParameter(layer, "layer");
    }

    @Override // X.C1IGP
    public final void LJIILL(Layer layer, float f) {
        Intrinsics.checkNotNullParameter(layer, "layer");
    }

    @Override // X.InterfaceC734820SlJ
    public void setCoordinateTransformer(C734710Sl8 c734710Sl8) {
    }

    public final void LJIJI() {
        ScaleRectF scaleRectFInvoke = this.a.invoke();
        if (scaleRectFInvoke != null && !Intrinsics.areEqual(this.g, scaleRectFInvoke)) {
            LJIL();
        }
    }

    public final View LJIJJ() {
        boolean z;
        if (this.f == 0) {
            z = true;
        } else {
            z = false;
        }
        Object objLIZ = C23659098s.LIZ(Boolean.valueOf(z), this.d);
        View view = this.b;
        if (objLIZ == null) {
            objLIZ = view;
        }
        return (View) objLIZ;
    }

    public final void LJIL() {
        boolean z;
        ScaleRectF scaleRectFInvoke = this.a.invoke();
        if (scaleRectFInvoke == null) {
            return;
        }
        float fWidth = scaleRectFInvoke.width();
        float fHeight = scaleRectFInvoke.height();
        C719870S5m c719870S5m = C719870S5m.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[CoverMaskView:updateMaskView] width:");
        sb.append(fWidth);
        sb.append(" height:");
        sb.append(fHeight);
        sb.append(" width/height:");
        sb.append(fWidth / fHeight);
        StringBuilderCache.release(sb);
        c719870S5m.LIZJ();
        if (fWidth > fHeight) {
            z = true;
        } else {
            z = false;
        }
        Object objLIZ = C23659098s.LIZ(Boolean.valueOf(z), 0);
        if (objLIZ == null) {
            objLIZ = 1;
        }
        int iIntValue = ((Number) objLIZ).intValue();
        this.f = iIntValue;
        if (iIntValue == 0) {
            float f = (fWidth - ((3 * fHeight) / 4)) / 2;
            View view = this.d;
            if (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.width = RangesKt___RangesKt.coerceAtLeast((int) f, 0);
                marginLayoutParams.height = RangesKt___RangesKt.coerceAtLeast((int) fHeight, 0);
                marginLayoutParams.topMargin = (int) ((RectF) scaleRectFInvoke).top;
                view.requestLayout();
            }
            View view2 = this.e;
            if (view2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.width = RangesKt___RangesKt.coerceAtLeast((int) f, 0);
                marginLayoutParams2.height = RangesKt___RangesKt.coerceAtLeast((int) fHeight, 0);
                marginLayoutParams2.topMargin = (int) ((RectF) scaleRectFInvoke).top;
                view2.requestLayout();
            }
        } else {
            float f2 = (fHeight - ((4 * fWidth) / 3)) / 2;
            View view3 = this.b;
            if (view3.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                marginLayoutParams3.width = RangesKt___RangesKt.coerceAtLeast((int) fWidth, 0);
                marginLayoutParams3.height = RangesKt___RangesKt.coerceAtLeast((int) f2, 0);
                marginLayoutParams3.topMargin = (int) ((RectF) scaleRectFInvoke).top;
                view3.requestLayout();
            }
            View view4 = this.c;
            if (view4.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.LayoutParams layoutParams4 = view4.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
                marginLayoutParams4.width = RangesKt___RangesKt.coerceAtLeast((int) fWidth, 0);
                marginLayoutParams4.height = RangesKt___RangesKt.coerceAtLeast((int) f2, 0);
                marginLayoutParams4.topMargin = (int) ((((RectF) scaleRectFInvoke).top + scaleRectFInvoke.height()) - f2);
                view4.requestLayout();
            }
        }
        this.g = scaleRectFInvoke;
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJI(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJIIIZ(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC734820SlJ
    public final boolean LJIIJJI(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return false;
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJIILJJIL(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.C1IGP
    public final void LJIILIIL(Layer layer) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        C719870S5m.LIZJ.LIZJ();
        LJIJJLI(false);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tem.CoverMaskView", "com_ss_android_ugc_aweme_template_CoverMaskView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C1IGP
    public final void LIZIZ(Layer layer) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        float fWidth = this.g.width();
        float fHeight = this.g.height();
        C719870S5m c719870S5m = C719870S5m.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[CoverMaskView:onLayerMove] width:");
        sb.append(fWidth);
        sb.append(" height:");
        sb.append(fHeight);
        sb.append(" width/height:");
        sb.append(fWidth / fHeight);
        StringBuilderCache.release(sb);
        c719870S5m.LIZJ();
        LJIJI();
        if (LJIJJ().getVisibility() != 0) {
            LJIJJLI(true);
        }
    }

    @Override // X.C1IGP
    public final void LJII(Layer layer) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        float fWidth = this.g.width();
        float fHeight = this.g.height();
        C719870S5m c719870S5m = C719870S5m.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[CoverMaskView:onLayerRotate] width:");
        sb.append(fWidth);
        sb.append(" height:");
        sb.append(fHeight);
        sb.append(" width/height:");
        sb.append(fWidth / fHeight);
        StringBuilderCache.release(sb);
        c719870S5m.LIZJ();
        LJIJI();
        if (LJIJJ().getVisibility() != 0) {
            LJIJJLI(true);
        }
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJIIIIZZ(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
        float fWidth = this.g.width();
        float fHeight = this.g.height();
        C719870S5m c719870S5m = C719870S5m.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[CoverMaskView:onRotation] width:");
        sb.append(fWidth);
        sb.append(" height:");
        sb.append(fHeight);
        sb.append(" width/height:");
        sb.append(fWidth / fHeight);
        StringBuilderCache.release(sb);
        c719870S5m.LIZJ();
        LJIJI();
        if (LJIJJ().getVisibility() != 0) {
            LJIJJLI(true);
        }
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJIIZILJ(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
        float fWidth = this.g.width();
        float fHeight = this.g.height();
        C719870S5m c719870S5m = C719870S5m.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[CoverMaskView:onScale] width:");
        sb.append(fWidth);
        sb.append(" height:");
        sb.append(fHeight);
        sb.append(" width/height:");
        sb.append(fWidth / fHeight);
        StringBuilderCache.release(sb);
        c719870S5m.LIZJ();
        LJIJI();
        if (LJIJJ().getVisibility() != 0) {
            LJIJJLI(true);
        }
    }

    public final void LJIJJLI(boolean z) {
        if (z) {
            if (this.f == 0) {
                C759160TjT.LIZIZ(this.b);
                C759160TjT.LIZIZ(this.c);
                C759160TjT.LJ(this.d);
                C759160TjT.LJ(this.e);
                return;
            }
            C759160TjT.LJ(this.b);
            C759160TjT.LJ(this.c);
            C759160TjT.LIZIZ(this.d);
            C759160TjT.LIZIZ(this.e);
            return;
        }
        C759160TjT.LIZIZ(this.b);
        C759160TjT.LIZIZ(this.c);
        C759160TjT.LIZIZ(this.d);
        C759160TjT.LIZIZ(this.e);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C728290Sam(Context context, Function0 getCurrentImageRectF) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(getCurrentImageRectF, "getCurrentImageRectF");
        this.a = getCurrentImageRectF;
        View view = new View(context);
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061c08));
        view.setId(R.id.bb5);
        SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.ugc.aweme.template.CoverMaskView.<init>()");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 48;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        view.setVisibility(4);
        this.b = view;
        View view2 = new View(context);
        view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061c08));
        view2.setId(R.id.bbf);
        SceneContextHookUtil.setViewInvokePoint(view2, "com.ss.android.ugc.aweme.template.CoverMaskView.<init>()");
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 48;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
        view2.setVisibility(4);
        this.c = view2;
        View view3 = new View(context);
        view3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061c08));
        view3.setId(R.id.bbw);
        SceneContextHookUtil.setViewInvokePoint(view3, "com.ss.android.ugc.aweme.template.CoverMaskView.<init>()");
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams3);
        view3.setVisibility(4);
        this.d = view3;
        View view4 = new View(context);
        view4.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061c08));
        view4.setId(R.id.bby);
        SceneContextHookUtil.setViewInvokePoint(view4, "com.ss.android.ugc.aweme.template.CoverMaskView.<init>()");
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 5;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams4);
        view4.setVisibility(4);
        this.e = view4;
        this.g = new ScaleRectF();
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS848S0100000_17(this, 342));
    }

    @Override // X.InterfaceC734820SlJ
    public final boolean LJIIL(BaseSticker item, float f, float f2) {
        Intrinsics.checkNotNullParameter(item, "item");
        return false;
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJFF(BaseSticker item, float f, float f2) {
        Intrinsics.checkNotNullParameter(item, "item");
        C719870S5m.LIZJ.LIZJ();
        LJIJJLI(false);
    }

    @Override // X.C1IGP
    public final void LJIILLIIL(Layer layer, float f, float f2) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        float fWidth = this.g.width();
        float fHeight = this.g.height();
        C719870S5m c719870S5m = C719870S5m.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[CoverMaskView:onLayerScale] width:");
        sb.append(fWidth);
        sb.append(" height:");
        sb.append(fHeight);
        sb.append(" width/height:");
        sb.append(fWidth / fHeight);
        StringBuilderCache.release(sb);
        c719870S5m.LIZJ();
        LJIJI();
        if (LJIJJ().getVisibility() != 0) {
            LJIJJLI(true);
        }
    }

    @Override // X.InterfaceC734820SlJ
    public final boolean LIZJ(BaseSticker item, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(item, "item");
        C719870S5m.LIZJ.LIZJ();
        LJIJI();
        if (LJIJJ().getVisibility() != 0) {
            LJIJJLI(true);
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC734820SlJ
    public final C734800SlH LJIJ(BaseSticker baseSticker, int i, float f, float f2, float f3, float f4, float f5) {
        C734830SlK.LIZ(this, baseSticker, i, f, f2, f3, f4);
        return null;
    }

    @Override // X.InterfaceC734820SlJ
    public final C734800SlH LIZLLL(BaseSticker baseSticker, int i, float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
        C734830SlK.LIZIZ(this, baseSticker, f, f2, f3, f4, f5, f6);
        return null;
    }
}
