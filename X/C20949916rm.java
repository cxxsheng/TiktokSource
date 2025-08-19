package X;

import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16rm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20949916rm implements InterfaceC20950216rp, InterfaceC20973716vc {
    public final InterfaceC20901616jz LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final AnchorLinkUserCenterV2 LIZLLL;
    public final InterfaceC20923716nY LJ;
    public final CompositeDisposable LJFF;
    public final NextLiveData<Boolean> LJI;

    @Override // X.InterfaceC20973716vc
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC20950216rp
    public final NextLiveData<Boolean> LLLILZLLLI() {
        throw null;
    }

    @Override // X.InterfaceC20973716vc
    public final void detach() {
        this.LJFF.clear();
    }

    public C20949916rm(InterfaceC20901616jz context, String str, String str2, AnchorLinkUserCenterV2 userCenter, InterfaceC20923716nY interfaceC20923716nY) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userCenter, "userCenter");
        this.LIZ = context;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = userCenter;
        this.LJ = interfaceC20923716nY;
        this.LJFF = new CompositeDisposable();
        NextLiveData<Boolean> nextLiveData = new NextLiveData<>();
        nextLiveData.setValue(Boolean.FALSE);
        this.LJI = nextLiveData;
    }
}
