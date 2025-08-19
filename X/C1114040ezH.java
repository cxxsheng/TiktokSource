package X;

import com.ss.android.ugc.aweme.playlet.widget.PlayletAppWidgetGuideSource;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0ezH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1114040ezH {
    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.util.ArrayList] */
    public static final List<PlayletAppWidgetGuideSource> LIZIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = CollectionsKt__CollectionsJVMKt.listOf(PlayletAppWidgetGuideSource.PLAYLET_SERIES_STAY_TIME_ENOUGH_WHEN_PLAY_COMPLETED);
        callScope.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = new ArrayList();
        }
        return (List) callScope.getCallResult().value;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.util.ArrayList] */
    public static final List<PlayletAppWidgetGuideSource> LIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = CollectionsKt__CollectionsKt.listOf((Object[]) new PlayletAppWidgetGuideSource[]{PlayletAppWidgetGuideSource.LEAVE_PLAYLET_PAGE, PlayletAppWidgetGuideSource.ENTER_PAGE_WITH_UNLOCK_FEED_ADS});
        callScope.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = new ArrayList();
        }
        return (List) callScope.getCallResult().value;
    }
}
