package Y;

import X.C0S1E;
import X.C0S1H;
import X.C0T4B;
import X.C0TU1;
import X.C0TU3;
import X.C0TU5;
import X.C0TU6;
import X.C0TU7;
import X.C0TYR;
import X.C0TYX;
import X.C1339120kqJ;
import X.C1G59;
import X.C373801Qn;
import X.C540660L2f;
import X.C676810QZw;
import X.C705370Reu;
import X.C732740Shx;
import X.C751070TRm;
import X.C751080TRn;
import X.C751570TTk;
import X.C751680TTv;
import X.C751690TTw;
import X.C752790TYc;
import X.C765910TuM;
import X.C765920TuN;
import X.InterfaceC745810T7g;
import X.InterfaceC745820T7h;
import android.graphics.Bitmap;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.VideoImageExtractBean;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.template.TemplateScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.shortvideo.model.FrameItem;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData;
import com.ss.android.ugc.aweme.sticker.model.BackgroundVideo;
import com.ss.android.ugc.aweme.tools.extract.ExtractFrameConfig;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import com.ss.android.ugc.aweme.tools.extract.checker.frame.UploadMonitorInfo;
import com.ss.android.ugc.aweme.tools.extract.infini.InfiniBaseExtractor;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.wavepublish.infini.tasks.singlevideo.InfiniSingleVideoCompileTask;
import com.ss.android.ugc.aweme.wavepublish.infini.tasks.singlevideo.InfiniSingleVideoPublishSaveLocalTask;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.creative.CreationModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS955S0100000_18;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class ACallableS405S0100000_18 implements Callable {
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
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return call$23(this);
            case 24:
                return call$24(this);
            default:
                return null;
        }
    }

    public static final Object call$11(ACallableS405S0100000_18 aCallableS405S0100000_18) throws JSONException {
        ((InfiniBaseExtractor) aCallableS405S0100000_18.l0).LJIIIZ();
        return null;
    }

    public static final Object call$19(ACallableS405S0100000_18 aCallableS405S0100000_18) {
        C752790TYc c752790TYc = ((InfiniSingleVideoPublishSaveLocalTask) aCallableS405S0100000_18.l0).a;
        if (c752790TYc != null) {
            c752790TYc.destroy();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$22(ACallableS405S0100000_18 aCallableS405S0100000_18) {
        ((C0S1E) aCallableS405S0100000_18.l0).LJIJJ.destroy();
        return null;
    }

    public static final Object call$23(ACallableS405S0100000_18 aCallableS405S0100000_18) {
        C0S1H c0s1h = ((C0S1E) aCallableS405S0100000_18.l0).LJIJJ;
        if (c0s1h != null) {
            c0s1h.destroy();
            return null;
        }
        return null;
    }

    public static final Object call$24(ACallableS405S0100000_18 aCallableS405S0100000_18) {
        C0S1H c0s1h = ((C0S1E) aCallableS405S0100000_18.l0).LJIJJ;
        if (c0s1h != null) {
            c0s1h.destroy();
            return null;
        }
        return null;
    }

    public static final Object call$17(ACallableS405S0100000_18 aCallableS405S0100000_18) {
        C0S1E c0s1e = ((C0TYR) aCallableS405S0100000_18.l0).c;
        if (c0s1e == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            c0s1e = null;
        }
        c0s1e.LJIJJ.destroy();
        return Unit.INSTANCE;
    }

    public static final Object call$18(ACallableS405S0100000_18 aCallableS405S0100000_18) {
        C0TYX c0tyx = ((InfiniSingleVideoCompileTask) aCallableS405S0100000_18.l0).i;
        if (c0tyx == null) {
            Intrinsics.throwUninitializedPropertyAccessException("compiler");
            c0tyx = null;
        }
        c0tyx.destroy();
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS405S0100000_18 aCallableS405S0100000_18) {
        float[] fArr = new float[OpenOptimizeTakePhotoMaxH.OPTION_H];
        List list = (List) aCallableS405S0100000_18.l0;
        if (list != null) {
            return C765920TuN.LIZ(list, "bach_smart_soundtrack");
        }
        return fArr;
    }

    public static final Object call$20(ACallableS405S0100000_18 aCallableS405S0100000_18) {
        float[] fArr = new float[OpenOptimizeTakePhotoMaxH.OPTION_H];
        List list = (List) aCallableS405S0100000_18.l0;
        if (list != null) {
            return C765910TuM.LIZ(list, "bach_smart_soundtrack");
        }
        return fArr;
    }

    public static final Object call$21(ACallableS405S0100000_18 aCallableS405S0100000_18) {
        float[] fArr = new float[576];
        List list = (List) aCallableS405S0100000_18.l0;
        if (list != null) {
            return C765910TuM.LIZ(list, "bach_hashtag");
        }
        return fArr;
    }

    public static final Object call$3(ACallableS405S0100000_18 aCallableS405S0100000_18) {
        float[] fArr = new float[576];
        List list = (List) aCallableS405S0100000_18.l0;
        if (list != null) {
            return C765920TuN.LIZ(list, "bach_hashtag");
        }
        return fArr;
    }

    public static final Object call$1(ACallableS405S0100000_18 aCallableS405S0100000_18) {
        String coverToolsInfo;
        PublishModel publishModel;
        ICoverEditData iCoverEditData = ((TemplateScene) aCallableS405S0100000_18.l0).LLJJJIL().LIZ;
        if (iCoverEditData != null && (publishModel = iCoverEditData.getPublishModel()) != null) {
            coverToolsInfo = publishModel.getCoverToolsInfo();
        } else {
            coverToolsInfo = null;
        }
        if (StringExtKt.isNotNullOrEmpty(coverToolsInfo)) {
            NewCoverMob newCoverMobLLJJJIL = ((TemplateScene) aCallableS405S0100000_18.l0).LLJJJIL();
            Intrinsics.checkNotNull(coverToolsInfo);
            newCoverMobLLJJJIL.LIZLLL = new JSONObject(coverToolsInfo).optString("cover_tab_name");
        }
        return Unit.INSTANCE;
    }

    public static final Object call$15(ACallableS405S0100000_18 aCallableS405S0100000_18) {
        List<String> list = ((C0TU7) aCallableS405S0100000_18.l0).LJFF;
        if (list != null && !list.isEmpty()) {
            Iterator<String> it = ((C0TU7) aCallableS405S0100000_18.l0).LJFF.iterator();
            while (it.hasNext()) {
                Bitmap bitmapLIZ = C540660L2f.LIZ(it.next(), ExtractFrameConfig.LIZ);
                if (bitmapLIZ != null) {
                    String strLIZIZ = ((C0TU7) aCallableS405S0100000_18.l0).LIZIZ.LIZIZ();
                    C540660L2f.LJII(70, Bitmap.CompressFormat.JPEG, bitmapLIZ, new File(strLIZIZ));
                    ((C0TU7) aCallableS405S0100000_18.l0).LIZ.addFrameAtLastSegment(new FrameItem(strLIZIZ));
                }
            }
            return null;
        }
        return null;
    }

    public static final Object call$0(ACallableS405S0100000_18 aCallableS405S0100000_18) {
        String shootWay;
        String shootEnterFrom;
        Object creationMode;
        EditReportModel editReportModel;
        CreationModel creationModel;
        EditReportModel editReportModel2;
        EditReportModel editReportModel3;
        EditReportModel editReportModel4;
        final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_shoot");
        ShortVideoContext shortVideoContext = (ShortVideoContext) aCallableS405S0100000_18.l0;
        String shootEnterMethod = null;
        if (shortVideoContext != null && (editReportModel4 = shortVideoContext.getEditReportModel()) != null && (shootWay = editReportModel4.getShootWay()) != null) {
            if (shootWay.length() == 0) {
                shootWay = "direct_shoot";
            }
        } else {
            shootWay = null;
        }
        eventMapBuilderNewBuilder.appendParam("shoot_way", shootWay);
        eventMapBuilderNewBuilder.appendParam("tab_name", "now");
        ShortVideoContext shortVideoContext2 = (ShortVideoContext) aCallableS405S0100000_18.l0;
        if (shortVideoContext2 != null && (editReportModel3 = shortVideoContext2.getEditReportModel()) != null && (shootEnterFrom = editReportModel3.getShootEnterFrom()) != null) {
            if (shootEnterFrom.length() == 0) {
                shootEnterFrom = "";
            }
        } else {
            shootEnterFrom = null;
        }
        eventMapBuilderNewBuilder.appendParam("shoot_enter_from", shootEnterFrom);
        ShortVideoContext shortVideoContext3 = (ShortVideoContext) aCallableS405S0100000_18.l0;
        if (shortVideoContext3 != null && (editReportModel2 = shortVideoContext3.getEditReportModel()) != null) {
            shootEnterMethod = editReportModel2.getShootEnterMethod();
        }
        eventMapBuilderNewBuilder.appendParam("shoot_enter_method", shootEnterMethod);
        eventMapBuilderNewBuilder.appendParam("is_direct_shoot", ProfileManager.VERSION);
        eventMapBuilderNewBuilder.appendParam("is_redpocket", 0);
        eventMapBuilderNewBuilder.appendParam("login_status", CreativeLoginDSLKt.LJI());
        ShortVideoContext shortVideoContext4 = (ShortVideoContext) aCallableS405S0100000_18.l0;
        if (shortVideoContext4 == null || (editReportModel = shortVideoContext4.getEditReportModel()) == null || (creationModel = editReportModel.getCreationModel()) == null || (creationMode = creationModel.getCreationMode()) == null) {
            creationMode = "0";
        }
        eventMapBuilderNewBuilder.appendParam("creation_mode", creationMode);
        CreativeMonitorExperiment.LJII("enter_video_post_page", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.mob.NewMomentMob$mobEnterPostPage$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(eventMapBuilderNewBuilder.builder());
                return Unit.INSTANCE;
            }
        });
        CreativeMonitorExperiment.LJII("enter_moment_post_page", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.mob.NewMomentMob$mobEnterPostPage$1$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(eventMapBuilderNewBuilder.builder());
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static final Object call$13(ACallableS405S0100000_18 aCallableS405S0100000_18) {
        C0TU3 c0tu3 = (C0TU3) aCallableS405S0100000_18.l0;
        BackgroundVideo backgroundVideo = c0tu3.LJI;
        if (backgroundVideo != null) {
            C705370Reu photoPathGenerator = c0tu3.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(photoPathGenerator, "photoPathGenerator");
            ExtractFramesModel extractFramesModel = c0tu3.LIZ;
            Intrinsics.checkNotNullExpressionValue(extractFramesModel, "extractFramesModel");
            new C0TU1(backgroundVideo, photoPathGenerator, extractFramesModel).LIZ(Boolean.TRUE, new ALambdaS955S0100000_18(c0tu3, 26));
        }
        if (!((C0TU3) aCallableS405S0100000_18.l0).LJFF.isEmpty()) {
            C0TU3 c0tu32 = (C0TU3) aCallableS405S0100000_18.l0;
            int i = 0;
            for (Object obj : c0tu32.LJFF) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                FrameItem frameItem = (FrameItem) obj;
                Bitmap bitmapLIZ = C540660L2f.LIZ(frameItem.getPath(), ExtractFrameConfig.LIZ);
                if (bitmapLIZ != null) {
                    String strLIZJ = c0tu32.LIZIZ.LIZJ(UUID.randomUUID().toString());
                    Intrinsics.checkNotNullExpressionValue(strLIZJ, "generatePhotoPath(...)");
                    C540660L2f.LJII(70, Bitmap.CompressFormat.JPEG, bitmapLIZ, new File(strLIZJ));
                    c0tu32.LIZ.addFrameAtLastSegment(new FrameItem(strLIZJ, 1, frameItem.getIndex(), frameItem.isCropped(), null, null));
                }
                i = i2;
            }
            return null;
        }
        return null;
    }

    public static final Object call$4(ACallableS405S0100000_18 aCallableS405S0100000_18) {
        int i = C751080TRn.LIZ;
        CreationData creationData = (CreationData) aCallableS405S0100000_18.l0;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        ArrayList arrayList = new ArrayList();
        for (Object obj : packData) {
            if (C732740Shx.LJFF(creationData, (InfiniPackData) obj)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            InfiniPackData infiniPackData = (InfiniPackData) it.next();
            String outputPath = infiniPackData.getSyntheticData().getVideoUploadData().getOutputPath();
            VideoFileInfo videoFileInfoLIZ = C0T4B.LIZ(outputPath);
            if (videoFileInfoLIZ != null) {
                long duration = videoFileInfoLIZ.getDuration();
                if (duration != 0) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(new InterfaceC745810T7g() { // from class: X.0T7k
                        @Override // X.InterfaceC745810T7g
                        public final Pair LIZ(int i2, CreationData creationData2, InfiniPackData packData2) {
                            Intrinsics.checkNotNullParameter(creationData2, "creationData");
                            Intrinsics.checkNotNullParameter(packData2, "packData");
                            UploadMonitorInfo uploadMonitorInfo = UploadFrameMonitorHelper.LIZ;
                            if (uploadMonitorInfo == null) {
                                return TuplesKt.to(1, "");
                            }
                            if (!uploadMonitorInfo.getCheckAudioFrame() && uploadMonitorInfo.getVideoType() != 17) {
                                return TuplesKt.to(2, "");
                            }
                            if (!C745870T7m.LIZ(creationData2, packData2)) {
                                return TuplesKt.to(3, "failed on infini pre env audio checker with concat file not exist, output file:");
                            }
                            if (!FileUtils.LIZJ(packData2.getSecurityData().getEncodedAudioOutputFile()) && !FileUtils.LIZJ(creationData2.getSafeData().getEncodedAudioOutputFile())) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("failed on infini pre env audio checker with encodedAudioOutputFile not exist, auido file:");
                                sb.append(packData2.getSecurityData().getEncodedAudioOutputFile());
                                return TuplesKt.to(4, StringBuilderCache.release(sb));
                            }
                            return TuplesKt.to(-2, "");
                        }
                    });
                    arrayList2.add(new InterfaceC745810T7g() { // from class: X.0T7o
                        @Override // X.InterfaceC745810T7g
                        public final Pair LIZ(int i2, CreationData creationData2, InfiniPackData packData2) {
                            int iIntValue;
                            int i3;
                            Integer numValueOf;
                            int i4;
                            List<Integer> photoDurationList;
                            Intrinsics.checkNotNullParameter(creationData2, "creationData");
                            Intrinsics.checkNotNullParameter(packData2, "packData");
                            UploadMonitorInfo uploadMonitorInfo = UploadFrameMonitorHelper.LIZ;
                            if (uploadMonitorInfo != null && (photoDurationList = uploadMonitorInfo.getPhotoDurationList()) != null) {
                                Iterator<T> it2 = photoDurationList.iterator();
                                iIntValue = 0;
                                while (it2.hasNext()) {
                                    iIntValue += ((Number) it2.next()).intValue();
                                }
                            } else {
                                iIntValue = 0;
                            }
                            String encodedAudioOutputFile = packData2.getSecurityData().getEncodedAudioOutputFile();
                            if (encodedAudioOutputFile == null) {
                                encodedAudioOutputFile = "";
                            }
                            VEUtils.VEAudioFileInfo audioFileInfo = VEUtils.getAudioFileInfo(encodedAudioOutputFile);
                            if (audioFileInfo != null) {
                                i3 = audioFileInfo.duration;
                            } else {
                                String encodedAudioOutputFile2 = creationData2.getSafeData().getEncodedAudioOutputFile();
                                if (encodedAudioOutputFile2 == null) {
                                    encodedAudioOutputFile2 = "";
                                }
                                VEUtils.VEAudioFileInfo audioFileInfo2 = VEUtils.getAudioFileInfo(encodedAudioOutputFile2);
                                if (audioFileInfo2 != null) {
                                    i3 = audioFileInfo2.duration;
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("pack audio file path:");
                                sb.append(packData2.getSecurityData().getEncodedAudioOutputFile());
                                sb.append(", exist:");
                                sb.append(FileUtils.LIZJ(packData2.getSecurityData().getEncodedAudioOutputFile()));
                                sb.append(", creation audio file path:");
                                sb.append(creationData2.getSafeData().getEncodedAudioOutputFile());
                                sb.append(", exist:");
                                sb.append(FileUtils.LIZJ(creationData2.getSafeData().getEncodedAudioOutputFile()));
                                return TuplesKt.to(6, StringBuilderCache.release(sb));
                            }
                            if (i3 != 0) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("textReadVoiceExtractor audio conact duration:");
                                sb2.append(i3);
                                sb2.append(", ");
                                sb2.append(i2);
                                UploadFrameMonitorHelper.LIZJ(StringBuilderCache.release(sb2), false);
                                if (creationData2.isDynamicRecorder() && creationData2.isDynamicRecorderNeedUploadAudio()) {
                                    return TuplesKt.to(-1, "");
                                }
                                if (Math.abs((iIntValue + i3) - i2) > 1000) {
                                    if (CreationReviewerExtKt.LLIIIILZ(creationData2)) {
                                        List<InfiniPackData> packData3 = creationData2.getEditorData().getPackData();
                                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(packData3, 10));
                                        int i5 = 0;
                                        for (InfiniPackData infiniPackData2 : packData3) {
                                            C0GHI c0ghi = C0GHI.LIZIZ;
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("getReadTextAudioLength textReadVoiceExtractor mTextAudioLength:");
                                            InfoStickerModel infoStickerModel = infiniPackData2.getStickerData().getInfoStickerModel();
                                            if (infoStickerModel != null) {
                                                numValueOf = Integer.valueOf(infoStickerModel.mTextAudioLength);
                                            } else {
                                                numValueOf = null;
                                            }
                                            sb3.append(numValueOf);
                                            sb3.append(" pack:");
                                            sb3.append(infiniPackData2.getUuid());
                                            sb3.append(" infoStickerModel:");
                                            sb3.append(infiniPackData2.getStickerData().getInfoStickerModel());
                                            sb3.append('}');
                                            C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb3));
                                            InfoStickerModel infoStickerModel2 = infiniPackData2.getStickerData().getInfoStickerModel();
                                            if (infoStickerModel2 != null) {
                                                i4 = infoStickerModel2.mTextAudioLength;
                                            } else {
                                                i4 = 0;
                                            }
                                            i5 += i4;
                                            arrayList3.add(Unit.INSTANCE);
                                        }
                                        if (i5 != i3) {
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("failed on infini default audio checker with textAudioLength != concatAudioDuration, has text audio duration: ");
                                            sb4.append(i5);
                                            sb4.append(", photo duration:");
                                            sb4.append(iIntValue);
                                            sb4.append(", concat duration:");
                                            sb4.append(i3);
                                            sb4.append(", file duration:");
                                            sb4.append(i2);
                                            return TuplesKt.to(7, StringBuilderCache.release(sb4));
                                        }
                                        return TuplesKt.to(-1, "");
                                    }
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("failed on infini default audio checker, photo duration:");
                                    sb5.append(iIntValue);
                                    sb5.append(", concat duration:");
                                    sb5.append(i3);
                                    sb5.append(", file duration:");
                                    sb5.append(i2);
                                    return TuplesKt.to(7, StringBuilderCache.release(sb5));
                                }
                                return TuplesKt.to(-1, "");
                            }
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("pack audio file path:");
                            sb6.append(packData2.getSecurityData().getEncodedAudioOutputFile());
                            sb6.append(", exist:");
                            sb6.append(FileUtils.LIZJ(packData2.getSecurityData().getEncodedAudioOutputFile()));
                            sb6.append(", creation audio file path:");
                            sb6.append(creationData2.getSafeData().getEncodedAudioOutputFile());
                            sb6.append(", exist:");
                            sb6.append(FileUtils.LIZJ(creationData2.getSafeData().getEncodedAudioOutputFile()));
                            return TuplesKt.to(6, StringBuilderCache.release(sb6));
                        }
                    });
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        Pair pairLIZ = ((InterfaceC745810T7g) it2.next()).LIZ((int) duration, creationData, infiniPackData);
                        if (((Number) pairLIZ.getFirst()).intValue() != -2) {
                            return pairLIZ;
                        }
                    }
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("failed on infini upload frame checker with concatFileDuration is zero, output file path:");
            sb.append(outputPath);
            sb.append(", file exist:");
            sb.append(FileUtils.LIZJ(outputPath));
            return TuplesKt.to(5, StringBuilderCache.release(sb));
        }
        return TuplesKt.to(-1, "");
    }

    public static final Object call$5(ACallableS405S0100000_18 aCallableS405S0100000_18) {
        int i = C751070TRm.LIZ;
        VideoPublishEditModel editModel = (VideoPublishEditModel) aCallableS405S0100000_18.l0;
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        VideoFileInfo videoFileInfoLIZ = C0T4B.LIZ(editModel.mOutputFile);
        if (videoFileInfoLIZ != null) {
            long duration = videoFileInfoLIZ.getDuration();
            if (duration != 0) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new InterfaceC745820T7h() { // from class: X.0T7i
                    @Override // X.InterfaceC745820T7h
                    public final Pair LIZ(int i2, VideoPublishEditModel editModel2) {
                        Intrinsics.checkNotNullParameter(editModel2, "editModel");
                        UploadMonitorInfo uploadMonitorInfo = UploadFrameMonitorHelper.LIZ;
                        if (uploadMonitorInfo == null) {
                            return TuplesKt.to(1, "");
                        }
                        if (!uploadMonitorInfo.getCheckAudioFrame()) {
                            return TuplesKt.to(2, "");
                        }
                        if (!C745880T7n.LIZ(editModel2)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("failed ou pre env audio checker with concat file not exist, output file:");
                            sb.append(editModel2.mOutputFile);
                            return TuplesKt.to(3, StringBuilderCache.release(sb));
                        }
                        if (!FileUtils.LIZJ(editModel2.mEncodedAudioOutputFile)) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("failed on pre env audio checker with mEncodedAudioOutputFile file not exists, the file:");
                            sb2.append(editModel2.mEncodedAudioOutputFile);
                            return TuplesKt.to(4, StringBuilderCache.release(sb2));
                        }
                        return TuplesKt.to(-2, "");
                    }
                });
                arrayList.add(new InterfaceC745820T7h() { // from class: X.0T7p
                    @Override // X.InterfaceC745820T7h
                    public final Pair LIZ(int i2, VideoPublishEditModel editModel2) {
                        int iIntValue;
                        int i3;
                        List<Integer> photoDurationList;
                        Intrinsics.checkNotNullParameter(editModel2, "editModel");
                        UploadMonitorInfo uploadMonitorInfo = UploadFrameMonitorHelper.LIZ;
                        if (uploadMonitorInfo != null && (photoDurationList = uploadMonitorInfo.getPhotoDurationList()) != null) {
                            Iterator<T> it = photoDurationList.iterator();
                            iIntValue = 0;
                            while (it.hasNext()) {
                                iIntValue += ((Number) it.next()).intValue();
                            }
                        } else {
                            iIntValue = 0;
                        }
                        VEUtils.VEAudioFileInfo audioFileInfo = VEUtils.getAudioFileInfo(editModel2.mEncodedAudioOutputFile);
                        if (audioFileInfo != null && (i3 = audioFileInfo.duration) != 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("audio conact duration:");
                            sb.append(i3);
                            sb.append(", ");
                            sb.append(i2);
                            UploadFrameMonitorHelper.LIZJ(StringBuilderCache.release(sb), false);
                            if (editModel2.isDynamicRecorder() && editModel2.isDynamicRecorderNeedUploadAudio()) {
                                return TuplesKt.to(-1, "");
                            }
                            if (Math.abs((iIntValue + i3) - i2) > 1000) {
                                if (editModel2.hasReadTextAudio()) {
                                    int i4 = editModel2.infoStickerModel.mTextAudioLength;
                                    if (i4 != i3) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("failed on default video checker with textAudioLength != concatAudioDuration, has text audio duration: ");
                                        sb2.append(i4);
                                        sb2.append(", photo duration:");
                                        sb2.append(iIntValue);
                                        sb2.append(", concat duration:");
                                        sb2.append(i3);
                                        sb2.append(", file duration:");
                                        sb2.append(i2);
                                        return TuplesKt.to(7, StringBuilderCache.release(sb2));
                                    }
                                    return TuplesKt.to(-1, "");
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("failed on default audio checker with audio check is excessive, photo duration:");
                                sb3.append(iIntValue);
                                sb3.append(", concat duration:");
                                sb3.append(i3);
                                sb3.append(", file duration:");
                                sb3.append(i2);
                                return TuplesKt.to(7, StringBuilderCache.release(sb3));
                            }
                            return TuplesKt.to(-1, "");
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("failed on default audio checker with concatAudioDuration is zero, audio file path:");
                        sb4.append(editModel2.mEncodedAudioOutputFile);
                        sb4.append(", exist:");
                        sb4.append(FileUtils.LIZJ(editModel2.mEncodedAudioOutputFile));
                        return TuplesKt.to(6, StringBuilderCache.release(sb4));
                    }
                });
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Pair pairLIZ = ((InterfaceC745820T7h) it.next()).LIZ((int) duration, editModel);
                    if (((Number) pairLIZ.getFirst()).intValue() != -2) {
                        return pairLIZ;
                    }
                }
                return TuplesKt.to(-1, "");
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("output file path:");
        sb.append(editModel.mOutputFile);
        sb.append(", file exist:");
        sb.append(FileUtils.LIZJ(editModel.mOutputFile));
        return TuplesKt.to(5, StringBuilderCache.release(sb));
    }

    public static final Object call$10(ACallableS405S0100000_18 aCallableS405S0100000_18) throws JSONException {
        int[] iArr;
        int[] iArr2;
        C751690TTw c751690TTw = (C751690TTw) aCallableS405S0100000_18.l0;
        if (!C676810QZw.LIZ(c751690TTw.LJI)) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            for (EditVideoSegment editVideoSegment : c751690TTw.LJI) {
                if (FileAdapterUtils.LJIJ(editVideoSegment.getVideoPath(), true)) {
                    if (!arrayList.contains(editVideoSegment.getVideoPath())) {
                        arrayList.add(editVideoSegment.getVideoPath());
                        arrayList2.add(editVideoSegment);
                    }
                } else {
                    arrayList3.add(editVideoSegment);
                }
            }
            HashSet hashSet = new HashSet();
            Iterator it = arrayList2.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                iArr = ExtractFrameConfig.LIZ;
                if (!zHasNext) {
                    break;
                }
                Bitmap bitmapLIZ = C540660L2f.LIZ(((EditVideoSegment) it.next()).getVideoPath(), iArr);
                if (bitmapLIZ != null) {
                    String strLIZIZ = c751690TTw.LIZIZ.LIZIZ();
                    C540660L2f.LJII(70, Bitmap.CompressFormat.JPEG, bitmapLIZ, new File(strLIZIZ));
                    hashSet.add(strLIZIZ);
                }
            }
            String strRelease = c751690TTw.LIZIZ.LIZIZ;
            String str = File.separator;
            if (!strRelease.endsWith(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(str);
                strRelease = StringBuilderCache.release(sb);
            }
            Iterator it2 = arrayList3.iterator();
            int i = 0;
            while (it2.hasNext()) {
                EditVideoSegment editVideoSegment2 = (EditVideoSegment) it2.next();
                String videoPath = editVideoSegment2.getVideoPath();
                if (editVideoSegment2.getVideoCutInfo() != null) {
                    VideoCutInfo videoCutInfo = editVideoSegment2.getVideoCutInfo();
                    int iLJ = C751570TTk.LJ((int) (videoCutInfo.getEnd() - videoCutInfo.getStart()));
                    c751690TTw.LJFF = iLJ;
                    iArr2 = new int[iLJ];
                    for (int i2 = 0; i2 < c751690TTw.LJFF; i2++) {
                        iArr2[i2] = (int) (videoCutInfo.getStart() + (ExtractFrameConfig.LIZIZ * i2));
                    }
                } else {
                    int iLJ2 = C751570TTk.LJ((int) editVideoSegment2.getVideoFileInfo().getDuration());
                    c751690TTw.LJFF = iLJ2;
                    iArr2 = new int[iLJ2];
                    for (int i3 = 0; i3 < c751690TTw.LJFF; i3++) {
                        iArr2[i3] = ExtractFrameConfig.LIZIZ * i3;
                    }
                }
                int i4 = iArr[0];
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(i);
                sb2.append("extract_frame");
                int iSaveVideoFrames = VEUtils.saveVideoFrames(videoPath, iArr2, i4, -1, false, strRelease, StringBuilderCache.release(sb2), 1);
                i++;
                if (iSaveVideoFrames != 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("CutSameVideoExtractor-");
                    sb3.append("error_code:");
                    sb3.append(iSaveVideoFrames);
                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    sb3.append("path:");
                    sb3.append(editVideoSegment2.getVideoPath());
                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    sb3.append("file_exist:");
                    sb3.append(FileUtils.LIZJ(editVideoSegment2.getVideoPath()));
                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    sb3.append("video_cnt:");
                    sb3.append(arrayList3.size());
                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    sb3.append("pic_cnt:");
                    sb3.append(arrayList2.size());
                    c751690TTw.LJ(iSaveVideoFrames, StringBuilderCache.release(sb3));
                } else {
                    c751690TTw.LJ(iSaveVideoFrames, "");
                }
            }
            File[] fileArrListFiles = new File(strRelease).listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                for (File file : fileArrListFiles) {
                    hashSet.add(file.getAbsolutePath());
                }
            }
            ArrayList<FrameItem> arrayList4 = new ArrayList<>();
            Iterator it3 = hashSet.iterator();
            while (it3.hasNext()) {
                arrayList4.add(new FrameItem((String) it3.next()));
            }
            c751690TTw.LIZ.clearAllFrames();
            c751690TTw.LIZ.addFrameSegment(arrayList4);
            return null;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x01d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$12(Y.ACallableS405S0100000_18 r21) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS405S0100000_18.call$12(Y.ACallableS405S0100000_18):java.lang.Object");
    }

    public static final Object call$16(ACallableS405S0100000_18 aCallableS405S0100000_18) {
        boolean z;
        VEUtils.Resolution resolution;
        Bitmap bitmapLIZ;
        List<String> list = ((C0TU6) aCallableS405S0100000_18.l0).LJFF;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        Object obj = null;
        if (!z) {
            for (String str : ((C0TU6) aCallableS405S0100000_18.l0).LJFF) {
                boolean zEndsWith$default = StringsKt__StringsJVMKt.endsWith$default(str, ".rgba", false, 2, obj);
                int[] iArr = ExtractFrameConfig.LIZ;
                if (zEndsWith$default) {
                    StringBuilder sb = StringBuilderCache.get();
                    String strSubstring = str.substring(0, StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, ".", 0, false, 6, (Object) null));
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    sb.append(strSubstring);
                    sb.append(".png");
                    String strRelease = StringBuilderCache.release(sb);
                    if (((C0TU6) aCallableS405S0100000_18.l0).LJI == 1) {
                        resolution = VEUtils.Resolution.RES_1080P;
                    } else {
                        resolution = VEUtils.Resolution.RES_720P;
                    }
                    VEUtils.ConvertRGBAToIMG(str, strRelease, resolution, VEUtils.ImgType.Img_jpeg);
                    if (FileUtils.LIZJ(strRelease) && (bitmapLIZ = C540660L2f.LIZ(strRelease, iArr)) != null) {
                        String strLIZIZ = ((C0TU6) aCallableS405S0100000_18.l0).LIZIZ.LIZIZ();
                        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "generatePhotoPath(...)");
                        C540660L2f.LJII(70, Bitmap.CompressFormat.JPEG, bitmapLIZ, new File(strLIZIZ));
                        ((C0TU6) aCallableS405S0100000_18.l0).LIZ.addFrameAtLastSegment(new FrameItem(strLIZIZ, 1, -1, false, null, null));
                        FileUtils.LJIJI(strRelease);
                        FileUtils.LJIJI(str);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("extract success,save file in:");
                        sb2.append(strLIZIZ);
                        StringBuilderCache.release(sb2);
                    }
                } else {
                    Bitmap bitmapLIZ2 = C540660L2f.LIZ(str, iArr);
                    if (bitmapLIZ2 != null) {
                        String strLIZIZ2 = ((C0TU6) aCallableS405S0100000_18.l0).LIZIZ.LIZIZ();
                        Intrinsics.checkNotNullExpressionValue(strLIZIZ2, "generatePhotoPath(...)");
                        C540660L2f.LJII(70, Bitmap.CompressFormat.JPEG, bitmapLIZ2, new File(strLIZIZ2));
                        ((C0TU6) aCallableS405S0100000_18.l0).LIZ.addFrameAtLastSegment(new FrameItem(strLIZIZ2, 1, -1, false, null, null));
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("extract success,save file in:");
                        sb3.append(strLIZIZ2);
                        StringBuilderCache.release(sb3);
                    }
                }
                obj = null;
            }
        }
        return obj;
    }

    public static final Object call$8(ACallableS405S0100000_18 aCallableS405S0100000_18) throws JSONException {
        int[] iArr;
        C0TU5 c0tu5 = (C0TU5) aCallableS405S0100000_18.l0;
        EditPreviewInfo editPreviewInfo = c0tu5.LJI;
        if (editPreviewInfo != null && !editPreviewInfo.getVideoList().isEmpty()) {
            Iterator<EditVideoSegment> it = c0tu5.LJI.getVideoList().iterator();
            int i = 0;
            int i2 = 0;
            while (it.hasNext()) {
                if (FileAdapterUtils.LJIJ(it.next().getVideoPath(), true)) {
                    i2++;
                } else {
                    i++;
                }
            }
            String strRelease = c0tu5.LIZIZ.LIZIZ;
            String str = File.separator;
            if (!strRelease.endsWith(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(str);
                strRelease = StringBuilderCache.release(sb);
            }
            int i3 = 0;
            for (EditVideoSegment editVideoSegment : c0tu5.LJI.getVideoList()) {
                String videoPath = editVideoSegment.getVideoPath();
                if (editVideoSegment.getVideoCutInfo() != null) {
                    VideoCutInfo videoCutInfo = editVideoSegment.getVideoCutInfo();
                    int iLJ = C751570TTk.LJ((int) (videoCutInfo.getEnd() - videoCutInfo.getStart()));
                    c0tu5.LJFF = iLJ;
                    iArr = new int[iLJ];
                    for (int i4 = 0; i4 < c0tu5.LJFF; i4++) {
                        iArr[i4] = (int) (videoCutInfo.getStart() + (ExtractFrameConfig.LIZIZ * i4));
                    }
                } else {
                    int iLJ2 = C751570TTk.LJ((int) editVideoSegment.getVideoFileInfo().getDuration());
                    c0tu5.LJFF = iLJ2;
                    iArr = new int[iLJ2];
                    for (int i5 = 0; i5 < c0tu5.LJFF; i5++) {
                        iArr[i5] = ExtractFrameConfig.LIZIZ * i5;
                    }
                }
                int i6 = ExtractFrameConfig.LIZ[0];
                StringBuilder sb2 = StringBuilderCache.get();
                int i7 = i3 + 1;
                sb2.append(i3);
                sb2.append("extract_frame");
                int iSaveVideoFrames = VEUtils.saveVideoFrames(videoPath, iArr, i6, -1, false, strRelease, StringBuilderCache.release(sb2), 1);
                if (iSaveVideoFrames != 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("UploadVideoExtractor-");
                    sb3.append("error_code:");
                    sb3.append(iSaveVideoFrames);
                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    sb3.append("path:");
                    sb3.append(editVideoSegment.getVideoPath());
                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    sb3.append("file_exist:");
                    sb3.append(FileUtils.LIZJ(editVideoSegment.getVideoPath()));
                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    sb3.append("video_cnt:");
                    sb3.append(i);
                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    sb3.append("pic_cnt:");
                    sb3.append(i2);
                    String strRelease2 = StringBuilderCache.release(sb3);
                    C1G59.LIZLLL(C1339120kqJ.LIZIZ, "saveVideoFrames", strRelease2);
                    c0tu5.LJ(iSaveVideoFrames, strRelease2);
                } else {
                    c0tu5.LJ(iSaveVideoFrames, "");
                }
                i3 = i7;
            }
            File[] fileArrListFiles = new File(strRelease).listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                for (File file : fileArrListFiles) {
                    c0tu5.LIZ.addFrameAtLastSegment(new FrameItem(file.getAbsolutePath()));
                }
                return null;
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r23v3 */
    public static final Object call$14(ACallableS405S0100000_18 aCallableS405S0100000_18) throws JSONException {
        int i;
        int[] iArr;
        ?? r23;
        int[] intArray;
        if (!C676810QZw.LIZ(((C751680TTv) aCallableS405S0100000_18.l0).LJFF)) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            List<VideoImageExtractBean> list = ((C751680TTv) aCallableS405S0100000_18.l0).LJFF;
            Intrinsics.checkNotNull(list);
            Iterator<VideoImageExtractBean> it = list.iterator();
            while (true) {
                i = 1;
                if (!it.hasNext()) {
                    break;
                }
                VideoImageExtractBean next = it.next();
                C751680TTv c751680TTv = (C751680TTv) aCallableS405S0100000_18.l0;
                String sourcePath = next.getSourcePath();
                c751680TTv.getClass();
                if (FileAdapterUtils.LJIJ(sourcePath, true)) {
                    arrayList.add(next);
                } else {
                    arrayList2.add(next);
                }
            }
            HashSet hashSet = new HashSet();
            Iterator it2 = arrayList.iterator();
            while (true) {
                boolean zHasNext = it2.hasNext();
                iArr = ExtractFrameConfig.LIZ;
                if (!zHasNext) {
                    break;
                }
                Bitmap bitmapLIZ = C540660L2f.LIZ(((VideoImageExtractBean) it2.next()).getSourcePath(), iArr);
                if (bitmapLIZ != null) {
                    String strLIZIZ = ((C751680TTv) aCallableS405S0100000_18.l0).LIZIZ.LIZIZ();
                    Intrinsics.checkNotNullExpressionValue(strLIZIZ, "generatePhotoPath(...)");
                    C540660L2f.LJII(70, Bitmap.CompressFormat.JPEG, bitmapLIZ, new File(strLIZIZ));
                    hashSet.add(strLIZIZ);
                }
            }
            String strRelease = ((C751680TTv) aCallableS405S0100000_18.l0).LIZIZ.LIZIZ;
            Intrinsics.checkNotNull(strRelease);
            String separator = File.separator;
            Intrinsics.checkNotNullExpressionValue(separator, "separator");
            int i2 = 0;
            if (!StringsKt__StringsJVMKt.endsWith$default(strRelease, separator, false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(separator);
                strRelease = StringBuilderCache.release(sb);
            }
            Iterator it3 = arrayList2.iterator();
            int i3 = 0;
            while (it3.hasNext()) {
                int i4 = i3 + 1;
                VideoImageExtractBean videoImageExtractBean = (VideoImageExtractBean) it3.next();
                String sourcePath2 = videoImageExtractBean.getSourcePath();
                ((C751680TTv) aCallableS405S0100000_18.l0).getClass();
                if (videoImageExtractBean.getCutDuration() != 0) {
                    if (videoImageExtractBean.getCutDuration() < 500) {
                        intArray = new int[i];
                        intArray[i2] = (int) videoImageExtractBean.getStartPosition();
                        r23 = 0;
                    } else {
                        int cutDuration = ((int) videoImageExtractBean.getCutDuration()) / ExtractFrameConfig.LIZIZ;
                        if (C373801Qn.LIZ() > 0) {
                            cutDuration = (((int) videoImageExtractBean.getCutDuration()) / ExtractFrameConfig.LIZIZ) + 1;
                        }
                        intArray = new int[cutDuration];
                        for (int i5 = 0; i5 < cutDuration; i5++) {
                            intArray[i5] = (int) ((ExtractFrameConfig.LIZIZ * i5) + videoImageExtractBean.getStartPosition());
                        }
                        r23 = 0;
                    }
                } else {
                    r23 = 0;
                    intArray = ArraysKt___ArraysKt.toIntArray(new Integer[i2]);
                }
                int i6 = iArr[r23];
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(i3);
                sb2.append("extract_frame");
                int iSaveVideoFrames = VEUtils.saveVideoFrames(sourcePath2, intArray, i6, -1, r23, strRelease, StringBuilderCache.release(sb2), 1);
                if (iSaveVideoFrames != 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("NewMvMediaExtractor-");
                    sb3.append("error_code:");
                    sb3.append(iSaveVideoFrames);
                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    sb3.append("extractorType:");
                    sb3.append(((C751680TTv) aCallableS405S0100000_18.l0).LIZ());
                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    sb3.append("path:");
                    sb3.append(videoImageExtractBean.getSourcePath());
                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    sb3.append("file exist:");
                    sb3.append(FileUtils.LIZJ(videoImageExtractBean.getSourcePath()));
                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    sb3.append("video_cnt:");
                    sb3.append(arrayList2.size());
                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    sb3.append("pic_cnt:");
                    sb3.append(arrayList.size());
                    String strRelease2 = StringBuilderCache.release(sb3);
                    Intrinsics.checkNotNullExpressionValue(strRelease2, "toString(...)");
                    C1G59.LIZLLL(C1339120kqJ.LIZIZ, "saveVideoFrames", strRelease2);
                    ((C751680TTv) aCallableS405S0100000_18.l0).LJ(iSaveVideoFrames, strRelease2);
                } else {
                    ((C751680TTv) aCallableS405S0100000_18.l0).LJ(iSaveVideoFrames, "");
                }
                i2 = 0;
                i3 = i4;
                i = 1;
            }
            File[] fileArrListFiles = new File(strRelease).listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                Iterator it4 = ArrayIteratorKt.iterator(fileArrListFiles);
                while (it4.hasNext()) {
                    hashSet.add(((File) it4.next()).getAbsolutePath());
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it5 = hashSet.iterator();
            Intrinsics.checkNotNullExpressionValue(it5, "iterator(...)");
            while (it5.hasNext()) {
                Object next2 = it5.next();
                Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                arrayList3.add(next2);
            }
            ((C751680TTv) aCallableS405S0100000_18.l0).LIZ.clearAllFrames();
            ExtractFramesModel extractFramesModel = ((C751680TTv) aCallableS405S0100000_18.l0).LIZ;
            ArrayList<FrameItem> arrayList4 = new ArrayList<>(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it6 = arrayList3.iterator();
            while (it6.hasNext()) {
                arrayList4.add(new FrameItem((String) it6.next(), 1, -1, false, null, null));
            }
            extractFramesModel.addFrameSegment(arrayList4);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$6(Y.ACallableS405S0100000_18 r14) {
        /*
            Method dump skipped, instructions count: 935
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS405S0100000_18.call$6(Y.ACallableS405S0100000_18):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x02d5 A[EDGE_INSN: B:162:0x02d5->B:104:0x02d5 BREAK  A[LOOP:5: B:95:0x02a9->B:164:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f5 A[EDGE_INSN: B:154:0x00f5->B:36:0x00f5 BREAK  A[LOOP:1: B:29:0x00cb->B:156:?, LOOP_LABEL: LOOP:1: B:29:0x00cb->B:156:?]] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$7(Y.ACallableS405S0100000_18 r13) {
        /*
            Method dump skipped, instructions count: 978
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS405S0100000_18.call$7(Y.ACallableS405S0100000_18):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x027f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$9(Y.ACallableS405S0100000_18 r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1518
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS405S0100000_18.call$9(Y.ACallableS405S0100000_18):java.lang.Object");
    }

    public ACallableS405S0100000_18(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
