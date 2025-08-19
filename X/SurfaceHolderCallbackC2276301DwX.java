package X;

import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ui_component.InfiniSurfaceView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DwX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class SurfaceHolderCallbackC2276301DwX extends LogicComponent<InterfaceC704170Rcy> implements InterfaceC704170Rcy, SurfaceHolder.Callback, InterfaceC680210QfQ {
    public AsyncContext _async_context;
    public final ObjectContainer a;
    public final FrameLayout b;
    public final FrameLayout c;
    public InfiniSurfaceView d;
    public InterfaceC2276321DwZ e;
    public SurfaceHolder f;
    public final Map<InterfaceC2276321DwZ, C2276311DwY> g;
    public boolean h;

    @Override // X.InterfaceC704170Rcy
    public final void V81() {
        this.h = true;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            s0(surfaceHolder);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC704170Rcy
    public final void oo() {
        this.d.setVisibility(0);
    }

    @Override // X.InterfaceC704170Rcy
    public final void zX() {
        this.c.setBackground(null);
    }

    @Override // X.InterfaceC704170Rcy
    public final boolean aZ0() {
        if (this.d.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC704170Rcy
    public final SurfaceView getSurfaceView() {
        if (this.h) {
            CukaieManifest.LJFF().i("InfiniSurfaceView#reCreateSurfaceView");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.c, this.d);
            this.d = t0();
            this.h = false;
        }
        return this.d;
    }

    public final InfiniSurfaceView t0() {
        InfiniSurfaceView infiniSurfaceView = new InfiniSurfaceView(this.b.getContext());
        Lazy lazy = SCreationConfig.LIZ;
        if (((Boolean) SCreationConfig.LJIJJLI.getValue()).booleanValue()) {
            infiniSurfaceView.setZOrderOnTop(false);
            infiniSurfaceView.setZOrderMediaOverlay(false);
        }
        SurfaceHolder holder = infiniSurfaceView.getHolder();
        CallbackContextCarrier.captureAndSet(this);
        holder.addCallback(this);
        this.c.addView(infiniSurfaceView, new FrameLayout.LayoutParams(-1, -1));
        infiniSurfaceView.setTag(R.id._4sq_res_0x7f0ac79c, Boolean.TRUE);
        infiniSurfaceView.setVisibility(8);
        return infiniSurfaceView;
    }

    @Override // X.InterfaceC704170Rcy
    public final void qJ0(InterfaceC2276321DwZ interfaceC2276321DwZ) {
        if (interfaceC2276321DwZ == null) {
            return;
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniSurfaceView#unBindSurface, consumer=");
        sb.append(interfaceC2276321DwZ);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        this.g.remove(interfaceC2276321DwZ);
        if (Intrinsics.areEqual(this.e, interfaceC2276321DwZ)) {
            interfaceC2276321DwZ.LIZIZ();
            this.e = null;
        }
    }

    public final void s0(SurfaceHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniSurfaceView#surfaceCreated, holder=");
        sb.append(holder);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        this.f = holder;
        InterfaceC2276321DwZ interfaceC2276321DwZ = this.e;
        if (interfaceC2276321DwZ != null) {
            Surface surface = holder.getSurface();
            Intrinsics.checkNotNullExpressionValue(surface, "getSurface(...)");
            this.d.getWidth();
            this.d.getHeight();
            interfaceC2276321DwZ.LIZJ(surface);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniSurfaceView#surfaceDestroyed, holder=");
        sb.append(holder);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        InterfaceC2276321DwZ interfaceC2276321DwZ = this.e;
        if (interfaceC2276321DwZ != null) {
            interfaceC2276321DwZ.LIZIZ();
        }
        this.f = null;
    }

    @Override // X.InterfaceC704170Rcy
    public final void Fx0(InterfaceC2276321DwZ interfaceC2276321DwZ) {
        Surface surface;
        if (interfaceC2276321DwZ != null && !Intrinsics.areEqual(interfaceC2276321DwZ, this.e)) {
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("InfiniSurfaceView#bindSurface, consumer=");
            sb.append(interfaceC2276321DwZ);
            interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
            InterfaceC2276321DwZ interfaceC2276321DwZ2 = this.e;
            if (interfaceC2276321DwZ2 != null) {
                Map<InterfaceC2276321DwZ, C2276311DwY> map = this.g;
                float pivotX = this.d.getPivotX();
                float pivotY = this.d.getPivotY();
                float scaleX = this.d.getScaleX();
                float scaleY = this.d.getScaleY();
                float translationX = this.d.getTranslationX();
                float translationY = this.d.getTranslationY();
                ViewGroup.LayoutParams layoutParams = this.d.getLayoutParams();
                Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
                ViewGroup.LayoutParams layoutParams2 = this.c.getLayoutParams();
                Intrinsics.checkNotNullExpressionValue(layoutParams2, "getLayoutParams(...)");
                map.put(interfaceC2276321DwZ2, new C2276311DwY(pivotX, pivotY, scaleX, scaleY, translationX, translationY, layoutParams, layoutParams2));
            }
            InterfaceC2276321DwZ interfaceC2276321DwZ3 = this.e;
            if (interfaceC2276321DwZ3 != null) {
                interfaceC2276321DwZ3.LIZIZ();
            }
            C2276311DwY c2276311DwY = (C2276311DwY) ((LinkedHashMap) this.g).get(interfaceC2276321DwZ);
            if (c2276311DwY != null) {
                this.d.setPivotX(c2276311DwY.LIZ);
                this.d.setPivotY(c2276311DwY.LIZIZ);
                this.d.setScaleX(c2276311DwY.LIZJ);
                this.d.setScaleY(c2276311DwY.LIZLLL);
                this.d.setTranslationX(c2276311DwY.LJ);
                this.d.setTranslationY(c2276311DwY.LJFF);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, c2276311DwY.LJI);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, c2276311DwY.LJII);
            }
            SurfaceHolder surfaceHolder = this.f;
            if (surfaceHolder != null && (surface = surfaceHolder.getSurface()) != null) {
                InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("InfiniSurfaceView#onBindSurface，surface=");
                sb2.append(surface);
                sb2.append(", consumer=");
                sb2.append(interfaceC2276321DwZ);
                interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb2));
                this.d.getWidth();
                this.d.getHeight();
                interfaceC2276321DwZ.LIZJ(surface);
                interfaceC2276321DwZ.LIZ(surface, this.d.getWidth(), this.d.getHeight());
            }
            this.e = interfaceC2276321DwZ;
        }
    }

    public SurfaceHolderCallbackC2276301DwX(ObjectContainer diContainer, FrameLayout container) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(container, "container");
        this.a = diContainer;
        this.b = container;
        FrameLayout frameLayout = new FrameLayout(container.getContext());
        container.addView(frameLayout, 0, new FrameLayout.LayoutParams(-1, -1));
        this.c = frameLayout;
        this.d = t0();
        this.g = new LinkedHashMap();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder holder, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniSurfaceView#surfaceChanged, holder=");
        sb.append(holder);
        sb.append(", width=");
        sb.append(i2);
        sb.append(", height=");
        sb.append(i3);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        this.f = holder;
        InterfaceC2276321DwZ interfaceC2276321DwZ = this.e;
        if (interfaceC2276321DwZ != null) {
            Surface surface = holder.getSurface();
            Intrinsics.checkNotNullExpressionValue(surface, "getSurface(...)");
            interfaceC2276321DwZ.LIZ(surface, i2, i3);
        }
    }
}
