package X;

import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import com.ss.android.ugc.aweme.privacy.permissionpanel.items.normal.presenter.CloseFriendsNewPermissionPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DBJ, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DBJ implements InterfaceC2255701DAn {
    @Override // X.InterfaceC2255701DAn
    public final InterfaceC2255711DAo LIZ(C1DAR permissionItemParams, PermissionPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
        return new CloseFriendsNewPermissionPresenter(permissionItemParams, params);
    }
}
