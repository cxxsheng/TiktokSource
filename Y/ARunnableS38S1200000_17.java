package Y;

import X.C0S7X;
import X.C0SE6;
import X.C0SEB;
import X.C0SVZ;
import X.C1FEY;
import X.C676810QZw;
import X.C726880SWl;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.teen.edit.sticker.infosticker.StickerPinLoadingDialog;
import com.ss.android.ugc.aweme.teen.edit.sticker.utils.PinHelper;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes10.dex */
public class ARunnableS38S1200000_17 implements Runnable {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS38S1200000_17 aRunnableS38S1200000_17) {
        StickerPinLoadingDialog stickerPinLoadingDialog;
        C726880SWl c726880SWl = (C726880SWl) aRunnableS38S1200000_17.l1;
        C0SVZ c0svz = (C0SVZ) aRunnableS38S1200000_17.l2;
        String str = aRunnableS38S1200000_17.s0;
        PinHelper pinHelper = c726880SWl.LIZ.L;
        StickerPinLoadingDialog stickerPinLoadingDialog2 = pinHelper.LJIIIZ;
        if (stickerPinLoadingDialog2 != null && stickerPinLoadingDialog2.isShowing() && (stickerPinLoadingDialog = pinHelper.LJIIIZ) != null) {
            stickerPinLoadingDialog.dismiss();
        }
        if (c0svz != null && !TextUtils.isEmpty(str)) {
            c0svz.c.setPin(true);
        }
        C0SE6 c0se6 = c726880SWl.LIZ.b.i;
        if (c0svz != null) {
            if (((ArrayList) c0se6.LIZ).contains(c0svz)) {
                C0SEB.LIZ("infosep#restoreTimeOnTouchEnd", c0se6.LJ, new AObjectS308S0100000_17(c0svz, 44));
                return;
            }
            return;
        }
        c0se6.getClass();
    }

    public static final void run$1(ARunnableS38S1200000_17 aRunnableS38S1200000_17) throws Throwable {
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aRunnableS38S1200000_17.l1;
        Runnable runnable = (Runnable) aRunnableS38S1200000_17.l2;
        final String srcDir = aRunnableS38S1200000_17.s0;
        final String dstDir = C1FEY.LIZIZ;
        FileUtils.LJIIZILJ(new File(dstDir));
        if (videoPublishEditModel.isMultiVideoEdit()) {
            if (videoPublishEditModel.getEditImportModel().getFromCut()) {
                runnable.run();
                return;
            }
            final AObjectS308S0100000_17 aObjectS308S0100000_17 = new AObjectS308S0100000_17(runnable, 56);
            String str = C0S7X.LIZ;
            Intrinsics.checkNotNullParameter(srcDir, "srcDir");
            Intrinsics.checkNotNullParameter(dstDir, "dstDir");
            final MultiEditVideoStatusRecordData multiEditVideoStatusRecordData = videoPublishEditModel.multiEditVideoRecordData;
            if (multiEditVideoStatusRecordData == null) {
                return;
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "success";
            if (C676810QZw.LIZ(multiEditVideoStatusRecordData.curMultiEditVideoRecordData.segmentDataList)) {
                DraftMonitorLog.LIZIZ("[copyDirMultiRecordData]: segmentDataList is empty");
                return;
            } else {
                Task.call(new ACallableS2S2100000_9(objectRef, srcDir, dstDir, 1), AVServiceImpl.LIZIZ().draftService().LJI()).continueWith(new Continuation() { // from class: X.0RyK
                    public final /* synthetic */ boolean d = false;

                    @Override // bolts.Continuation
                    public final Object then(Task<Unit> task) {
                        List<MultiEditVideoSegmentRecordData> segmentDataList = multiEditVideoStatusRecordData.curMultiEditVideoRecordData.segmentDataList;
                        Intrinsics.checkNotNullExpressionValue(segmentDataList, "segmentDataList");
                        boolean z = this.d;
                        String str2 = srcDir;
                        String str3 = dstDir;
                        for (MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData : segmentDataList) {
                            if (multiEditVideoSegmentRecordData != null) {
                                if (z) {
                                    if (!TextUtils.isEmpty(multiEditVideoSegmentRecordData.audioPath)) {
                                        String audioPath = multiEditVideoSegmentRecordData.audioPath;
                                        Intrinsics.checkNotNullExpressionValue(audioPath, "audioPath");
                                        multiEditVideoSegmentRecordData.draftAudioPath = StringsKt__StringsJVMKt.replace$default(audioPath, str2, str3, false, 4, (Object) null);
                                    }
                                    if (!TextUtils.isEmpty(multiEditVideoSegmentRecordData.videoPath)) {
                                        String videoPath = multiEditVideoSegmentRecordData.videoPath;
                                        Intrinsics.checkNotNullExpressionValue(videoPath, "videoPath");
                                        multiEditVideoSegmentRecordData.draftVideoPath = StringsKt__StringsJVMKt.replace$default(videoPath, str2, str3, false, 4, (Object) null);
                                    }
                                } else {
                                    if (!TextUtils.isEmpty(multiEditVideoSegmentRecordData.draftAudioPath)) {
                                        String draftAudioPath = multiEditVideoSegmentRecordData.draftAudioPath;
                                        Intrinsics.checkNotNullExpressionValue(draftAudioPath, "draftAudioPath");
                                        multiEditVideoSegmentRecordData.audioPath = StringsKt__StringsJVMKt.replace$default(draftAudioPath, str2, str3, false, 4, (Object) null);
                                    }
                                    if (!TextUtils.isEmpty(multiEditVideoSegmentRecordData.draftVideoPath)) {
                                        String draftVideoPath = multiEditVideoSegmentRecordData.draftVideoPath;
                                        Intrinsics.checkNotNullExpressionValue(draftVideoPath, "draftVideoPath");
                                        multiEditVideoSegmentRecordData.videoPath = StringsKt__StringsJVMKt.replace$default(draftVideoPath, str2, str3, false, 4, (Object) null);
                                    }
                                }
                            }
                        }
                        MultiEditVideoRecordData multiEditVideoRecordData = multiEditVideoStatusRecordData.restoreMultiEditVideoRecordData;
                        if (multiEditVideoRecordData != null) {
                            List<MultiEditVideoSegmentRecordData> segmentDataList2 = multiEditVideoRecordData.segmentDataList;
                            Intrinsics.checkNotNullExpressionValue(segmentDataList2, "segmentDataList");
                            boolean z2 = this.d;
                            String str4 = srcDir;
                            String str5 = dstDir;
                            for (MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData2 : segmentDataList2) {
                                if (multiEditVideoSegmentRecordData2 != null) {
                                    if (z2) {
                                        if (!TextUtils.isEmpty(multiEditVideoSegmentRecordData2.audioPath)) {
                                            String audioPath2 = multiEditVideoSegmentRecordData2.audioPath;
                                            Intrinsics.checkNotNullExpressionValue(audioPath2, "audioPath");
                                            multiEditVideoSegmentRecordData2.draftAudioPath = StringsKt__StringsJVMKt.replace$default(audioPath2, str4, str5, false, 4, (Object) null);
                                        }
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("[copyDirMultiRecordData]: restoreMultiEditVideoRecordData videoPath = ");
                                        sb.append(multiEditVideoSegmentRecordData2.videoPath);
                                        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                                        if (!TextUtils.isEmpty(multiEditVideoSegmentRecordData2.videoPath)) {
                                            String videoPath2 = multiEditVideoSegmentRecordData2.videoPath;
                                            Intrinsics.checkNotNullExpressionValue(videoPath2, "videoPath");
                                            multiEditVideoSegmentRecordData2.draftVideoPath = StringsKt__StringsJVMKt.replace$default(videoPath2, str4, str5, false, 4, (Object) null);
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("[copyDirMultiRecordData]: restoreMultiEditVideoRecordData draftVideoPath = ");
                                            sb2.append(multiEditVideoSegmentRecordData2.draftVideoPath);
                                            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
                                        }
                                    } else {
                                        if (!TextUtils.isEmpty(multiEditVideoSegmentRecordData2.draftAudioPath)) {
                                            String draftAudioPath2 = multiEditVideoSegmentRecordData2.draftAudioPath;
                                            Intrinsics.checkNotNullExpressionValue(draftAudioPath2, "draftAudioPath");
                                            multiEditVideoSegmentRecordData2.audioPath = StringsKt__StringsJVMKt.replace$default(draftAudioPath2, str4, str5, false, 4, (Object) null);
                                        }
                                        if (!TextUtils.isEmpty(multiEditVideoSegmentRecordData2.draftVideoPath)) {
                                            String draftVideoPath2 = multiEditVideoSegmentRecordData2.draftVideoPath;
                                            Intrinsics.checkNotNullExpressionValue(draftVideoPath2, "draftVideoPath");
                                            multiEditVideoSegmentRecordData2.videoPath = StringsKt__StringsJVMKt.replace$default(draftVideoPath2, str4, str5, false, 4, (Object) null);
                                        }
                                    }
                                }
                            }
                        }
                        aObjectS308S0100000_17.invoke(objectRef.element);
                        return null;
                    }
                }).continueWith(new Continuation() { // from class: X.02hc
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        if (task.isFaulted()) {
                            Exception error = task.getError();
                            Intrinsics.checkNotNullExpressionValue(error, "getError(...)");
                            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                            EnsureManager.ensureNotReachHere(error, "copyDirMultiRecordData Faulted");
                        }
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
        }
        FileUtils.LJ(srcDir, dstDir);
        runnable.run();
    }

    public ARunnableS38S1200000_17(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
    }
}
