package X;

import android.content.Context;
import android.util.Pair;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VERecordData;
import dmt.av.video.VEPreviewMusicParams;
import dmt.av.video.editorfactory.VEVideoEditor;
import dmt.av.video.editorfactory.VideoEditorConfigure;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RyH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C717380RyH extends VEVideoEditor {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C717380RyH(VideoEditorConfigure configure) {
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
        SurfaceHolder.Callback callback = new SurfaceHolder.Callback() { // from class: X.0RyG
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
                Intrinsics.checkNotNullParameter(holder2, "holder");
                C717380RyH c717380RyH = this.a;
                C0S1H c0s1hLJIJI = c717380RyH.LJIJI();
                c717380RyH.getClass();
                c0s1hLJIJI.LLIFFJFJJ(VEEditor.SCALE_MODE.SCALE_MODE_CENTER_INSIDE_WITH_2DENGINE);
                InterfaceC714950RuM interfaceC714950RuM = c717380RyH.LJIIIZ;
                if (interfaceC714950RuM != null && interfaceC714950RuM.getCanvasWidth() > 0 && interfaceC714950RuM.getCanvasHeight() > 0) {
                    c0s1hLJIJI.LLILLL(interfaceC714950RuM.getCanvasWidth(), interfaceC714950RuM.getCanvasHeight());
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
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordData = ((C706720Rh5) params).o;
        if (multiEditVideoStatusRecordData == null) {
            return -21001;
        }
        MultiEditVideoRecordData multiEditVideoRecordData = multiEditVideoStatusRecordData.curMultiEditVideoRecordData;
        if (multiEditVideoRecordData == null) {
            return -21002;
        }
        Pair<Integer, Integer> playInOutTime = multiEditVideoRecordData.getPlayInOutTime();
        Integer num = (Integer) playInOutTime.first;
        Integer num2 = (Integer) playInOutTime.second;
        VERecordData vERecordDataLIZ = C717420RyL.LIZ(multiEditVideoRecordData);
        vERecordDataLIZ.setTimeRange(num.intValue() * 1000, num2.intValue() * 1000);
        return LJIJI().LJZ(vERecordDataLIZ, true);
    }
}
