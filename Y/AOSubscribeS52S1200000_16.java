package Y;

import X.C0R95;
import X.C0S71;
import X.C0S7X;
import X.C1339120kqJ;
import X.C1764500vuP;
import X.C1G59;
import X.C695070R8c;
import X.C695110R8g;
import X.C701330RWe;
import android.app.Activity;
import com.bytedance.common.utility.Lists;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.common.base.Optional;
import com.ss.android.ugc.asve.wrap.model.IRecordData;
import com.ss.android.ugc.asve.wrap.model.InfiniRecordData;
import com.ss.android.ugc.asve.wrap.model.VERecordDataWrap;
import com.ss.android.ugc.aweme.ecommerce.im.router.ECommerceIMRecordEditNextAction;
import com.ss.android.ugc.aweme.ecommerce.router.ECommerceRecordEditNextAction;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.helper.MultiEditMobEventHelper;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.record.ASRecorderWorkspaceProvider;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.shortvideo.util.RecordDataChecker;
import com.ss.android.ugc.aweme.story.next.QuickShootRecordNextAction;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.VERecordData;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.IOException;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public class AOSubscribeS52S1200000_16 implements ObservableOnSubscribe {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Optional<MultiEditVideoStatusRecordData>> observableEmitter) throws IOException {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
            case 3:
                subscribe$3(this, observableEmitter);
                break;
            case 4:
                subscribe$4(this, observableEmitter);
                break;
            case 5:
                subscribe$5(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$3(AOSubscribeS52S1200000_16 aOSubscribeS52S1200000_16, ObservableEmitter observableEmitter) {
        C695070R8c c695070R8c = (C695070R8c) aOSubscribeS52S1200000_16.l1;
        ShortVideoContext shortVideoContext = (ShortVideoContext) aOSubscribeS52S1200000_16.l2;
        String str = aOSubscribeS52S1200000_16.s0;
        c695070R8c.getClass();
        MultiEditMobEventHelper.LIZLLL(shortVideoContext);
        if (c695070R8c.a.getMediaController().LJJJJIZL()) {
            Throwable th = new Throwable();
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(th, "fail to stopRecord before goNext(Normal)");
        }
        observableEmitter.onNext(Optional.fromNullable(C695070R8c.LJFF(shortVideoContext, str, c695070R8c.l, c695070R8c.a)));
        observableEmitter.onComplete();
    }

    public static final void subscribe$0(AOSubscribeS52S1200000_16 aOSubscribeS52S1200000_16, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        if (((ICaptureSessionProtoService) ((ECommerceIMRecordEditNextAction) aOSubscribeS52S1200000_16.l1).e.getValue()).getMediaController().LJJJJIZL()) {
            ((ICaptureSessionProtoService) ((ECommerceIMRecordEditNextAction) aOSubscribeS52S1200000_16.l1).e.getValue()).getMediaController().stopRecordVe();
            if (((ICaptureSessionProtoService) ((ECommerceIMRecordEditNextAction) aOSubscribeS52S1200000_16.l1).e.getValue()).getMediaController().LJJLIIIJLLLLLLLZ() <= 0) {
                Activity activityLIZJ = ((ECommerceIMRecordEditNextAction) aOSubscribeS52S1200000_16.l1).LIZJ();
                final ECommerceIMRecordEditNextAction eCommerceIMRecordEditNextAction = (ECommerceIMRecordEditNextAction) aOSubscribeS52S1200000_16.l1;
                final CameraComponentModel cameraComponentModel = (CameraComponentModel) aOSubscribeS52S1200000_16.l2;
                final String str = aOSubscribeS52S1200000_16.s0;
                TimonTransmit.android_app_Activity_runOnUiThread(activityLIZJ, new Runnable() { // from class: X.0R8u
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ECommerceIMRecordEditNextAction eCommerceIMRecordEditNextAction2 = eCommerceIMRecordEditNextAction;
                        ((InterfaceC692890Qzs) eCommerceIMRecordEditNextAction2.c.getValue(eCommerceIMRecordEditNextAction2, ECommerceIMRecordEditNextAction.k[1])).on0(new C0R50("delete last fragment"));
                        emitter.onNext(Optional.fromNullable(eCommerceIMRecordEditNextAction.LJ(cameraComponentModel, str)));
                        emitter.onComplete();
                    }
                });
                return;
            }
        }
        emitter.onNext(Optional.fromNullable(((ECommerceIMRecordEditNextAction) aOSubscribeS52S1200000_16.l1).LJ((CameraComponentModel) aOSubscribeS52S1200000_16.l2, aOSubscribeS52S1200000_16.s0)));
        emitter.onComplete();
    }

    public static final void subscribe$1(AOSubscribeS52S1200000_16 aOSubscribeS52S1200000_16, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        if (((ICaptureSessionProtoService) ((ECommerceRecordEditNextAction) aOSubscribeS52S1200000_16.l1).f.getValue()).getMediaController().LJJJJIZL()) {
            ((ICaptureSessionProtoService) ((ECommerceRecordEditNextAction) aOSubscribeS52S1200000_16.l1).f.getValue()).getMediaController().stopRecordVe();
            if (((ICaptureSessionProtoService) ((ECommerceRecordEditNextAction) aOSubscribeS52S1200000_16.l1).f.getValue()).getMediaController().LJJLIIIJLLLLLLLZ() <= 0) {
                Activity activityLIZJ = ((ECommerceRecordEditNextAction) aOSubscribeS52S1200000_16.l1).LIZJ();
                final ECommerceRecordEditNextAction eCommerceRecordEditNextAction = (ECommerceRecordEditNextAction) aOSubscribeS52S1200000_16.l1;
                final CameraComponentModel cameraComponentModel = (CameraComponentModel) aOSubscribeS52S1200000_16.l2;
                final String str = aOSubscribeS52S1200000_16.s0;
                TimonTransmit.android_app_Activity_runOnUiThread(activityLIZJ, new Runnable() { // from class: X.0R8s
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ECommerceRecordEditNextAction eCommerceRecordEditNextAction2 = eCommerceRecordEditNextAction;
                        ((InterfaceC692890Qzs) eCommerceRecordEditNextAction2.c.getValue(eCommerceRecordEditNextAction2, ECommerceRecordEditNextAction.l[1])).on0(new C0R50("delete last fragment"));
                        emitter.onNext(Optional.fromNullable(eCommerceRecordEditNextAction.LJ(cameraComponentModel, str)));
                        emitter.onComplete();
                    }
                });
                return;
            }
        }
        emitter.onNext(Optional.fromNullable(((ECommerceRecordEditNextAction) aOSubscribeS52S1200000_16.l1).LJ((CameraComponentModel) aOSubscribeS52S1200000_16.l2, aOSubscribeS52S1200000_16.s0)));
        emitter.onComplete();
    }

    public static final void subscribe$2(AOSubscribeS52S1200000_16 aOSubscribeS52S1200000_16, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        MultiEditMobEventHelper.LIZLLL((ShortVideoContext) aOSubscribeS52S1200000_16.l1);
        if (((C695110R8g) aOSubscribeS52S1200000_16.l2).LIZJ.l0().getMediaController().LJJJJIZL()) {
            Throwable th = new Throwable();
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(th, "fail to stopRecord before goNext(Normal)");
        }
        emitter.onNext(Optional.fromNullable(C695070R8c.LJFF((ShortVideoContext) aOSubscribeS52S1200000_16.l1, aOSubscribeS52S1200000_16.s0, "SaveDraftInRecord", ((C695110R8g) aOSubscribeS52S1200000_16.l2).LIZJ.l0())));
        emitter.onComplete();
    }

    public static final void subscribe$4(AOSubscribeS52S1200000_16 aOSubscribeS52S1200000_16, ObservableEmitter emitter) {
        IRecordData vERecordDataWrap;
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordData;
        List<MultiEditVideoSegmentRecordData> list;
        boolean z;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        MultiEditMobEventHelper.LIZLLL((ShortVideoContext) aOSubscribeS52S1200000_16.l1);
        if (((QuickShootRecordNextAction) aOSubscribeS52S1200000_16.l2).c.l0().getMediaController().LJJJJIZL()) {
            Throwable th = new Throwable();
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(th, "fail to stopRecord before goNext(QuickShoot)");
        }
        QuickShootRecordNextAction quickShootRecordNextAction = (QuickShootRecordNextAction) aOSubscribeS52S1200000_16.l2;
        ShortVideoContext shortVideoContext = (ShortVideoContext) aOSubscribeS52S1200000_16.l1;
        String metadata = aOSubscribeS52S1200000_16.s0;
        quickShootRecordNextAction.getClass();
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        if (C701330RWe.LJIILL(shortVideoContext)) {
            C0R95 recordDraft = quickShootRecordNextAction.c.l0().getMediaController().getRecordDraft();
            if (recordDraft == null) {
                C1G59.LJII(C1339120kqJ.LIZIZ, "extractMultiEditData", "recordDraft is null");
                multiEditVideoStatusRecordData = null;
                emitter.onNext(Optional.fromNullable(multiEditVideoStatusRecordData));
                emitter.onComplete();
            }
            vERecordDataWrap = new InfiniRecordData(recordDraft, null, shortVideoContext.isMuted());
        } else {
            Workspace workspace = shortVideoContext.b.j;
            Intrinsics.checkNotNullExpressionValue(workspace, "getWorkspace(...)");
            C1764500vuP c1764500vuP = quickShootRecordNextAction.B;
            if (c1764500vuP == null) {
                c1764500vuP = new C1764500vuP(new ASRecorderWorkspaceProvider(workspace));
                quickShootRecordNextAction.B = c1764500vuP;
            }
            vERecordDataWrap = new VERecordDataWrap(VERecordData.create(c1764500vuP, C701330RWe.LJJJJL(shortVideoContext)));
        }
        if (!RecordDataChecker.LIZ(vERecordDataWrap, shortVideoContext)) {
            multiEditVideoStatusRecordData = null;
        } else {
            vERecordDataWrap.setConcatVideo(shortVideoContext.b.j.sv().getAbsolutePath());
            vERecordDataWrap.setConcatAudio(shortVideoContext.b.j.M4().getAbsolutePath());
            multiEditVideoStatusRecordData = new MultiEditVideoStatusRecordData();
            String absolutePath = shortVideoContext.b.j.cv().getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            MultiEditVideoRecordData multiEditVideoRecordDataLIZ = C0S71.LIZ(vERecordDataWrap, absolutePath);
            multiEditVideoRecordDataLIZ.micMuted = shortVideoContext.isMuted();
            int i = 0;
            if (Lists.notEmpty(multiEditVideoRecordDataLIZ.segmentDataList)) {
                List<MultiEditVideoSegmentRecordData> list2 = multiEditVideoRecordDataLIZ.segmentDataList;
                Intrinsics.checkNotNull(list2);
                int size = list2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    List<MultiEditVideoSegmentRecordData> list3 = multiEditVideoRecordDataLIZ.segmentDataList;
                    Intrinsics.checkNotNull(list3);
                    MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData = list3.get(i2);
                    CameraComponentModel cameraComponentModel = shortVideoContext.b;
                    multiEditVideoSegmentRecordData.width = cameraComponentModel.d;
                    multiEditVideoSegmentRecordData.height = cameraComponentModel.e;
                    multiEditVideoSegmentRecordData.videoKey = i2;
                }
            }
            if (multiEditVideoStatusRecordData.curMultiEditVideoRecordData != null) {
                if (multiEditVideoRecordDataLIZ.segmentDataList.size() != multiEditVideoStatusRecordData.curMultiEditVideoRecordData.segmentDataList.size()) {
                    multiEditVideoStatusRecordData.segmentSizeChange = true;
                }
                String str = C0S7X.LIZ;
                C0S7X.LIZ(multiEditVideoRecordDataLIZ, multiEditVideoStatusRecordData.curMultiEditVideoRecordData);
                if (Lists.notEmpty(multiEditVideoRecordDataLIZ.segmentDataList)) {
                    List<MultiEditVideoSegmentRecordData> list4 = multiEditVideoRecordDataLIZ.segmentDataList;
                    Intrinsics.checkNotNull(list4);
                    int size2 = list4.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        List<MultiEditVideoSegmentRecordData> list5 = multiEditVideoRecordDataLIZ.segmentDataList;
                        Intrinsics.checkNotNull(list5);
                        list5.get(i3).videoKey = i3;
                    }
                }
            }
            if (multiEditVideoStatusRecordData.curMultiEditVideoRecordData == null) {
                if (multiEditVideoRecordDataLIZ.segmentDataList.size() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                multiEditVideoRecordDataLIZ.isSingleVideo = z;
                multiEditVideoStatusRecordData.originMultiEditRecordData = multiEditVideoRecordDataLIZ.cloneData();
                multiEditVideoRecordDataLIZ.notSwapAudioAndVideoSpeed = true;
            }
            ShortVideoSegments shortVideoSegmentsLIZLLL = shortVideoContext.LIZLLL();
            if (shortVideoSegmentsLIZLLL != null && (list = multiEditVideoRecordDataLIZ.segmentDataList) != null && (!shortVideoSegmentsLIZLLL.isEmpty()) && (!list.isEmpty()) && shortVideoSegmentsLIZLLL.size() == list.size()) {
                for (Object obj : list) {
                    int i4 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData2 = (MultiEditVideoSegmentRecordData) obj;
                    TimeSpeedModelExtension timeSpeedModelExtension = (TimeSpeedModelExtension) CollectionsKt___CollectionsKt.getOrNull(shortVideoSegmentsLIZLLL, i);
                    if (timeSpeedModelExtension != null) {
                        multiEditVideoSegmentRecordData2.videoTimestamp = timeSpeedModelExtension.getVideoTimeStamp();
                    }
                    i = i4;
                }
            }
            multiEditVideoStatusRecordData.curMultiEditVideoRecordData = multiEditVideoRecordDataLIZ;
            multiEditVideoStatusRecordData.videoMetaData = metadata;
            multiEditVideoStatusRecordData.version = 1;
        }
        emitter.onNext(Optional.fromNullable(multiEditVideoStatusRecordData));
        emitter.onComplete();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void subscribe$5(Y.AOSubscribeS52S1200000_16 r11, io.reactivex.ObservableEmitter r12) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 495
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AOSubscribeS52S1200000_16.subscribe$5(Y.AOSubscribeS52S1200000_16, io.reactivex.ObservableEmitter):void");
    }

    public AOSubscribeS52S1200000_16(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
    }
}
