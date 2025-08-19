package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.06vk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1807306vk {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(int i, int i2) {
        return (i & i2) == i2;
    }

    public static int LIZIZ(IRoom iRoom, boolean z) {
        String anchorAbValue;
        Integer intOrNull;
        if (iRoom == null || !C0C6V.LIZ(iRoom, z) || iRoom == null || (anchorAbValue = iRoom.getAnchorAbValue("multi_link_biz_access_backup_sei_config")) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(anchorAbValue)) == null) {
            return 0;
        }
        return intOrNull.intValue();
    }
}
