package X;

import com.bytedance.android.live.api.IRoomIntroLabel;
import com.bytedance.android.live.base.model.message.IRoomIntroMessage;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0odU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484930odU {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(IRoomIntroLabel iRoomIntroLabel) {
        String strValueOf = String.valueOf(iRoomIntroLabel.getType());
        String labelText = iRoomIntroLabel.getLabelText();
        if (labelText == null) {
            labelText = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strValueOf);
        sb.append('_');
        sb.append(labelText);
        return StringBuilderCache.release(sb);
    }

    public static String LIZIZ(List list) {
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            String strRelease = "";
            while (it.hasNext()) {
                IRoomIntroLabel iRoomIntroLabel = (IRoomIntroLabel) it.next();
                if (strRelease.length() == 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append(LIZ(iRoomIntroLabel));
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append('|');
                    sb2.append(LIZ(iRoomIntroLabel));
                    strRelease = StringBuilderCache.release(sb2);
                }
            }
            return strRelease;
        }
        return null;
    }

    public static boolean LIZJ(IRoomIntroMessage message, int i) {
        Intrinsics.checkNotNullParameter(message, "message");
        for (Object obj : message.getLabelV2()) {
            if (((IRoomIntroLabel) obj).getType() == i) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }
}
