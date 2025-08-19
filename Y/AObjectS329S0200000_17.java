package Y;

import X.C0S1E;
import X.C0SRG;
import X.C2268221DjV;
import X.C710090RmW;
import X.C712030Rpe;
import X.C713310Rri;
import X.C718650S0u;
import X.C719480S3z;
import X.C719710S4w;
import X.C751200TRz;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentBrushSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentComposerFilter;
import com.bytedance.ies.nle.editor_jni.NLESegmentEffect;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.photo.publish.Publish;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.story.shootvideo.IMEditActivity;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public class AObjectS329S0200000_17 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            default:
                return null;
        }
    }

    public static final Object invoke$6(AObjectS329S0200000_17 aObjectS329S0200000_17) {
        Function1 function1 = (Function1) aObjectS329S0200000_17.l0;
        Boolean bool = (Boolean) aObjectS329S0200000_17.l1;
        if (function1 != null) {
            function1.invoke(bool);
            return null;
        }
        return null;
    }

    public static final Object invoke$1(AObjectS329S0200000_17 aObjectS329S0200000_17) {
        ((C719480S3z) aObjectS329S0200000_17.l0).d.LIZ = ((IMEditActivity) aObjectS329S0200000_17.l1).getIntent().getStringExtra("NLE");
        return null;
    }

    public static final Object invoke$2(AObjectS329S0200000_17 aObjectS329S0200000_17) {
        ((C713310Rri) aObjectS329S0200000_17.l0).LIZIZ = new String[]{((EffectPointModel) aObjectS329S0200000_17.l1).getUuid()};
        return null;
    }

    public static final Object invoke$3(AObjectS329S0200000_17 aObjectS329S0200000_17) {
        ((C713310Rri) aObjectS329S0200000_17.l0).LIZIZ = new String[]{((EffectPointModel) aObjectS329S0200000_17.l1).getUuid()};
        return null;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, X.0S0u, X.0S1E] */
    public static final Object invoke$4(AObjectS329S0200000_17 aObjectS329S0200000_17) {
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aObjectS329S0200000_17.l0;
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aObjectS329S0200000_17.l1;
        ?? c718650S0u = new C718650S0u(videoPublishEditModel);
        objectRef.element = c718650S0u;
        c718650S0u.LIZ = videoPublishEditModel.getNleData();
        return null;
    }

    public static final Object invoke$5(AObjectS329S0200000_17 aObjectS329S0200000_17) {
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aObjectS329S0200000_17.l0;
        C0S1E c0s1e = (C0S1E) aObjectS329S0200000_17.l1;
        int iLJI = C719710S4w.LJI(videoPublishEditModel, Publish.LIZJ(videoPublishEditModel.getEditContextModel().getVideoType()));
        if (iLJI == 0) {
            iLJI = 1;
        }
        c0s1e.LJJIJIIJI = iLJI;
        return null;
    }

    public static final Object invoke$0(AObjectS329S0200000_17 aObjectS329S0200000_17) {
        VideoPublishEditModel videoPublishEditModel = ((VEVideoPublishEditActivity) aObjectS329S0200000_17.l1).x;
        if (videoPublishEditModel != null) {
            VideoPublishEditModel videoPublishEditModel2 = (VideoPublishEditModel) aObjectS329S0200000_17.l0;
            videoPublishEditModel.musicId = videoPublishEditModel2.musicId;
            videoPublishEditModel.voiceVolume = videoPublishEditModel2.voiceVolume;
            videoPublishEditModel.musicVolume = videoPublishEditModel2.musicVolume;
            videoPublishEditModel.mMusicStart = videoPublishEditModel2.mMusicStart;
            videoPublishEditModel.mMusicEnd = videoPublishEditModel2.mMusicEnd;
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(AObjectS329S0200000_17 aObjectS329S0200000_17) {
        boolean z;
        boolean z2;
        ArrayList<NLETrack> arrayListLJJLIIIJL;
        NLETrack next;
        NLESegment nLESegmentLJJLIIIJILLIZJL;
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aObjectS329S0200000_17.l0;
        Intent intent = (Intent) aObjectS329S0200000_17.l1;
        C2268221DjV.LIZ().LJJIL().LIZ();
        boolean zIsEmpty = TextUtils.isEmpty(videoPublishEditModel.getNleData());
        if (!TextUtils.isEmpty(videoPublishEditModel.getNleData()) && videoPublishEditModel.getPreviewInfo() != null && videoPublishEditModel.getPreviewInfo().getVideoList().size() > 0 && (!videoPublishEditModel.getPreviewInfo().getVideoList().get(0).getVideoPath().contains("files/shortvideo/draft") || videoPublishEditModel.getNleData().contains(videoPublishEditModel.getPreviewInfo().getVideoList().get(0).getVideoPath()))) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[editDraft]: hasVideoFileCopyToDraftDir = ");
        sb.append(z);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        if (!zIsEmpty && z) {
            z2 = false;
        } else {
            z2 = true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[editDraft]: needConvertNleFromEditModel = ");
        sb2.append(z2);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
        if (z2) {
            new AObjectS21S0000000_12(4);
            C2268221DjV.LIZ().LJJJJLL().initVESDK();
            NLEEditor nleEditor = C2268221DjV.LIZ().LJJIL().LIZLLL(videoPublishEditModel);
            Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
            NLEEditor nLEEditorLIZ = C0SRG.LIZ();
            String nleData = videoPublishEditModel.getNleData();
            String str = "";
            if (nleData == null) {
                nleData = "";
            }
            nLEEditorLIZ.LJIILIIL(nleData);
            NLEModel nLEModelLJIIIZ = nLEEditorLIZ.LJIIIZ();
            if (nLEModelLJIIIZ != null && (arrayListLJJLIIIJL = nLEModelLJIIIZ.LJJLIIIJL()) != null) {
                Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = next.LJJLIIIJLLLLLLLZ();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                        NLETrackSlot nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.getOrNull(arrayListLJJLIIIJLLLLLLLZ, 0);
                        if (nLETrackSlot != null) {
                            nLESegmentLJJLIIIJILLIZJL = nLETrackSlot.LJJLIIIJILLIZJL();
                        } else {
                            nLESegmentLJJLIIIJILLIZJL = null;
                        }
                        if (NLESegmentBrushSticker.LJIIIZ(nLESegmentLJJLIIIJILLIZJL) != null) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                NLETrack nLETrack = next;
                if (nLETrack != null) {
                    NLETrack nLETrackLJJJJLI = NLETrack.LJJJJLI(nLETrack.deepClone(true));
                    NLEModel nLEModelLJIIIZ2 = nleEditor.LJIIIZ();
                    if (nLEModelLJIIIZ2 != null) {
                        nLEModelLJIIIZ2.LJJJI(nLETrackLJJJJLI);
                    }
                    nleEditor.LIZJ();
                }
            }
            EditPageSlideEffectMobModel editPageSlideEffectMobModel = videoPublishEditModel.getEditPageSlideEffectMobModel();
            if (editPageSlideEffectMobModel != null) {
                DraftMonitorLog.LIZIZ("[editDraft]: start to restore edit slide effect");
                NLEEditor nLEEditorLIZ2 = C0SRG.LIZ();
                String nleData2 = videoPublishEditModel.getNleData();
                if (nleData2 == null) {
                    nleData2 = "";
                }
                nLEEditorLIZ2.LJIILIIL(nleData2);
                ArrayList<NLETrack> arrayListLJJLIIIJL2 = nLEEditorLIZ2.LJIIIZ().LJJLIIIJL();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL2, "getTracks(...)");
                Iterator<NLETrack> it2 = arrayListLJJLIIIJL2.iterator();
                while (it2.hasNext()) {
                    NLETrack next2 = it2.next();
                    if (next2.LJJLJ() == NLETrackType.IMAGE_TEMPLATE_EFFECT) {
                        nleEditor.LJIIIZ().LJJJI(NLETrack.LJJJJLI(next2.deepClone(false)));
                        nleEditor.LIZJ();
                    }
                }
                ArrayList<NLETrack> arrayListLJJLIIIJL3 = nleEditor.LJIIIZ().LJJLIIIJL();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL3, "getTracks(...)");
                Iterator<NLETrack> it3 = arrayListLJJLIIIJL3.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        if (it3.next().LJJJJZ(editPageSlideEffectMobModel.getEffectUUidInNle()) != null) {
                            DraftMonitorLog.LIZIZ("[editDraft]: new NLEModel has slide effect, stop restore");
                            break;
                        }
                    } else {
                        ArrayList<NLETrack> arrayListLJJLIIIJL4 = nLEEditorLIZ2.LJIIIZ().LJJLIIIJL();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL4, "getTracks(...)");
                        Iterator<NLETrack> it4 = arrayListLJJLIIIJL4.iterator();
                        loop3: while (true) {
                            if (it4.hasNext()) {
                                NLETrack next3 = it4.next();
                                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = next3.LJJLIIIJLLLLLLLZ();
                                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getSlots(...)");
                                Iterator<NLETrackSlot> it5 = arrayListLJJLIIIJLLLLLLLZ2.iterator();
                                while (it5.hasNext()) {
                                    NLETrackSlot next4 = it5.next();
                                    if (NLESegmentEffect.LIZLLL(next4.LJJLIIIJILLIZJL()) != null || NLESegmentComposerFilter.LJIILL(next4.LJJLIIIJILLIZJL()) != null) {
                                        if (Intrinsics.areEqual(next4.getUUID(), editPageSlideEffectMobModel.getEffectUUidInNle())) {
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("[editDraft]: find old NLEModel has slide effect, uuid: ");
                                            sb3.append(editPageSlideEffectMobModel.getEffectUUidInNle());
                                            sb3.append(", add track to new NLEModel");
                                            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb3));
                                            nleEditor.LJIIIZ().LJJJI(NLETrack.LJJJJLI(next3.deepClone(false)));
                                            NLEModel nLEModelLJIIIZ3 = nleEditor.LJIIIZ();
                                            Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ3, "getModel(...)");
                                            C710090RmW.LIZ(nLEModelLJIIIZ3, Boolean.FALSE);
                                            nleEditor.LIZJ();
                                            break loop3;
                                        }
                                    }
                                }
                            } else {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("[editDraft]: did not find old NLEModel has slide effect, pre uuid: ");
                                sb4.append(editPageSlideEffectMobModel.getEffectUUidInNle());
                                sb4.append(", preNleString:");
                                sb4.append(nleData2);
                                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb4));
                                break;
                            }
                        }
                    }
                }
            }
            if (videoPublishEditModel.getSlideImageTemplateModel() != null) {
                NLEEditor nLEEditorLIZ3 = C0SRG.LIZ();
                String nleData3 = videoPublishEditModel.getNleData();
                if (nleData3 == null) {
                    nleData3 = "";
                }
                nLEEditorLIZ3.LJIILIIL(nleData3);
                ArrayList<NLETrack> arrayListLJJLIIIJL5 = nLEEditorLIZ3.LJIIIZ().LJJLIIIJL();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL5, "getTracks(...)");
                Iterator<NLETrack> it6 = arrayListLJJLIIIJL5.iterator();
                while (it6.hasNext()) {
                    NLETrack next5 = it6.next();
                    if (next5.LJJLJ() == NLETrackType.IMAGE_TEMPLATE_EFFECT) {
                        nleEditor.LJIIIZ().LJJJI(NLETrack.LJJJJLI(next5.deepClone(false)));
                        nleEditor.LIZJ();
                    }
                }
            }
            if (videoPublishEditModel.getSlideGenericTemplateModel() != null) {
                NLEEditor nLEEditorLIZ4 = C0SRG.LIZ();
                String nleData4 = videoPublishEditModel.getNleData();
                if (nleData4 == null) {
                    nleData4 = "";
                }
                nLEEditorLIZ4.LJIILIIL(nleData4);
                ArrayList<NLETrack> arrayListLJJLIIIJL6 = nLEEditorLIZ4.LJIIIZ().LJJLIIIJL();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL6, "getTracks(...)");
                Iterator<NLETrack> it7 = arrayListLJJLIIIJL6.iterator();
                while (it7.hasNext()) {
                    NLETrack next6 = it7.next();
                    if (next6.LJJLJ() == NLETrackType.EFFECT) {
                        nleEditor.LJIIIZ().LJJJI(NLETrack.LJJJJLI(next6.deepClone(false)));
                        NLEModel nLEModelLJIIIZ4 = nleEditor.LJIIIZ();
                        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ4, "getModel(...)");
                        C710090RmW.LIZ(nLEModelLJIIIZ4, Boolean.FALSE);
                        nleEditor.LIZJ();
                    }
                }
            }
            if (videoPublishEditModel.hasAudioEffect()) {
                DraftMonitorLog.LIZIZ("[editDraft]: find old NLEModel has voice conversion, try to restore");
                ArrayList<NLETrack> arrayListLJJLIIIJL7 = nleEditor.LJIIIZ().LJJLIIIJL();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL7, "getTracks(...)");
                Iterator<NLETrack> it8 = arrayListLJJLIIIJL7.iterator();
                while (true) {
                    if (it8.hasNext()) {
                        NLETrack next7 = it8.next();
                        Intrinsics.checkNotNull(next7);
                        if (Intrinsics.areEqual(C712030Rpe.LIZ(next7), "ORIGIN_VOICE_CONVERSION")) {
                            DraftMonitorLog.LIZIZ("[editDraft]: new NLEModel has voice conversion, stop restore");
                            break;
                        }
                    } else {
                        NLEEditor nLEEditorLIZ5 = C0SRG.LIZ();
                        String nleData5 = videoPublishEditModel.getNleData();
                        if (nleData5 != null) {
                            str = nleData5;
                        }
                        nLEEditorLIZ5.LJIILIIL(str);
                        ArrayList<NLETrack> arrayListLJJLIIIJL8 = nLEEditorLIZ5.LJIIIZ().LJJLIIIJL();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL8, "getTracks(...)");
                        Iterator<NLETrack> it9 = arrayListLJJLIIIJL8.iterator();
                        while (true) {
                            if (it9.hasNext()) {
                                NLETrack next8 = it9.next();
                                Intrinsics.checkNotNull(next8);
                                if (Intrinsics.areEqual(C712030Rpe.LIZ(next8), "ORIGIN_VOICE_CONVERSION")) {
                                    int i = 0;
                                    nleEditor.LJIIIZ().LJJJI(NLETrack.LJJJJLI(next8.deepClone(false)));
                                    NLEModel nLEModelLJIIIZ5 = nleEditor.LJIIIZ();
                                    Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ5, "getModel(...)");
                                    C710090RmW.LIZ(nLEModelLJIIIZ5, Boolean.FALSE);
                                    DraftMonitorLog.LIZIZ("[editDraft]: find old NLEModel has voice conversion, add track to new NLEModel");
                                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ3 = nleEditor.LJIIIZ().LJJJLL().LJJLIIIJLLLLLLLZ();
                                    if (arrayListLJJLIIIJLLLLLLLZ3 != null) {
                                        Iterator<NLETrackSlot> it10 = arrayListLJJLIIIJLLLLLLLZ3.iterator();
                                        while (true) {
                                            int i2 = i;
                                            if (!it10.hasNext()) {
                                                break;
                                            }
                                            NLETrackSlot next9 = it10.next();
                                            i++;
                                            if (i2 < 0) {
                                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                                            }
                                            NLESegmentVideo.dynamicCast((NLENode) next9.LJJLIIIJILLIZJL()).setVolume(NLESegmentVideo.dynamicCast((NLENode) nLEEditorLIZ5.LJIIIZ().LJJJLL().LJJLIIIJLLLLLLLZ().get(i2).LJJLIIIJILLIZJL()).getVolume());
                                        }
                                    }
                                    DraftMonitorLog.LIZIZ("[editDraft]: retore new NLEModel with old NLEModel volume");
                                    nleEditor.LIZJ();
                                }
                            } else {
                                DraftMonitorLog.LIZIZ("[editDraft]: find old NLEModel has voice conversion, build restore failed!!!");
                                break;
                            }
                        }
                    }
                }
            }
            nleEditor.LJFF();
            videoPublishEditModel.setNleData(C751200TRz.LJIIIZ(videoPublishEditModel, nleEditor.LJIIZILJ()));
        } else {
            videoPublishEditModel.setNleData(C751200TRz.LJIIIZ(videoPublishEditModel, C2268221DjV.LIZ().LJJIL().LIZIZ(videoPublishEditModel.getNleData())));
        }
        intent.putExtra("NLE", videoPublishEditModel.getNleData());
        return null;
    }

    public AObjectS329S0200000_17(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
