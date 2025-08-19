package X;

import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelScene;
import java.util.Iterator;

/* renamed from: X.1DB7, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DB7 {
    public static final boolean LIZ(int i) {
        if (i != PermissionItemType.CLOSE_FRIENDS.getValue() && i != PermissionItemType.FRIEND_AND_MUTUAL_CLOSE_FRIENDS.getValue() && i != PermissionItemType.FRIEND_AND_ONE_WAY_CLOSE_FRIENDS.getValue()) {
            return false;
        }
        return true;
    }

    public static final PermissionItemType LIZIZ(int i) {
        PermissionItemType next;
        Iterator<PermissionItemType> it = PermissionItemType.getEntries().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.getValue() == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        PermissionItemType permissionItemType = next;
        if (permissionItemType == null) {
            return PermissionItemType.NONE;
        }
        return permissionItemType;
    }

    public static final PermissionPanelScene LIZJ(int i) {
        PermissionPanelScene next;
        Iterator<PermissionPanelScene> it = PermissionPanelScene.getEntries().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.getValue() == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        PermissionPanelScene permissionPanelScene = next;
        if (permissionPanelScene == null) {
            return PermissionPanelScene.PUBLISH;
        }
        return permissionPanelScene;
    }
}
