package X;

import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import java.util.List;

/* renamed from: X.0Pep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C654360Pep implements InterfaceC650460PWn {
    public final /* synthetic */ C654330Pem LIZ;

    @Override // X.InterfaceC650460PWn
    public final boolean isAudienceLinkEngineOn() {
        return false;
    }

    @Override // X.InterfaceC650460PWn
    public final List<LinkPlayerInfo> getOnlineUserList() {
        return this.LIZ.LIZJ.getFeedGuestList();
    }

    public C654360Pep(C654330Pem c654330Pem) {
        this.LIZ = c654330Pem;
    }
}
