package X;

import com.ss.android.ugc.aweme.services.composer.editor.ClipCreateParams;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasClip;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tmk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C761190Tmk implements InterfaceC761150Tmg {
    @Override // X.InterfaceC761150Tmg
    public final List<ClipTrimDecoration> LIZ(List<? extends ClipCreateParams> clipCreateParamList, List<? extends CanvasClip> canvasClips) {
        int duration;
        Intrinsics.checkNotNullParameter(clipCreateParamList, "clipCreateParamList");
        Intrinsics.checkNotNullParameter(canvasClips, "canvasClips");
        ArrayList arrayList = new ArrayList();
        long j = 0;
        int i = 0;
        for (CanvasClip canvasClip : canvasClips) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            CanvasClip canvasClip2 = canvasClip;
            ClipCreateParams clipCreateParams = (ClipCreateParams) ((ArrayList) clipCreateParamList).get(i);
            if (clipCreateParams instanceof C767060TwD) {
                C767060TwD c767060TwD = (C767060TwD) clipCreateParams;
                long j2 = c767060TwD.g;
                long j3 = c767060TwD.h;
                arrayList.add(new ClipTrimDecoration(1.0f, j2, j3, j, j + j3, "ImageTrimAndCropAddClipsBuildStrategy"));
                duration = c767060TwD.h;
            } else if (!(clipCreateParams instanceof C767050TwC)) {
                i = i2;
            } else {
                C767050TwC c767050TwC = (C767050TwC) clipCreateParams;
                arrayList.add(new ClipTrimDecoration(1.0f, c767050TwC.c, c767050TwC.d, j, j + canvasClip2.getDuration(), "VideoTrimAndCropAddClipsBuildStrategy"));
                duration = canvasClip2.getDuration();
            }
            j += duration;
            i = i2;
        }
        return arrayList;
    }
}
