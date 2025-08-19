package X;

import com.bytedance.locallife.aweme.groupon.basicmodule.task.trigger.TriggerType;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.PopupDataStruct;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.FeedCommonDialog;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bSg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C978510bSg {
    public static final void LIZ(FeedCommonDialog feedCommonDialog, PopupDataStruct data, String addTaskReason, C1B2O fragment) {
        Intrinsics.checkNotNullParameter(feedCommonDialog, "<this>");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(addTaskReason, "addTaskReason");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C979050bTY c979050bTYLIZ = C976360bPD.LIZ(fragment);
        if (c979050bTYLIZ != null) {
            C978160bS7 c978160bS7 = new C978160bS7();
            c978160bS7.LJIIJJI = new C978520bSh(data, addTaskReason);
            TriggerType triggerType = TriggerType.triggerCombination;
            Intrinsics.checkNotNullParameter(triggerType, "<set-?>");
            c978160bS7.LIZJ = triggerType;
            c978160bS7.LIZLLL = new C0UY5("or", CollectionsKt__CollectionsKt.listOf((Object[]) new C0UY5[]{new C0UY5("data", null, MapsKt__MapsJVMKt.mapOf(new Pair("trigger_type", TriggerType.OnResume.getTrigger())), null), new C0UY5("data", null, MapsKt__MapsJVMKt.mapOf(new Pair("trigger_type", TriggerType.onUiComponentHide.getTrigger())), null)}), null, null);
            C977820bRZ c977820bRZYk1 = c979050bTYLIZ.Yk1(new C978170bS8(c978160bS7));
            C979100bTd c979100bTd = c977820bRZYk1.LIZ;
            if (c979100bTd != null) {
                c979100bTd.LIZ(c977820bRZYk1.LIZIZ);
            }
        }
    }
}
