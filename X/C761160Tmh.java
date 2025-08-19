package X;

import com.ss.android.ugc.aweme.services.composer.editor.ClipCreateParams;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasClip;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tmh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C761160Tmh implements InterfaceC761150Tmg {
    @Override // X.InterfaceC761150Tmg
    public final List<ClipTrimDecoration> LIZ(List<? extends ClipCreateParams> clipCreateParamList, List<? extends CanvasClip> canvasClips) {
        Intrinsics.checkNotNullParameter(clipCreateParamList, "clipCreateParamList");
        Intrinsics.checkNotNullParameter(canvasClips, "canvasClips");
        ArrayList arrayList = new ArrayList();
        Iterator<? extends CanvasClip> it = canvasClips.iterator();
        int i = 0;
        long j = 0;
        while (it.hasNext()) {
            it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ClipCreateParams clipCreateParams = (ClipCreateParams) ((ArrayList) clipCreateParamList).get(i);
            long jLIZ = j + (C761170Tmi.LIZ(clipCreateParams) - C761170Tmi.LIZIZ(clipCreateParams));
            arrayList.add(new ClipTrimDecoration(1.0f, C761170Tmi.LIZIZ(clipCreateParams), C761170Tmi.LIZ(clipCreateParams), j, jLIZ, "ShootBuildStrategy"));
            i = i2;
            j = jLIZ;
        }
        return arrayList;
    }
}
