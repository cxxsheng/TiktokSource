package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.effect.EffectWrapper;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.utils.AVLog;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.microedition.khronos.egl.EGLContext;

/* renamed from: X.0OwU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C639830OwU implements InterfaceC639850OwW, LiveCore.ILiveCoreVideoFrameAvailableListener {
    public final ArrayList<LiveCore.ILiveCoreVideoFrameAvailableListener> a = new ArrayList<>();
    public final List<Object> b = new ArrayList();
    public ByteBuffer c;
    public final C639860OwX d;

    public final int LIZLLL() {
        int size;
        synchronized (this.b) {
            size = ((ArrayList) this.b).size();
        }
        return size;
    }

    public final C640090Owu LIZ() {
        C640090Owu c640090Owu;
        AVLog.d("InteractVideoClientFactory", "Create video client ");
        synchronized (this.a) {
            if (this.a.isEmpty()) {
                this.d.LIZ(this);
            }
            c640090Owu = new C640090Owu();
            this.a.add(c640090Owu);
        }
        return c640090Owu;
    }

    public final ByteBuffer LIZJ() {
        Object objRemove;
        synchronized (this.b) {
            if (!((ArrayList) this.b).isEmpty()) {
                objRemove = ((ArrayList) this.b).remove(0);
            } else {
                objRemove = null;
            }
        }
        if (objRemove instanceof ByteBuffer) {
            return (ByteBuffer) objRemove;
        }
        if ((objRemove instanceof String) && objRemove != null) {
            String str = (String) objRemove;
            int length = str.length();
            ByteBuffer byteBuffer = this.c;
            if (byteBuffer == null || byteBuffer.capacity() < length + 64) {
                this.c = ByteBuffer.allocateDirect(length + 64);
                if (length > 1024) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sei length ");
                    sb.append(length);
                    sb.append(" is too large.");
                    AVLog.iow("InteractVideoClientFactory", StringBuilderCache.release(sb));
                }
            }
            int i = 3;
            int iBuildBufferFromString = 0;
            while (true) {
                int i2 = i - 1;
                if (i <= 0 || (iBuildBufferFromString = EffectWrapper.AlgorithmResult.buildBufferFromString(str, this.c)) != 0) {
                    break;
                }
                this.c = ByteBuffer.allocateDirect(this.c.capacity() * 2);
                i = i2;
            }
            if (iBuildBufferFromString > 0) {
                this.c.position(0);
                this.c.limit(iBuildBufferFromString);
                return this.c.slice();
            }
        }
        return null;
    }

    public C639830OwU(C639860OwX c639860OwX) {
        this.d = c639860OwX;
    }

    public final void LIZIZ(InterfaceC639840OwV interfaceC639840OwV) {
        AVLog.d("InteractVideoClientFactory", "Destroy video client ");
        synchronized (this.a) {
            this.a.remove((C640090Owu) interfaceC639840OwV);
            if (this.a.isEmpty()) {
                this.d.LIZ(this);
                this.d.LIZIZ(this);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004e A[Catch: all -> 0x005e, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0008, B:9:0x0012, B:11:0x001c, B:13:0x0028, B:15:0x0030, B:18:0x0042, B:20:0x004e, B:21:0x005c, B:16:0x0038, B:17:0x003b), top: B:26:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(java.lang.Object r6) {
        /*
            r5 = this;
            java.util.List<java.lang.Object> r2 = r5.b
            monitor-enter(r2)
            boolean r0 = r6 instanceof java.nio.ByteBuffer     // Catch: java.lang.Throwable -> L5e
            r3 = 0
            if (r0 == 0) goto L3b
            r0 = r6
            java.nio.ByteBuffer r0 = (java.nio.ByteBuffer) r0     // Catch: java.lang.Throwable -> L5e
            boolean r0 = com.ss.avframework.livestreamv2.utils.ZlibCompressUtils.isContourInfo(r0)     // Catch: java.lang.Throwable -> L5e
            if (r0 == 0) goto L3b
            r4 = 0
        L12:
            java.util.List<java.lang.Object> r0 = r5.b     // Catch: java.lang.Throwable -> L5e
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L5e
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L5e
            if (r4 >= r0) goto L3b
            java.util.List<java.lang.Object> r0 = r5.b     // Catch: java.lang.Throwable -> L5e
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L5e
            java.lang.Object r1 = r0.get(r4)     // Catch: java.lang.Throwable -> L5e
            boolean r0 = r1 instanceof java.nio.ByteBuffer     // Catch: java.lang.Throwable -> L5e
            if (r0 == 0) goto L38
            java.nio.ByteBuffer r1 = (java.nio.ByteBuffer) r1     // Catch: java.lang.Throwable -> L5e
            boolean r0 = com.ss.avframework.livestreamv2.utils.ZlibCompressUtils.isContourInfo(r1)     // Catch: java.lang.Throwable -> L5e
            if (r0 == 0) goto L38
            java.util.List<java.lang.Object> r0 = r5.b     // Catch: java.lang.Throwable -> L5e
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L5e
            r0.set(r4, r6)     // Catch: java.lang.Throwable -> L5e
            goto L42
        L38:
            int r4 = r4 + 1
            goto L12
        L3b:
            java.util.List<java.lang.Object> r0 = r5.b     // Catch: java.lang.Throwable -> L5e
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L5e
            r0.add(r6)     // Catch: java.lang.Throwable -> L5e
        L42:
            java.util.List<java.lang.Object> r0 = r5.b     // Catch: java.lang.Throwable -> L5e
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L5e
            int r1 = r0.size()     // Catch: java.lang.Throwable -> L5e
            r0 = 30
            if (r1 <= r0) goto L5c
            java.lang.String r1 = "InteractVideoClientFactory"
            java.lang.String r0 = "SEI buffer overflow with drop old sei..."
            com.ss.avframework.utils.AVLog.e(r1, r0)     // Catch: java.lang.Throwable -> L5e
            java.util.List<java.lang.Object> r0 = r5.b     // Catch: java.lang.Throwable -> L5e
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L5e
            r0.remove(r3)     // Catch: java.lang.Throwable -> L5e
        L5c:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L5e
            return
        L5e:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L5e
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C639830OwU.LJ(java.lang.Object):void");
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore.ILiveCoreVideoFrameAvailableListener
    public final void onI420FrameAvailable(ByteBuffer byteBuffer, int i, int i2, long j, Object... objArr) {
        Object[] objArr2 = objArr;
        if (objArr2.length < 1) {
            objArr2 = new Object[]{null};
        }
        if (objArr2[0] == null && LIZLLL() > 0) {
            objArr2[0] = LIZJ();
        }
        synchronized (this.a) {
            Iterator<LiveCore.ILiveCoreVideoFrameAvailableListener> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().onI420FrameAvailable(byteBuffer, i, i2, j, objArr2);
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream.ITextureFrameAvailableListener
    public final void onTextureFrameAvailable(EGLContext eGLContext, int i, boolean z, int i2, int i3, long j, float[] fArr, Object... objArr) {
        Object[] objArr2 = objArr;
        if (objArr2.length < 1) {
            objArr2 = new Object[]{null};
        }
        if (objArr2[0] == null && LIZLLL() > 0) {
            objArr2[0] = LIZJ();
        }
        synchronized (this.a) {
            Iterator<LiveCore.ILiveCoreVideoFrameAvailableListener> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().onTextureFrameAvailable(eGLContext, i, z, i2, i3, j, fArr, objArr2);
            }
        }
    }
}
