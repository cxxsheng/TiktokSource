package Y;

import X.C1443070nXy;
import X.C1561200qcV;
import X.C1575260qzB;
import X.C1575270qzC;
import X.C1765040vvH;
import X.C1766200vx9;
import X.C1766210vxA;
import X.C1766220vxB;
import X.C1766230vxC;
import X.C1766240vxD;
import X.C1766300vxJ;
import X.C1766310vxK;
import X.C1766320vxL;
import X.C1780510wKE;
import X.C1786450wTo;
import X.C1804480wwt;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.model.LinkMediaModel;
import com.bytedance.bdp.bdpbase.util.MglStorageUtils;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_lynx.LokiLynxView;
import com.bytedance.ies.android.loki_lynx.anniex.LokiAnnieXLynxView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.guide.ReenterGuideHelper;
import com.ss.android.ugc.aweme.closefriends.runtime.widget.PinchImageView;
import com.ss.android.ugc.aweme.freeflowcard.data.entity.AppStartMode;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentStageChangeEvent;
import com.ss.android.ugc.closefriends.camera.shoot.CloseFriendsCameraLifeManager;
import com.ss.android.vesdk.VEAudioCaptureSettings;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VERecorder;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class ACallableS128S0200000_35 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            case 13:
                return call$13(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS128S0200000_35 aCallableS128S0200000_35) {
        LokiAnnieXLynxView lokiAnnieXLynxView = (LokiAnnieXLynxView) aCallableS128S0200000_35.l1;
        lokiAnnieXLynxView.LIZJ((byte[]) aCallableS128S0200000_35.l0, lokiAnnieXLynxView.LIZJ);
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS128S0200000_35 aCallableS128S0200000_35) {
        ((C1575260qzB) aCallableS128S0200000_35.l0).LIZ.LJ((C1561200qcV) aCallableS128S0200000_35.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS128S0200000_35 aCallableS128S0200000_35) {
        LokiLynxView lokiLynxView = (LokiLynxView) aCallableS128S0200000_35.l1;
        lokiLynxView.LIZJ((byte[]) aCallableS128S0200000_35.l0, lokiLynxView.LIZLLL);
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS128S0200000_35 aCallableS128S0200000_35) {
        ((C1575270qzC) aCallableS128S0200000_35.l0).LIZ.LIZIZ((C1561200qcV) aCallableS128S0200000_35.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$10(ACallableS128S0200000_35 aCallableS128S0200000_35) {
        try {
            ((C1786450wTo) aCallableS128S0200000_35.l1).LIZ.LIZJ().LIZ((AppStartMode) aCallableS128S0200000_35.l0);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fre1.FreeFlowDataHelper$2", "cal", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object call$11(ACallableS128S0200000_35 aCallableS128S0200000_35) {
        return Integer.valueOf(((C1765040vvH) aCallableS128S0200000_35.l1).b.init((VEAudioCaptureSettings) aCallableS128S0200000_35.l0));
    }

    public static final Object call$12(ACallableS128S0200000_35 aCallableS128S0200000_35) {
        return Integer.valueOf(((C1765040vvH) aCallableS128S0200000_35.l1).b.start((Cert) aCallableS128S0200000_35.l0));
    }

    public static final Object call$13(ACallableS128S0200000_35 aCallableS128S0200000_35) {
        return Integer.valueOf(((C1765040vvH) aCallableS128S0200000_35.l1).b.stop((Cert) aCallableS128S0200000_35.l0));
    }

    public static final Object call$5(ACallableS128S0200000_35 aCallableS128S0200000_35) {
        return ((ReenterGuideHelper) aCallableS128S0200000_35.l1).readFromFile(new File(MglStorageUtils.getCtxFilesDir((Context) aCallableS128S0200000_35.l0, null), ".reuse_cnt"));
    }

    public static final Object call$9(ACallableS128S0200000_35 aCallableS128S0200000_35) {
        if (((MomentStageChangeEvent) aCallableS128S0200000_35.l0).getTo() == MomentPageStage.PUBLISH) {
            ((CloseFriendsCameraLifeManager) aCallableS128S0200000_35.l1).c.LIZ();
        } else {
            ((CloseFriendsCameraLifeManager) aCallableS128S0200000_35.l1).LIZIZ();
        }
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS128S0200000_35 aCallableS128S0200000_35) {
        if (!((ArrayList) ((C1766200vx9) aCallableS128S0200000_35.l0).LIZIZ).isEmpty()) {
            List<Object> list = ((C1766200vx9) aCallableS128S0200000_35.l0).LIZIZ;
            VEListener.VECameraStateExtListener vECameraStateExtListener = (VEListener.VECameraStateExtListener) aCallableS128S0200000_35.l1;
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof C1766240vxD) {
                    vECameraStateExtListener.cameraOpenSuccess();
                } else if (next instanceof C1766230vxC) {
                    vECameraStateExtListener.cameraOpenFailed(((C1766230vxC) next).LIZ);
                } else if (next instanceof C1766220vxB) {
                    C1766220vxB c1766220vxB = (C1766220vxB) next;
                    vECameraStateExtListener.onError(c1766220vxB.LIZ, c1766220vxB.LIZIZ);
                } else if (next instanceof C1766210vxA) {
                    C1766210vxA c1766210vxA = (C1766210vxA) next;
                    vECameraStateExtListener.onInfo(c1766210vxA.LIZ, c1766210vxA.LIZIZ, c1766210vxA.LIZJ);
                }
            }
            ((ArrayList) ((C1766200vx9) aCallableS128S0200000_35.l0).LIZIZ).clear();
            ((C1766200vx9) aCallableS128S0200000_35.l0).LJ.set(false);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS128S0200000_35 aCallableS128S0200000_35) {
        if (!((ArrayList) ((C1766300vxJ) aCallableS128S0200000_35.l0).LIZ).isEmpty()) {
            List<Object> list = ((C1766300vxJ) aCallableS128S0200000_35.l0).LIZ;
            VERecorder.VECameraZoomListener vECameraZoomListener = (VERecorder.VECameraZoomListener) aCallableS128S0200000_35.l1;
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof C1766310vxK) {
                    C1766310vxK c1766310vxK = (C1766310vxK) next;
                    vECameraZoomListener.onZoomSupport(c1766310vxK.LIZ, c1766310vxK.LIZIZ, c1766310vxK.LIZJ, c1766310vxK.LIZLLL, c1766310vxK.LJ);
                } else if (next instanceof C1766320vxL) {
                    C1766320vxL c1766320vxL = (C1766320vxL) next;
                    vECameraZoomListener.onChange(c1766320vxL.LIZ, c1766320vxL.LIZIZ, c1766320vxL.LIZJ);
                }
            }
            ((ArrayList) ((C1766300vxJ) aCallableS128S0200000_35.l0).LIZ).clear();
        }
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS128S0200000_35 aCallableS128S0200000_35) {
        int i;
        C1443070nXy c1443070nXy = (C1443070nXy) aCallableS128S0200000_35.l0;
        List<LinkMediaModel> list = (List) aCallableS128S0200000_35.l1;
        c1443070nXy.getClass();
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (LinkMediaModel linkMediaModel : list) {
                String str = linkMediaModel.a;
                if (str != null) {
                    long j = linkMediaModel.d;
                    long j2 = c1443070nXy.b;
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    int iMin = 1;
                    options.inJustDecodeBounds = true;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
                    int i2 = options.outWidth;
                    int i3 = options.outHeight;
                    if (i2 > 1080 || i3 > 1920) {
                        iMin = Math.min(Math.round(i2 / 1080), Math.round(i3 / 1920));
                    }
                    options.inSampleSize = iMin;
                    options.inJustDecodeBounds = false;
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, "decodeFile(...)");
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    long j3 = j2 * 1024;
                    if (j > 20971520) {
                        i = 60;
                    } else if (j > 15728640) {
                        i = 70;
                    } else if (j > j3) {
                        i = 80;
                    } else {
                        i = 85;
                    }
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
                    String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                    Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
                    C1780510wKE c1780510wKE = new C1780510wKE();
                    c1780510wKE.LIZIZ(strEncodeToString);
                    c1780510wKE.LIZJ(strEncodeToString);
                    arrayList.add(c1780510wKE);
                }
            }
        }
        return arrayList;
    }

    public static final Object call$8(ACallableS128S0200000_35 aCallableS128S0200000_35) {
        boolean zBooleanValue;
        int i;
        int i2;
        int iWidth;
        int iHeight;
        Drawable drawable = ((PinchImageView) aCallableS128S0200000_35.l0).getDrawable();
        Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
        Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
        Matrix matrixLIZJ = C1804480wwt.LIZJ();
        matrixLIZJ.set(((PinchImageView) aCallableS128S0200000_35.l0).k);
        try {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrixLIZJ, false);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            PinchImageView pinchImageView = (PinchImageView) aCallableS128S0200000_35.l0;
            RectF rectFLIZJ = C1804480wwt.LIZIZ.LIZJ();
            Intrinsics.checkNotNull(rectFLIZJ);
            RectF rectFLJIIJ = pinchImageView.LJIIJ(rectFLIZJ);
            Rect rect = new Rect();
            rectFLJIIJ.roundOut(rect);
            int i3 = rect.left;
            if (i3 <= 0) {
                int iAbs = Math.abs(i3);
                Rect rect2 = ((PinchImageView) aCallableS128S0200000_35.l0).b;
                Intrinsics.checkNotNull(rect2);
                i = iAbs + rect2.left;
            } else {
                Rect rect3 = ((PinchImageView) aCallableS128S0200000_35.l0).b;
                Intrinsics.checkNotNull(rect3);
                i = rect3.left - rect.left;
            }
            int i4 = rect.top;
            if (i4 <= 0) {
                int iAbs2 = Math.abs(i4);
                Rect rect4 = ((PinchImageView) aCallableS128S0200000_35.l0).b;
                Intrinsics.checkNotNull(rect4);
                i2 = iAbs2 + rect4.top;
            } else {
                Rect rect5 = ((PinchImageView) aCallableS128S0200000_35.l0).b;
                Intrinsics.checkNotNull(rect5);
                i2 = rect5.top - rect.top;
            }
            Rect rect6 = ((PinchImageView) aCallableS128S0200000_35.l0).b;
            Intrinsics.checkNotNull(rect6);
            if (rect6.width() > bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth()) {
                iWidth = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth();
            } else {
                Rect rect7 = ((PinchImageView) aCallableS128S0200000_35.l0).b;
                Intrinsics.checkNotNull(rect7);
                iWidth = rect7.width();
            }
            Rect rect8 = ((PinchImageView) aCallableS128S0200000_35.l0).b;
            Intrinsics.checkNotNull(rect8);
            if (rect8.height() > bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight()) {
                iHeight = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight();
            } else {
                Rect rect9 = ((PinchImageView) aCallableS128S0200000_35.l0).b;
                Intrinsics.checkNotNull(rect9);
                iHeight = rect9.height();
            }
            if (iWidth + i > bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth()) {
                iWidth -= i;
            }
            if (iHeight + i2 > bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight()) {
                iHeight -= i2;
            }
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, i, i2, iWidth, iHeight);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
            if (!Intrinsics.areEqual(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2)) {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
            }
            zBooleanValue = ((Boolean) ((Function1) aCallableS128S0200000_35.l1).invoke(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2)).booleanValue();
        } catch (OutOfMemoryError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.ru.w.PinchImageView$cutImageAndExport$1", "cal", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS128S0200000_35(Object obj, C1443070nXy c1443070nXy, List<LinkMediaModel> list) {
        this.$t = list;
        this.l0 = obj;
        this.l1 = c1443070nXy;
    }
}
