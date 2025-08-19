package X;

import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarContent;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e6i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1080210e6i {
    public static void LIZ(VideoItemParams videoItemParams, BottomBarInfo barInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
    }

    public static void LIZIZ(VideoItemParams videoItemParams, Aweme aweme) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    public static void LJFF(ArrayList conflictModule, QUIAction qUIAction) {
        Intrinsics.checkNotNullParameter(conflictModule, "conflictModule");
        Intrinsics.checkNotNullParameter(qUIAction, "qUIAction");
    }

    public static void LJI(String schema, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
    }

    public static void LJII(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
    }

    public static void LJIIIIZZ(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
    }

    public static void LJIIIZ(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
    }

    public static void LJIIJ(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
    }

    public static void LJIIJJI(VideoItemParams videoItemParams, View bar) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
    }

    public static void LJIIL(VideoItemParams videoItemParams, View bar) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    public static boolean LIZJ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.TRUE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    public static BottomBarContent LJ(BottomBarInfo bottomBarInfo) {
        if (bottomBarInfo != null) {
            return bottomBarInfo.subContent;
        }
        return null;
    }

    public static BottomBarContent LIZLLL(View bar, BottomBarInfo bottomBarInfo) {
        Intrinsics.checkNotNullParameter(bar, "bar");
        if (bottomBarInfo != null) {
            return bottomBarInfo.mainContent;
        }
        return null;
    }
}
