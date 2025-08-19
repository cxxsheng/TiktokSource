package X;

import com.bytedance.ies.nle.editor_jni.NLELivePhotoType;
import com.ss.android.ugc.aweme.infini.StudioLivePhotoCompileSwitch;
import com.ss.android.ugc.aweme.services.composer.editor.LivePhotoComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.LivePhotoRuntimeMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.MainTrackMode;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tl7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C760180Tl7 {
    public static final MainTrackMode LIZIZ(PackComposer composer) {
        Intrinsics.checkNotNullParameter(composer, "composer");
        if (!StudioLivePhotoCompileSwitch.LIZIZ()) {
            return MainTrackMode.NORMAL;
        }
        if (composer.getLivePhotoComposer() != null) {
            LivePhotoComposer livePhotoComposer = composer.getLivePhotoComposer();
            Intrinsics.checkNotNull(livePhotoComposer);
            if (livePhotoComposer.getVersion() != 1) {
                return MainTrackMode.NORMAL;
            }
            C760190Tl8 c760190Tl8 = LivePhotoRuntimeMode.Companion;
            LivePhotoComposer livePhotoComposer2 = composer.getLivePhotoComposer();
            Intrinsics.checkNotNull(livePhotoComposer2);
            Integer numValueOf = Integer.valueOf(livePhotoComposer2.getMode());
            c760190Tl8.getClass();
            return C760190Tl8.LIZ(numValueOf);
        }
        return MainTrackMode.NORMAL;
    }

    public static final void LIZ(InterfaceC741680SwN pack) {
        MainTrackMode mainTrackModeLIZ;
        NLELivePhotoType nLELivePhotoType;
        Intrinsics.checkNotNullParameter(pack, "pack");
        InfiniPackData data = pack.getData();
        if (StudioLivePhotoCompileSwitch.LIZIZ() && data.getLivePhotoData() != null) {
            InfiniPackLivePhotoData livePhotoData = data.getLivePhotoData();
            Intrinsics.checkNotNull(livePhotoData);
            if (livePhotoData.getVersion() != 1) {
                mainTrackModeLIZ = MainTrackMode.NORMAL;
            } else {
                C760190Tl8 c760190Tl8 = LivePhotoRuntimeMode.Companion;
                InfiniPackLivePhotoData livePhotoData2 = data.getLivePhotoData();
                Intrinsics.checkNotNull(livePhotoData2);
                Integer numValueOf = Integer.valueOf(livePhotoData2.getMode());
                c760190Tl8.getClass();
                mainTrackModeLIZ = C760190Tl8.LIZ(numValueOf);
            }
        } else {
            mainTrackModeLIZ = MainTrackMode.NORMAL;
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        PackEditor.LIZ(pack.getEditor());
        pack.getEditor().LJIIJ().LLF(mainTrackModeLIZ);
        for (InterfaceC732090Sgu interfaceC732090Sgu : pack.getEditor().LJIIJ().LLJ()) {
            int iIntValue = interfaceC732090Sgu.getResourceInfo().getSecond().intValue();
            if (iIntValue != 1) {
                if (iIntValue != 3) {
                    nLELivePhotoType = NLELivePhotoType.LIVE_UNKOWN;
                } else if (mainTrackModeLIZ == MainTrackMode.LIVE) {
                    nLELivePhotoType = NLELivePhotoType.LIVE_VIDEO;
                } else {
                    nLELivePhotoType = NLELivePhotoType.LIVE_UNKOWN;
                }
            } else if (mainTrackModeLIZ == MainTrackMode.LIVE) {
                nLELivePhotoType = NLELivePhotoType.LIVE_IMAGE;
            } else {
                nLELivePhotoType = NLELivePhotoType.LIVE_UNKOWN;
            }
            interfaceC732090Sgu.LJJIII(nLELivePhotoType, string);
        }
        pack.getEditor().LIZIZ();
    }
}
