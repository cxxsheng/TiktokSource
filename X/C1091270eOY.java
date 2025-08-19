package X;

import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.subscene.LongPressPanelSubSceneEnum;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eOY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1091270eOY {
    public static final /* synthetic */ int LIZ = 0;

    public static LongPressPanelParams LIZIZ(String eventType) {
        LongPressPanelSubSceneEnum longPressPanelSubSceneEnum;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        LongPressPanelParams longPressPanelParams = new LongPressPanelParams();
        longPressPanelParams.setEnterFrom(eventType);
        if (Intrinsics.areEqual(eventType, "general_search")) {
            longPressPanelSubSceneEnum = LongPressPanelSubSceneEnum.SEARCH_INNER;
        } else {
            longPressPanelSubSceneEnum = LongPressPanelSubSceneEnum.DEFAULT;
        }
        longPressPanelParams.LJIIJ(longPressPanelSubSceneEnum);
        return longPressPanelParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZ(String enterFromWithSubScene) {
        Intrinsics.checkNotNullParameter(enterFromWithSubScene, "enterFromWithSubScene");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = enterFromWithSubScene;
        }
        return (String) callScope.getCallResult().value;
    }
}
