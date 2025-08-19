package X;

import android.graphics.drawable.Animatable;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: X.0z0s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1883830z0s<INFO> extends BaseControllerListener<INFO> {
    public final List<ControllerListener<? super INFO>> LIZ = new ArrayList(2);

    public final synchronized void clearListeners() {
        ((ArrayList) this.LIZ).clear();
    }

    public final synchronized List<ControllerListener<? super INFO>> LIZIZ() {
        ArrayList arrayList;
        arrayList = new ArrayList(2);
        arrayList.addAll(this.LIZ);
        return arrayList;
    }

    public final synchronized void addListener(ControllerListener<? super INFO> controllerListener) {
        ((ArrayList) this.LIZ).add(controllerListener);
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final synchronized void onRelease(String str) {
        ArrayList arrayList = (ArrayList) LIZIZ();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                ControllerListener controllerListener = (ControllerListener) arrayList.get(i);
                if (controllerListener != null) {
                    controllerListener.onRelease(str);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.w.fre.SlcForwardingControllerListener", "orel", "java/lang/Exception", ProfileManager.VERSION);
                onException("InternalListener exception in onRelease", e);
            }
        }
    }

    public final synchronized void onException(String str, Throwable th) {
        SlcDebug.assertNotPossible(th, null);
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener
    public final void onControllerStart(ImageRequest imageRequest, long j) {
        ArrayList arrayList = (ArrayList) LIZIZ();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                ControllerListener controllerListener = (ControllerListener) arrayList.get(i);
                if (controllerListener != null && (controllerListener instanceof BaseControllerListener)) {
                    ((BaseControllerListener) controllerListener).onControllerStart(imageRequest, j);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.w.fre.SlcForwardingControllerListener", "onControllerStart", "java/lang/Exception", ProfileManager.VERSION);
                onException("InternalListener exception in onFinalImageSet", e);
            }
        }
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final synchronized void onFailure(String str, Throwable th) {
        ArrayList arrayList = (ArrayList) LIZIZ();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                ControllerListener controllerListener = (ControllerListener) arrayList.get(i);
                if (controllerListener != null) {
                    controllerListener.onFailure(str, th);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.w.fre.SlcForwardingControllerListener", "ofai1", "java/lang/Exception", ProfileManager.VERSION);
                onException("InternalListener exception in onFailure", e);
            }
        }
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onIntermediateImageFailed(String str, Throwable th) {
        ArrayList arrayList = (ArrayList) LIZIZ();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                ControllerListener controllerListener = (ControllerListener) arrayList.get(i);
                if (controllerListener != null) {
                    controllerListener.onIntermediateImageFailed(str, th);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.w.fre.SlcForwardingControllerListener", "onIntermediateImageFailed", "java/lang/Exception", ProfileManager.VERSION);
                onException("InternalListener exception in onIntermediateImageFailed", e);
            }
        }
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onIntermediateImageSet(String str, INFO info) {
        ArrayList arrayList = (ArrayList) LIZIZ();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                ControllerListener controllerListener = (ControllerListener) arrayList.get(i);
                if (controllerListener != null) {
                    controllerListener.onIntermediateImageSet(str, info);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.w.fre.SlcForwardingControllerListener", "onIntermediateImageSet", "java/lang/Exception", ProfileManager.VERSION);
                onException("InternalListener exception in onIntermediateImageSet", e);
            }
        }
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final synchronized void onSubmit(String str, Object obj) {
        ArrayList arrayList = (ArrayList) LIZIZ();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                ControllerListener controllerListener = (ControllerListener) arrayList.get(i);
                if (controllerListener != null) {
                    controllerListener.onSubmit(str, obj);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.w.fre.SlcForwardingControllerListener", "onSubmit", "java/lang/Exception", ProfileManager.VERSION);
                onException("InternalListener exception in onSubmit", e);
            }
        }
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final synchronized void onFinalImageSet(String str, INFO info, Animatable animatable) {
        ArrayList arrayList = (ArrayList) LIZIZ();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                ControllerListener controllerListener = (ControllerListener) arrayList.get(i);
                if (controllerListener != null) {
                    controllerListener.onFinalImageSet(str, info, animatable);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.w.fre.SlcForwardingControllerListener", "onFinalImageSet", "java/lang/Exception", ProfileManager.VERSION);
                onException("InternalListener exception in onFinalImageSet", e);
            }
        }
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener
    public final void onIntermediateImageSet(String str, INFO info, Animatable animatable) {
        ArrayList arrayList = (ArrayList) LIZIZ();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                ControllerListener controllerListener = (ControllerListener) arrayList.get(i);
                if (controllerListener instanceof BaseControllerListener) {
                    ((BaseControllerListener) controllerListener).onIntermediateImageSet(str, info, animatable);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.w.fre.SlcForwardingControllerListener", "onIntermediateImageSet", "java/lang/Exception", ProfileManager.VERSION);
                onException("InternalListener exception in onIntermediateImageSet", e);
            }
        }
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener
    public final void onFinalImageSet(String str, INFO info, Animatable animatable, ImageRequest imageRequest, Map map) {
        ArrayList arrayList = (ArrayList) LIZIZ();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                ControllerListener controllerListener = (ControllerListener) arrayList.get(i);
                if (controllerListener != null) {
                    if (controllerListener instanceof BaseControllerListener) {
                        ((BaseControllerListener) controllerListener).onFinalImageSet(str, info, animatable, imageRequest, map);
                    } else {
                        try {
                            controllerListener.onFinalImageSet(str, info, animatable);
                        } catch (Exception e) {
                            e = e;
                            CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.w.fre.SlcForwardingControllerListener", "onFinalImageSet", "java/lang/Exception", ProfileManager.VERSION);
                            onException("InternalListener exception in onFinalImageSet", e);
                        }
                    }
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
    }
}
