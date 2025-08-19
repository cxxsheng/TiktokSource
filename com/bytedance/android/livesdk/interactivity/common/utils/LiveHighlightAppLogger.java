package com.bytedance.android.livesdk.interactivity.common.utils;

import X.C1577000r1z;
import java.util.HashMap;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS19S2000000_5;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use PinContainerAppLogger")
/* loaded from: classes51.dex */
public final class LiveHighlightAppLogger extends C1577000r1z {
    public static final LiveHighlightAppLogger LIZ = new LiveHighlightAppLogger();

    @JvmStatic
    public static final void LIZJ(final int i) {
        final String str = "auto";
        LiveHighlightAppLogger liveHighlightAppLogger = LIZ;
        Function1<HashMap<String, String>, Unit> function1 = new Function1<HashMap<String, String>, Unit>() { // from class: com.bytedance.android.livesdk.interactivity.common.utils.LiveHighlightAppLogger$sendCommentOnWallPagerChange$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HashMap<String, String> map) {
                HashMap<String, String> sendEvent = map;
                Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
                sendEvent.put("change_type", str);
                sendEvent.put("reply_num", String.valueOf(i));
                return Unit.INSTANCE;
            }
        };
        liveHighlightAppLogger.getClass();
        C1577000r1z.LIZ("livesdk_reply_comment_on_wall_change", function1);
    }

    @JvmStatic
    public static final void LIZLLL(String str, String sendUserType) {
        Intrinsics.checkNotNullParameter(sendUserType, "sendUserType");
        LiveHighlightAppLogger liveHighlightAppLogger = LIZ;
        ALambdaS19S2000000_5 aLambdaS19S2000000_5 = new ALambdaS19S2000000_5(str, sendUserType, 0);
        liveHighlightAppLogger.getClass();
        C1577000r1z.LIZ("livesdk_video_comment_pin_success", aLambdaS19S2000000_5);
    }
}
