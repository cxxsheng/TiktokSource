package X;

import android.content.Context;
import android.hardware.Camera;
import android.os.Handler;
import android.view.SurfaceHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.journeyapps.barcodescanner.camera.CameraSettings;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;

/* renamed from: X.0wBH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1774960wBH {
    public final C1097060eXt LIZ;
    public C1775020wBN LIZIZ;
    public final C1774870wB8 LIZJ;
    public Handler LIZLLL;
    public C1775040wBP LJ;
    public boolean LJFF;
    public CameraSettings LJI = new CameraSettings();
    public final RunnableC1774950wBG LJII = new Runnable() { // from class: X.0wBG
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.a.LIZJ.LIZJ();
            } catch (Exception e) {
                Handler handler = this.a.LIZLLL;
                if (handler != null) {
                    handler.obtainMessage(R.id._5gq_res_0x7f0acc08, e).sendToTarget();
                }
            }
        }
    };
    public final RunnableC1774910wBC LJIIIIZZ = new Runnable() { // from class: X.0wBC
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.a.LIZJ.LIZIZ();
                C1774960wBH c1774960wBH = this.a;
                Handler handler = c1774960wBH.LIZLLL;
                if (handler != null) {
                    C1774870wB8 c1774870wB8 = c1774960wBH.LIZJ;
                    C1775060wBR c1775060wBR = c1774870wB8.LJIIIZ;
                    if (c1775060wBR == null) {
                        c1775060wBR = null;
                    } else {
                        int i = c1774870wB8.LJIIJ;
                        if (i != -1) {
                            if (i % 180 != 0) {
                                c1775060wBR.getClass();
                                c1775060wBR = new C1775060wBR(c1775060wBR.b, c1775060wBR.a);
                            }
                        } else {
                            throw new IllegalStateException("Rotation not calculated yet. Call configure() first.");
                        }
                    }
                    handler.obtainMessage(R.id._5gv_res_0x7f0acc0d, c1775060wBR).sendToTarget();
                }
            } catch (Exception e) {
                Handler handler2 = this.a.LIZLLL;
                if (handler2 != null) {
                    handler2.obtainMessage(R.id._5gq_res_0x7f0acc08, e).sendToTarget();
                }
            }
        }
    };
    public final RunnableC1774970wBI LJIIIZ = new Runnable() { // from class: X.0wBI
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() throws IOException {
            try {
                C1774960wBH c1774960wBH = this.a;
                C1774870wB8 c1774870wB8 = c1774960wBH.LIZJ;
                C1775020wBN c1775020wBN = c1774960wBH.LIZIZ;
                Camera camera = c1774870wB8.LIZ;
                SurfaceHolder surfaceHolder = c1775020wBN.LIZ;
                if (surfaceHolder != null) {
                    camera.setPreviewDisplay(surfaceHolder);
                } else {
                    camera.setPreviewTexture(c1775020wBN.LIZIZ);
                }
                this.a.LIZJ.LJFF();
            } catch (Exception e) {
                Handler handler = this.a.LIZLLL;
                if (handler != null) {
                    handler.obtainMessage(R.id._5gq_res_0x7f0acc08, e).sendToTarget();
                }
            }
        }
    };
    public final RunnableC1774890wBA LJIIJ = new Runnable() { // from class: X.0wBA
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            try {
                C1774870wB8 c1774870wB8 = this.a.LIZJ;
                C1774880wB9 c1774880wB9 = c1774870wB8.LIZJ;
                if (c1774880wB9 != null) {
                    c1774880wB9.LIZ = true;
                    c1774880wB9.LIZIZ = false;
                    QmiHandler.removeMessages2(c1774880wB9.LJ, 1);
                    if (c1774880wB9.LIZJ) {
                        try {
                            c1774880wB9.LIZLLL.cancelAutoFocus();
                        } catch (RuntimeException unused) {
                        }
                    }
                    c1774870wB8.LIZJ = null;
                }
                if (c1774870wB8.LIZLLL != null) {
                    c1774870wB8.LIZLLL = null;
                }
                Camera camera = c1774870wB8.LIZ;
                if (camera != null && c1774870wB8.LJ) {
                    camera.stopPreview();
                    c1774870wB8.LJIIL.a = null;
                    c1774870wB8.LJ = false;
                }
                this.a.LIZJ.LIZ();
            } catch (Exception unused2) {
            }
            C1097060eXt c1097060eXt = this.a.LIZ;
            synchronized (c1097060eXt.LIZLLL) {
                int i = c1097060eXt.LIZJ - 1;
                c1097060eXt.LIZJ = i;
                if (i == 0) {
                    c1097060eXt.LIZJ();
                }
            }
        }
    };

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0wBG] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wBC] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0wBI] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wBA] */
    public C1774960wBH(Context context) {
        C783660Uht.LIZ();
        if (C1097060eXt.LJ == null) {
            C1097060eXt.LJ = new C1097060eXt();
        }
        this.LIZ = C1097060eXt.LJ;
        C1774870wB8 c1774870wB8 = new C1774870wB8(context);
        this.LIZJ = c1774870wB8;
        c1774870wB8.LJI = this.LJI;
    }
}
