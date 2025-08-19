package X;

import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.06ki, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1738906ki {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZ(String name, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!StringsKt__StringsKt.contains$default((CharSequence) name, ' ', false, 2, (Object) null)) {
            return name;
        }
        if (z) {
            String strSubstring = name.substring(StringsKt__StringsKt.indexOf$default((CharSequence) name, ' ', 0, false, 6, (Object) null), name.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        String strSubstring2 = name.substring(0, StringsKt__StringsKt.indexOf$default((CharSequence) name, ' ', 0, false, 6, (Object) null));
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring2;
    }

    @JvmStatic
    public static final void LIZIZ(DataCenter dataCenter, String str, boolean z) {
        String string;
        InterfaceC1702406ep<C1678306aw> interfaceC1702406epBl1;
        InterfaceC1702406ep<C1678306aw> interfaceC1702406epBl12;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("vs_screen_type", "landscape");
        if (Intrinsics.areEqual(str, "原画")) {
            string = "original";
        } else {
            if (str == null) {
                str = "";
            }
            String strLIZ = LIZ(str, true);
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = strLIZ.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            string = StringsKt__StringsKt.trim((CharSequence) lowerCase).toString();
        }
        linkedHashMap.put("vs_screen_clarity", string);
        linkedHashMap.put("vs_is_from_cast_screen", "0");
        if (z) {
            C1721806hx.LIZ(dataCenter).LIZLLL("screen_clarity_option_show", linkedHashMap, new Object[0]);
        } else {
            ReplayDataContext.Q.getClass();
            ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
            if (replayDataContextLIZIZ != null && (interfaceC1702406epBl1 = replayDataContextLIZIZ.bl1()) != null) {
                interfaceC1702406epBl1.LIZ(new ALambdaS887S0100000_3(linkedHashMap, (Map<String, String>) 386));
            }
        }
        ReplayDataContext.Q.getClass();
        ReplayDataContext replayDataContextLIZIZ2 = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ2 != null && (interfaceC1702406epBl12 = replayDataContextLIZIZ2.bl1()) != null) {
            interfaceC1702406epBl12.LIZ(new ALambdaS887S0100000_3(linkedHashMap, (Map<String, String>) 387));
        }
    }
}
