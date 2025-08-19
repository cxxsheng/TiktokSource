package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v7M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1734090v7M {
    public static final String LIZ(String str, String str2, String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        String strLIZJ = C579200Mgt.LIZJ("title.content.red_packet", null, str, str2, conversationId, null, 34);
        if (strLIZJ == null) {
            return "";
        }
        return strLIZJ;
    }

    public static final String LIZIZ(String str, String str2, String str3) {
        String strLIZJ = C579200Mgt.LIZJ("member.name.red_packet", null, str, str2, str3, null, 34);
        if (strLIZJ == null) {
            return "";
        }
        return strLIZJ;
    }
}
