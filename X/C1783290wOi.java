package X;

import android.content.Context;
import android.hardware.Camera;
import android.media.MediaMetadataRetriever;
import com.bytedance.common.profilesdk.ProfileManager;
import com.lynx.canvas.KryptonCamera;
import com.lynx.canvas.KryptonCameraService;
import com.lynx.canvas.KryptonLLog;
import com.lynx.canvas.KryptonLoaderService;
import com.lynx.canvas.KryptonMediaRecorder;
import com.lynx.canvas.KryptonMediaRecorderService;
import com.lynx.canvas.KryptonService;
import com.lynx.canvas.KryptonSettingsService;
import com.lynx.canvas.camera.KryptonDefaultCamera;
import com.lynx.canvas.recorder.KryptonDefaultMediaRecorder;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.service.ILynxSystemInvokeService;
import com.lynx.tasm.service.ILynxTrailService;
import com.lynx.tasm.service.LynxServiceCenter;
import com.lynx.tasm.utils.EnvUtils;
import java.lang.ref.WeakReference;

/* renamed from: X.0wOi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1783290wOi extends AbstractC1783300wOj {
    public final WeakReference<LynxContext> LIZ;
    public final Context LIZIZ;
    public String LIZJ;
    public Long LIZLLL;
    public C2348931GqO LJ;

    public C1783290wOi(LynxContext lynxContext) {
        this.LIZ = new WeakReference<>(lynxContext);
        this.LIZIZ = lynxContext.getApplicationContext();
    }

    @Override // X.AbstractC1783300wOj
    public final <T extends KryptonService> T LIZ(Class<T> cls) {
        if (cls == KryptonLoaderService.class) {
            C2348931GqO c2348931GqO = new C2348931GqO();
            this.LJ = c2348931GqO;
            c2348931GqO.LIZIZ = this.LIZ;
            Long l = this.LIZLLL;
            if (l != null) {
                l.longValue();
            }
            return this.LJ;
        }
        if (cls == KryptonCameraService.class) {
            return new KryptonCameraService() { // from class: X.0wOh
                @Override // com.lynx.canvas.KryptonCameraService
                public final KryptonCamera createCamera() {
                    KryptonDefaultCamera.Invoker invoker;
                    Context context = this.LIZ.LIZIZ;
                    final ILynxSystemInvokeService iLynxSystemInvokeService = (ILynxSystemInvokeService) LynxServiceCenter.inst().getService(ILynxSystemInvokeService.class);
                    if (iLynxSystemInvokeService == null) {
                        invoker = null;
                    } else {
                        invoker = new KryptonDefaultCamera.Invoker() { // from class: X.0wOg
                            @Override // com.lynx.canvas.camera.KryptonDefaultCamera.Invoker
                            public final Camera openCamera(int i) {
                                return iLynxSystemInvokeService.openCamera(i);
                            }

                            @Override // com.lynx.canvas.camera.KryptonDefaultCamera.Invoker
                            public final void releaseCamera(Camera camera) {
                                iLynxSystemInvokeService.releaseCamera(camera);
                            }
                        };
                    }
                    return new KryptonDefaultCamera(context, invoker);
                }
            };
        }
        if (cls == KryptonMediaRecorderService.class) {
            return new KryptonMediaRecorderService() { // from class: X.0weO
                @Override // com.lynx.canvas.KryptonMediaRecorderService
                public final KryptonMediaRecorder createMediaRecorder() {
                    KryptonDefaultMediaRecorder.Invoker invoker;
                    final C1783290wOi c1783290wOi = this.LIZ;
                    c1783290wOi.getClass();
                    KryptonDefaultMediaRecorder.Delegate delegate = new KryptonDefaultMediaRecorder.Delegate() { // from class: X.0weQ
                        @Override // com.lynx.canvas.recorder.KryptonDefaultMediaRecorder.Delegate
                        public final KryptonDefaultMediaRecorder.VideoPathInfo getVideoPathInfo(String str, boolean z) {
                            return null;
                        }

                        @Override // com.lynx.canvas.recorder.KryptonDefaultMediaRecorder.Delegate
                        public final KryptonDefaultMediaRecorder.VideoFileManagementPolicy getVideoFileManagementPolicy() {
                            return KryptonDefaultMediaRecorder.VideoFileManagementPolicy.USER_DEFINED;
                        }

                        @Override // com.lynx.canvas.recorder.KryptonDefaultMediaRecorder.Delegate
                        public final String getVideoDirectory(String str, boolean z) {
                            String str2 = c1783290wOi.LIZJ;
                            if (str2 != null && str2.length() > 0) {
                                return c1783290wOi.LIZJ;
                            }
                            return EnvUtils.getCacheDir();
                        }
                    };
                    final ILynxSystemInvokeService iLynxSystemInvokeService = (ILynxSystemInvokeService) LynxServiceCenter.inst().getService(ILynxSystemInvokeService.class);
                    if (iLynxSystemInvokeService == null) {
                        invoker = null;
                    } else {
                        invoker = new KryptonDefaultMediaRecorder.Invoker() { // from class: X.0weT
                            @Override // com.lynx.canvas.recorder.KryptonDefaultMediaRecorder.Invoker
                            public final String LIZ(MediaMetadataRetriever mediaMetadataRetriever) {
                                return iLynxSystemInvokeService.extractMetadata(mediaMetadataRetriever, 9);
                            }
                        };
                    }
                    return new KryptonDefaultMediaRecorder(delegate, invoker);
                }
            };
        }
        if (cls == KryptonSettingsService.class) {
            return new KryptonSettingsService() { // from class: X.0wOk
                @Override // com.lynx.canvas.KryptonSettingsService
                public final String stringValueForKey(String str, String str2) {
                    Object objObjectValueForKey = objectValueForKey(str, null);
                    if (objObjectValueForKey != null && (objObjectValueForKey instanceof String)) {
                        return (String) objObjectValueForKey;
                    }
                    return str2;
                }

                @Override // com.lynx.canvas.KryptonSettingsService
                public final Object objectValueForKey(String str, Object obj) {
                    Object objObjectValueForTrailKey;
                    ILynxTrailService iLynxTrailService = (ILynxTrailService) LynxServiceCenter.inst().getService(ILynxTrailService.class);
                    if (iLynxTrailService != null && (objObjectValueForTrailKey = iLynxTrailService.objectValueForTrailKey(str)) != null) {
                        return objObjectValueForTrailKey;
                    }
                    return obj;
                }

                @Override // com.lynx.canvas.KryptonSettingsService
                public final double doubleValueForKey(String str, double d) {
                    Object objObjectValueForKey = objectValueForKey(str, null);
                    if (objObjectValueForKey == null) {
                        return d;
                    }
                    if (objObjectValueForKey instanceof Number) {
                        return ((Number) objObjectValueForKey).doubleValue();
                    }
                    if (objObjectValueForKey instanceof Boolean) {
                        if (((Boolean) objObjectValueForKey).booleanValue()) {
                            return 1.0d;
                        }
                        return 0.0d;
                    }
                    if (objObjectValueForKey instanceof String) {
                        try {
                            return Double.parseDouble((String) objObjectValueForKey);
                        } catch (NumberFormatException e) {
                            KryptonLLog.w("LynxKryptonSettingsService", e.toString());
                        }
                    }
                    return d;
                }

                @Override // com.lynx.canvas.KryptonSettingsService
                public final int integerValueForKey(String str, int i) {
                    Object objObjectValueForKey = objectValueForKey(str, null);
                    if (objObjectValueForKey == null) {
                        return i;
                    }
                    if (objObjectValueForKey instanceof Number) {
                        return ((Number) objObjectValueForKey).intValue();
                    }
                    if (objObjectValueForKey instanceof Boolean) {
                        return ((Boolean) objObjectValueForKey).booleanValue() ? 1 : 0;
                    }
                    if (objObjectValueForKey instanceof String) {
                        try {
                            return Integer.parseInt((String) objObjectValueForKey);
                        } catch (NumberFormatException e) {
                            KryptonLLog.w("LynxKryptonSettingsService", e.toString());
                        }
                    }
                    return i;
                }

                @Override // com.lynx.canvas.KryptonSettingsService
                public final boolean booleanValueForKey(String str, boolean z) {
                    Object objObjectValueForKey = objectValueForKey(str, null);
                    if (objObjectValueForKey == null) {
                        return z;
                    }
                    if (objObjectValueForKey instanceof Boolean) {
                        return ((Boolean) objObjectValueForKey).booleanValue();
                    }
                    if (objObjectValueForKey instanceof Number) {
                        if (((Number) objObjectValueForKey).doubleValue() != 0.0d) {
                            return true;
                        }
                        return false;
                    }
                    if (objObjectValueForKey instanceof String) {
                        String str2 = (String) objObjectValueForKey;
                        if (str2.equalsIgnoreCase("true") || str2.equals(ProfileManager.VERSION)) {
                            return true;
                        }
                        if (str2.equalsIgnoreCase("false") || str2.equals("0")) {
                            return false;
                        }
                    }
                    return z;
                }
            };
        }
        C1775410wC0 c1775410wC0 = null;
        if (cls != AbstractC1775400wBz.class) {
            return null;
        }
        Context context = this.LIZIZ;
        ILynxSystemInvokeService iLynxSystemInvokeService = (ILynxSystemInvokeService) LynxServiceCenter.inst().getService(ILynxSystemInvokeService.class);
        if (iLynxSystemInvokeService != null) {
            c1775410wC0 = new C1775410wC0(iLynxSystemInvokeService);
        }
        return new C1775380wBx(context, c1775410wC0);
    }
}
