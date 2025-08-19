package X;

import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RmJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C709960RmJ extends C709970RmK {
    public static final /* synthetic */ int LIZ = 0;

    public static C711630Rp0 LIZJ() {
        AFLambdaS373S0000000_17 filter = AFLambdaS373S0000000_17.get$arr$(140);
        Intrinsics.checkNotNullParameter(filter, "filter");
        return new C711630Rp0(filter);
    }

    public static C711630Rp0 LIZLLL() {
        AFLambdaS373S0000000_17 filter = AFLambdaS373S0000000_17.get$arr$(142);
        Intrinsics.checkNotNullParameter(filter, "filter");
        return new C711630Rp0(filter);
    }

    public static List LIZ(NLETrackSlot nLETrackSlot) {
        ArrayList arrayList = new ArrayList();
        ArrayList<NLETrackSlot> arrayListLJJL = nLETrackSlot.LJJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJL, "getKeyframes(...)");
        Iterator<NLETrackSlot> it = arrayListLJJL.iterator();
        while (it.hasNext()) {
            NLETrackSlot next = it.next();
            Intrinsics.checkNotNull(next);
            arrayList.add(next);
        }
        return arrayList;
    }

    public static void LIZIZ(NLETrack nLETrack) {
        ToolsLogger toolsLogger = ToolsLogger.LIZ;
        C1DWT c1dwt = C1DWT.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Track: ");
        sb.append(nLETrack.getId());
        sb.append(" 主轨:");
        sb.append(nLETrack.LJJLIIIJ());
        sb.append(" 模板:");
        sb.append(C712020Rpd.LJIILIIL(nLETrack));
        sb.append(" trackType:");
        sb.append(nLETrack.LJJLJ());
        sb.append(" AudioTrackType:");
        sb.append(C712020Rpd.LIZIZ(nLETrack));
        toolsLogger.LIZ(c1dwt, StringBuilderCache.release(sb));
    }
}
