package X;

import Y.AObjectS154S0100000_16;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RWB, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RWB implements InterfaceC700170RRs, StickerViewStateListener, InterfaceC1826580xWX {
    public final FragmentActivity a;
    public final LifecycleOwner b;
    public final InterfaceC700130RRo c;
    public final IStickerMob d;
    public final InterfaceC708930Rke e;
    public final C1827240xXb f;
    public final C0RWE g;
    public C0RWC h;
    public Effect i;
    public C700330RSi j;
    public boolean k;

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJI(StickerViewStateListener.AnimateState state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJIILLIIL() {
    }

    @Override // X.InterfaceC1826580xWX
    public final boolean isShow() {
        return this.k;
    }

    @Override // X.InterfaceC700170RRs
    public final int getPriority() {
        return C700190RRu.LIZ();
    }

    @Override // X.InterfaceC1826580xWX
    public final void LJJIIZ() {
        C0RWC c0rwc = this.h;
        if (c0rwc != null) {
            c0rwc.LIZLLL(false);
            this.k = false;
        }
    }

    @Override // X.InterfaceC1826580xWX
    public final void LJIL() {
        C0RWC c0rwc;
        if (Intrinsics.areEqual(this.c.getCurrentEffect(), this.i) && (c0rwc = this.h) != null) {
            c0rwc.LIZLLL(true);
            this.k = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LIZIZ(View stickerView) {
        Intrinsics.checkNotNullParameter(stickerView, "stickerView");
        C0RWC c0rwc = new C0RWC(this.a, this.b, stickerView, this.c, this.e, this.g, this.f);
        this.h = c0rwc;
        c0rwc.LIZIZ.b = this.d;
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJII(StickerViewStateListener.AnimateState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (!this.k && C0RQX.LJJII(this.i)) {
            LJIL();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d6  */
    @Override // X.InterfaceC700170RRs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse LJJIJLIJ(X.C0RFV r10, X.C0R8K r11) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0RWB.LJJIJLIJ(X.0RFV, X.0R8K):com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse");
    }

    public C0RWB(AppCompatActivity activity, LifecycleOwner lifecycleOwner, InterfaceC700130RRo stickerDataManager, C699750RQc stickerMobHelper, C1370200leR tagHandler, C1827240xXb configure, C703330Rbc multiStickerListViewModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(stickerMobHelper, "stickerMobHelper");
        Intrinsics.checkNotNullParameter(tagHandler, "tagHandler");
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(multiStickerListViewModel, "multiStickerListViewModel");
        this.a = activity;
        this.b = lifecycleOwner;
        this.c = stickerDataManager;
        this.d = stickerMobHelper;
        this.e = tagHandler;
        this.f = configure;
        this.g = multiStickerListViewModel;
        multiStickerListViewModel.getListData().observe(lifecycleOwner, new AObjectS154S0100000_16(this, 50));
    }
}
