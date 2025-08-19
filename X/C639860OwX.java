package X;

import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.livestreamv2.core.LiveCore;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.microedition.khronos.egl.EGLContext;

/* renamed from: X.0OwX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C639860OwX implements LiveCore.ILiveCoreVideoFrameAvailableListener, ILiveStream.IAudioFrameAvailableListener {
    public final LiveCore a;
    public final C639870OwY b;
    public C639880OwZ c;
    public C639930Owe d;
    public C639830OwU e;
    public C639940Owf f;
    public final C639920Owd g;
    public boolean h;
    public final Object i = new Object();
    public final Object j = new Object();
    public final List<LiveCore.ILiveCoreVideoFrameAvailableListener> k = new ArrayList();
    public final List<ILiveStream.IAudioFrameAvailableListener> l = new ArrayList();

    public final void LIZ(LiveCore.ILiveCoreVideoFrameAvailableListener iLiveCoreVideoFrameAvailableListener) {
        synchronized (this.i) {
            if (iLiveCoreVideoFrameAvailableListener != null) {
                if (!((ArrayList) this.k).contains(iLiveCoreVideoFrameAvailableListener)) {
                    ((ArrayList) this.k).add(iLiveCoreVideoFrameAvailableListener);
                }
            }
        }
    }

    public final void LIZIZ(LiveCore.ILiveCoreVideoFrameAvailableListener iLiveCoreVideoFrameAvailableListener) {
        synchronized (this.i) {
            if (iLiveCoreVideoFrameAvailableListener != null) {
                ((ArrayList) this.k).remove(iLiveCoreVideoFrameAvailableListener);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0OwY] */
    public C639860OwX(C640670Oxq c640670Oxq, LiveCore liveCore, C639920Owd c639920Owd) {
        this.a = liveCore;
        liveCore.getBuilder().getVideoCaptureWidth();
        liveCore.getBuilder().getVideoCaptureHeight();
        this.b = new InterfaceC627850OdA() { // from class: X.0OwY
            public final Object a = new Object();

            @Override // X.InterfaceC627850OdA
            public final void onTextureFrameAvailable(int i, float[] fArr, long j) {
            }

            public final void finalize() throws Throwable {
                super.finalize();
                synchronized (this.a) {
                }
            }
        };
        this.g = c639920Owd;
        this.e = new C639830OwU(this);
        this.f = new C639940Owf(this);
        this.c = new C639880OwZ(this);
        this.d = new C639930Owe(c639920Owd);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream.IAudioFrameAvailableListener
    public final void onAudioFrameAvailable(Buffer buffer, int i, int i2, int i3, long j) {
        ArrayList arrayList;
        synchronized (this.j) {
            arrayList = new ArrayList(this.l);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ILiveStream.IAudioFrameAvailableListener) it.next()).onAudioFrameAvailable(buffer, i, i2, i3, j);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore.ILiveCoreVideoFrameAvailableListener
    public final void onI420FrameAvailable(ByteBuffer byteBuffer, int i, int i2, long j, Object... objArr) {
        ArrayList arrayList;
        synchronized (this.i) {
            arrayList = new ArrayList(this.k);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            LiveCore.ILiveCoreVideoFrameAvailableListener iLiveCoreVideoFrameAvailableListener = (LiveCore.ILiveCoreVideoFrameAvailableListener) it.next();
            if (iLiveCoreVideoFrameAvailableListener != null) {
                iLiveCoreVideoFrameAvailableListener.onI420FrameAvailable(byteBuffer, i, i2, j, objArr);
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream.ITextureFrameAvailableListener
    public final void onTextureFrameAvailable(EGLContext eGLContext, int i, boolean z, int i2, int i3, long j, float[] fArr, Object... objArr) {
        ArrayList arrayList;
        synchronized (this.i) {
            arrayList = new ArrayList(this.k);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ILiveStream.ITextureFrameAvailableListener iTextureFrameAvailableListener = (ILiveStream.ITextureFrameAvailableListener) it.next();
            if (iTextureFrameAvailableListener != null) {
                iTextureFrameAvailableListener.onTextureFrameAvailable(eGLContext, i, z, i2, i3, j, fArr, objArr);
            }
        }
    }
}
