package com.bytedance.android.livesdk.interactivity.pin.container.v2.utils;

import X.C1577000r1z;
import X.C1595150rVG;
import X.InterfaceC1595350rVa;
import com.bytedance.android.livesdk.interactivity.api.pin.container.PinType;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S0310200_32;
import kotlin.jvm.internal.ALambdaS100S0110000_32;
import kotlin.jvm.internal.ALambdaS1S1310100_32;
import kotlin.jvm.internal.ALambdaS60S1300000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PinContainerAppLogger extends C1577000r1z {
    public static final PinContainerAppLogger LIZ = new PinContainerAppLogger();

    public static void LIZLLL(boolean z, PinType pinType) {
        C1577000r1z.LIZ("livesdk_comment_pin_popup_window_click", new ALambdaS100S0110000_32(z, pinType, 8));
    }

    public static void LJ(boolean z, PinType pinType) {
        C1577000r1z.LIZ("livesdk_comment_pin_popup_window_show", new ALambdaS100S0110000_32(z, pinType, 9));
    }

    @JvmStatic
    public static final void LIZJ(final C1595150rVG<?> pinEvent, final boolean z, final boolean z2, final List<? extends InterfaceC1595350rVa> injectors) {
        Intrinsics.checkNotNullParameter(pinEvent, "pinEvent");
        Intrinsics.checkNotNullParameter(injectors, "injectors");
        PinContainerAppLogger pinContainerAppLogger = LIZ;
        Function1<HashMap<String, String>, Unit> function1 = new Function1<HashMap<String, String>, Unit>() { // from class: com.bytedance.android.livesdk.interactivity.pin.container.v2.utils.PinContainerAppLogger$logClickPin$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HashMap<String, String> map) {
                String str;
                String str2;
                HashMap<String, String> sendEvent = map;
                Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
                sendEvent.put("pin_type", pinEvent.LIZ.getDesc());
                sendEvent.put("comment_id", String.valueOf(pinEvent.LIZJ));
                if (z) {
                    str = "anchor";
                } else {
                    str = "admin";
                }
                sendEvent.put("user_type", str);
                boolean z3 = z;
                String str3 = ProfileManager.VERSION;
                if (!z3) {
                    str2 = "0";
                } else {
                    str2 = ProfileManager.VERSION;
                }
                sendEvent.put("is_anchor", str2);
                if (!z2) {
                    str3 = "0";
                }
                sendEvent.put("is_special_screen", str3);
                List<InterfaceC1595350rVa> list = injectors;
                C1595150rVG<?> c1595150rVG = pinEvent;
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1595350rVa) it.next()).LJFF(c1595150rVG, sendEvent);
                }
                return Unit.INSTANCE;
            }
        };
        pinContainerAppLogger.getClass();
        C1577000r1z.LIZ("livesdk_comment_pin", function1);
    }

    public static void LJI(PinType pinType, String changeType, List injectors, HighlightItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        Intrinsics.checkNotNullParameter(injectors, "injectors");
        C1577000r1z.LIZ("livesdk_comment_on_wall_change", new ALambdaS60S1300000_32(pinType, (PinType) changeType, (String) injectors, (List<? extends InterfaceC1595350rVa>) item, (HighlightItem) 3));
    }

    public static void LJII(PinType pinType, long j, boolean z, long j2, List injectors, HighlightItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(injectors, "injectors");
        C1577000r1z.LIZ("livesdk_comment_on_wall_review_duration", new ALambdaS0S0310200_32(pinType, j, z, j2, injectors, item, 1));
    }

    @JvmStatic
    public static final void LJIIIIZZ(PinType pinType, long j, String commentContent, boolean z, List injectors, HighlightItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(commentContent, "commentContent");
        Intrinsics.checkNotNullParameter(injectors, "injectors");
        PinContainerAppLogger pinContainerAppLogger = LIZ;
        ALambdaS1S1310100_32 aLambdaS1S1310100_32 = new ALambdaS1S1310100_32(pinType, j, commentContent, z, injectors, item, 1);
        pinContainerAppLogger.getClass();
        C1577000r1z.LIZ("livesdk_comment_on_wall", aLambdaS1S1310100_32);
    }

    public static void LJFF(final PinType pinType, final long j, final String commentContent, final boolean z, final String deleteWay, final List injectors, final HighlightItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(commentContent, "commentContent");
        Intrinsics.checkNotNullParameter(deleteWay, "deleteWay");
        Intrinsics.checkNotNullParameter(injectors, "injectors");
        C1577000r1z.LIZ("livesdk_comment_delete_v2", new Function1<HashMap<String, String>, Unit>() { // from class: com.bytedance.android.livesdk.interactivity.pin.container.v2.utils.PinContainerAppLogger$logPinItemDeleted$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HashMap<String, String> map) {
                String str;
                String str2;
                HashMap<String, String> sendEvent = map;
                Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
                PinType pinType2 = pinType;
                if (pinType2 == null) {
                    pinType2 = PinType.Unknown;
                }
                sendEvent.put("pin_type", pinType2.getDesc());
                sendEvent.put("comment_id", String.valueOf(j));
                String str3 = commentContent;
                str3.toString();
                sendEvent.put("comment_content", str3);
                if (z) {
                    str = "anchor";
                } else {
                    str = "admin";
                }
                sendEvent.put("user_type", str);
                if (z) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                sendEvent.put("is_anchor", str2);
                sendEvent.put("delete_way", deleteWay);
                List<InterfaceC1595350rVa> list = injectors;
                HighlightItem highlightItem = item;
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1595350rVa) it.next()).LIZIZ(highlightItem, sendEvent);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
