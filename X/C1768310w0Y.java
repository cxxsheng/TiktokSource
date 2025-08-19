package X;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.MediaRecorder;
import android.os.Build;
import android.os.Trace;
import android.util.Size;
import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttvecamera.TECameraFrame;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.ttvecamera.provider.TECameraProviderManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateOnFrameAvailableListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.0w0Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1768310w0Y extends AbstractC1768330w0a {
    public SurfaceTexture LJIILLIIL;
    public SurfaceTexture LJIIZILJ;
    public Surface LJIJ;
    public Surface LJIJI;
    public TECameraProviderManager.SURFACE_OPERATION LJIJJ;
    public final float[] LJIJJLI;
    public int LJIL;
    public boolean LJJ;
    public final HashMap<Integer, C1768390w0g> LJJI;
    public final C1768280w0V LJJIFFI;

    @Override // X.AbstractC1768330w0a
    public final int LJIIL() {
        return 1;
    }

    @Override // X.AbstractC1768330w0a
    public final SurfaceTexture LJI() {
        return this.LJIILLIIL;
    }

    @Override // X.AbstractC1768330w0a
    public final void LJIIZILJ() {
        super.LJIIZILJ();
        Surface surface = this.LJIJ;
        if (surface != null) {
            surface.release();
            this.LJIJ = null;
        }
    }

    @Override // X.AbstractC1768330w0a
    public final void LJIJJ() {
        C1766350vxO.LIZLLL("TESurfaceTextureProvider", "remove surface texture");
        this.LJIIZILJ = null;
        this.LJIJJ = TECameraProviderManager.SURFACE_OPERATION.NONE;
    }

    @Override // X.AbstractC1768330w0a
    public final Surface LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get surface = ");
        sb.append(this.LJIJ);
        C1766350vxO.LIZLLL("TESurfaceTextureProvider", StringBuilderCache.release(sb));
        return this.LJIJ;
    }

    @Override // X.AbstractC1768330w0a
    public final Surface LJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getSurfaceFromAdd surface is ");
        sb.append(this.LJIJI);
        C1766350vxO.LIZLLL("TESurfaceTextureProvider", StringBuilderCache.release(sb));
        return this.LJIJI;
    }

    @Override // X.AbstractC1768330w0a
    public final SurfaceTexture LJII() {
        if (this.LJJI.containsKey(9)) {
            return this.LJJI.get(9).LIZ;
        }
        return null;
    }

    @Override // X.AbstractC1768330w0a
    public final int LJIIJJI() {
        if (this.LJJI.containsKey(9)) {
            return this.LJJI.get(9).LIZIZ;
        }
        return -1;
    }

    @Override // X.AbstractC1768330w0a
    public final void LJIJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeSurface surface is ");
        sb.append(this.LJIJI);
        C1766350vxO.LIZLLL("TESurfaceTextureProvider", StringBuilderCache.release(sb));
        this.LJIJI = null;
        this.LJIJJ = TECameraProviderManager.SURFACE_OPERATION.NONE;
    }

    @Override // X.AbstractC1768330w0a
    public final TECameraProviderManager.SURFACE_OPERATION LJFF() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get operation is ");
        sb.append(this.LJIJJ);
        sb.append(" ,this is");
        sb.append(this);
        C1766350vxO.LIZLLL("TESurfaceTextureProvider", StringBuilderCache.release(sb));
        return this.LJIJJ;
    }

    @Override // X.AbstractC1768330w0a
    public final SurfaceTexture LJIIIIZZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get surface texture is ");
        sb.append(this.LJIIZILJ);
        sb.append(" ,ooperation is ");
        sb.append(this.LJIJJ);
        sb.append(" ,this is");
        sb.append(this);
        C1766350vxO.LIZLLL("TESurfaceTextureProvider", StringBuilderCache.release(sb));
        return this.LJIIZILJ;
    }

    @Override // X.AbstractC1768330w0a
    public final void LJIJ() {
        SurfaceTexture surfaceTexture = this.LJIILLIIL;
        if (surfaceTexture != null && Build.VERSION.SDK_INT >= 26 && !surfaceTexture.isReleased()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("releaseSurfaceTexture, mSurfaceTexture = ");
            sb.append(this.LJIILLIIL);
            C1766350vxO.LIZLLL("TESurfaceTextureProvider", StringBuilderCache.release(sb));
            this.LJIILLIIL.release();
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1768310w0Y.class.getName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append("&listener=");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    @Override // X.AbstractC1768330w0a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL() {
        /*
            r4 = this;
            android.view.Surface r0 = r4.LJIJ
            if (r0 == 0) goto L7
            r0.release()
        L7:
            android.graphics.SurfaceTexture r0 = r4.LJIILLIIL
            if (r0 == 0) goto Le
            r0.release()
        Le:
            int r0 = r4.LJIL
            r3 = 0
            if (r0 != 0) goto L38
            r2 = 1
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 26
            if (r1 < r0) goto L39
            android.graphics.SurfaceTexture r0 = new android.graphics.SurfaceTexture
            r0.<init>(r3)
            r4.LJIILLIIL = r0
        L21:
            android.view.Surface r1 = new android.view.Surface
            android.graphics.SurfaceTexture r0 = r4.LJIILLIIL
            r1.<init>(r0)
            r4.LJIJ = r1
            X.0vzO r1 = r4.LIZ
            boolean r0 = r1 instanceof X.InterfaceC1767580vzN
            if (r0 == 0) goto L37
            X.0vzN r1 = (X.InterfaceC1767580vzN) r1
            android.graphics.SurfaceTexture r0 = r4.LJIILLIIL
            r1.LIZJ(r0, r2)
        L37:
            return
        L38:
            r2 = 0
        L39:
            android.graphics.SurfaceTexture r1 = new android.graphics.SurfaceTexture
            int r0 = r4.LJIL
            r1.<init>(r0)
            r4.LJIILLIIL = r1
            if (r2 == 0) goto L21
            r1.detachFromGLContext()
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1768310w0Y.LJIILLIIL():void");
    }

    @Override // X.AbstractC1768330w0a
    public final void LJIL(Surface surface, TECameraProviderManager.SURFACE_OPERATION surface_operation) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSurface surface is ");
        sb.append(this.LJIJI);
        C1766350vxO.LIZLLL("TESurfaceTextureProvider", StringBuilderCache.release(sb));
        this.LJIJI = surface;
        this.LJIJJ = surface_operation;
    }

    @Override // X.AbstractC1768330w0a
    public final int LJIILIIL(StreamConfigurationMap streamConfigurationMap, TEFrameSizei tEFrameSizei) {
        Size[] outputSizes = streamConfigurationMap.getOutputSizes(SurfaceTexture.class);
        if (this.LJ.LIZ().P0) {
            List<TEFrameSizei> listLIZ = AbstractC1768330w0a.LIZ(streamConfigurationMap.getOutputSizes(MediaRecorder.class));
            List<TEFrameSizei> listLIZ2 = AbstractC1768330w0a.LIZ(outputSizes);
            String str = C1766340vxN.LIZ;
            ArrayList arrayList = (ArrayList) listLIZ2;
            arrayList.retainAll(listLIZ);
            LJIILJJIL(arrayList, tEFrameSizei);
            return 0;
        }
        LJIILJJIL(AbstractC1768330w0a.LIZ(outputSizes), tEFrameSizei);
        return 0;
    }

    @Override // X.AbstractC1768330w0a
    public final void LJJI(SurfaceTexture surfaceTexture, TECameraProviderManager.SURFACE_OPERATION surface_operation) {
        this.LJIJJ = surface_operation;
        this.LJIIZILJ = surfaceTexture;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set surface texture is ");
        sb.append(this.LJIIZILJ);
        sb.append(" ,ooperation is ");
        sb.append(this.LJIJJ);
        sb.append(" ,this is");
        sb.append(this);
        C1766350vxO.LIZLLL("TESurfaceTextureProvider", StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC1768330w0a
    public final void LJJIFFI(int i, Object obj) {
        if (obj != null && obj != this.LJIILLIIL) {
            synchronized (this.LJJI) {
                for (C1768390w0g c1768390w0g : this.LJJI.values()) {
                    if (c1768390w0g.LIZ == obj) {
                        c1768390w0g.LIZIZ = i;
                    }
                }
            }
            return;
        }
        this.LJIL = i;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0w0V] */
    public C1768310w0Y(C1767700vzZ c1767700vzZ, InterfaceC1767730vzc interfaceC1767730vzc) {
        super(c1767700vzZ, interfaceC1767730vzc);
        this.LJIJJ = TECameraProviderManager.SURFACE_OPERATION.NONE;
        this.LJIJJLI = new float[16];
        this.LJJ = true;
        this.LJJI = new HashMap<>();
        this.LJJIFFI = new SurfaceTexture.OnFrameAvailableListener() { // from class: X.0w0V
            public DelegateOnFrameAvailableListener _d_p;

            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
                boolean z;
                C1768310w0Y c1768310w0Y = this.a;
                if (c1768310w0Y.LJ == null) {
                    return;
                }
                if (c1768310w0Y.LJIIIIZZ) {
                    C1768300w0X.LIZ("TESurfaceTexture-onFrameAvailable drop frame due to preview is stopped");
                    C1768300w0X.LIZIZ();
                    C1766350vxO.LIZLLL("TESurfaceTextureProvider", "Drop frame due to preview is stopped");
                    z = true;
                } else {
                    z = false;
                }
                InterfaceC1767730vzc interfaceC1767730vzc2 = this.a.LJ;
                interfaceC1767730vzc2.LJJIJ(interfaceC1767730vzc2.LJL());
                if (this.a.LJJ) {
                    C1766350vxO.LIZLLL("TESurfaceTextureProvider", "CAMERA_COST camera first frame callback");
                    this.a.LJJ = false;
                    if (C1768300w0X.LIZ && Build.VERSION.SDK_INT >= 29) {
                        Trace.endAsyncSection("VECamera-TECamera1-camera-frame", 1);
                    }
                    if (C1768300w0X.LIZ && Build.VERSION.SDK_INT >= 29) {
                        Trace.endAsyncSection("VECamera-TECamera2-camera-frame", 2);
                    }
                }
                surfaceTexture.getTransformMatrix(this.a.LJIJJLI);
                TEFrameSizei tEFrameSizei = this.a.LIZJ;
                TECameraFrame tECameraFrame = new TECameraFrame(tEFrameSizei.a, tEFrameSizei.b, surfaceTexture.getTimestamp());
                C1768310w0Y c1768310w0Y2 = this.a;
                int i = c1768310w0Y2.LJIL;
                int frameRotation = c1768310w0Y2.LJ.getFrameRotation();
                C1768310w0Y c1768310w0Y3 = this.a;
                tECameraFrame.LJFF(i, frameRotation, c1768310w0Y3.LJIJJLI, c1768310w0Y3.LIZIZ, c1768310w0Y3.LJ.LJL());
                C1768310w0Y c1768310w0Y4 = this.a;
                tECameraFrame.LIZLLL = c1768310w0Y4.LJII;
                tECameraFrame.LJI = z;
                c1768310w0Y4.LJIILL(tECameraFrame);
            }
        };
        SurfaceTexture surfaceTexture = c1767700vzZ.LIZLLL;
        this.LJIILLIIL = surfaceTexture;
        if (surfaceTexture == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("only surface = ");
            sb.append(c1767700vzZ.LJI);
            C1766350vxO.LIZLLL("TESurfaceTextureProvider", StringBuilderCache.release(sb));
            this.LJIJ = c1767700vzZ.LJI;
            return;
        }
        this.LJIL = c1767700vzZ.LJ;
        this.LJIJ = new Surface(this.LJIILLIIL);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("new surface = ");
        sb2.append(this.LJIJ);
        C1766350vxO.LIZLLL("TESurfaceTextureProvider", StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00d6  */
    @Override // X.AbstractC1768330w0a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(java.util.List r6, com.ss.android.ttvecamera.TEFrameSizei r7) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1768310w0Y.LJIILJJIL(java.util.List, com.ss.android.ttvecamera.TEFrameSizei):void");
    }

    @Override // X.AbstractC1768330w0a
    public final void LJJ(int i, SurfaceTexture surfaceTexture, int i2) {
        int iHashCode;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSurfaceTexture surfaceTexture=");
        if (surfaceTexture != null) {
            iHashCode = surfaceTexture.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append(", map size=");
        sb.append(this.LJJI.size());
        C1766350vxO.LIZLLL("TESurfaceTextureProvider", StringBuilderCache.release(sb));
        C1768390w0g c1768390w0g = new C1768390w0g();
        c1768390w0g.LIZ = surfaceTexture;
        c1768390w0g.LIZIZ = i2;
        this.LJJI.put(Integer.valueOf(i), c1768390w0g);
    }
}
