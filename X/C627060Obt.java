package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ieslivestreamsdk.legacy.LiveStreamPrinter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.livestreamv2.filter.IFilterManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.microedition.khronos.egl.EGLContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Obt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C627060Obt {
    public ILiveStream.ILiveStreamAddSeiListener LIZ;
    public ILiveStream.ILiveStreamAudioDeviceInfoListener LIZIZ;
    public ILiveStream.ILiveStreamErrorListener LIZJ;
    public ILiveStream.ILiveStreamDataListener LIZLLL;
    public ILiveStream.ILiveStreamInfoListener LJ;
    public IFilterManager LJFF;
    public C0OZI LJIIIIZZ;
    public final List<ILiveStream.ITextureFrameAvailableListener> LJI = new ArrayList();
    public final Object LJII = new Object();
    public final C627150Oc2 LJIIIZ = new ILiveStream.ITextureFrameAvailableListener() { // from class: X.0Oc2
        @Override // com.ss.avframework.livestreamv2.ILiveStream.ITextureFrameAvailableListener
        public final void onTextureFrameAvailable(EGLContext eGLContext, int i, boolean z, int i2, int i3, long j, float[] fArr, Object... extraDatas) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(extraDatas, "extraDatas");
            synchronized (this.a.LJII) {
                arrayList = new ArrayList();
                arrayList.addAll(this.a.LJI);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((ILiveStream.ITextureFrameAvailableListener) it.next()).onTextureFrameAvailable(eGLContext, i, z, i2, i3, j, fArr, Arrays.copyOf(extraDatas, extraDatas.length));
            }
        }
    };

    public final void LIZ(int i, int i2, Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        try {
            ILiveStream.ILiveStreamErrorListener iLiveStreamErrorListener = this.LIZJ;
            if (iLiveStreamErrorListener != null) {
                iLiveStreamErrorListener.onError(i, i2, exception);
            }
            LiveStreamPrinter.INSTANCE.println("reportLiveCoreError code1: " + i + ", code2: " + i2 + ", exception: " + exception);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ieslivestreamsdk.lis2.ListenerManager", "rlivcorer", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LIZIZ(int i, int i2, int i3) {
        if (i == 11) {
            try {
                C0OZI c0ozi = this.LJIIIIZZ;
                if (c0ozi != null) {
                    c0ozi.LJFF.set(2);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ieslivestreamsdk.lis2.ListenerManager", "rlivcori", "java/lang/Throwable", ProfileManager.VERSION);
                return;
            }
        }
        ILiveStream.ILiveStreamInfoListener iLiveStreamInfoListener = this.LJ;
        if (iLiveStreamInfoListener != null) {
            iLiveStreamInfoListener.onInfo(i, i2, i3);
        }
        LiveStreamPrinter.INSTANCE.println("reportLiveCoreInfo code1: " + i + ", code2: " + i2 + ", code3: " + i3);
    }
}
