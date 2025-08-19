package X;

import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipEndTransitionDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rxd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C716980Rxd implements InterfaceC716880RxT<ClipEndTransitionDecoration> {
    @Override // X.InterfaceC716880RxT
    public final /* bridge */ /* synthetic */ IClipDecoration LIZ(NLETrackSlot nLETrackSlot) {
        return LIZIZ(nLETrackSlot);
    }

    public static ClipEndTransitionDecoration LIZIZ(NLETrackSlot clip) {
        Intrinsics.checkNotNullParameter(clip, "clip");
        String strLJ = null;
        if (clip.LJJJLL() == null || clip.LJJJLL().LIZLLL() <= 0) {
            return null;
        }
        long jLIZLLL = clip.LJJJLL().LIZLLL() / 1000;
        boolean zLIZJ = clip.LJJJLL().LIZJ();
        NLEResourceNode nLEResourceNodeLIZIZ = clip.LJJJLL().LIZIZ();
        if (nLEResourceNodeLIZIZ != null) {
            strLJ = nLEResourceNodeLIZIZ.LJ();
        }
        return new ClipEndTransitionDecoration(jLIZLLL, zLIZJ, strLJ);
    }
}
