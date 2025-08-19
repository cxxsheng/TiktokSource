package X;

import android.graphics.SurfaceTexture;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttvecamera.TECameraFrame;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateOnFrameAvailableListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import t.TimonTransmit;

/* renamed from: X.0w0Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1768320w0Z extends AbstractC1768330w0a {
    public final Map<Integer, SurfaceTexture> LJIILLIIL;
    public final Map<Integer, List<Surface>> LJIIZILJ;
    public final Map<Integer, List<ImageReader>> LJIJ;
    public final Map<Integer, Integer> LJIJI;
    public final Map<Integer, InterfaceC1767590vzO> LJIJJ;
    public final int LJIJJLI;
    public final int LJIL;

    @Override // X.AbstractC1768330w0a
    public final SurfaceTexture LJI() {
        return null;
    }

    @Override // X.AbstractC1768330w0a
    public final int LJIIL() {
        return 32;
    }

    @Override // X.AbstractC1768330w0a
    public final void LJIILLIIL() {
    }

    @Override // X.AbstractC1768330w0a
    public final SurfaceTexture LJII() {
        return (SurfaceTexture) ((HashMap) this.LJIILLIIL).get(9);
    }

    @Override // X.AbstractC1768330w0a
    public final Surface LIZJ() {
        if (((HashMap) this.LJIIZILJ).get(0) != null) {
            return (Surface) ((List) ((HashMap) this.LJIIZILJ).get(0)).get(0);
        }
        return null;
    }

    @Override // X.AbstractC1768330w0a
    public final Surface[] LJIIIZ() {
        if (((HashMap) this.LJIIZILJ).get(0) != null) {
            return (Surface[]) ((List) ((HashMap) this.LJIIZILJ).get(0)).toArray(new Surface[0]);
        }
        return null;
    }

    @Override // X.AbstractC1768330w0a
    public final void LJIIZILJ() {
        for (Map.Entry entry : ((ConcurrentHashMap) this.LJIJJ).entrySet()) {
            if (entry.getValue() instanceof InterfaceC1767580vzN) {
                entry.setValue(this.LJIILL);
            } else {
                entry.setValue(this.LJIILJJIL);
            }
        }
    }

    @Override // X.AbstractC1768330w0a
    public final void LJIJ() {
        for (Map.Entry entry : ((HashMap) this.LJIILLIIL).entrySet()) {
            if (entry.getValue() != null && Build.VERSION.SDK_INT >= 26 && !((SurfaceTexture) entry.getValue()).isReleased()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("releaseSurfaceTexture, mSurfaceTexture = ");
                sb.append(entry.getValue());
                C1766350vxO.LIZLLL("TEMultiSurfaceTextureProvider", StringBuilderCache.release(sb));
                ((SurfaceTexture) entry.getValue()).release();
            }
        }
    }

    @Override // X.AbstractC1768330w0a
    public final Surface LIZLLL(int i) {
        if (((HashMap) this.LJIIZILJ).get(Integer.valueOf(i)) != null) {
            return (Surface) ((List) ((HashMap) this.LJIIZILJ).get(Integer.valueOf(i))).get(0);
        }
        return null;
    }

    @Override // X.AbstractC1768330w0a
    public final Surface[] LJIIJ(int i) {
        if (((HashMap) this.LJIIZILJ).get(Integer.valueOf(i)) != null) {
            return (Surface[]) ((List) ((HashMap) this.LJIIZILJ).get(Integer.valueOf(i))).toArray(new Surface[0]);
        }
        return null;
    }

    @Override // X.AbstractC1768330w0a
    public final void LJIJJLI(InterfaceC1767590vzO interfaceC1767590vzO) {
        if (((ConcurrentHashMap) this.LJIJJ).get(Integer.valueOf(this.LJIJJLI)) == null) {
            ((ConcurrentHashMap) this.LJIJJ).put(Integer.valueOf(this.LJIJJLI), interfaceC1767590vzO);
        } else {
            ((ConcurrentHashMap) this.LJIJJ).put(Integer.valueOf(this.LJIL), interfaceC1767590vzO);
        }
    }

    public C1768320w0Z(C1767700vzZ c1767700vzZ, InterfaceC1767730vzc interfaceC1767730vzc) {
        super(c1767700vzZ, interfaceC1767730vzc);
        this.LJIL = 1;
        this.LJIILLIIL = new HashMap();
        this.LJIIZILJ = new HashMap();
        this.LJIJ = new HashMap();
        this.LJIJI = new HashMap();
        this.LJIJJ = new ConcurrentHashMap();
        if (interfaceC1767730vzc instanceof C1768590w10) {
            interfaceC1767730vzc.getClass();
            int i = C1768590w10.LJIILLIIL;
            this.LJIJJLI = i;
            this.LJIL = i != 0 ? 0 : 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        r0 = 35;
     */
    @Override // X.AbstractC1768330w0a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIILIIL(android.hardware.camera2.params.StreamConfigurationMap r7, com.ss.android.ttvecamera.TEFrameSizei r8) {
        /*
            r6 = this;
            int[] r5 = r7.getOutputFormats()
            com.ss.android.ttvecamera.TECameraFrame$ETEPixelFormat r0 = r6.LIZIZ
            int r4 = com.ss.android.ttvecamera.TECameraFrame.LJII(r0)
            int r3 = r5.length
            r2 = 0
            r1 = 0
        Ld:
            if (r1 >= r3) goto L15
            r0 = r5[r1]
            if (r0 != r4) goto L23
            if (r0 != 0) goto L17
        L15:
            r0 = 35
        L17:
            android.util.Size[] r0 = r7.getOutputSizes(r0)
            java.util.List r0 = X.AbstractC1768330w0a.LIZ(r0)
            r6.LJIILJJIL(r0, r8)
            return r2
        L23:
            int r1 = r1 + 1
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1768320w0Z.LJIILIIL(android.hardware.camera2.params.StreamConfigurationMap, com.ss.android.ttvecamera.TEFrameSizei):int");
    }

    @Override // X.AbstractC1768330w0a
    public final void LJIILJJIL(List list, TEFrameSizei tEFrameSizei) {
        if (list != null && ((ArrayList) list).size() > 0) {
            this.LIZJ = C1766340vxN.LIZIZ(list, this.LIZJ, this.LJ.LIZ().l4);
        }
        for (final Map.Entry entry : ((HashMap) this.LJIILLIIL).entrySet()) {
            SurfaceTexture surfaceTexture = (SurfaceTexture) entry.getValue();
            int iIntValue = ((Integer) entry.getKey()).intValue();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (surfaceTexture != null) {
                TEFrameSizei tEFrameSizei2 = this.LIZJ;
                surfaceTexture.setDefaultBufferSize(tEFrameSizei2.a, tEFrameSizei2.b);
                arrayList2.add(new Surface(surfaceTexture));
            }
            for (int i = 0; i < this.LJI; i++) {
                TEFrameSizei tEFrameSizei3 = this.LIZJ;
                ImageReader imageReaderNewInstance = ImageReader.newInstance(tEFrameSizei3.a, tEFrameSizei3.b, TECameraFrame.LJII(this.LIZIZ), 1);
                imageReaderNewInstance.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: X.0w0Q
                    @Override // android.media.ImageReader.OnImageAvailableListener
                    public final void onImageAvailable(ImageReader imageReader) {
                        Image imageAcquireNextImage = imageReader.acquireNextImage();
                        if (imageAcquireNextImage == null) {
                            return;
                        }
                        TECameraFrame tECameraFrame = new TECameraFrame(imageAcquireNextImage.getWidth(), imageAcquireNextImage.getHeight(), System.currentTimeMillis() * 1000);
                        tECameraFrame.LJI(new C1764160vtr(imageAcquireNextImage.getPlanes()), this.b.LJ.LJIILLIIL(((Integer) entry.getKey()).intValue()), this.b.LIZIZ, ((Integer) entry.getKey()).intValue());
                        if (((ConcurrentHashMap) this.b.LJIJJ).get(entry.getKey()) != null) {
                            ((InterfaceC1767590vzO) ((ConcurrentHashMap) this.b.LJIJJ).get(entry.getKey())).onFrameCaptured(tECameraFrame);
                        }
                        imageAcquireNextImage.close();
                    }
                }, this.LJ.getHandler());
                arrayList.add(imageReaderNewInstance);
                arrayList2.add(imageReaderNewInstance.getSurface());
            }
            ((HashMap) this.LJIJ).put(Integer.valueOf(iIntValue), arrayList);
            ((HashMap) this.LJIIZILJ).put(Integer.valueOf(iIntValue), arrayList2);
        }
    }

    @Override // X.AbstractC1768330w0a
    public final void LJJ(int i, SurfaceTexture surfaceTexture, int i2) {
        SurfaceTexture.OnFrameAvailableListener onFrameAvailableListener;
        if (((HashMap) this.LJIILLIIL).get(Integer.valueOf(this.LJIJJLI)) == null) {
            ((HashMap) this.LJIILLIIL).put(Integer.valueOf(this.LJIJJLI), surfaceTexture);
            ((HashMap) this.LJIJI).put(Integer.valueOf(this.LJIJJLI), Integer.valueOf(i2));
            final int i3 = this.LJIJJLI;
            onFrameAvailableListener = new SurfaceTexture.OnFrameAvailableListener() { // from class: X.0w0R
                public DelegateOnFrameAvailableListener _d_p;

                @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                    InterfaceC1767730vzc interfaceC1767730vzc = this.b.LJ;
                    if (interfaceC1767730vzc == null) {
                        return;
                    }
                    interfaceC1767730vzc.LJJIJ(i3);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("TESurfaceTextureProvider-onFrameAvailable facing ");
                    sb.append(this.b.LJ.LJL());
                    sb.append(", timestampe ");
                    sb.append(surfaceTexture2.getTimestamp());
                    C1768300w0X.LIZ(StringBuilderCache.release(sb));
                    float[] fArr = new float[16];
                    surfaceTexture2.getTransformMatrix(fArr);
                    TEFrameSizei tEFrameSizei = this.b.LIZJ;
                    TECameraFrame tECameraFrame = new TECameraFrame(tEFrameSizei.a, tEFrameSizei.b, surfaceTexture2.getTimestamp());
                    if (((HashMap) this.b.LJIJI).get(Integer.valueOf(i3)) != null) {
                        if (((ConcurrentHashMap) this.b.LJIJJ).get(Integer.valueOf(i3)) != null) {
                            tECameraFrame.LJFF(((Integer) ((HashMap) this.b.LJIJI).get(Integer.valueOf(i3))).intValue(), this.b.LJ.LJIILLIIL(i3), fArr, this.b.LIZIZ, i3);
                            C1768320w0Z c1768320w0Z = this.b;
                            tECameraFrame.LIZLLL = c1768320w0Z.LJII;
                            ((InterfaceC1767590vzO) ((ConcurrentHashMap) c1768320w0Z.LJIJJ).get(Integer.valueOf(i3))).onFrameCaptured(tECameraFrame);
                        }
                    }
                    C1768300w0X.LIZIZ();
                }
            };
        } else {
            ((HashMap) this.LJIILLIIL).put(Integer.valueOf(this.LJIL), surfaceTexture);
            ((HashMap) this.LJIJI).put(Integer.valueOf(this.LJIL), Integer.valueOf(i2));
            final int i4 = this.LJIL;
            onFrameAvailableListener = new SurfaceTexture.OnFrameAvailableListener() { // from class: X.0w0R
                public DelegateOnFrameAvailableListener _d_p;

                @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                    InterfaceC1767730vzc interfaceC1767730vzc = this.b.LJ;
                    if (interfaceC1767730vzc == null) {
                        return;
                    }
                    interfaceC1767730vzc.LJJIJ(i4);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("TESurfaceTextureProvider-onFrameAvailable facing ");
                    sb.append(this.b.LJ.LJL());
                    sb.append(", timestampe ");
                    sb.append(surfaceTexture2.getTimestamp());
                    C1768300w0X.LIZ(StringBuilderCache.release(sb));
                    float[] fArr = new float[16];
                    surfaceTexture2.getTransformMatrix(fArr);
                    TEFrameSizei tEFrameSizei = this.b.LIZJ;
                    TECameraFrame tECameraFrame = new TECameraFrame(tEFrameSizei.a, tEFrameSizei.b, surfaceTexture2.getTimestamp());
                    if (((HashMap) this.b.LJIJI).get(Integer.valueOf(i4)) != null) {
                        if (((ConcurrentHashMap) this.b.LJIJJ).get(Integer.valueOf(i4)) != null) {
                            tECameraFrame.LJFF(((Integer) ((HashMap) this.b.LJIJI).get(Integer.valueOf(i4))).intValue(), this.b.LJ.LJIILLIIL(i4), fArr, this.b.LIZIZ, i4);
                            C1768320w0Z c1768320w0Z = this.b;
                            tECameraFrame.LIZLLL = c1768320w0Z.LJII;
                            ((InterfaceC1767590vzO) ((ConcurrentHashMap) c1768320w0Z.LJIJJ).get(Integer.valueOf(i4))).onFrameCaptured(tECameraFrame);
                        }
                    }
                    C1768300w0X.LIZIZ();
                }
            };
        }
        if (surfaceTexture != null) {
            TimonTransmit.android_graphics_SurfaceTexture_setOnFrameAvailableListener(surfaceTexture, onFrameAvailableListener, this.LJ.getHandler());
        }
    }
}
