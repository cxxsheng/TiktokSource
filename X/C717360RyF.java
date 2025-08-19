package X;

import android.content.Context;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.vesdk.VEEditor;
import dmt.av.video.VEPreviewMusicParams;
import dmt.av.video.editorfactory.VEVideoEditor;
import dmt.av.video.editorfactory.VideoEditorConfigure;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RyF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C717360RyF extends VEVideoEditor {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C717360RyF(VideoEditorConfigure configure) {
        super(configure, ThreadPoolHelper.getScheduledExecutor());
        Intrinsics.checkNotNullParameter(configure, "configure");
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditor
    public final boolean LJIIJ(VEPreviewMusicParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJIIJ(params);
        return false;
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditor
    public final void LJJIJIL(SurfaceView surfaceView) {
        if (surfaceView == null) {
            return;
        }
        SurfaceHolder holder = surfaceView.getHolder();
        SurfaceHolder.Callback callback = new SurfaceHolder.Callback() { // from class: X.0RyE
            public AsyncContext _async_context;

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(SurfaceHolder holder2) {
                Intrinsics.checkNotNullParameter(holder2, "holder");
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceCreated(SurfaceHolder holder2) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    Intrinsics.checkNotNullParameter(holder2, "holder");
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(SurfaceHolder holder2, int i, int i2, int i3) {
                InterfaceC714950RuM interfaceC714950RuM;
                int canvasWidth;
                Intrinsics.checkNotNullParameter(holder2, "holder");
                C717360RyF c717360RyF = this.a;
                C0S1H c0s1hLJIJI = c717360RyF.LJIJI();
                c717360RyF.getClass();
                c0s1hLJIJI.LLIFFJFJJ(VEEditor.SCALE_MODE.SCALE_MODE_CENTER_INSIDE_WITH_2DENGINE);
                InterfaceC714950RuM interfaceC714950RuM2 = c717360RyF.LJIIIZ;
                int canvasHeight = 0;
                if (interfaceC714950RuM2 != null && interfaceC714950RuM2.getCanvasWidth() > 0 && (interfaceC714950RuM = c717360RyF.LJIIIZ) != null && interfaceC714950RuM.getCanvasHeight() > 0) {
                    InterfaceC714950RuM interfaceC714950RuM3 = c717360RyF.LJIIIZ;
                    if (interfaceC714950RuM3 != null) {
                        canvasWidth = interfaceC714950RuM3.getCanvasWidth();
                    } else {
                        canvasWidth = 0;
                    }
                    InterfaceC714950RuM interfaceC714950RuM4 = c717360RyF.LJIIIZ;
                    if (interfaceC714950RuM4 != null) {
                        canvasHeight = interfaceC714950RuM4.getCanvasHeight();
                    }
                    c0s1hLJIJI.LLILLL(canvasWidth, canvasHeight);
                }
            }
        };
        CallbackContextCarrier.captureAndSet(callback);
        holder.addCallback(callback);
    }

    @Override // dmt.av.video.editorfactory.VEVideoEditor
    public final int LJJII(Context context, InterfaceC714950RuM params, SurfaceView surfaceView, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJJII(context, params, surfaceView, lifecycleOwner);
        return LJIJI().LJZ(((C706740Rh7) params).n, true);
    }
}
