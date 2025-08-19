package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorDataManager;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XbB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C855940XbB {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C855930XbA dialogMonitorData) {
        Intrinsics.checkNotNullParameter(dialogMonitorData, "dialogMonitorData");
        Lazy lazy = DialogMonitorDataManager.LIZ;
        if (dialogMonitorData.LIZLLL != null) {
            return;
        }
        C855950XbC.LIZIZ(dialogMonitorData.LIZIZ(), dialogMonitorData.LIZJ, dialogMonitorData.LJ, dialogMonitorData.LIZLLL, dialogMonitorData.LJFF, dialogMonitorData.LJIIJJI, dialogMonitorData.LJIIIZ, Long.valueOf(dialogMonitorData.LJIIJ - dialogMonitorData.LJII), dialogMonitorData.LJIILIIL, dialogMonitorData.LJIIZILJ, dialogMonitorData.LIZ(), dialogMonitorData.LJIIIIZZ);
    }

    public static void LIZIZ(C855930XbA dialogMonitorData) {
        Intrinsics.checkNotNullParameter(dialogMonitorData, "dialogMonitorData");
        Lazy lazy = DialogMonitorDataManager.LIZ;
        if (dialogMonitorData.LIZLLL != null) {
            return;
        }
        C855950XbC.LIZJ(dialogMonitorData.LIZIZ(), dialogMonitorData.LIZJ, dialogMonitorData.LJ, dialogMonitorData.LIZLLL, dialogMonitorData.LJFF, dialogMonitorData.LJIIJJI, dialogMonitorData.LJIIIZ, Long.valueOf(SystemClock.elapsedRealtime() - dialogMonitorData.LJII), dialogMonitorData.LJIIL, dialogMonitorData.LJIIZILJ, dialogMonitorData.LIZ(), dialogMonitorData.LJIIIIZZ);
        DialogMonitorDataManager.LJIIIIZZ(dialogMonitorData);
    }

    public static Map LIZJ(C855930XbA dialogMonitorData) {
        String string;
        Intrinsics.checkNotNullParameter(dialogMonitorData, "dialogMonitorData");
        String id = dialogMonitorData.LIZIZ();
        String str = dialogMonitorData.LIZJ;
        String isNewTc = dialogMonitorData.LJ;
        String str2 = dialogMonitorData.LIZLLL;
        String str3 = dialogMonitorData.LJFF;
        String occasion = dialogMonitorData.LJIIJJI;
        Long l = dialogMonitorData.LJIIIZ;
        Map<String, String> extraMob = dialogMonitorData.LJIIZILJ;
        String strLIZ = dialogMonitorData.LIZ();
        List<String> otherShowingPopList = dialogMonitorData.LJIILLIIL;
        String str4 = dialogMonitorData.LJIIIIZZ;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(isNewTc, "isNewTc");
        Intrinsics.checkNotNullParameter(occasion, "occasion");
        Intrinsics.checkNotNullParameter(extraMob, "extraMob");
        Intrinsics.checkNotNullParameter(otherShowingPopList, "otherShowingPopList");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("id", id);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C781330Ue8.LIZ("tc_occasion", str, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("is_new_tc", isNewTc);
        C781330Ue8.LIZ("component_id", str2, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        if (!Intrinsics.areEqual(occasion, DialogMonitorOccasionManager.DialogMonitorOccasion.Type.NO_NEED_REPORT.getValue())) {
            eventMapBuilderNewBuilder.appendParam("occasion", occasion);
        }
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("show_last_action_time", string);
        ArrayList arrayList = (ArrayList) otherShowingPopList;
        if (!arrayList.isEmpty()) {
            eventMapBuilderNewBuilder.appendParam("other_showing_pop", CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, AFLambdaS378S0000000_20.get$arr$(154), 31, null));
            eventMapBuilderNewBuilder.appendParam("other_showing_pop_nums", arrayList.size());
        }
        C781330Ue8.LIZ(MiPushMessage.KEY_EXTRA, strLIZ, eventMapBuilderNewBuilder);
        C781330Ue8.LIZ(MiPushMessage.KEY_TITLE, str4, eventMapBuilderNewBuilder);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNull(mapBuilder);
        C855950XbC.LIZ(mapBuilder, extraMob);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("popview_tc_show", mapBuilder, "com.ss.android.ugc.aweme.homepage.dialog_monitor.report.DialogMonitorMobHelper", "com.ss.android.ugc.aweme.homepage.dialog_monitor.report.DialogMonitorMobHelper", "mobPopViewShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/util/Map;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Ljava/util/Map;", "0");
        return mapBuilder;
    }
}
