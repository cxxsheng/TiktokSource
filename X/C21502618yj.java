package X;

import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18yj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21502618yj {
    @JvmStatic
    public static final void LIZIZ(String str, JSONObject jSONObject) {
        InterfaceC21502718yk interfaceC21502718yk;
        C190B c190bLIZ = C21505118z8.LIZ.LIZ();
        if (c190bLIZ != null && (interfaceC21502718yk = c190bLIZ.LIZIZ) != null) {
            interfaceC21502718yk.sendLogV3(str, jSONObject);
        }
    }

    @JvmStatic
    public static final void LIZJ(String trackLabel, List<String> list, Long l, String str, String str2, String str3) {
        InterfaceC21502718yk interfaceC21502718yk;
        Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
        C190B c190bLIZ = C21505118z8.LIZ.LIZ();
        if (c190bLIZ != null && (interfaceC21502718yk = c190bLIZ.LIZIZ) != null) {
            interfaceC21502718yk.track(trackLabel, list, l, str);
        }
    }

    @JvmStatic
    public static final void LIZ(String str, String str2, String str3, String str4, String str5, String str6, String str7, JSONObject jSONObject, JSONObject jSONObject2) {
        InterfaceC21502718yk interfaceC21502718yk;
        C190B c190bLIZ = C21505118z8.LIZ.LIZ();
        if (c190bLIZ != null && (interfaceC21502718yk = c190bLIZ.LIZIZ) != null) {
            interfaceC21502718yk.LIZ(str, str2, str3, str4, str5, str6, str7, jSONObject, jSONObject2);
        }
    }
}
