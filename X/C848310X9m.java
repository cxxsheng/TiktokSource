package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.model.ExtraInfoModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X9m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C848310X9m {
    public static final void LIZ(EventMapBuilder eventMapBuilder, C0XAI model) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        model.getAweme();
        LIZIZ(eventMapBuilder, model.isLandScape());
    }

    public static final void LIZIZ(EventMapBuilder eventMapBuilder, boolean z) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        eventMapBuilder.appendParam("is_landscape_status", z ? 1 : 0);
        if (z) {
            eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) LongerVideoProxyService.landscapeService().LJI());
        }
    }

    public static final void LIZJ(EventMapBuilder eventMapBuilder, C0XAI model) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        LIZLLL(eventMapBuilder, model.getAweme());
    }

    public static final void LIZLLL(EventMapBuilder eventMapBuilder, Aweme aweme) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (aweme != null && aweme.isCopyRightLongVideo()) {
            eventMapBuilder.appendParam("group_source", C1695730u7U.LJJIFFI(aweme));
            eventMapBuilder.appendParam("episode_type", C1695730u7U.LJJ(aweme));
            eventMapBuilder.appendParam("album_id", C1695730u7U.LJIIZILJ(aweme));
            eventMapBuilder.appendParam("episode_id", C1695730u7U.LJIJJLI(aweme));
        }
    }

    public static final void LJ(EventMapBuilder eventMapBuilder, Aweme aweme) {
        String rhapRetrieverNames;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (aweme != null) {
            ExtraInfoModel extraInfoModel = aweme.getExtraInfoModel();
            String gRecallReason = null;
            if (extraInfoModel != null) {
                rhapRetrieverNames = extraInfoModel.getRhapRetrieverNames();
            } else {
                rhapRetrieverNames = null;
            }
            eventMapBuilder.appendParam("rhap_retriever_names", rhapRetrieverNames);
            ExtraInfoModel extraInfoModel2 = aweme.getExtraInfoModel();
            if (extraInfoModel2 != null) {
                gRecallReason = extraInfoModel2.getGRecallReason();
            }
            eventMapBuilder.appendParam("g_recall_reason", gRecallReason);
        }
    }
}
