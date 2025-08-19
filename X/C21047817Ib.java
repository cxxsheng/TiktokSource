package X;

import androidx.lifecycle.LiveData;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.medialink.ui.MediaMultiAnchorWindowV2;
import com.bytedance.android.livesdk.interactivity.medialink.ui.window.MediaMultiLinkAnchorWindowManager;
import com.bytedance.android.livesdk.interactivity.medialink.ui.window.UILayout;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Ib, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21047817Ib {
    public static final UILayout LIZ() {
        UILayout uILayoutLJI;
        C17JR.a4.getClass();
        C17JR c17jrLIZ = C17JM.LIZ();
        if (c17jrLIZ == null || (uILayoutLJI = c17jrLIZ.LJI()) == null) {
            return UILayout.Normal;
        }
        return uILayoutLJI;
    }

    public static final long LIZIZ() {
        LiveData<AbstractC20956016sl> liveDataLIZIZ;
        AbstractC20956016sl value;
        C17I8.LIZ.getClass();
        C20991116yQ c20991116yQLIZ = C17I5.LIZ();
        if (c20991116yQLIZ != null && (liveDataLIZIZ = c20991116yQLIZ.LIZIZ()) != null && (value = liveDataLIZIZ.getValue()) != null) {
            return value.LIZ;
        }
        return 0L;
    }

    public static final boolean LIZJ() {
        if (!LIZLLL()) {
            C17JG.X2.getClass();
            C17JG c17jgLIZ = C21049517Is.LIZ();
            if (c17jgLIZ == null || !c17jgLIZ.LJLJJLL(4)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean LIZLLL() {
        C17JG.X2.getClass();
        C17JG c17jgLIZ = C21049517Is.LIZ();
        if (c17jgLIZ != null && c17jgLIZ.LJLJJLL(256)) {
            return true;
        }
        return false;
    }

    public static boolean LJ() {
        String uid = C267270ASs.LIZIZ();
        Intrinsics.checkNotNullParameter(uid, "uid");
        InterfaceC21050917Jg.W3.getClass();
        InterfaceC21050917Jg interfaceC21050917JgLIZ = C21052017Jr.LIZ();
        if (interfaceC21050917JgLIZ != null) {
            return interfaceC21050917JgLIZ.LLILLJJLI(uid);
        }
        return false;
    }

    public static final int LJI() {
        MediaMultiLinkAnchorWindowManager mediaMultiLinkAnchorWindowManagerVf;
        ArrayList<MediaMultiAnchorWindowV2> arrayList;
        InterfaceC21044417Gt.X3.getClass();
        InterfaceC21044417Gt interfaceC21044417GtLIZ = C21044317Gs.LIZ();
        if (interfaceC21044417GtLIZ != null && (mediaMultiLinkAnchorWindowManagerVf = interfaceC21044417GtLIZ.vf()) != null && (arrayList = mediaMultiLinkAnchorWindowManagerVf.h) != null) {
            return arrayList.size();
        }
        return 0;
    }

    public static final boolean LJFF() {
        InterfaceC1162204Zt<Room> room;
        Room value;
        String strLIZIZ = C267270ASs.LIZIZ();
        String ownerUserIdString = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            ownerUserIdString = value.getOwnerUserIdString();
        }
        return Intrinsics.areEqual(strLIZIZ, ownerUserIdString);
    }
}
