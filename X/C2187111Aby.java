package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1Aby, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2187111Aby {
    public static final /* synthetic */ int LIZ = 0;

    public static C2187201Ac7 LIZ(JsonObject color) {
        Intrinsics.checkNotNullParameter(color, "color");
        try {
            if (!color.has("key")) {
                return null;
            }
            String asString = color.get("key").getAsString();
            Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
            C2187201Ac7 c2187201Ac7 = new C2187201Ac7(asString);
            String asString2 = color.get("left").getAsString();
            Intrinsics.checkNotNullExpressionValue(asString2, "getAsString(...)");
            c2187201Ac7.LIZIZ = C619890OCy.LIZ(StringsKt__StringsKt.split$default((CharSequence) asString2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
            String asString3 = color.get("center").getAsString();
            Intrinsics.checkNotNullExpressionValue(asString3, "getAsString(...)");
            c2187201Ac7.LIZJ = C619890OCy.LIZ(StringsKt__StringsKt.split$default((CharSequence) asString3, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
            String asString4 = color.get("right").getAsString();
            Intrinsics.checkNotNullExpressionValue(asString4, "getAsString(...)");
            c2187201Ac7.LIZLLL = C619890OCy.LIZ(StringsKt__StringsKt.split$default((CharSequence) asString4, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
            if (color.has("metal")) {
                c2187201Ac7.LJ = color.get("metal").getAsBoolean();
            }
            if (color.has("passSlider")) {
                c2187201Ac7.LJFF = color.get("passSlider").getAsBoolean();
            }
            return c2187201Ac7;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.log1.mo.pro239", "c", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
            return null;
        }
    }
}
