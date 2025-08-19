package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.toolbarservice.api.IToolbarPlatformService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sEJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1623080sEJ implements InterfaceC1623130sEO {
    public static final C1623080sEJ LIZIZ = new C1623080sEJ();
    public final /* synthetic */ InterfaceC1623130sEO LIZ = ((IToolbarPlatformService) ServiceManager.LJIIJ(IToolbarPlatformService.class)).getBottomToolbarLogImpl();

    @Override // X.InterfaceC1623130sEO
    public final String LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // X.InterfaceC1623130sEO
    public final int LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // X.InterfaceC1623130sEO
    public final String LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // X.InterfaceC1623130sEO
    public final Disposable LIZLLL(int i, Function1<? super Integer, Boolean> checkFunc) {
        Intrinsics.checkNotNullParameter(checkFunc, "checkFunc");
        return this.LIZ.LIZLLL(i, checkFunc);
    }

    @Override // X.InterfaceC1623130sEO
    public final String LJ() {
        return this.LIZ.LJ();
    }

    @Override // X.InterfaceC1623130sEO
    public final String LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // X.InterfaceC1623130sEO
    public final void LJI(IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.LIZ.LJI(room);
    }

    @Override // X.InterfaceC1623130sEO
    public final void LJII(int i, String type, String reason) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZ.LJII(i, type, reason);
    }

    @Override // X.InterfaceC1623130sEO
    public final void LJIIIIZZ(List<C1888507Lc> list, Set<Integer> loadErrorIds, Set<Integer> showErrorIds, boolean z) {
        Intrinsics.checkNotNullParameter(loadErrorIds, "loadErrorIds");
        Intrinsics.checkNotNullParameter(showErrorIds, "showErrorIds");
        this.LIZ.LJIIIIZZ(list, loadErrorIds, showErrorIds, z);
    }

    @Override // X.InterfaceC1623130sEO
    public final void LJIIIZ(C1888507Lc data, String action, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ.LJIIIZ(data, action, z, z2, z3);
    }

    @Override // X.InterfaceC1623130sEO
    public final String LLIZ() {
        return this.LIZ.LLIZ();
    }

    @Override // X.InterfaceC1623130sEO
    public final boolean isOpen() {
        return this.LIZ.isOpen();
    }
}
