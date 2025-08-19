package X;

import com.bytedance.ies.nle.editor_jni.NLELivePhotoType;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipEnableDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipLivePhotoDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasTrack;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.InfiniTrackModel;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.MainTrackMode;
import com.ss.android.ugc.aweme.tools.infini.launch.DefaultPackComposer2NLEModel;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tlg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C760530Tlg extends DefaultPackComposer2NLEModel {
    @Override // com.ss.android.ugc.aweme.tools.infini.launch.DefaultPackComposer2NLEModel
    public final MainTrackMode LIZIZ(PackComposer composer) {
        Intrinsics.checkNotNullParameter(composer, "composer");
        return C760180Tl7.LIZIZ(composer);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.launch.DefaultPackComposer2NLEModel
    public final C766790Tvm LIZJ(final InfiniTrackModel mainTrackModel) {
        Intrinsics.checkNotNullParameter(mainTrackModel, "mainTrackModel");
        return new C766790Tvm<T>(mainTrackModel) { // from class: X.0Tvn
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mainTrackModel);
                Intrinsics.checkNotNullParameter(mainTrackModel, "mainTrackModel");
            }

            @Override // X.C766790Tvm
            public final void LIZIZ(NLETrack nleTrack, CanvasTrack canvasTrack, Function1<? super NLETrackSlot, Unit> function1) {
                NLELivePhotoType nLELivePhotoType;
                NLEResourceAV aVFile;
                NLESegmentVideo nLESegmentVideoDynamicCast;
                NLEResourceAV aVFile2;
                Intrinsics.checkNotNullParameter(nleTrack, "nleTrack");
                Intrinsics.checkNotNullParameter(canvasTrack, "canvasTrack");
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                MainTrackMode mode = this.LIZ.getMode();
                int i = 0;
                for (Object obj : canvasTrack.mo982getClipList()) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    CanvasClip canvasClip = (CanvasClip) obj;
                    Intrinsics.checkNotNull(canvasClip, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip");
                    NLECanvasClip nLECanvasClip = (NLECanvasClip) canvasClip;
                    int resourceType = nLECanvasClip.getResourceType();
                    if (resourceType != 1) {
                        if (resourceType == 3 && mode == MainTrackMode.LIVE) {
                            nLELivePhotoType = NLELivePhotoType.LIVE_VIDEO;
                        } else {
                            nLELivePhotoType = NLELivePhotoType.LIVE_UNKOWN;
                        }
                    } else if (mode == MainTrackMode.LIVE) {
                        nLELivePhotoType = NLELivePhotoType.LIVE_IMAGE;
                    } else {
                        nLELivePhotoType = NLELivePhotoType.LIVE_UNKOWN;
                    }
                    nLECanvasClip.addDecoration(new ClipLivePhotoDecoration(nLELivePhotoType, string));
                    Boolean enable = nLECanvasClip.getEnable();
                    if (enable != null) {
                        nLECanvasClip.addDecoration(new ClipEnableDecoration(enable.booleanValue()));
                    }
                    NLETrackSlot nLETrackSlot = new NLETrackSlot();
                    C766890Tvw.LIZIZ(nLETrackSlot, nLECanvasClip);
                    if (function1 != null) {
                        function1.invoke(nLETrackSlot);
                    }
                    int resourceType2 = nLECanvasClip.getResourceType();
                    if (resourceType2 != 1) {
                        if (resourceType2 == 3 && (nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL())) != null && (aVFile2 = nLESegmentVideoDynamicCast.getAVFile()) != null) {
                            aVFile2.LJIILL(aVFile2.LJ());
                        }
                    } else {
                        NLESegmentVideo nLESegmentVideoDynamicCast2 = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
                        if (nLESegmentVideoDynamicCast2 != null && (aVFile = nLESegmentVideoDynamicCast2.getAVFile()) != null) {
                            aVFile.LJIILL(aVFile.LJ());
                        }
                    }
                    nleTrack.LJJJJ(nLETrackSlot);
                    i = i2;
                }
            }
        };
    }
}
