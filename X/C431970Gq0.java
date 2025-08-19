package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS42S1300000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gq0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C431970Gq0 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(AwemeDraft draft, String errorMsg, AbstractC751790TUg draftScene, Function1 appendExtra) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(draftScene, "draftScene");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(appendExtra, "appendExtra");
        CreativeMonitorExperiment.LJII("tools_legacy_draft_upgrade_failed", new ALambdaS42S1300000_9(draft, (AwemeDraft) errorMsg, (String) draftScene, (AbstractC751790TUg) appendExtra, (Function1<? super EventMapBuilder, Unit>) 10));
    }
}
