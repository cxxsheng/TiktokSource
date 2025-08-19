package X;

import com.bytedance.android.livesdk.log.model.FollowLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Ll, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21056617Ll implements InterfaceC20923216nT {
    public final FollowLog LIZ = new FollowLog(-1);

    @Override // X.InterfaceC20923216nT
    public final void LIZJ() {
        this.LIZ.setFollowSource("live");
    }

    @Override // X.InterfaceC20923216nT
    public final void isAnchor() {
        this.LIZ.setIsAnchor(1);
    }

    @Override // X.InterfaceC20923216nT
    public final void LIZ(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.LIZ.setFollowUserIdStr(userId);
    }

    @Override // X.InterfaceC20923216nT
    public final void LIZIZ(String scene, String followTarget, String isCurrentAnchor) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(followTarget, "followTarget");
        Intrinsics.checkNotNullParameter(isCurrentAnchor, "isCurrentAnchor");
        this.LIZ.setFollowScene(scene, followTarget, isCurrentAnchor);
    }
}
