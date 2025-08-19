package Y;

import X.C0XNL;
import X.C1780650wKS;
import X.C1780660wKT;
import X.C482310Ip0;
import X.ViewOnCreateContextMenuListenerC1780670wKU;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.media.Image;
import android.media.ImageReader;
import android.view.View;
import android.widget.CheckBox;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.announcement.AnnouncementService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.game.announcement.p018enum.AncType;
import com.minigame.merge.miniapp.game.announcement.ui.AncDialog;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.ocr.LifeServiceOCRScanActivity;
import com.ss.android.ugc.aweme.poi.ocr.utils.OCRCameraHelper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class ACListenerS47S0200000_35 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS47S0200000_35 aCListenerS47S0200000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS47S0200000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS47S0200000_35.class.getName());
            LIZ$0(aCListenerS47S0200000_35, view);
        }
    }

    public static final void onClick$1(ACListenerS47S0200000_35 aCListenerS47S0200000_35, View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS47S0200000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS47S0200000_35.class.getName());
            LIZ$1(aCListenerS47S0200000_35, view);
        }
    }

    public static final void onClick$2(ACListenerS47S0200000_35 aCListenerS47S0200000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS47S0200000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS47S0200000_35.class.getName());
            LIZ$2(aCListenerS47S0200000_35, view);
        }
    }

    public static void LIZ$1(ACListenerS47S0200000_35 aCListenerS47S0200000_35, View view) throws Resources.NotFoundException {
        String str;
        int i;
        String simpleName;
        if (!((CheckBox) aCListenerS47S0200000_35.l0).isChecked()) {
            ((AncDialog) aCListenerS47S0200000_35.l1).showToast();
        } else {
            ((AncDialog) aCListenerS47S0200000_35.l1).dismiss();
            ((AncDialog) aCListenerS47S0200000_35.l1).ancItemClickCallBack.LIZIZ();
            int type = AncType.SKIP_REAL_NAME_AUTH.getType();
            AncDialog ancDialog = (AncDialog) aCListenerS47S0200000_35.l1;
            if (type == ancDialog.anc.LIZIZ) {
                str = "skip_real_name_auth";
            } else {
                str = "privacy";
            }
            BdpAppContext bdpAppContext = ancDialog.appContext;
            if (((AnnouncementService) bdpAppContext.getService(AnnouncementService.class)).isFirstFrameReady()) {
                i = 1;
            } else {
                i = 2;
            }
            C482310Ip0.LJIIJJI(bdpAppContext, i, str, "confirm");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS47S0200000_35.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.ann3.ui.AncDialog$initPrivacyView$2", "com_minigame_merge_miniapp_game_announcement_ui_AncDialog$initPrivacyView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS47S0200000_35 aCListenerS47S0200000_35, View view) {
        CaptureRequest.Builder builderCreateCaptureRequest;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS47S0200000_35.l0)) {
            ((LifeServiceOCRScanActivity) aCListenerS47S0200000_35.l1).l4();
            ((LifeServiceOCRScanActivity) aCListenerS47S0200000_35.l1).j4();
            LifeServiceOCRScanActivity lifeServiceOCRScanActivity = (LifeServiceOCRScanActivity) aCListenerS47S0200000_35.l1;
            OCRCameraHelper oCRCameraHelper = lifeServiceOCRScanActivity.r;
            final ALambdaS903S0100000_19 aLambdaS903S0100000_19 = new ALambdaS903S0100000_19(lifeServiceOCRScanActivity, 553);
            oCRCameraHelper.getClass();
            try {
                ImageReader imageReader = oCRCameraHelper.LJIIIZ;
                if (imageReader != null) {
                    imageReader.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: X.0vxU
                        @Override // android.media.ImageReader.OnImageAvailableListener
                        public final void onImageAvailable(ImageReader imageReader2) {
                            Function1<Bitmap, Unit> function1 = aLambdaS903S0100000_19;
                            try {
                                Image imageAcquireLatestImage = imageReader2.acquireLatestImage();
                                if (imageAcquireLatestImage == null) {
                                    return;
                                }
                                ByteBuffer buffer = imageAcquireLatestImage.getPlanes()[0].getBuffer();
                                int iRemaining = buffer.remaining();
                                byte[] bArr = new byte[iRemaining];
                                buffer.get(bArr);
                                imageAcquireLatestImage.close();
                                imageReader2.setOnImageAvailableListener(null, null);
                                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArr, 0, iRemaining);
                                Intrinsics.checkNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray);
                                function1.invoke(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray);
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.oc.ut.OCRCameraHelper$takePhoto$1$1$1", "oimava", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                    }, oCRCameraHelper.LIZLLL);
                    CameraDevice cameraDevice = oCRCameraHelper.LJII;
                    if (cameraDevice != null && (builderCreateCaptureRequest = cameraDevice.createCaptureRequest(2)) != null) {
                        builderCreateCaptureRequest.addTarget(imageReader.getSurface());
                        CameraCaptureSession cameraCaptureSession = oCRCameraHelper.LJIIJ;
                        if (cameraCaptureSession != null) {
                            cameraCaptureSession.capture(builderCreateCaptureRequest.build(), null, oCRCameraHelper.LIZLLL);
                        }
                    }
                } else {
                    imageReader = null;
                }
                Result.m1866constructorimpl(imageReader);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.oc.ut.ocr1", "takph", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS47S0200000_35.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.oc.LifeServiceOCRScanActivity$initTakePhotoButton$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_poi_ocr_LifeServiceOCRScanActivity$initTakePhotoButton$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS47S0200000_35 aCListenerS47S0200000_35, View view) {
        String simpleName;
        C1780650wKS c1780650wKS = (C1780650wKS) ((ArrayList) ((C1780660wKT) aCListenerS47S0200000_35.l0).b).get(((ViewOnCreateContextMenuListenerC1780670wKU) aCListenerS47S0200000_35.l1).getLayoutPosition());
        int iIndexOf = ((ArrayList) ((C1780660wKT) aCListenerS47S0200000_35.l0).b).indexOf(c1780650wKS) + 1;
        if (!c1780650wKS.LIZLLL) {
            C1780660wKT c1780660wKT = (C1780660wKT) aCListenerS47S0200000_35.l0;
            c1780660wKT.getClass();
            int i = 0;
            if (((ArrayList) c1780650wKS.LJFF).isEmpty()) {
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c1780650wKS.LIZ);
                    sb.append(" adding child");
                    BdpLogger.d("ShowSettings", StringBuilderCache.release(sb));
                }
                Object obj = c1780650wKS.LIZIZ;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                JSONObject jSONObject = (JSONObject) obj;
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String key = itKeys.next();
                    Object objOpt = jSONObject.opt(key);
                    if (objOpt != null) {
                        List<C1780650wKS> list = c1780650wKS.LJFF;
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        ((ArrayList) list).add(new C1780650wKS(c1780650wKS.LIZJ + 1, objOpt, key));
                    }
                }
            }
            Iterator it = ((ArrayList) c1780650wKS.LJFF).iterator();
            while (it.hasNext()) {
                ((ArrayList) c1780660wKT.b).add(iIndexOf + i, it.next());
                i++;
            }
            c1780660wKT.notifyItemRangeInserted(iIndexOf, i);
            ((ViewOnCreateContextMenuListenerC1780670wKU) aCListenerS47S0200000_35.l1).a.setRotation(90.0f);
        } else {
            C1780660wKT c1780660wKT2 = (C1780660wKT) aCListenerS47S0200000_35.l0;
            c1780660wKT2.notifyItemRangeRemoved(iIndexOf, c1780660wKT2.LLLLIL(c1780650wKS));
            ((ViewOnCreateContextMenuListenerC1780670wKU) aCListenerS47S0200000_35.l1).a.setRotation(0.0f);
        }
        c1780650wKS.LIZLLL = !c1780650wKS.LIZLLL;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS47S0200000_35.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.deb.set1.ShowSettingsAdapter$onBindViewHolder$1$1", "com_bytedance_bdp_app_miniapp_se_debug_settings_ShowSettingsAdapter$onBindViewHolder$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS47S0200000_35(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
