package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.link.data.RevPkResult;
import com.bytedance.android.live.link.data.RevPkState;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiRtcInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CMV, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CMV implements C0C5U, C0CMU {
    public final C0CMU LIZ;

    @Override // X.C0CMU
    public final C1479660oUz Bc() {
        return this.LIZ.Bc();
    }

    @Override // X.C0CMU
    public final void Cc(boolean z, Boolean bool, List list, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ.Cc(z, bool, list, tag);
    }

    @Override // X.C0CMU
    public final RevPkResult Dc() {
        return this.LIZ.Dc();
    }

    @Override // X.C0CMU
    public final long Ec() {
        return this.LIZ.Ec();
    }

    @Override // X.C0CMU
    public final String LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // X.C0CMU
    public final Room LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // X.C0CMU
    public final void LIZJ(Observer<Long> newObserver) {
        Intrinsics.checkNotNullParameter(newObserver, "newObserver");
        this.LIZ.LIZJ(newObserver);
    }

    @Override // X.C0CMU
    public final void LIZLLL(Observer<Long> newObserver) {
        Intrinsics.checkNotNullParameter(newObserver, "newObserver");
        this.LIZ.LIZLLL(newObserver);
    }

    @Override // X.C0C5U, X.C0CMU
    public final void LJI(Observer<RevPkState> newObserver) {
        Intrinsics.checkNotNullParameter(newObserver, "newObserver");
        this.LIZ.LJI(newObserver);
    }

    @Override // X.C0C5U, X.C0CMU
    public final void LJIIIIZZ(Observer<RevPkState> newObserver) {
        Intrinsics.checkNotNullParameter(newObserver, "newObserver");
        this.LIZ.LJIIIIZZ(newObserver);
    }

    @Override // X.C0CMU
    public final void LJIIIZ(FragmentActivity fragmentActivity) {
        this.LIZ.LJIIIZ(fragmentActivity);
    }

    @Override // X.C0CMU
    public final boolean LJJLI() {
        return this.LIZ.LJJLI();
    }

    @Override // X.C0CMU
    public final void LJJLIIIJ() {
        this.LIZ.LJJLIIIJ();
    }

    @Override // X.C0CMU
    public final MultiLiveCoreInfo LLLLLLIL() {
        return this.LIZ.LLLLLLIL();
    }

    @Override // X.C0CMU
    public final MultiRtcInfo T2() {
        return this.LIZ.T2();
    }

    @Override // X.C0CMU
    public final InterfaceC304830BqQ U2() {
        return this.LIZ.U2();
    }

    @Override // X.C0CMU
    public final User V2() {
        return this.LIZ.V2();
    }

    @Override // X.C0CMU
    public final void W2(boolean z) {
        this.LIZ.W2(z);
    }

    @Override // X.C0CMU
    public final void X2(boolean z) {
        this.LIZ.X2(z);
    }

    @Override // X.C0CMU
    public final String getInviteMode() {
        return this.LIZ.getInviteMode();
    }

    @Override // X.C0CMU
    public final HashMap<String, String> h1(String targetUid) {
        Intrinsics.checkNotNullParameter(targetUid, "targetUid");
        return this.LIZ.h1(targetUid);
    }

    @Override // X.C0C5U, X.C0CMU
    public final C316830CNi LJ() {
        return this.LIZ.LJ();
    }

    @Override // X.C0C5U, X.C0CMU
    public final int LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // X.C0C5U, X.C0CMU
    public final RevPkState LJII() {
        return this.LIZ.LJII();
    }

    @Override // X.C0C5U, X.C0CMU
    public final boolean isMatching() {
        return this.LIZ.isMatching();
    }

    public C0CMV(C0CMU compat) {
        Intrinsics.checkNotNullParameter(compat, "compat");
        this.LIZ = compat;
    }
}
