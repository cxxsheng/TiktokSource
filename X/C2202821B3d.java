package X;

import com.bytedance.retrofit2.Call;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelFeedDataOpt;
import com.ss.android.ugc.aweme.ml.video.channel.network.api.MLVideoChannelApi;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.filter.MLFilterTabManager;
import com.ss.android.ugc.aweme.ml.video.channel.pad.base.network.api.PadMLVideoChannelApi;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B3d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2202821B3d {
    public static final /* synthetic */ int LIZ = 0;

    public static Call LIZIZ(Map queryMap, Map fieldMap) {
        Intrinsics.checkNotNullParameter(queryMap, "queryMap");
        Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
        if (MLChannelFeedDataOpt.LIZ().LIZ() && MLChannelFeedDataOpt.LIZ().LIZIZ()) {
            MLVideoChannelApi.LIZ.getClass();
            return MLVideoChannelApi.Companion.LIZJ.getTheFirstMediumLightFeed(queryMap, fieldMap);
        }
        MLVideoChannelApi.LIZ.getClass();
        return MLVideoChannelApi.Companion.LIZJ.getTheFirstMediumFeed(queryMap, fieldMap);
    }

    public static Call LIZ(Map queryMap, Map fieldMap) {
        Intrinsics.checkNotNullParameter(queryMap, "queryMap");
        Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
        if (IPadUIService.LIZ.getInstance().LJ().LJ()) {
            if (Intrinsics.areEqual(MLFilterTabManager.LIZIZ, "game")) {
                PadMLVideoChannelApi.LIZ.getClass();
                return C20293514Ly.LIZIZ.getGameFeed(queryMap, fieldMap);
            }
            if (Intrinsics.areEqual(MLFilterTabManager.LIZIZ, "family")) {
                PadMLVideoChannelApi.LIZ.getClass();
                return C20293514Ly.LIZIZ.getChildFeed(queryMap, fieldMap);
            }
            PadMLVideoChannelApi.LIZ.getClass();
            return C20293514Ly.LIZIZ.getMediumFeed(queryMap, fieldMap);
        }
        if (MLChannelFeedDataOpt.LIZ().LIZ()) {
            MLVideoChannelApi.LIZ.getClass();
            return MLVideoChannelApi.Companion.LIZJ.getMediumLightFeed(queryMap, fieldMap);
        }
        MLVideoChannelApi.LIZ.getClass();
        return MLVideoChannelApi.Companion.LIZJ.getMediumFeed(queryMap, fieldMap);
    }
}
