package X;

import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Tp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19549011Tp {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        String ownerUserId;
        String currentUserId = HostProxy.getHostService().getUserService().user().getCurrentUserId();
        currentUserId.toString();
        Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
        if (roomLIZJ == null || (ownerUserId = roomLIZJ.getOwnerUserId()) == null) {
            ownerUserId = "";
        }
        return Intrinsics.areEqual(ownerUserId, currentUserId);
    }
}
