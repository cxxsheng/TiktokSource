package X;

import com.ixigua.create.publish.video.coverpick.other.CanvasRatioType;
import com.ixigua.create.publish.video.coverpick.other.entity.VideoAttachment;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LX3, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LX3 {
    public static final /* synthetic */ int LIZ = 0;

    public static C0MIA LIZ(VideoAttachment videoAttachment) {
        Intrinsics.checkNotNullParameter(videoAttachment, "videoAttachment");
        C0MIA c0mia = new C0MIA("", 0L, "", 0L, 0L, false, 0, 0, "", "", new ArrayList(), null, null, null, CanvasRatioType.ORIGIN, 0, 0, 0.0f, 0.0f, false);
        ArrayList arrayList = new ArrayList();
        C1770200w3b c1770200w3b = new C1770200w3b(0);
        String string = videoAttachment.h.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        c1770200w3b.LJIIJJI = string;
        long j = videoAttachment.k;
        c1770200w3b.LIZLLL = j;
        c1770200w3b.LJ = j;
        c1770200w3b.LJIILIIL = videoAttachment.f8207m;
        c1770200w3b.LJIIL = videoAttachment.l;
        arrayList.add(c1770200w3b);
        c0mia.LJIIJ = arrayList;
        c0mia.LIZLLL = videoAttachment.k;
        return c0mia;
    }
}
