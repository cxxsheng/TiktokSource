package X;

import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttvecamera.TECameraFrame;
import com.ss.android.ttvecamera.TEFrameSizei;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0w0e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1768370w0e extends AbstractC1768330w0a {
    public C1768380w0f LJIILLIIL;
    public int LJIIZILJ;
    public final SurfaceTexture LJIJ;
    public byte[][] LJIJI;
    public int LJIJJ;

    @Override // X.AbstractC1768330w0a
    public final Surface LIZJ() {
        return null;
    }

    @Override // X.AbstractC1768330w0a
    public final int LJIIL() {
        return 4;
    }

    @Override // X.AbstractC1768330w0a
    public final void LJIILLIIL() {
    }

    @Override // X.AbstractC1768330w0a
    public final SurfaceTexture LJI() {
        return this.LJIJ;
    }

    public final byte[][] LJJII() {
        TEFrameSizei tEFrameSizei = this.LIZJ;
        int i = ((tEFrameSizei.a * tEFrameSizei.b) * 3) / 2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getBuffers current bufferSize: ");
        sb.append(i);
        sb.append(" mCallbackBytebufferSize:");
        sb.append(this.LJIJJ);
        C1766350vxO.LIZ("TECallbackWithBufferProvider", StringBuilderCache.release(sb));
        int i2 = this.LJIJJ;
        if (i > i2 || i2 == 0) {
            this.LJIJI = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 3, i);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("new mCallbackBytebuffer size :");
            sb2.append(i);
            C1766350vxO.LIZ("TECallbackWithBufferProvider", StringBuilderCache.release(sb2));
            this.LJIJJ = i;
        }
        return this.LJIJI;
    }

    public C1768370w0e(C1767700vzZ c1767700vzZ, InterfaceC1767730vzc interfaceC1767730vzc) {
        super(c1767700vzZ, interfaceC1767730vzc);
        this.LJIJ = c1767700vzZ.LIZLLL;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0w0f] */
    @Override // X.AbstractC1768330w0a
    public final void LJIILJJIL(List list, TEFrameSizei tEFrameSizei) {
        if (((ArrayList) list).size() > 0) {
            if (tEFrameSizei == null) {
                tEFrameSizei = this.LIZJ;
            }
            this.LIZJ = C1766340vxN.LIZIZ(list, tEFrameSizei, this.LJ.LIZ().l4);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init, setDefaultBufferSize, mSize = ");
        sb.append(this.LIZJ);
        C1766350vxO.LIZLLL("TECallbackWithBufferProvider", StringBuilderCache.release(sb));
        SurfaceTexture surfaceTexture = this.LJIJ;
        TEFrameSizei tEFrameSizei2 = this.LIZJ;
        surfaceTexture.setDefaultBufferSize(tEFrameSizei2.a, tEFrameSizei2.b);
        TEFrameSizei tEFrameSizei3 = this.LIZJ;
        final int i = tEFrameSizei3.a;
        final int i2 = tEFrameSizei3.b;
        this.LJIILLIIL = new Camera.PreviewCallback() { // from class: X.0w0f
            @Override // android.hardware.Camera.PreviewCallback
            public final void onPreviewFrame(byte[] bArr, Camera camera) {
                int length;
                int length2;
                TEFrameSizei tEFrameSizei4;
                int i3;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onPreviewFrame, data length = ");
                if (bArr != null) {
                    length = bArr.length;
                } else {
                    length = 0;
                }
                sb2.append(length);
                sb2.append(", mSize.width = ");
                sb2.append(this.c.LIZJ.a);
                sb2.append(", mSize.height = ");
                sb2.append(this.c.LIZJ.b);
                sb2.append(", bufferWidth = ");
                sb2.append(i);
                sb2.append(", bufferHeight = ");
                sb2.append(i2);
                C1766350vxO.LIZ("TECallbackWithBufferProvider", StringBuilderCache.release(sb2));
                C1768370w0e c1768370w0e = this.c;
                c1768370w0e.getClass();
                if (bArr != null && (length2 = bArr.length) > 0 && (tEFrameSizei4 = c1768370w0e.LIZJ) != null && (i3 = c1768370w0e.LJIIZILJ) < 3) {
                    c1768370w0e.LJIIZILJ = i3 + 1;
                    int i4 = tEFrameSizei4.a * tEFrameSizei4.b;
                    if (i4 > length2) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("checkPreviewData failed: mSize: ");
                        sb3.append(c1768370w0e.LIZJ);
                        sb3.append(", length: ");
                        sb3.append(length2);
                        C1766350vxO.LIZIZ("TECallbackWithBufferProvider", StringBuilderCache.release(sb3));
                    } else {
                        int i5 = i4 / 300;
                        int i6 = i5 / 2;
                        byte b = bArr[0];
                        byte b2 = bArr[i4];
                        int i7 = 0;
                        do {
                            int i8 = i7 * i5;
                            int i9 = (i7 * i6) + i4;
                            if (i8 >= length2 || i9 >= length2) {
                                break;
                            }
                            if (b == bArr[i8] && b2 == bArr[i9]) {
                                i7++;
                            } else {
                                TECameraFrame tECameraFrame = new TECameraFrame(i, i2, System.currentTimeMillis() * 1000);
                                tECameraFrame.LJ(bArr, this.c.LJ.getFrameRotation(), TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_NV21, this.c.LJ.LIZ().d);
                                InterfaceC1767730vzc interfaceC1767730vzc = this.c.LJ;
                                interfaceC1767730vzc.LJJIJ(interfaceC1767730vzc.LJL());
                                this.c.LJIILL(tECameraFrame);
                                break;
                            }
                        } while (i7 < 300);
                    }
                } else {
                    TECameraFrame tECameraFrame2 = new TECameraFrame(i, i2, System.currentTimeMillis() * 1000);
                    tECameraFrame2.LJ(bArr, this.c.LJ.getFrameRotation(), TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_NV21, this.c.LJ.LIZ().d);
                    InterfaceC1767730vzc interfaceC1767730vzc2 = this.c.LJ;
                    interfaceC1767730vzc2.LJJIJ(interfaceC1767730vzc2.LJL());
                    this.c.LJIILL(tECameraFrame2);
                    break;
                }
                if (camera != null) {
                    camera.addCallbackBuffer(bArr);
                }
            }
        };
    }
}
