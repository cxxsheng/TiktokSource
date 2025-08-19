package X;

import android.view.View;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DAk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2255671DAk implements C0WTE {
    public final PermissionPanelParams LIZ;

    public int LIZJ() {
        return -1;
    }

    @Override // X.C0WTE
    public void onCreate() {
    }

    @Override // X.C0WTE
    public void onDestroyView() {
    }

    @Override // X.C0WTE
    public void onStart() {
    }

    @Override // X.C0WTE
    public void onStop() {
    }

    @Override // X.C0WTE
    public void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public AbstractC2255671DAk(PermissionPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
    }
}
