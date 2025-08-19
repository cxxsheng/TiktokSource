package X;

import androidx.lifecycle.LiveData;
import com.bytedance.android.live.revlink.impl.mergepk.pkmulti.PkMultiDataContext;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUserList;
import com.bytedance.android.livesdk.link.model.IAudioPunishInfo;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16lT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20910816lT extends C1627510sLS implements InterfaceC20908616l7, InterfaceC20898516jU, InterfaceC304850BqS {
    public final PkMultiDataContext b;

    @Override // X.InterfaceC20908616l7
    public final void F6(C20911216lX params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.b.F6(params);
    }

    @Override // X.InterfaceC20908616l7
    public final Map<String, String> Mb0() {
        return this.b.Mb0();
    }

    @Override // X.InterfaceC304850BqS
    public final int VK() {
        return this.b.VK();
    }

    @Override // X.InterfaceC20908616l7
    public final void dS(IAnchorLinkUserList iAnchorLinkUserList, boolean z) {
        this.b.dS(iAnchorLinkUserList, z);
    }

    @Override // X.InterfaceC20908616l7
    public final int gS0() {
        return this.b.gS0();
    }

    @Override // X.InterfaceC20908616l7
    public final Pair<List<String>, List<String>> nN() {
        return this.b.nN();
    }

    @Override // X.InterfaceC304850BqS
    public final boolean po0() {
        return this.b.po0();
    }

    @Override // X.InterfaceC20908616l7
    public final HashMap<String, Integer> D51() {
        return this.b.n;
    }

    @Override // X.InterfaceC20898516jU, X.InterfaceC304850BqS
    public final boolean E4() {
        return this.b.E4();
    }

    @Override // X.InterfaceC20908616l7
    public final C20870716f0 EE() {
        return this.b.f6085m;
    }

    @Override // X.InterfaceC20908616l7
    public final Pair<List<String>, List<String>> II() {
        return this.b.II();
    }

    @Override // X.InterfaceC20908616l7
    public final void LLJJIJI() {
        this.b.u = true;
    }

    @Override // X.InterfaceC20908616l7
    public final boolean PE() {
        return this.b.f6086t;
    }

    @Override // X.InterfaceC304850BqS
    public final boolean Rd0() {
        return this.b.Rd0();
    }

    @Override // X.InterfaceC20908616l7
    public final String aS0() {
        return this.b.r;
    }

    @Override // X.InterfaceC20908616l7
    public final C20911216lX cR0() {
        return this.b.w;
    }

    @Override // X.InterfaceC20908616l7
    public final LiveData<List<InterfaceC20899116ja>> ei() {
        return this.b.k;
    }

    @Override // X.InterfaceC20908616l7
    public final String getInviteModeStatus() {
        return this.b.s;
    }

    @Override // X.InterfaceC20908616l7
    public final Map<String, Long> j0() {
        return this.b.B;
    }

    @Override // X.InterfaceC20908616l7
    public final C20974916vo ll0() {
        return this.b.y;
    }

    @Override // X.InterfaceC20908616l7
    public final boolean qd() {
        return this.b.o;
    }

    @Override // X.InterfaceC20908616l7
    public final C20909616lH t90() {
        return this.b.q;
    }

    @Override // X.InterfaceC20908616l7, X.InterfaceC20898516jU
    public final boolean xi() {
        return this.b.xi();
    }

    @Override // X.InterfaceC20908616l7
    public final boolean ye0() {
        return this.b.u;
    }

    @Override // X.InterfaceC20908616l7
    public final void OF(boolean z) {
        this.b.f6086t = z;
    }

    public C20910816lT(PkMultiDataContext pkMultiDataContext) {
        Intrinsics.checkNotNullParameter(pkMultiDataContext, "pkMultiDataContext");
        this.b = pkMultiDataContext;
    }

    @Override // X.InterfaceC20908616l7
    public final void aV0(IAudioPunishInfo audioPunishInfo) {
        Intrinsics.checkNotNullParameter(audioPunishInfo, "audioPunishInfo");
        this.b.getClass();
    }
}
