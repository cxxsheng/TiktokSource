package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;

@ABKey("ug_desktop_app_tracker_complete")
/* renamed from: X.0f31, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1116360f31 {
    public static final List<AppWidgetKey> LIZ;
    public static final boolean LIZIZ;

    /* JADX WARN: Type inference failed for: r0v15, types: [T, kotlin.Unit] */
    static {
        boolean z = false;
        List<AppWidgetKey> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(AppWidgetKey.CAMERA_APP_WIDGET, AppWidgetKey.PUBLISH_GUIDE_WIDGET, AppWidgetKey.TASK_PAGE_APP_WIDGET, AppWidgetKey.LIVE_SMALL_APP_WIDGET, AppWidgetKey.LIVE_MEDIUM_APP_WIDGET, AppWidgetKey.IM_FRIEND_WIDGET, AppWidgetKey.HOMEPAGE_FOLLOW_BIG_WIDGET, AppWidgetKey.HOMEPAGE_FOLLOW_SMALL_WIDGET, AppWidgetKey.MY_COLLECTION_WIDGET, AppWidgetKey.CLOSE_FRIEND_WIDGET);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        LIZ = listMutableListOf;
        if (ABManager.getInstance().getIntValue(true, "ug_desktop_app_tracker_complete", 31744, 0) == 1) {
            z = true;
        }
        LIZIZ = z;
    }
}
