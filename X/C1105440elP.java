package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.task.core.model.IncentivePopupConfig;
import com.ss.android.ugc.aweme.task.core.model.WidgetIncentiveInfo;
import com.ss.android.ugc.aweme.task.ui.WidgetIncentiveDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0elP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1105440elP {
    public static WidgetIncentiveDialog LIZ(FragmentActivity activity, boolean z, boolean z2, String enterFrom, boolean z3, WidgetIncentiveInfo widgetIncentiveInfo, String str, boolean z4, C1105420elN c1105420elN) {
        IncentivePopupConfig followPopup;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        WidgetIncentiveDialog widgetIncentiveDialog = new WidgetIncentiveDialog();
        widgetIncentiveDialog.dialogListener = c1105420elN;
        widgetIncentiveDialog.hasCancel = z;
        widgetIncentiveDialog.isClickGuide = z2;
        widgetIncentiveDialog.schema = widgetIncentiveInfo.getTaskPageSchema();
        widgetIncentiveDialog.mEnterFrom = enterFrom;
        widgetIncentiveDialog.isIncreaseDialogShow = z3;
        if (z2) {
            followPopup = widgetIncentiveInfo.getClickPopup();
        } else {
            followPopup = widgetIncentiveInfo.getFollowPopup();
        }
        widgetIncentiveDialog.dialogInfo = followPopup;
        widgetIncentiveDialog.widgetIncentiveInfo = widgetIncentiveInfo;
        widgetIncentiveDialog.hasReceivedAmount = str;
        widgetIncentiveDialog.guideRes = widgetIncentiveInfo.getGuideResource();
        widgetIncentiveDialog.isFromTaskPage = z4;
        widgetIncentiveDialog.show(activity.getSupportFragmentManager(), "");
        return widgetIncentiveDialog;
    }
}
