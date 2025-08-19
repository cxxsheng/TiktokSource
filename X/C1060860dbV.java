package X;

import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dbV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1060860dbV {
    public final Function0<Unit> LIZ;
    public String LIZIZ;

    public C1060860dbV(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.LIZ = block;
    }

    public final void LIZ(SupportedCmtTrackChainEvents... targetEvents) {
        Intrinsics.checkNotNullParameter(targetEvents, "targetEvents");
        if (StringUtilsKt.isNonNullOrEmpty(this.LIZIZ)) {
            ArrayList arrayList = new ArrayList(targetEvents.length);
            for (SupportedCmtTrackChainEvents supportedCmtTrackChainEvents : targetEvents) {
                arrayList.add(supportedCmtTrackChainEvents.getEventName());
            }
            if (CollectionsKt___CollectionsKt.contains(arrayList, this.LIZIZ)) {
                this.LIZ.invoke();
            }
        }
    }
}
