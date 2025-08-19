package X;

import com.bytedance.android.livesdk.message.model.MusicPanel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PZy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C651350PZy {
    public static InterfaceC651360PZz LIZ;

    public static void LIZIZ(String tag, Throwable throwable) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        InterfaceC651360PZz interfaceC651360PZz = LIZ;
        if (interfaceC651360PZz != null) {
            interfaceC651360PZz.LJIIL(tag, throwable);
        }
    }

    public static void LIZJ(MusicPanel musicPanel, String fromRequestType, String enterFrom, String str) {
        Intrinsics.checkNotNullParameter(fromRequestType, "fromRequestType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        InterfaceC651360PZz interfaceC651360PZz = LIZ;
        if (interfaceC651360PZz != null) {
            interfaceC651360PZz.LJII(musicPanel, fromRequestType, enterFrom, null, str);
        }
    }

    public static void LIZ(long j, Integer num, String liveType, String roomType, String buttonActionType, String userType, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        Intrinsics.checkNotNullParameter(roomType, "roomType");
        Intrinsics.checkNotNullParameter(buttonActionType, "buttonActionType");
        Intrinsics.checkNotNullParameter(userType, "userType");
        InterfaceC651360PZz interfaceC651360PZz = LIZ;
        if (interfaceC651360PZz != null) {
            interfaceC651360PZz.LJIILL(j, num, liveType, roomType, buttonActionType, userType, str, str2, str3);
        }
    }
}
