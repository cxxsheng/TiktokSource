package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.discover.settings.IntermediateSettingsHistory;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gPB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1168540gPB {
    public static TemplateData LIZIZ(SearchEnterParam enterParam) {
        Intrinsics.checkNotNullParameter(enterParam, "enterParam");
        TemplateData templateDataEmpty = TemplateData.empty();
        Intrinsics.checkNotNullExpressionValue(templateDataEmpty, "empty(...)");
        return templateDataEmpty;
    }

    public static Map LIZ(SearchEnterParam enterParam) {
        Integer numLIZIZ;
        Intrinsics.checkNotNullParameter(enterParam, "enterParam");
        InterfaceC1168100gOT interfaceC1168100gOTLIZIZ = C1168060gOP.LIZIZ(enterParam);
        IntermediateSettingsHistory intermediateSettingsHistoryLJIIIZ = interfaceC1168100gOTLIZIZ.LJIIIZ();
        FeedModel feedModelLJIL = interfaceC1168100gOTLIZIZ.LJIL();
        if (intermediateSettingsHistoryLJIIIZ != null) {
            numLIZIZ = intermediateSettingsHistoryLJIIIZ.LIZIZ();
        } else {
            numLIZIZ = null;
        }
        return MapsKt__MapsKt.toMutableMap(C01ZO.LIZIZ(C1168500gP7.LIZ(null, new C1168360gOt(feedModelLJIL, enterParam, intermediateSettingsHistoryLJIIIZ, numLIZIZ))));
    }

    public static Map LIZLLL(DynamicCardContext cardContext, C893960YvP dynamicData) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
        return new LinkedHashMap();
    }

    public static Map<String, Object> LIZJ(InterfaceC1168590gPG interfaceC1168590gPG, Context context, C893960YvP dynamicData) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "qqq#calculateGlobalProps");
        }
        try {
            Map<String, Object> mapLIZLLL = null;
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            } else {
                fragmentActivity = null;
            }
            SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(fragmentActivity);
            if (searchEnterParamLJIJJLI != null) {
                mapLIZLLL = interfaceC1168590gPG.LIZLLL(searchEnterParamLJIJJLI);
            }
            return mapLIZLLL;
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "qqq#calculateGlobalProps");
            }
        }
    }

    public static TemplateData LJ(InterfaceC1168590gPG interfaceC1168590gPG, Context context, C893960YvP dynamicData) {
        FragmentActivity fragmentActivity;
        TemplateData templateDataLJ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "qqq#calculateTemplateData");
        }
        try {
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            } else {
                fragmentActivity = null;
            }
            SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(fragmentActivity);
            if (searchEnterParamLJIJJLI == null) {
                templateDataLJ = TemplateData.empty();
            } else {
                templateDataLJ = interfaceC1168590gPG.LJ(searchEnterParamLJIJJLI);
            }
            Intrinsics.checkNotNullExpressionValue(templateDataLJ, "dynamicTrace(...)");
            return templateDataLJ;
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "qqq#calculateTemplateData");
            }
        }
    }
}
