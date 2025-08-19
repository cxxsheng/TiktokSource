package X;

import O.O;
import Y.AFunctionS450S0100000_17;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.groot.GrootStickerModel;
import com.ss.android.ugc.aweme.setting.EditCoverSetting;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.mvtemplate.cover.MvChooseCoverBitmapCreator;
import com.ss.android.ugc.gamora.editor.NextStepType;
import com.ss.android.ugc.gamora.recorder.status.CompiledStickerUtils;
import io.reactivex.functions.Function;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.EventBus;

/* renamed from: X.0S7b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C720280S7b {
    public static void LIZIZ(String str, String str2) {
        if (str != null) {
            Context applicationContext = C2268221DjV.LIZIZ().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            if (!C0LAF.LIZLLL(applicationContext, str)) {
                C0GHI c0ghi = C0GHI.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append('_');
                sb.append(str);
                C1G59.LJII(c0ghi, "cover_path_error", StringBuilderCache.release(sb));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.0T2s] */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v9, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.String] */
    public static void LIZ(NextStepType nextStepType, final VideoPublishEditModel editModel, final C0S1H c0s1h, final C0S13 callback) {
        final List listLIZ;
        float videoCoverStartTimeInternal;
        boolean z;
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (c0s1h != null) {
            listLIZ = CompiledStickerUtils.LIZ(editModel.infoStickerModel, c0s1h);
        } else {
            listLIZ = null;
        }
        final AFunctionS450S0100000_17 aFunctionS450S0100000_17 = new AFunctionS450S0100000_17(editModel, 8);
        InterfaceC720290S7c interfaceC720290S7c = new InterfaceC720290S7c() { // from class: X.0S12
            /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
            @Override // X.InterfaceC720290S7c
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onError(int r7, java.lang.String r8) {
                /*
                    r6 = this;
                    java.util.List<java.lang.String> r4 = r1
                    X.0S1H r3 = r2
                    X.0S13 r2 = r3
                    X.0wDM r5 = X.C1776250wDM.LIZIZ
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    r1.append(r7)
                    java.lang.String r0 = ": "
                    r1.append(r0)
                    r1.append(r8)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    X.C1G59.LIZJ(r5, r0)
                    r0 = -700(0xfffffffffffffd44, float:NaN)
                    if (r7 == r0) goto L63
                    r0 = -600(0xfffffffffffffda8, float:NaN)
                    if (r7 == r0) goto L60
                    r0 = -500(0xfffffffffffffe0c, float:NaN)
                    if (r7 == r0) goto L5d
                    r0 = -400(0xfffffffffffffe70, float:NaN)
                    if (r7 == r0) goto L5a
                    r0 = -300(0xfffffffffffffed4, float:NaN)
                    if (r7 == r0) goto L57
                    r0 = -200(0xffffffffffffff38, float:NaN)
                    if (r7 == r0) goto L54
                    r0 = -100
                    if (r7 != r0) goto L5a
                    java.lang.String r0 = "300001"
                L3c:
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
                    com.ss.android.ugc.gamora.editor.EditPageNextStepWatchman.LIZ(r0, r8)
                    if (r3 == 0) goto L50
                    kotlin.jvm.internal.ALambdaS901S0100000_17 r1 = new kotlin.jvm.internal.ALambdaS901S0100000_17
                    r0 = 788(0x314, float:1.104E-42)
                    r1.<init>(r4, r0)
                    java.lang.String r0 = "EditRootScene#generateVideoCoverTask"
                    X.C715310Ruw.LIZLLL(r0, r3, r1)
                L50:
                    r2.onFailed()
                    return
                L54:
                    java.lang.String r0 = "300002"
                    goto L3c
                L57:
                    java.lang.String r0 = "300010"
                    goto L3c
                L5a:
                    java.lang.String r0 = "300080"
                    goto L3c
                L5d:
                    java.lang.String r0 = "300040"
                    goto L3c
                L60:
                    java.lang.String r0 = "300050"
                    goto L3c
                L63:
                    java.lang.String r0 = "300060"
                    goto L3c
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0S12.onError(int, java.lang.String):void");
            }
        };
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str = "";
        objectRef.element = "";
        int videoCoverStartTimeInMilliseconds = (int) editModel.getVideoCoverStartTimeInMilliseconds();
        final List list = listLIZ;
        C1AQB c1aqb = new C1AQB() { // from class: X.0S14
            @Override // X.C1AQB
            public final void onFinish() {
                List<String> list2 = list;
                C0S1H c0s1h2 = c0s1h;
                if (c0s1h2 != null) {
                    C715310Ruw.LIZLLL("EditRootScene#generateVideoCoverTask", c0s1h2, new ALambdaS901S0100000_17(list2, (List<String>) 788));
                }
                EventBus.getDefault().post(new C318930CVk(objectRef.element));
                if (VideoPublishEditModelExt.LJIL(editModel) && editModel.notUseCanvasSize()) {
                    editModel.getSlideImageTemplateModel().setPreviewPath(objectRef.element);
                    C757550Tgs.LIZ();
                }
                callback.onSuccess();
            }
        };
        if (editModel.isMvThemeVideoType()) {
            if (TextUtils.isEmpty(editModel.mvCreateVideoData.videoCoverImgPath)) {
                editModel.mvCreateVideoData.videoCoverImgPath = C2268221DjV.LIZ().LJLJL().LIZJ().LIZJ(editModel.getEditContextModel().getCreationId());
            }
            ?? r1 = editModel.mvCreateVideoData.videoCoverImgPath;
            objectRef.element = r1;
            LIZIZ(r1, "isMvThemeVideoType");
        } else if (editModel.isMultiVideoEditWithPhoto()) {
            if (TextUtils.isEmpty(editModel.multiEditVideoRecordData.coverImagePath)) {
                MultiEditVideoStatusRecordData multiEditVideoStatusRecordData = editModel.multiEditVideoRecordData;
                String str2 = C0S7X.LIZ;
                editModel.getEditContextModel().getCreationId();
                multiEditVideoStatusRecordData.coverImagePath = C0S7X.LIZLLL();
            }
            List<MultiEditVideoSegmentRecordData> segmentDataList = editModel.multiEditVideoRecordData.curMultiEditVideoRecordData.segmentDataList;
            Intrinsics.checkNotNullExpressionValue(segmentDataList, "segmentDataList");
            ArrayList arrayList = new ArrayList();
            for (Object obj : segmentDataList) {
                if (((MultiEditVideoSegmentRecordData) obj).enable) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            int i = 0;
            while (it.hasNext()) {
                MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData = (MultiEditVideoSegmentRecordData) it.next();
                i += (int) (multiEditVideoSegmentRecordData.endTime - multiEditVideoSegmentRecordData.startTime);
            }
            if (editModel.getVideoCoverStartTimeInternal() * 1000 > i) {
                videoCoverStartTimeInternal = 0.0f;
            } else {
                videoCoverStartTimeInternal = editModel.getVideoCoverStartTimeInternal();
            }
            editModel.setVideoCoverStartTimeInternal(videoCoverStartTimeInternal);
            ?? r12 = editModel.multiEditVideoRecordData.coverImagePath;
            objectRef.element = r12;
            LIZIZ(r12, "isMultiVideoEditWithPhoto");
            videoCoverStartTimeInMilliseconds = (int) editModel.getVideoCoverStartTimeInMilliseconds();
        } else if (editModel.isVideoImageMixFastImport()) {
            if (TextUtils.isEmpty(editModel.getVideoImageMixFastImportData().getCoverPath())) {
                editModel.getVideoImageMixFastImportData().setCoverPath(C2268221DjV.LIZ().LJLJL().LIZJ().LIZJ(editModel.getEditContextModel().getCreationId()));
            }
            ?? coverPath = editModel.getVideoImageMixFastImportData().getCoverPath();
            objectRef.element = coverPath;
            LIZIZ(coverPath, "isVideoImageMixFastImport");
        } else if (!editModel.notUseCanvasSize()) {
            editModel.generateVideoCoverPath(editModel.getEditContextModel().getCreationId());
            ?? coverImagePath = editModel.getPublishModel().getCoverImagePath();
            objectRef.element = coverImagePath;
            ?? r13 = new Function() { // from class: X.0T2s
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj2) {
                    Bitmap bitmap = (Bitmap) obj2;
                    Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                    Bitmap bitmapApply = aFunctionS450S0100000_17.apply(bitmap);
                    try {
                        if (VideoPublishEditModelExt.LJIL(editModel)) {
                            editModel.getEditContextModel().getCreationId();
                            File file = new File(C0R9P.LIZ());
                            if (!file.getParentFile().exists()) {
                                file.getParentFile().mkdir();
                            }
                            C540660L2f.LJII(60, Bitmap.CompressFormat.PNG, bitmap, file);
                            editModel.getSlideImageTemplateModel().setPreviewPath(file.getAbsolutePath());
                            C757550Tgs.LIZ();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.cov.EditCoverCreator$Companion$extractCoverAsync$1", "app1", "java/lang/Exception", ProfileManager.VERSION);
                        C0S5E.LIZJ.LJ(O.C("preview error : ", e.getMessage()));
                    }
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapApply, EditCoverSetting.getConfig().getWidth(), EditCoverSetting.getConfig().getHeight(), true);
                }
            };
            LIZIZ(coverImagePath, "notUseCanvasSize");
            aFunctionS450S0100000_17 = r13;
        } else {
            editModel.generateVideoCoverPath(editModel.getEditContextModel().getCreationId());
            ?? coverImagePath2 = editModel.getPublishModel().getCoverImagePath();
            objectRef.element = coverImagePath2;
            LIZIZ(coverImagePath2, "else path");
            aFunctionS450S0100000_17 = new AFunctionS450S0100000_17(editModel, 7);
        }
        if (!TextUtils.isEmpty((CharSequence) objectRef.element)) {
            GrootStickerModel grootStickerModel = editModel.grootStickerModel;
            String str3 = (String) objectRef.element;
            if (str3 != null) {
                str = str3;
            }
            grootStickerModel.setCurCoverPath(str);
            String str4 = (String) objectRef.element;
            NextStepType nextStepType2 = NextStepType.NORMAL_PUBLISH;
            editModel.isCanvasPhoto();
            editModel.isMvThemeVideoType();
            if (nextStepType == NextStepType.IM_CAMERA_SEND_MEDIA_WITHOUT_PUBLISH) {
                z = true;
            } else {
                z = false;
            }
            new MvChooseCoverBitmapCreator(c0s1h, str4, videoCoverStartTimeInMilliseconds, aFunctionS450S0100000_17, interfaceC720290S7c, c1aqb, z, false);
        }
    }
}
