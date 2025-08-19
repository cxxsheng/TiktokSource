package Y;

import X.C0QW5;
import X.C0RLL;
import X.C0RTQ;
import X.C0RYX;
import X.C1389750m9y;
import X.C1I5B;
import X.C2317371Fga;
import X.C410370FwG;
import X.C542850LAq;
import X.C619602Nb;
import X.C684690Qme;
import X.C699370ROq;
import X.C703670RcA;
import X.C703680RcB;
import X.C706790RhC;
import X.C708550Rk2;
import X.InterfaceC697230RGk;
import X.InterfaceC700130RRo;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.Lifecycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.stream.JsonReader;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.album.MvChoosePhotoScene;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.mvtheme.MvNetFileBean;
import com.ss.android.ugc.aweme.mvtheme.MvSourceItemInfo;
import com.ss.android.ugc.aweme.photo.PhotoContext;
import com.ss.android.ugc.aweme.shortvideo.ImportVideoInfo;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoRootScene;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditViewModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import com.ss.android.ugc.aweme.shortvideo.model.ExtraEffectFrameItem;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.scan.qrcode.QRCodeResultHandler;
import com.ss.android.ugc.aweme.shortvideo.scan.qrcode.ScanQRIntermediateScene;
import com.ss.android.ugc.aweme.shortvideo.scan.result.QRCodeItem;
import com.ss.android.ugc.aweme.sticker.StickerWrapper;
import com.ss.android.ugc.aweme.sticker.download.ResourceDownloadManager;
import com.ss.android.ugc.aweme.sticker.panel.AwemeStickerPanelUiComponent;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.vesdk.VEUtils;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes9.dex */
public class ACallableS403S0100000_16 implements Callable {
    public final int $t;
    public Object l0;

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
            case 14:
                return call$14(this);
            case 15:
                return call$15(this);
            case 16:
                return call$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return call$17(this);
            case 18:
                return call$18(this);
            case 19:
                return call$19(this);
            case 20:
                return call$20(this);
            case 21:
                return call$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return call$22(this);
            default:
                return null;
        }
    }

    public static final Object call$11(ACallableS403S0100000_16 aCallableS403S0100000_16) {
        ((C0RLL) aCallableS403S0100000_16.l0).x0(false);
        return Unit.INSTANCE;
    }

    public static final Object call$16(ACallableS403S0100000_16 aCallableS403S0100000_16) {
        ((ResourceDownloadManager) aCallableS403S0100000_16.l0).LIZ();
        return Unit.INSTANCE;
    }

    public static final Object call$21(ACallableS403S0100000_16 aCallableS403S0100000_16) {
        return Boolean.valueOf(((C699370ROq) aCallableS403S0100000_16.l0).LIZIZ());
    }

    public static final Object call$22(ACallableS403S0100000_16 aCallableS403S0100000_16) {
        return Boolean.valueOf(((C699370ROq) aCallableS403S0100000_16.l0).LIZIZ());
    }

    public static final Object call$7(ACallableS403S0100000_16 aCallableS403S0100000_16) {
        ((QRCodeResultHandler) aCallableS403S0100000_16.l0).f.LJI();
        return Unit.INSTANCE;
    }

    public static final Object call$9(ACallableS403S0100000_16 aCallableS403S0100000_16) {
        ((C0RLL) aCallableS403S0100000_16.l0).x0(true);
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS403S0100000_16 aCallableS403S0100000_16) {
        try {
            return C2317371Fga.LIZLLL.LJ(((MvChoosePhotoScene) aCallableS403S0100000_16.l0).getAvAlbumModel().H3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.MvChoosePhotoScene$initData$2", "cal", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object call$12(ACallableS403S0100000_16 aCallableS403S0100000_16) {
        ((C684690Qme) aCallableS403S0100000_16.l0).LIZ();
        C684690Qme c684690Qme = (C684690Qme) aCallableS403S0100000_16.l0;
        CreativeMonitorExperiment.LJII(c684690Qme.LIZ, new ALambdaS900S0100000_16(c684690Qme, (C684690Qme<C684690Qme<Object>>) 604));
        return Unit.INSTANCE;
    }

    public static final Object call$14(ACallableS403S0100000_16 aCallableS403S0100000_16) {
        C703670RcA c703670RcA = (C703670RcA) aCallableS403S0100000_16.l0;
        if (c703670RcA.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
            c703670RcA.v2.getEffectController().LJJJJJL();
            return null;
        }
        return null;
    }

    public static final Object call$15(ACallableS403S0100000_16 aCallableS403S0100000_16) {
        C703680RcB c703680RcB = (C703680RcB) aCallableS403S0100000_16.l0;
        if (c703680RcB.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
            c703680RcB.v2.getEffectController().LJJJJJL();
            return null;
        }
        return null;
    }

    public static final Object call$3(ACallableS403S0100000_16 aCallableS403S0100000_16) {
        int iLIZ = C706790RhC.LIZ((Context) aCallableS403S0100000_16.l0);
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        if (iLIZ != aVScreenAdaptPresenter.LJIIIIZZ()) {
            aVScreenAdaptPresenter.LJFF(iLIZ);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$8(ACallableS403S0100000_16 aCallableS403S0100000_16) {
        ArrayList<QRCodeItem> arrayList;
        ScanQRIntermediateScene scanQRIntermediateScene = ((C0RLL) aCallableS403S0100000_16.l0).p;
        synchronized (scanQRIntermediateScene) {
            arrayList = scanQRIntermediateScene.l;
        }
        ScanQRIntermediateScene.LLJLLL(scanQRIntermediateScene, arrayList);
        return Unit.INSTANCE;
    }

    public static final Object call$10(ACallableS403S0100000_16 aCallableS403S0100000_16) {
        ArrayList<QRCodeItem> arrayList;
        ScanQRIntermediateScene scanQRIntermediateScene = ((C0RLL) aCallableS403S0100000_16.l0).p;
        synchronized (scanQRIntermediateScene) {
            arrayList = scanQRIntermediateScene.l;
        }
        if (((C0RLL) aCallableS403S0100000_16.l0).p.LLJLLIL().size() > 0) {
            ScanQRIntermediateScene scanQRIntermediateScene2 = ((C0RLL) aCallableS403S0100000_16.l0).p;
            QRCodeItem qRCodeItem = arrayList.get(0);
            Intrinsics.checkNotNullExpressionValue(qRCodeItem, "get(...)");
            scanQRIntermediateScene2.LLL(qRCodeItem);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$13(ACallableS403S0100000_16 aCallableS403S0100000_16) {
        ExtraEffectFrameItem firstFrameWithEffect;
        String path;
        ExtractFramesModel extractFramesModel = ((ShortVideoContext) aCallableS403S0100000_16.l0).b.B;
        if (extractFramesModel != null && (firstFrameWithEffect = extractFramesModel.getFirstFrameWithEffect()) != null && (path = firstFrameWithEffect.getPath()) != null) {
            Lighten.LIZ().LJ(FileAdapterUtils.LIZLLL(path, new BitmapFactory.Options()), Uri.parse(path));
        }
        return Unit.INSTANCE;
    }

    public static final Object call$17(ACallableS403S0100000_16 aCallableS403S0100000_16) {
        InterfaceC700130RRo interfaceC700130RRoB;
        AwemeStickerPanelUiComponent awemeStickerPanelUiComponent = (AwemeStickerPanelUiComponent) aCallableS403S0100000_16.l0;
        if (TextUtils.isEmpty(awemeStickerPanelUiComponent.y.V4)) {
            ShortVideoContext shortVideoContext = awemeStickerPanelUiComponent.y;
            InterfaceC697230RGk interfaceC697230RGkD0 = awemeStickerPanelUiComponent.D0();
            if (interfaceC697230RGkD0 != null && (interfaceC700130RRoB = interfaceC697230RGkD0.B()) != null) {
                interfaceC700130RRoB.LJIIZILJ();
            }
            shortVideoContext.V4 = LiveAudienceAvatarConfig.DEFAULT;
        }
        awemeStickerPanelUiComponent.y.V4 = "";
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS403S0100000_16 aCallableS403S0100000_16) {
        MediaModel mediaModel = (MediaModel) aCallableS403S0100000_16.l0;
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        if (mediaModel.isVideoType()) {
            double[] dArrLJIILIIL = FileMetaInfoQueryManager.LJIILIIL(3, mediaModel.getFileLocalUriPath());
            mediaModel.setLatitude(dArrLJIILIIL[0]);
            mediaModel.setLongitude(dArrLJIILIIL[1]);
        } else if (TextUtils.isEmpty(mediaModel.getLngLatStr())) {
            C0QW5 c0qw5LIZLLL = FileMetaInfoQueryManager.LIZLLL(3, mediaModel.getFileLocalUriPath(), true);
            mediaModel.setLatitude(c0qw5LIZLLL.LIZIZ);
            mediaModel.setLongitude(c0qw5LIZLLL.LIZ);
            mediaModel.setRotateDegree(c0qw5LIZLLL.LJ);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS403S0100000_16 aCallableS403S0100000_16) {
        int iLJFF;
        List<VideoSegment> list = (List) aCallableS403S0100000_16.l0;
        if (list != null && (!list.isEmpty())) {
            iLJFF = 0;
            for (VideoSegment videoSegment : list) {
                if (videoSegment != null && !videoSegment.j && videoSegment.LJFF() > iLJFF) {
                    iLJFF = videoSegment.LJFF();
                }
            }
        } else {
            iLJFF = 0;
        }
        int iLIZ = C0RYX.LIZ();
        if (iLIZ > 0) {
            if (iLJFF > iLIZ) {
                iLJFF = iLIZ;
            }
        } else if (51 <= iLJFF) {
            if (iLJFF < 75) {
                iLJFF /= 2;
            } else {
                iLJFF /= 3;
            }
        }
        return Integer.valueOf(iLJFF);
    }

    public static final Object call$5(ACallableS403S0100000_16 aCallableS403S0100000_16) {
        VideoEditViewModel videoEditViewModel = ((CutVideoRootScene) aCallableS403S0100000_16.l0).h;
        if (videoEditViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel = null;
        }
        List<VideoSegment> listBl1 = videoEditViewModel.bl1();
        if (listBl1 == null) {
            return null;
        }
        CutVideoRootScene cutVideoRootScene = (CutVideoRootScene) aCallableS403S0100000_16.l0;
        for (VideoSegment videoSegment : listBl1) {
            cutVideoRootScene.p.add(new ImportVideoInfo(videoSegment.g, videoSegment.h, videoSegment.LIZIZ(), videoSegment.LIZJ(), videoSegment.LJI(true), videoSegment.c, videoSegment.LJ() - videoSegment.LJIIIIZZ(), videoSegment.x, videoSegment.y, videoSegment.z, videoSegment.A, videoSegment.LJFF(), videoSegment.LJII(), videoSegment.LJI(false), videoSegment.C, videoSegment.E));
        }
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS403S0100000_16 aCallableS403S0100000_16) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aCallableS403S0100000_16.l0;
        MvCreateVideoData mvCreateVideoData = vEVideoPublishEditActivity.r.mvCreateVideoData;
        if (mvCreateVideoData != null && !C410370FwG.LIZ(mvCreateVideoData.sourceItemList)) {
            Iterator<MvSourceItemInfo> it = vEVideoPublishEditActivity.r.mvCreateVideoData.sourceItemList.iterator();
            while (it.hasNext()) {
                String strLIZ = FileMetaInfoQueryManager.LIZ(it.next().getPhotoPath(), "UserComment");
                if (!vEVideoPublishEditActivity.r.isMetaDataUpload(strLIZ)) {
                    strLIZ = "";
                }
                if (!TextUtils.isEmpty(strLIZ)) {
                    return strLIZ;
                }
            }
        }
        CanvasVideoData canvasVideoData = vEVideoPublishEditActivity.r.canvasVideoData;
        if (canvasVideoData != null && !C410370FwG.LIZ(canvasVideoData.getPhotoPath())) {
            String strLIZ2 = FileMetaInfoQueryManager.LIZ(vEVideoPublishEditActivity.r.canvasVideoData.getPhotoPath().get(0), "UserComment");
            if (!vEVideoPublishEditActivity.r.isMetaDataUpload(strLIZ2)) {
                strLIZ2 = "";
            }
            if (!TextUtils.isEmpty(strLIZ2)) {
                return strLIZ2;
            }
        }
        return "";
    }

    public static final Object call$18(ACallableS403S0100000_16 aCallableS403S0100000_16) {
        List<StickerWrapper> list;
        for (Map.Entry<String, List<String>> entry : ((C0RTQ) aCallableS403S0100000_16.l0).n.LIZIZ().entrySet()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            String str = ((C0RTQ) aCallableS403S0100000_16.l0).e;
            if (str != null && str.length() != 0 && Intrinsics.areEqual(key, ((C0RTQ) aCallableS403S0100000_16.l0).e) && (list = ((C0RTQ) aCallableS403S0100000_16.l0).f) != null && !list.isEmpty()) {
                C0RTQ c0rtq = (C0RTQ) aCallableS403S0100000_16.l0;
                c0rtq.f2079t.put(key, c0rtq.f);
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator<String> it = value.iterator();
                while (it.hasNext()) {
                    try {
                        JsonReader jsonReader = new JsonReader(new InputStreamReader(new FileInputStream(it.next())));
                        Effect effect = (Effect) ((C0RTQ) aCallableS403S0100000_16.l0).p.invoke().fromJson(jsonReader, Effect.class);
                        jsonReader.close();
                        if (effect != null) {
                            StickerWrapper stickerWrapper = new StickerWrapper(null, 3, effect);
                            stickerWrapper.c = 1;
                            Intrinsics.checkNotNull(stickerWrapper);
                            arrayList.add(stickerWrapper);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.ty.mim1.PersonalStickerHandler$loadPersonalEffect$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                ((C0RTQ) aCallableS403S0100000_16.l0).f2079t.put(key, arrayList);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$19(ACallableS403S0100000_16 aCallableS403S0100000_16) {
        ArrayList<String> srcSelectMediaList;
        VEUtils.Resolution resolution;
        MvCreateVideoData mvCreateVideoData = (MvCreateVideoData) aCallableS403S0100000_16.l0;
        if (mvCreateVideoData.isUseRGBAMode) {
            srcSelectMediaList = new ArrayList<>();
            Iterator<String> it = ((MvCreateVideoData) aCallableS403S0100000_16.l0).srcSelectMediaList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                String next = it.next();
                StringBuilder sb = StringBuilderCache.get();
                Intrinsics.checkNotNull(next);
                String strSubstring = next.substring(0, StringsKt__StringsKt.lastIndexOf$default((CharSequence) next, ".", 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb.append(strSubstring);
                sb.append(".png");
                String strRelease = StringBuilderCache.release(sb);
                if (((MvCreateVideoData) aCallableS403S0100000_16.l0).resRatio == 1) {
                    resolution = VEUtils.Resolution.RES_1080P;
                } else {
                    resolution = VEUtils.Resolution.RES_720P;
                }
                VEUtils.ConvertRGBAToIMG(next, strRelease, resolution, VEUtils.ImgType.Img_png);
                srcSelectMediaList.add(strRelease);
            }
        } else {
            srcSelectMediaList = mvCreateVideoData.srcSelectMediaList;
            Intrinsics.checkNotNullExpressionValue(srcSelectMediaList, "srcSelectMediaList");
        }
        int[] iArrLJFF = C542850LAq.LJFF(srcSelectMediaList.get(0));
        if (iArrLJFF != null) {
            PhotoContext photoContextFromUpload = PhotoContext.fromUpload(srcSelectMediaList.get(0), iArrLJFF[0], iArrLJFF[1], "");
            int i = C708550Rk2.LIZ;
            C1389750m9y.LIZJ(photoContextFromUpload, new C1I5B(photoContextFromUpload));
            return null;
        }
        return null;
    }

    public static final Object call$20(ACallableS403S0100000_16 aCallableS403S0100000_16) {
        AwemeDraft awemeDraft = (AwemeDraft) aCallableS403S0100000_16.l0;
        ArrayList<String> arrayList = awemeDraft.LJLI().selectMediaList;
        if (!C619602Nb.LIZ(arrayList)) {
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                FileHelper.LJIJJ(it.next());
            }
        }
        ArrayList<MvNetFileBean> arrayList2 = awemeDraft.LJLI().newMaskFileData;
        if (!C619602Nb.LIZ(arrayList2)) {
            Iterator<MvNetFileBean> it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                FileHelper.LJIJJ(it2.next().getFilePath());
            }
        }
        ArrayList<MvSourceItemInfo> arrayList3 = awemeDraft.LJLI().sourceItemList;
        if (!C619602Nb.LIZ(arrayList3)) {
            Iterator<MvSourceItemInfo> it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                MvSourceItemInfo next = it3.next();
                if (!"audio".equals(next.getType())) {
                    FileHelper.LJIJJ(next.getSource());
                    FileHelper.LJIJJ(next.getOriginFilePath());
                }
            }
        }
        ArrayList<String> arrayList4 = awemeDraft.LJLI().localAlgorithmMaterials;
        if (!C619602Nb.LIZ(arrayList4)) {
            Iterator<String> it4 = arrayList4.iterator();
            while (it4.hasNext()) {
                FileHelper.LJIJJ(it4.next());
            }
        }
        FileHelper.LJIJJ(awemeDraft.LJLI().videoCoverImgPath);
        FileHelper.LJIJJ(awemeDraft.LJLI().contactVideoPath);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004c A[Catch: all -> 0x04ec, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x0013, B:10:0x001a, B:12:0x001f, B:35:0x0044, B:37:0x004c, B:38:0x0052, B:40:0x0065, B:43:0x0072, B:44:0x0088, B:46:0x008e, B:48:0x0096, B:49:0x0099, B:50:0x00be, B:52:0x00d1, B:53:0x00d3, B:54:0x0111, B:56:0x0117, B:58:0x013c, B:59:0x0158, B:61:0x0160, B:63:0x0184, B:64:0x0188, B:66:0x019c, B:68:0x01a0, B:70:0x01a4, B:72:0x01aa, B:74:0x01b0, B:75:0x01b4, B:80:0x01c3, B:82:0x01c7, B:83:0x01d7, B:85:0x01fe, B:88:0x020a, B:87:0x0208, B:89:0x021b, B:91:0x0223, B:93:0x0229, B:95:0x022f, B:97:0x0248, B:98:0x024c, B:100:0x025a, B:101:0x0262, B:103:0x0266, B:104:0x0268, B:107:0x0290, B:109:0x0298, B:111:0x02bc, B:112:0x02c0, B:114:0x02e7, B:117:0x02f3, B:116:0x02f1, B:119:0x0306, B:121:0x0313, B:123:0x031f, B:125:0x0327, B:126:0x032f, B:128:0x0339, B:130:0x033f, B:132:0x0358, B:133:0x035c, B:135:0x036a, B:136:0x0372, B:138:0x0376, B:139:0x0378, B:142:0x03a8, B:144:0x03ae, B:146:0x03b4, B:148:0x03cd, B:149:0x03d1, B:151:0x03df, B:152:0x03e7, B:154:0x03eb, B:155:0x03ed, B:158:0x041c, B:160:0x0429, B:162:0x0435, B:164:0x043d, B:167:0x044c, B:169:0x0454, B:171:0x0467, B:172:0x047b, B:173:0x0480, B:175:0x0493, B:176:0x04cd, B:166:0x0446, B:24:0x0030), top: B:182:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0065 A[Catch: all -> 0x04ec, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x0013, B:10:0x001a, B:12:0x001f, B:35:0x0044, B:37:0x004c, B:38:0x0052, B:40:0x0065, B:43:0x0072, B:44:0x0088, B:46:0x008e, B:48:0x0096, B:49:0x0099, B:50:0x00be, B:52:0x00d1, B:53:0x00d3, B:54:0x0111, B:56:0x0117, B:58:0x013c, B:59:0x0158, B:61:0x0160, B:63:0x0184, B:64:0x0188, B:66:0x019c, B:68:0x01a0, B:70:0x01a4, B:72:0x01aa, B:74:0x01b0, B:75:0x01b4, B:80:0x01c3, B:82:0x01c7, B:83:0x01d7, B:85:0x01fe, B:88:0x020a, B:87:0x0208, B:89:0x021b, B:91:0x0223, B:93:0x0229, B:95:0x022f, B:97:0x0248, B:98:0x024c, B:100:0x025a, B:101:0x0262, B:103:0x0266, B:104:0x0268, B:107:0x0290, B:109:0x0298, B:111:0x02bc, B:112:0x02c0, B:114:0x02e7, B:117:0x02f3, B:116:0x02f1, B:119:0x0306, B:121:0x0313, B:123:0x031f, B:125:0x0327, B:126:0x032f, B:128:0x0339, B:130:0x033f, B:132:0x0358, B:133:0x035c, B:135:0x036a, B:136:0x0372, B:138:0x0376, B:139:0x0378, B:142:0x03a8, B:144:0x03ae, B:146:0x03b4, B:148:0x03cd, B:149:0x03d1, B:151:0x03df, B:152:0x03e7, B:154:0x03eb, B:155:0x03ed, B:158:0x041c, B:160:0x0429, B:162:0x0435, B:164:0x043d, B:167:0x044c, B:169:0x0454, B:171:0x0467, B:172:0x047b, B:173:0x0480, B:175:0x0493, B:176:0x04cd, B:166:0x0446, B:24:0x0030), top: B:182:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0072 A[Catch: all -> 0x04ec, TRY_ENTER, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x0013, B:10:0x001a, B:12:0x001f, B:35:0x0044, B:37:0x004c, B:38:0x0052, B:40:0x0065, B:43:0x0072, B:44:0x0088, B:46:0x008e, B:48:0x0096, B:49:0x0099, B:50:0x00be, B:52:0x00d1, B:53:0x00d3, B:54:0x0111, B:56:0x0117, B:58:0x013c, B:59:0x0158, B:61:0x0160, B:63:0x0184, B:64:0x0188, B:66:0x019c, B:68:0x01a0, B:70:0x01a4, B:72:0x01aa, B:74:0x01b0, B:75:0x01b4, B:80:0x01c3, B:82:0x01c7, B:83:0x01d7, B:85:0x01fe, B:88:0x020a, B:87:0x0208, B:89:0x021b, B:91:0x0223, B:93:0x0229, B:95:0x022f, B:97:0x0248, B:98:0x024c, B:100:0x025a, B:101:0x0262, B:103:0x0266, B:104:0x0268, B:107:0x0290, B:109:0x0298, B:111:0x02bc, B:112:0x02c0, B:114:0x02e7, B:117:0x02f3, B:116:0x02f1, B:119:0x0306, B:121:0x0313, B:123:0x031f, B:125:0x0327, B:126:0x032f, B:128:0x0339, B:130:0x033f, B:132:0x0358, B:133:0x035c, B:135:0x036a, B:136:0x0372, B:138:0x0376, B:139:0x0378, B:142:0x03a8, B:144:0x03ae, B:146:0x03b4, B:148:0x03cd, B:149:0x03d1, B:151:0x03df, B:152:0x03e7, B:154:0x03eb, B:155:0x03ed, B:158:0x041c, B:160:0x0429, B:162:0x0435, B:164:0x043d, B:167:0x044c, B:169:0x0454, B:171:0x0467, B:172:0x047b, B:173:0x0480, B:175:0x0493, B:176:0x04cd, B:166:0x0446, B:24:0x0030), top: B:182:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01d7 A[Catch: all -> 0x04ec, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x0013, B:10:0x001a, B:12:0x001f, B:35:0x0044, B:37:0x004c, B:38:0x0052, B:40:0x0065, B:43:0x0072, B:44:0x0088, B:46:0x008e, B:48:0x0096, B:49:0x0099, B:50:0x00be, B:52:0x00d1, B:53:0x00d3, B:54:0x0111, B:56:0x0117, B:58:0x013c, B:59:0x0158, B:61:0x0160, B:63:0x0184, B:64:0x0188, B:66:0x019c, B:68:0x01a0, B:70:0x01a4, B:72:0x01aa, B:74:0x01b0, B:75:0x01b4, B:80:0x01c3, B:82:0x01c7, B:83:0x01d7, B:85:0x01fe, B:88:0x020a, B:87:0x0208, B:89:0x021b, B:91:0x0223, B:93:0x0229, B:95:0x022f, B:97:0x0248, B:98:0x024c, B:100:0x025a, B:101:0x0262, B:103:0x0266, B:104:0x0268, B:107:0x0290, B:109:0x0298, B:111:0x02bc, B:112:0x02c0, B:114:0x02e7, B:117:0x02f3, B:116:0x02f1, B:119:0x0306, B:121:0x0313, B:123:0x031f, B:125:0x0327, B:126:0x032f, B:128:0x0339, B:130:0x033f, B:132:0x0358, B:133:0x035c, B:135:0x036a, B:136:0x0372, B:138:0x0376, B:139:0x0378, B:142:0x03a8, B:144:0x03ae, B:146:0x03b4, B:148:0x03cd, B:149:0x03d1, B:151:0x03df, B:152:0x03e7, B:154:0x03eb, B:155:0x03ed, B:158:0x041c, B:160:0x0429, B:162:0x0435, B:164:0x043d, B:167:0x044c, B:169:0x0454, B:171:0x0467, B:172:0x047b, B:173:0x0480, B:175:0x0493, B:176:0x04cd, B:166:0x0446, B:24:0x0030), top: B:182:0x0009 }] */
    /* JADX WARN: Type inference failed for: r7v2, types: [int] */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v4, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$1(Y.ACallableS403S0100000_16 r14) {
        /*
            Method dump skipped, instructions count: 1263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS403S0100000_16.call$1(Y.ACallableS403S0100000_16):java.lang.Object");
    }

    public ACallableS403S0100000_16(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
