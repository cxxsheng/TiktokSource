package X;

import com.bytedance.android.livesdk.livecommerce.event.refactor.EntranceShowStatusByRoomState;
import com.bytedance.android.livesdk.livecommerce.event.refactor.ReportWhenEnter;
import com.bytedance.android.livesdk.livecommerce.event.refactor.RequestLivePromotions;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OXg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C625170OXg {
    public final InterfaceC626400Oap LIZ;
    public InterfaceC637510Osk<Integer> LIZIZ;
    public InterfaceC637510Osk<Integer> LIZJ;
    public InterfaceC637510Osk<String> LIZLLL;
    public InterfaceC637510Osk<String> LJ;
    public InterfaceC637510Osk<Integer> LJFF;
    public InterfaceC637510Osk<Integer> LJI;
    public InterfaceC637510Osk<Integer> LJII;
    public InterfaceC637510Osk<Integer> LJIIIIZZ;
    public InterfaceC637510Osk<Integer> LJIIIZ;
    public InterfaceC637510Osk<Integer> LJIIJ;

    public final void LIZ(EntranceShowStatusByRoomState value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZLLL = value;
    }

    public final void LIZIZ(ReportWhenEnter value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJFF = value;
    }

    public final void LIZJ(RequestLivePromotions value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJIIIIZZ = value;
    }

    public C625170OXg(C632010Ojs shared) {
        Intrinsics.checkNotNullParameter(shared, "shared");
        this.LIZ = shared;
        this.LIZIZ = new C637450Ose(null);
        this.LIZJ = new C637470Osg(null);
        this.LIZLLL = EntranceShowStatusByRoomState.NO;
        this.LJ = new C637440Osd(0);
        this.LJFF = ReportWhenEnter.NO;
        this.LJI = new C637460Osf(null);
        this.LJII = new C637480Osh(null);
        this.LJIIIIZZ = RequestLivePromotions.NO;
        this.LJIIIZ = new C637490Osi(null);
        this.LJIIJ = new C637500Osj(null);
    }
}
