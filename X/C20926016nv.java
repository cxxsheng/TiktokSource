package X;

import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerLeaveContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16nv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20926016nv {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final int LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        switch (str.hashCode()) {
            case -1440118544:
                if (str.equals("leave_for_apply")) {
                    return 4;
                }
                break;
            case -1250551599:
                if (str.equals("receive_link_message_2")) {
                    return 5;
                }
                break;
            case -1250551592:
                if (str.equals("receive_link_message_9")) {
                    return 4;
                }
                break;
            case -1221226623:
                if (str.equals("leave_for_random")) {
                    return 4;
                }
                break;
            case -413114405:
                if (str.equals("close_icon_disconnect")) {
                    return 3;
                }
                break;
            case -265223428:
                if (str.equals("random_link_finish")) {
                    return 4;
                }
                break;
            case 406337293:
                if (str.equals("rtc_start_error")) {
                    return 4;
                }
                break;
            case 842434370:
                if (str.equals("unusual_close")) {
                    return 5;
                }
                break;
            case 850524161:
                if (str.equals("unusual_leave")) {
                    return 5;
                }
                break;
            case 896262826:
                if (str.equals("rtc_error")) {
                    return 4;
                }
                break;
            case 1668666719:
                if (str.equals("ceiling_view_leave")) {
                    return 3;
                }
                break;
        }
        return LinkerLeaveContent.LeaveSource.AnchorLeaveSourceUnknown.ordinal();
    }
}
