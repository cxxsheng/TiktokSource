package X;

import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.drawee.backends.pipeline.PipelineDraweeController;
import com.facebook.drawee.backends.pipeline.info.ImageOriginListener;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.interfaces.DraweeHierarchy;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.0z2a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1884890z2a extends BaseRequestListener {
    public final PipelineDraweeController LIZ;
    public final InterfaceC1885000z2l LIZIZ;
    public final C1884930z2e LIZJ = new C1884930z2e();
    public C1885730z3w LIZLLL;
    public C1884940z2f LJ;
    public C1884920z2d LJFF;
    public C1884910z2c LJI;
    public C1885130z2y LJII;
    public List<InterfaceC1884980z2j> LJIIIIZZ;
    public boolean LJIIIZ;

    public final void LIZLLL() {
        List<InterfaceC1884980z2j> list = this.LJIIIIZZ;
        if (list != null) {
            ((LinkedList) list).clear();
        }
        LJ(false);
        C1884930z2e c1884930z2e = this.LIZJ;
        c1884930z2e.getClass();
        c1884930z2e.getClass();
        c1884930z2e.LIZ = null;
        c1884930z2e.LIZIZ = null;
        c1884930z2e.getClass();
        c1884930z2e.getClass();
        c1884930z2e.getClass();
        c1884930z2e.getClass();
        c1884930z2e.getClass();
        c1884930z2e.getClass();
        c1884930z2e.getClass();
        c1884930z2e.getClass();
        c1884930z2e.getClass();
        c1884930z2e.getClass();
        c1884930z2e.LIZJ = -1;
        c1884930z2e.getClass();
        c1884930z2e.getClass();
        c1884930z2e.getClass();
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [X.0z2f] */
    /* JADX WARN: Type inference failed for: r2v4, types: [X.0z2d] */
    /* JADX WARN: Type inference failed for: r2v5, types: [X.0z2c] */
    public final void LJ(boolean z) {
        this.LJIIIZ = z;
        if (z) {
            if (this.LJI == null) {
                final InterfaceC1885000z2l interfaceC1885000z2l = this.LIZIZ;
                final C1884930z2e c1884930z2e = this.LIZJ;
                this.LJI = new BaseControllerListener<ImageInfo>(interfaceC1885000z2l, c1884930z2e, this) { // from class: X.0z2c
                    public final InterfaceC1885000z2l LIZ;
                    public final C1884930z2e LIZIZ;
                    public final C1884890z2a LIZJ;

                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onRelease(String str) {
                        super.onRelease(str);
                        this.LIZ.now();
                        C1884930z2e c1884930z2e2 = this.LIZIZ;
                        int i = c1884930z2e2.LIZJ;
                        if (i != 3 && i != 5) {
                            c1884930z2e2.getClass();
                            c1884930z2e2.getClass();
                            this.LIZJ.LIZJ(c1884930z2e2, 4);
                        }
                        C1884930z2e c1884930z2e3 = this.LIZIZ;
                        c1884930z2e3.getClass();
                        c1884930z2e3.getClass();
                        C1884930z2e c1884930z2e4 = this.LIZIZ;
                        c1884930z2e4.getClass();
                        this.LIZJ.LIZIZ(c1884930z2e4, 2);
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onIntermediateImageSet(String str, Object obj) {
                        this.LIZ.now();
                        C1884930z2e c1884930z2e2 = this.LIZIZ;
                        c1884930z2e2.getClass();
                        c1884930z2e2.getClass();
                        c1884930z2e2.LIZIZ = (ImageInfo) obj;
                        this.LIZJ.LIZJ(c1884930z2e2, 2);
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFailure(String str, Throwable th) {
                        this.LIZ.now();
                        C1884930z2e c1884930z2e2 = this.LIZIZ;
                        c1884930z2e2.getClass();
                        c1884930z2e2.getClass();
                        this.LIZJ.LIZJ(c1884930z2e2, 5);
                        C1884930z2e c1884930z2e3 = this.LIZIZ;
                        c1884930z2e3.getClass();
                        c1884930z2e3.getClass();
                        C1884930z2e c1884930z2e4 = this.LIZIZ;
                        c1884930z2e4.getClass();
                        this.LIZJ.LIZIZ(c1884930z2e4, 2);
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onSubmit(String str, Object obj) {
                        this.LIZ.now();
                        C1884930z2e c1884930z2e2 = this.LIZIZ;
                        c1884930z2e2.getClass();
                        c1884930z2e2.getClass();
                        c1884930z2e2.LIZ = obj;
                        this.LIZJ.LIZJ(c1884930z2e2, 0);
                        C1884930z2e c1884930z2e3 = this.LIZIZ;
                        c1884930z2e3.getClass();
                        c1884930z2e3.getClass();
                        C1884930z2e c1884930z2e4 = this.LIZIZ;
                        c1884930z2e4.getClass();
                        this.LIZJ.LIZIZ(c1884930z2e4, 1);
                    }

                    {
                        this.LIZ = interfaceC1885000z2l;
                        this.LIZIZ = c1884930z2e;
                        this.LIZJ = this;
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                        this.LIZ.now();
                        C1884930z2e c1884930z2e2 = this.LIZIZ;
                        c1884930z2e2.getClass();
                        c1884930z2e2.getClass();
                        c1884930z2e2.getClass();
                        c1884930z2e2.LIZIZ = (ImageInfo) obj;
                        this.LIZJ.LIZJ(c1884930z2e2, 3);
                    }
                };
            }
            if (this.LJFF == null) {
                final InterfaceC1885000z2l interfaceC1885000z2l2 = this.LIZIZ;
                final C1884930z2e c1884930z2e2 = this.LIZJ;
                this.LJFF = new BaseRequestListener(interfaceC1885000z2l2, c1884930z2e2) { // from class: X.0z2d
                    public final InterfaceC1885000z2l LIZ;
                    public final C1884930z2e LIZIZ;

                    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                    public final void onRequestCancellation(String str) {
                        C1884930z2e c1884930z2e3 = this.LIZIZ;
                        this.LIZ.now();
                        c1884930z2e3.getClass();
                        this.LIZIZ.getClass();
                    }

                    {
                        this.LIZ = interfaceC1885000z2l2;
                        this.LIZIZ = c1884930z2e2;
                    }

                    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                    public final void onRequestSuccess(ImageRequest imageRequest, String str, boolean z2) {
                        C1884930z2e c1884930z2e3 = this.LIZIZ;
                        this.LIZ.now();
                        c1884930z2e3.getClass();
                        C1884930z2e c1884930z2e4 = this.LIZIZ;
                        c1884930z2e4.getClass();
                        c1884930z2e4.getClass();
                        c1884930z2e4.getClass();
                    }

                    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                    public final void onRequestFailure(ImageRequest imageRequest, String str, Throwable th, boolean z2) {
                        C1884930z2e c1884930z2e3 = this.LIZIZ;
                        this.LIZ.now();
                        c1884930z2e3.getClass();
                        C1884930z2e c1884930z2e4 = this.LIZIZ;
                        c1884930z2e4.getClass();
                        c1884930z2e4.getClass();
                        c1884930z2e4.getClass();
                    }

                    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                    public final void onRequestStart(ImageRequest imageRequest, Object obj, String str, boolean z2) {
                        C1884930z2e c1884930z2e3 = this.LIZIZ;
                        this.LIZ.now();
                        c1884930z2e3.getClass();
                        C1884930z2e c1884930z2e4 = this.LIZIZ;
                        c1884930z2e4.getClass();
                        c1884930z2e4.LIZ = obj;
                        c1884930z2e4.getClass();
                        c1884930z2e4.getClass();
                    }
                };
            }
            if (this.LJ == null) {
                final C1884930z2e c1884930z2e3 = this.LIZJ;
                this.LJ = new ImageOriginListener(c1884930z2e3, this) { // from class: X.0z2f
                    public final C1884930z2e LIZ;
                    public final C1884890z2a LIZIZ;

                    {
                        this.LIZ = c1884930z2e3;
                        this.LIZIZ = this;
                    }

                    @Override // com.facebook.drawee.backends.pipeline.info.ImageOriginListener
                    public final void onImageLoaded(String str, int i, boolean z2) {
                        C1884930z2e c1884930z2e4 = this.LIZ;
                        c1884930z2e4.getClass();
                        this.LIZIZ.LIZJ(c1884930z2e4, 1);
                    }
                };
            }
            C1885730z3w c1885730z3w = this.LIZLLL;
            if (c1885730z3w == null) {
                this.LIZLLL = new C1885730z3w(this.LIZ.getId(), this.LJ);
            } else {
                c1885730z3w.LIZ = this.LIZ.getId();
            }
            if (this.LJII == null) {
                this.LJII = new C1885130z2y(this.LJFF, this.LIZLLL);
            }
            C1884940z2f c1884940z2f = this.LJ;
            if (c1884940z2f != null) {
                this.LIZ.LIZ(c1884940z2f);
            }
            C1884910z2c c1884910z2c = this.LJI;
            if (c1884910z2c != null) {
                this.LIZ.addControllerListener(c1884910z2c);
            }
            C1885130z2y c1885130z2y = this.LJII;
            if (c1885130z2y != null) {
                this.LIZ.LIZIZ(c1885130z2y);
                return;
            }
            return;
        }
        C1884940z2f c1884940z2f2 = this.LJ;
        if (c1884940z2f2 != null) {
            PipelineDraweeController pipelineDraweeController = this.LIZ;
            synchronized (pipelineDraweeController) {
                ImageOriginListener imageOriginListener = pipelineDraweeController.l;
                if (imageOriginListener instanceof C1884900z2b) {
                    ((C1884900z2b) imageOriginListener).LIZIZ(c1884940z2f2);
                } else if (imageOriginListener != null) {
                    pipelineDraweeController.l = new C1884900z2b(imageOriginListener, c1884940z2f2);
                } else {
                    pipelineDraweeController.l = c1884940z2f2;
                }
            }
        }
        C1884910z2c c1884910z2c2 = this.LJI;
        if (c1884910z2c2 != null) {
            this.LIZ.removeControllerListener(c1884910z2c2);
        }
        C1885130z2y c1885130z2y2 = this.LJII;
        if (c1885130z2y2 == null) {
            return;
        }
        this.LIZ.LJII(c1885130z2y2);
    }

    public C1884890z2a(AwakeTimeSinceBootClock awakeTimeSinceBootClock, PipelineDraweeController pipelineDraweeController) {
        this.LIZIZ = awakeTimeSinceBootClock;
        this.LIZ = pipelineDraweeController;
    }

    public final void LIZIZ(C1884930z2e c1884930z2e, int i) {
        List<InterfaceC1884980z2j> list;
        if (this.LJIIIZ && (list = this.LJIIIIZZ) != null && !list.isEmpty()) {
            c1884930z2e.LIZ();
            Iterator<InterfaceC1884980z2j> it = this.LJIIIIZZ.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ();
            }
        }
    }

    public final void LIZJ(C1884930z2e c1884930z2e, int i) {
        List<InterfaceC1884980z2j> list;
        DraweeHierarchy hierarchy;
        c1884930z2e.LIZJ = i;
        if (this.LJIIIZ && (list = this.LJIIIIZZ) != null && !list.isEmpty()) {
            if (i == 3 && (hierarchy = this.LIZ.getHierarchy()) != null && hierarchy.getTopLevelDrawable() != null) {
                Rect bounds = hierarchy.getTopLevelDrawable().getBounds();
                C1884930z2e c1884930z2e2 = this.LIZJ;
                bounds.width();
                c1884930z2e2.getClass();
                C1884930z2e c1884930z2e3 = this.LIZJ;
                bounds.height();
                c1884930z2e3.getClass();
            }
            c1884930z2e.LIZ();
            Iterator<InterfaceC1884980z2j> it = this.LJIIIIZZ.iterator();
            while (it.hasNext()) {
                it.next().LIZ();
            }
        }
    }
}
