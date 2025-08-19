package X;

import android.opengl.EGLContext;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ttve.model.VERenderContext;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.vesdk.IVERecorderBusiness;
import com.ss.android.vesdk.constants.VEDurationType;
import com.ss.android.vesdk.listener.VERenderFrameCallback;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vqk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1762230vqk implements VERenderFrameCallback {
    public final IVERecorderBusiness LIZ;
    public final Function0<ICameraController> LIZIZ;
    public final CopyOnWriteArrayList<InterfaceC1763540vsr> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1762230vqk(IVERecorderBusiness recBizApi, Function0<? extends ICameraController> cameraControllerProvider) {
        Intrinsics.checkNotNullParameter(recBizApi, "recBizApi");
        Intrinsics.checkNotNullParameter(cameraControllerProvider, "cameraControllerProvider");
        this.LIZ = recBizApi;
        this.LIZIZ = cameraControllerProvider;
        this.LIZJ = new CopyOnWriteArrayList<>();
    }

    @Override // com.ss.android.vesdk.listener.VERenderFrameCallback
    public final void onRenderFrame(VEFrame vEFrame, int i) {
        EGLContext eGLContext;
        Iterator<InterfaceC1763540vsr> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            InterfaceC1763540vsr next = it.next();
            if (vEFrame != null) {
                VERenderContext renderContext = vEFrame.getRenderContext();
                if (renderContext != null) {
                    eGLContext = renderContext.getEGLContext();
                } else {
                    eGLContext = null;
                }
                next.LIZIZ(eGLContext, vEFrame.getTextureID(), vEFrame.getFormatOrdinal(), vEFrame.getWidth(), vEFrame.getHeight(), vEFrame.getTimeStamp(), this.LIZ.getRecordControl().LJIIL(VEDurationType.TOTAL));
            }
        }
    }
}
