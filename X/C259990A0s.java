package X;

import com.bytedance.android.livesdk.chatroom.model.RoomTextBgStyle;
import com.bytedance.android.livesdk.message.model.RoomTextBg;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0A0s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C259990A0s {
    public static C260000A0t LIZ(RoomTextBg syncData) {
        Collection arrayList;
        Intrinsics.checkNotNullParameter(syncData, "syncData");
        C260000A0t c260000A0t = new C260000A0t();
        c260000A0t.LIZ = syncData.getTitle();
        String description = syncData.getDescription();
        if (description == null || (arrayList = StringsKt__StringsKt.split$default((CharSequence) description, new String[]{"\n"}, false, 0, 6, (Object) null)) == null) {
            arrayList = new ArrayList();
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        int i = 1;
        do {
            arrayList2.add("");
            i++;
        } while (i < 7);
        c260000A0t.LIZIZ = arrayList2;
        C260010A0u c260010A0uLIZIZ = LIZIZ(syncData.getTitleStyle());
        if (c260010A0uLIZIZ == null) {
            c260010A0uLIZIZ = new C260010A0u(18L, 29);
        }
        c260000A0t.LIZJ = c260010A0uLIZIZ;
        C260010A0u c260010A0uLIZIZ2 = LIZIZ(syncData.getDescriptionStyle());
        if (c260010A0uLIZIZ2 == null) {
            c260010A0uLIZIZ2 = new C260010A0u(0L, 31);
        }
        c260000A0t.LIZLLL = c260010A0uLIZIZ2;
        c260000A0t.LJ = syncData.getShowId();
        return c260000A0t;
    }

    public static C260010A0u LIZIZ(RoomTextBgStyle roomTextBgStyle) {
        int i;
        boolean z;
        if (roomTextBgStyle == null) {
            return null;
        }
        long algin = roomTextBgStyle.getAlgin();
        if (algin == 0) {
            i = 3;
        } else if (algin != 1 && algin == 2) {
            i = 5;
        } else {
            i = 17;
        }
        if (roomTextBgStyle.getScroll() == 1) {
            z = true;
        } else {
            z = false;
        }
        long fontSize = roomTextBgStyle.getFontSize();
        String fontColor = roomTextBgStyle.getFontColor();
        if (fontColor == null) {
            fontColor = "#FFFFFF";
        }
        return new C260010A0u(i, fontColor, fontSize, roomTextBgStyle.getScrollSpeed(), z);
    }
}
