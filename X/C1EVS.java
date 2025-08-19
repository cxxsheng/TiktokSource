package X;

import android.content.Context;
import com.ss.android.ugc.aweme.shortvideo.edit.nlehelper.timeline.NLETimeLine;
import com.ss.android.ugc.aweme.shortvideo.edit.nlehelper.timeline.bean.TrackBean;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EVS, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EVS {
    public final int LIZ;
    public final LinkedList<TrackBean> LIZIZ;
    public final HashMap<TrackBean, C2286541EVd> LIZJ;
    public final /* synthetic */ NLETimeLine LIZLLL;

    public C1EVS(NLETimeLine nLETimeLine) {
        this.LIZLLL = nLETimeLine;
        Context context = nLETimeLine.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.LIZ = (int) C08H5.LIZ(20.0f, context);
        this.LIZIZ = new LinkedList<>();
        this.LIZJ = new HashMap<>();
    }
}
