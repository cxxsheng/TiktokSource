package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longervideo.service.LandscapeListData;

/* renamed from: X.0twK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1688810twK implements InterfaceC2382109Ey {
    public final /* synthetic */ Aweme LIZ;
    public final /* synthetic */ FragmentActivity LIZIZ;

    @Override // X.InterfaceC2382109Ey
    public final void onDestroy() {
    }

    @Override // X.InterfaceC2382109Ey
    public final void onPause() {
    }

    @Override // X.InterfaceC2382109Ey
    public final void onResume() {
    }

    @Override // X.InterfaceC2382109Ey
    public final void onStart() {
    }

    @Override // X.InterfaceC2382109Ey
    public final void onStop() {
    }

    @Override // X.InterfaceC2382109Ey
    public final void onCreate() {
        String aid = this.LIZ.getAid();
        if (aid != null) {
            C1B5V.LIZLLL(this.LIZIZ, aid);
        }
    }

    public C1688810twK(FragmentActivity fragmentActivity, Aweme aweme) {
        this.LIZ = aweme;
        this.LIZIZ = fragmentActivity;
    }

    @Override // X.InterfaceC2382109Ey
    public final void LIZ(LandscapeListData landscapeListData, LandscapeListData landscapeListData2) {
        Aweme awemeLIZ;
        String aid;
        if (landscapeListData != null && (awemeLIZ = landscapeListData.LIZ()) != null && (aid = awemeLIZ.getAid()) != null) {
            C1B5V.LJ(this.LIZIZ, aid);
        }
    }
}
