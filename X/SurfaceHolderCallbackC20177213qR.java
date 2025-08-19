package X;

import Y.ARunnableS376S0100000_40;
import android.graphics.Rect;
import android.os.Build;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.android.ugc.playerkit.videoview.SurfaceViewWrapper;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.13qR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class SurfaceHolderCallbackC20177213qR implements SurfaceHolder.Callback {
    public AsyncContext _async_context;
    public final /* synthetic */ SurfaceViewWrapper a;

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(surfaceHolder);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public SurfaceHolderCallbackC20177213qR(SurfaceViewWrapper surfaceViewWrapper) {
        this.a = surfaceViewWrapper;
    }

    public final void LIZ(SurfaceHolder surfaceHolder) {
        String sourceId;
        InterfaceC20093313cu interfaceC20093313cu = this.a.p;
        if (interfaceC20093313cu != null && interfaceC20093313cu.getSourceId() != null) {
            sourceId = this.a.p.getSourceId();
        } else {
            sourceId = "";
        }
        SimRadar.keyScan("SurfaceViewWrapper", "onCreated", surfaceHolder.getSurface(), sourceId);
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("surfaceCreated, surface = ");
            SurfaceViewWrapper surfaceViewWrapper = this.a;
            Surface surface = surfaceHolder.getSurface();
            surfaceViewWrapper.getClass();
            sb.append(C13Y0.LJ(surface));
            sb.append(", surface frame = ");
            sb.append(surfaceHolder.getSurfaceFrame());
            PlayerLog.LIZIZ("SurfaceView", StringBuilderCache.release(sb));
        }
        if (!PlayerSettingCenter.isEnableSetSurfaceOptimize()) {
            Surface surface2 = surfaceHolder.getSurface();
            Intrinsics.checkNotNullParameter(surface2, "surface");
            C13XX.LIZ.put(surface2, surfaceHolder);
            Surface surface3 = surfaceHolder.getSurface();
            SurfaceViewWrapper listener = this.a;
            Intrinsics.checkNotNullParameter(surface3, "surface");
            Intrinsics.checkNotNullParameter(listener, "listener");
            C13XX.LIZJ.put(surface3, listener);
        }
        this.a.LJJIJ();
        Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
        Iterator<InterfaceC20176913qO> it = this.a.b.iterator();
        while (it.hasNext()) {
            InterfaceC20176913qO next = it.next();
            SurfaceViewWrapper surfaceViewWrapper2 = this.a;
            next.onSurfaceAvailable(surfaceViewWrapper2.p, surfaceViewWrapper2.getSurface(), surfaceFrame.width(), surfaceFrame.height());
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        String sourceId;
        InterfaceC20093313cu interfaceC20093313cu = this.a.p;
        if (interfaceC20093313cu != null && interfaceC20093313cu.getSourceId() != null) {
            sourceId = this.a.p.getSourceId();
        } else {
            sourceId = "";
        }
        SimRadar.keyScan("SurfaceViewWrapper", "onDestroyed", surfaceHolder.getSurface(), sourceId);
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("surfaceDestroyed, surface = ");
            SurfaceViewWrapper surfaceViewWrapper = this.a;
            Surface surface = surfaceHolder.getSurface();
            surfaceViewWrapper.getClass();
            sb.append(C13Y0.LJ(surface));
            PlayerLog.LIZIZ("SurfaceView", StringBuilderCache.release(sb));
        }
        Iterator<InterfaceC20176913qO> it = this.a.b.iterator();
        while (it.hasNext()) {
            InterfaceC20176913qO next = it.next();
            SurfaceViewWrapper surfaceViewWrapper2 = this.a;
            next.onSurfaceDestroyed(surfaceViewWrapper2.p, surfaceViewWrapper2.getSurface());
        }
        if (PlayerSettingCenter.isEnableSetSurfaceOptimize()) {
            if (PlayerLog.LIZ) {
                PlayerLog.LIZIZ("SurfaceView", "surfaceDestroyed, set surface not use native render");
            }
            C13XX.LJI(surfaceHolder.getSurface(), false);
        } else if (PlayerSettingCenter.isRemoveMapEntryWhenSurfaceDestroyed()) {
            if (PlayerLog.LIZ) {
                PlayerLog.LIZIZ("SurfaceView", "surfaceDestroyed, remove entries");
            }
            Surface surface2 = surfaceHolder.getSurface();
            Intrinsics.checkNotNullParameter(surface2, "surface");
            C13XX.LIZ.remove(surface2);
            Surface surface3 = surfaceHolder.getSurface();
            Intrinsics.checkNotNullParameter(surface3, "surface");
            C13XX.LIZJ.remove(surface3);
            C13XX.LJFF(surfaceHolder.getSurface());
        }
        this.a.g = true;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("surfaceChanged, surface = ");
            SurfaceViewWrapper surfaceViewWrapper = this.a;
            Surface surface = surfaceHolder.getSurface();
            surfaceViewWrapper.getClass();
            sb.append(C13XX.LJIIIIZZ(surface));
            sb.append(", widthXheight: ");
            sb.append(i2);
            sb.append("X");
            sb.append(i3);
            PlayerLog.LIZIZ("SurfaceView", StringBuilderCache.release(sb));
        }
        Iterator<InterfaceC20176913qO> it = this.a.b.iterator();
        while (it.hasNext()) {
            InterfaceC20176913qO next = it.next();
            SurfaceViewWrapper surfaceViewWrapper2 = this.a;
            next.onSurfaceTextureSizeChanged(surfaceViewWrapper2.p, surfaceViewWrapper2.getSurface(), i2, i3);
        }
        if (PlayerSettingCenter.isSurfaceViewEnableNewScrolling() && (this.a.a instanceof C0ZR5)) {
            if (PlayerSettingCenter.isFixTwoCasesVideoSeemsFreeze() && Build.VERSION.SDK_INT >= 33) {
                TimonTransmit.android_view_View_postDelayed(this.a.a, new ARunnableS376S0100000_40(this, 34), 50L);
            } else {
                ((C0ZR5) this.a.a).LIZIZ();
            }
        }
    }
}
