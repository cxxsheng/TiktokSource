package X;

import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackDurationType;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasTrack;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.InfiniTrackModel;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tvm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public class C766790Tvm<T extends TrackModel> {
    public static final /* synthetic */ int LIZLLL = 0;
    public final T LIZ;
    public NLETrack LIZIZ;
    public List<? extends TrackModel> LIZJ;

    public final NLEModel LIZ() {
        NLEModel model = new NLEEditor().LJIIIZ();
        Intrinsics.checkNotNull(model);
        PreviewRenderInfo info = this.LIZ.getPreviewRenderInfo();
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(info, "info");
        C766910Tvy.LIZIZ(info, model, false);
        model.LJJLL(NLETrackDurationType.NLEDurationType_Fixed);
        NLETrack nLETrack = new NLETrack();
        T t2 = this.LIZ;
        nLETrack.LJLIL(true);
        LIZIZ(nLETrack, t2.getTrack(), null);
        model.LJJJI(nLETrack);
        NLETrack nLETrack2 = this.LIZIZ;
        if (nLETrack2 != null) {
            model.LJJJI(nLETrack2);
        }
        List<? extends TrackModel> list = this.LIZJ;
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (TrackModel trackModel : list) {
                NLETrack nLETrack3 = new NLETrack();
                String trackName = trackModel.getTrackName();
                Intrinsics.checkNotNullParameter(trackName, "trackName");
                nLETrack3.setExtra("InfiniTrackNameInExtra", trackName);
                LIZIZ(nLETrack3, trackModel.getTrack(), AFLambdaS373S0000000_17.get$arr$(146));
                arrayList.add(nLETrack3);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                model.LJJJI((NLETrack) it.next());
            }
        }
        return model;
    }

    public C766790Tvm(InfiniTrackModel mainTrackModel) {
        Intrinsics.checkNotNullParameter(mainTrackModel, "mainTrackModel");
        this.LIZ = mainTrackModel;
    }

    public void LIZIZ(NLETrack nleTrack, CanvasTrack canvasTrack, Function1<? super NLETrackSlot, Unit> function1) {
        Intrinsics.checkNotNullParameter(nleTrack, "nleTrack");
        Intrinsics.checkNotNullParameter(canvasTrack, "canvasTrack");
        int i = 0;
        for (Object obj : canvasTrack.mo982getClipList()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            CanvasClip canvasClip = (CanvasClip) obj;
            NLETrackSlot nLETrackSlot = new NLETrackSlot();
            Intrinsics.checkNotNull(canvasClip, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClip");
            C766890Tvw.LIZIZ(nLETrackSlot, (NLECanvasClip) canvasClip);
            if (function1 != null) {
                function1.invoke(nLETrackSlot);
            }
            nleTrack.LJJJJ(nLETrackSlot);
            i = i2;
        }
    }
}
