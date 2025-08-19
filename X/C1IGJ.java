package X;

import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.ies.nleimage.jni.NLEImage;
import com.bytedance.ies.nleimage.jni.NLEImageRender;
import com.bytedance.ies.nleimage.jni.NLEImageSwigJNI;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.editor.nle.NLEImageEditor;
import com.ss.android.ugc.aweme.editor.nle.utils.NLEImageRenderHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IGJ, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IGJ implements SurfaceHolder.Callback {
    public AsyncContext _async_context;
    public InterfaceC1777640wFb a;
    public Float b;
    public Float c;
    public boolean d;
    public final /* synthetic */ NLEImageEditor e;

    public C1IGJ(NLEImageEditor nLEImageEditor) {
        this.e = nLEImageEditor;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder holder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            Intrinsics.checkNotNullParameter(holder, "holder");
            InterfaceC1777640wFb interfaceC1777640wFb = this.a;
            if (interfaceC1777640wFb != null) {
                interfaceC1777640wFb.onSurfaceCreated(holder);
            }
            C719870S5m c719870S5m = C719870S5m.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[surfaceCreated], surface: ");
            sb.append(holder.getSurface());
            StringBuilderCache.release(sb);
            c719870S5m.LIZJ();
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        NLEImageRenderHolder nLEImageRenderHolder = this.e.LJFF;
        Surface surface = holder.getSurface();
        Intrinsics.checkNotNullExpressionValue(surface, "getSurface(...)");
        nLEImageRenderHolder.getClass();
        nLEImageRenderHolder.LIZJ = false;
        NLEImageRender nLEImageRenderLIZLLL = nLEImageRenderHolder.LIZLLL();
        NLEImageSwigJNI.NLEImageRender_detachNativeSurface(nLEImageRenderLIZLLL.LIZ, nLEImageRenderLIZLLL, surface);
        InterfaceC1777640wFb interfaceC1777640wFb = this.a;
        if (interfaceC1777640wFb != null) {
            interfaceC1777640wFb.LLIIIL();
        }
        this.d = true;
        C719870S5m c719870S5m = C719870S5m.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[surfaceDestroyed], surface: ");
        sb.append(holder.getSurface());
        sb.append(" hasDetach:");
        sb.append(this.d);
        StringBuilderCache.release(sb);
        c719870S5m.LIZJ();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder holder, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        NLEImageRenderHolder nLEImageRenderHolder = this.e.LJFF;
        Surface surface = holder.getSurface();
        Intrinsics.checkNotNullExpressionValue(surface, "getSurface(...)");
        nLEImageRenderHolder.getClass();
        nLEImageRenderHolder.LIZJ = true;
        NLEImageRender nLEImageRenderLIZLLL = nLEImageRenderHolder.LIZLLL();
        NLEImageSwigJNI.NLEImageRender_attachNativeSurface(nLEImageRenderLIZLLL.LIZ, nLEImageRenderLIZLLL, surface);
        NLEImage nLEImage = this.e.LIZLLL;
        if (nLEImage != null) {
            nLEImage.LJIIL();
        }
        this.b = Float.valueOf(i2 * 1.0f);
        this.c = Float.valueOf(i3 * 1.0f);
        C719870S5m c719870S5m = C719870S5m.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[surfaceChanged], surface: ");
        sb.append(holder.getSurface());
        sb.append(" width: ");
        sb.append(i2);
        sb.append(", height: ");
        sb.append(i3);
        sb.append(", hasDetach:");
        sb.append(this.d);
        StringBuilderCache.release(sb);
        c719870S5m.LIZJ();
        if (this.d) {
            InterfaceC1777640wFb interfaceC1777640wFb = this.a;
            if (interfaceC1777640wFb instanceof InterfaceC721820SCz) {
                Intrinsics.checkNotNull(interfaceC1777640wFb, "null cannot be cast to non-null type com.ss.android.ugc.aweme.editor.listener.SurfaceEventListener");
                ((InterfaceC721820SCz) interfaceC1777640wFb).LJJJZ();
                this.d = false;
                return;
            }
        }
        InterfaceC1777640wFb interfaceC1777640wFb2 = this.a;
        if (interfaceC1777640wFb2 == null) {
            return;
        }
        interfaceC1777640wFb2.onSurfaceChanged(i2, i3);
    }
}
