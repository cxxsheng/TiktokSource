package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.sticker.repository.params.StickerPanelInfoFetcherRequest;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RGU, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RGU extends C0RSZ {
    public final LifecycleOwner l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC700130RRo f2067m;

    @Override // X.C0RSZ, com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0RSZ, X.InterfaceC700250RSa
    public final void wf0(StickerPanelInfoFetcherRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.f2067m.LJJIJIIJIL().LJIIIZ().LJIJ(true, true, null, false, null, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0RGU(LifecycleOwner lifecycleOwner, InterfaceC700130RRo stickerDataManager, C689270Qu2 monitor) {
        super(lifecycleOwner, stickerDataManager, monitor);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        this.l = lifecycleOwner;
        this.f2067m = stickerDataManager;
    }
}
